ALTER TABLE declared_yield_contract_commodity_berries ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_contract_commodity_berries.total_production_acres
    IS 'Total Production Acres is Production Acres = Total Acres from field variety level if there is yield in Total Production or Total Production Override >= 0 at field variety level';

ALTER TABLE declared_yield_contract_commodity_berries_audit ADD total_production_acres numeric(10,4);
COMMENT ON COLUMN declared_yield_contract_commodity_berries_audit.total_production_acres
    IS 'Total Production Acres is Production Acres = Total Acres from field variety level if there is yield in Total Production or Total Production Override >= 0 at field variety level';
