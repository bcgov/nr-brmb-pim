/*********************************************************
   Insert total production acres at yield contract commodity level. Rolled up from yield field variety level
   Production Acres = Acres if there is a value greater 0 in Total Production or Total Production Override in declared_yield_field_variety_berries
*********************************************************/
WITH contract_rollup AS (
    SELECT
        dyccb.declared_yield_contract_commodity_berries_guid,
        SUM(dyfvb.planted_acres)::numeric(10,4) AS total_planted_acres
    FROM declared_yield_field_variety_berries dyfvb
    JOIN declared_yield_field_commodity_berries AS dyfcb ON dyfcb.declared_yield_field_commodity_berries_guid = dyfvb.declared_yield_field_commodity_berries_guid
	JOIN annual_field_detail AS afd 
        ON dyfcb.field_id = afd.field_id
       AND dyfcb.crop_year = afd.crop_year
    JOIN contracted_field_detail AS cfd ON afd.annual_field_detail_id = cfd.annual_field_detail_id
    JOIN grower_contract_year AS gcy ON cfd.grower_contract_year_id = gcy.grower_contract_year_id
    JOIN declared_yield_contract AS dyc ON gcy.contract_id = dyc.contract_id AND gcy.crop_year = dyc.crop_year
	JOIN declared_yield_contract_commodity_berries AS dyccb 
		ON dyc.declared_yield_contract_guid = dyccb.declared_yield_contract_guid
       AND dyfcb.crop_commodity_id = dyccb.crop_commodity_id
	WHERE COALESCE(dyfvb.total_production, dyfvb.total_production_override, 0) > 0 
	GROUP BY dyccb.declared_yield_contract_commodity_berries_guid
)
UPDATE declared_yield_contract_commodity_berries AS dyccb
SET
    total_production_acres = cr.total_planted_acres,
    update_user = 'CUWS_04_01_03',
    update_date = now()
FROM contract_rollup AS cr
WHERE cr.declared_yield_contract_commodity_berries_guid = dyccb.declared_yield_contract_commodity_berries_guid;