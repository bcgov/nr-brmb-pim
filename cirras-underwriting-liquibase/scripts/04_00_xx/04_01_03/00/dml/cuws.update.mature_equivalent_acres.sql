/*********************************************************
   Recalculate MEA at planting level
   Only update changed MEA. Using IS DISTINCT FROM instead of <> to handle NULL properly
*********************************************************/
WITH calculated_maturity AS (
    SELECT
        ib.inventory_berries_guid,
        COALESCE(cms.scale, 1) AS maturity_scale,
        (ib.planted_acres * COALESCE(cms.scale, 1))::numeric(10,4) AS new_mature_equivalent_acres
    FROM inventory_berries ib
    JOIN inventory_field i
        ON i.inventory_field_guid = ib.inventory_field_guid
    LEFT JOIN commodity_maturity_scale cms
        ON cms.crop_commodity_id = ib.crop_commodity_id
       AND cms.plant_age = (i.crop_year - ib.planted_year)
    WHERE ib.planted_acres IS NOT NULL
)
UPDATE inventory_berries ib SET 
  mature_equivalent_acres = cm.new_mature_equivalent_acres,
  update_user = 'CUWS_04_01_03', 
  update_date = now()
FROM calculated_maturity cm
WHERE ib.inventory_berries_guid = cm.inventory_berries_guid
  AND ib.mature_equivalent_acres IS DISTINCT FROM cm.new_mature_equivalent_acres;
  
/*********************************************************
   Update MEA at yield field variety level
   Only update changed MEA. Using IS DISTINCT FROM instead of <> to handle NULL properly
*********************************************************/  
UPDATE declared_yield_field_variety_berries AS yv
SET
    mature_equivalent_acres = (
        SELECT SUM(ib.mature_equivalent_acres)
        FROM inventory_berries AS ib
        JOIN inventory_field AS inv
            ON inv.inventory_field_guid = ib.inventory_field_guid
        WHERE inv.field_id = yb.field_id
          AND inv.crop_year = yb.crop_year
          AND ib.crop_variety_id = yv.crop_variety_id
    ),
    update_user = 'CUWS_04_01_03',
    update_date = now()
FROM declared_yield_field_commodity_berries AS yb
WHERE yb.declared_yield_field_commodity_berries_guid = yv.declared_yield_field_commodity_berries_guid
AND yv.mature_equivalent_acres IS DISTINCT FROM (
      SELECT SUM(ib.mature_equivalent_acres)
        FROM inventory_berries AS ib
        JOIN inventory_field AS inv
            ON inv.inventory_field_guid = ib.inventory_field_guid
        WHERE inv.field_id = yb.field_id
          AND inv.crop_year = yb.crop_year
          AND ib.crop_variety_id = yv.crop_variety_id
    );

/*********************************************************
   Update MEA at yield field commodity level. Rolled up from yield field variety level
   Only update changed MEA. Using IS DISTINCT FROM instead of <> to handle NULL properly
*********************************************************/  
WITH variety_rollup AS (
    SELECT
        dyfvb.declared_yield_field_commodity_berries_guid,
        SUM(dyfvb.mature_equivalent_acres)::numeric(10,4) AS rolled_up_mature_equivalent_acres
    FROM declared_yield_field_variety_berries AS dyfvb
    GROUP BY dyfvb.declared_yield_field_commodity_berries_guid
)
UPDATE declared_yield_field_commodity_berries AS dyfcb
SET
    total_mature_equivalent_acres = vr.rolled_up_mature_equivalent_acres,
    update_user = 'CUWS_04_01_03',
    update_date = now()
FROM variety_rollup AS vr
WHERE vr.declared_yield_field_commodity_berries_guid = dyfcb.declared_yield_field_commodity_berries_guid
  AND dyfcb.total_mature_equivalent_acres IS DISTINCT FROM vr.rolled_up_mature_equivalent_acres;

/*********************************************************
   Update MEA at yield contract commodity level. Rolled up from yield field commodity level
   Only update changed MEA. Using IS DISTINCT FROM instead of <> to handle NULL properly
*********************************************************/
WITH contract_rollup AS (
    SELECT
        dyccb.declared_yield_contract_commodity_berries_guid,
        SUM(dyfcb.total_mature_equivalent_acres)::numeric(10,4) AS rolled_up_mea
    FROM declared_yield_contract_commodity_berries AS dyccb
    JOIN declared_yield_contract AS dyc ON dyc.declared_yield_contract_guid = dyccb.declared_yield_contract_guid
    JOIN grower_contract_year AS gcy ON gcy.contract_id = dyc.contract_id AND gcy.crop_year = dyc.crop_year
    JOIN contracted_field_detail AS cfd ON cfd.grower_contract_year_id = gcy.grower_contract_year_id
    JOIN annual_field_detail AS afd ON afd.annual_field_detail_id = cfd.annual_field_detail_id
    JOIN declared_yield_field_commodity_berries AS dyfcb
        ON dyfcb.field_id = afd.field_id
       AND dyfcb.crop_year = afd.crop_year
       AND dyfcb.crop_commodity_id = dyccb.crop_commodity_id
    GROUP BY dyccb.declared_yield_contract_commodity_berries_guid
)
UPDATE declared_yield_contract_commodity_berries AS dyccb
SET
    total_mature_equivalent_acres = cr.rolled_up_mea,
    update_user = 'CUWS_04_01_03',
    update_date = now()
FROM contract_rollup AS cr
WHERE cr.declared_yield_contract_commodity_berries_guid = dyccb.declared_yield_contract_commodity_berries_guid
  AND dyccb.total_mature_equivalent_acres IS DISTINCT FROM cr.rolled_up_mea;