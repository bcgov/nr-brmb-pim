/*********************************************************
   Insert total production acres at yield field variety level.
   Production Acres = Acres if there is a value greater or equal to 0 in Total Production or Total Production Override
*********************************************************/
UPDATE declared_yield_field_variety_berries SET
	total_production_acres = planted_acres,
    update_user = 'CUWS_04_01_03',
    update_date = now()
WHERE COALESCE(total_production, total_production_override, -1) >= 0;

/*********************************************************
   Insert total production acres at yield field commodity level. Rolled up from yield field variety level
   Total Production Acres is Sum of Rolled up Production Acres from field variety level 
   or  Total Acres from field commodity level if there are no field variety production acres
*********************************************************/
WITH calc_prod_acres AS (
	SELECT
		dyfcb.declared_yield_field_commodity_berries_guid,
		SUM(dyfvb.total_production_acres)::numeric(10,4) AS sum_variety_production_acres,
		CASE WHEN COALESCE(dyfcb.total_production, dyfcb.total_production_override, -1) >= 0 THEN
	   		dyfcb.total_planted_acres
	   END calc_production_acres
	FROM declared_yield_field_commodity_berries dyfcb
	LEFT JOIN declared_yield_field_variety_berries dyfvb ON dyfcb.declared_yield_field_commodity_berries_guid = dyfvb.declared_yield_field_commodity_berries_guid
	GROUP BY dyfcb.declared_yield_field_commodity_berries_guid, dyfcb.total_production, dyfcb.total_production_override, dyfcb.total_planted_acres
)
UPDATE declared_yield_field_commodity_berries t SET
	total_production_acres = COALESCE(cpa.sum_variety_production_acres, cpa.calc_production_acres),
    update_user = 'CUWS_04_01_03',
    update_date = now()
FROM calc_prod_acres cpa 
WHERE cpa.declared_yield_field_commodity_berries_guid = t.declared_yield_field_commodity_berries_guid;


/*********************************************************
   Insert total production acres at yield contract commodity level. Rolled up from yield field commodity level
   Total Production Acres is Sum of Rolled up Production Acres from field commodity level 
   or  Total Acres from farm commodity level if there are no field commodity production acres
*********************************************************/
WITH contract_rollup AS (
    SELECT
        dyccb.declared_yield_contract_commodity_berries_guid,
        SUM(dyfcb.total_production_acres)::numeric(10,4) AS sum_field_commodity_production_acres,
		CASE WHEN COALESCE(dyccb.total_production, dyccb.total_production_override, -1) >= 0 THEN
	   		dyccb.total_planted_acres
	   END calc_production_acres
    FROM declared_yield_field_commodity_berries AS dyfcb
	JOIN annual_field_detail AS afd 
        ON dyfcb.field_id = afd.field_id
       AND dyfcb.crop_year = afd.crop_year
    JOIN contracted_field_detail AS cfd ON afd.annual_field_detail_id = cfd.annual_field_detail_id
    JOIN grower_contract_year AS gcy ON cfd.grower_contract_year_id = gcy.grower_contract_year_id
    JOIN declared_yield_contract AS dyc ON gcy.contract_id = dyc.contract_id AND gcy.crop_year = dyc.crop_year
	JOIN declared_yield_contract_commodity_berries AS dyccb 
		ON dyc.declared_yield_contract_guid = dyccb.declared_yield_contract_guid
       AND dyfcb.crop_commodity_id = dyccb.crop_commodity_id
	GROUP BY dyccb.declared_yield_contract_commodity_berries_guid, dyccb.total_production, dyccb.total_production_override, dyccb.total_planted_acres
)
UPDATE declared_yield_contract_commodity_berries AS dyccb
SET
    total_production_acres = COALESCE(cr.sum_field_commodity_production_acres, cr.calc_production_acres),
    update_user = 'CUWS_04_01_03',
    update_date = now()
FROM contract_rollup AS cr
WHERE cr.declared_yield_contract_commodity_berries_guid = dyccb.declared_yield_contract_commodity_berries_guid;
