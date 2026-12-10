ALTER TABLE declared_yield_contract_commodity_berries ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_contract_commodity_berries.total_production_acres
    IS 'Total Production Acres is Sum of Rolled up Production Acres from field commodity level or  Total Acres from farm commodity level if there are no field commodity production acres';

ALTER TABLE declared_yield_contract_commodity_berries_audit ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_contract_commodity_berries_audit.total_production_acres
    IS 'Total Production Acres is Sum of Rolled up Production Acres from field commodity level or  Total Acres from farm commodity level if there are no field commodity production acres';

ALTER TABLE declared_yield_field_commodity_berries ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_field_commodity_berries.total_production_acres
    IS 'Total Production Acres is Sum of Rolled up Production Acres from field variety level or  Total Acres from field commodity level if there are no field variety production acres';

ALTER TABLE declared_yield_field_commodity_berries_audit ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_field_commodity_berries_audit.total_production_acres
    IS 'Total Production Acres is Sum of Rolled up Production Acres from field variety level or  Total Acres from field commodity level if there are no field variety production acres';

ALTER TABLE declared_yield_field_variety_berries ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_field_variety_berries.total_production_acres
    IS 'Total Production Acres is Production Acres = Total Acres if there is yield in Total Production or Total Production Override >= 0';

ALTER TABLE declared_yield_field_variety_berries_audit ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_field_variety_berries_audit.total_production_acres
    IS 'Total Production Acres is Production Acres = Total Acres if there is yield in Total Production or Total Production Override >= 0';
