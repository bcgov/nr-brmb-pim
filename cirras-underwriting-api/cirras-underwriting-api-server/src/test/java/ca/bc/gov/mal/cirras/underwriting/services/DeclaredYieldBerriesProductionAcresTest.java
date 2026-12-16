package ca.bc.gov.mal.cirras.underwriting.services;

import static org.junit.Assert.assertArrayEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.Assert;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ca.bc.gov.mal.cirras.underwriting.data.resources.AnnualFieldRsrc;
import ca.bc.gov.mal.cirras.underwriting.data.resources.DopYieldContractRsrc;
import ca.bc.gov.mal.cirras.underwriting.data.entities.DeclaredYieldContractCommodityBerriesDto;
import ca.bc.gov.mal.cirras.underwriting.data.models.DopYieldContractCommodity;
import ca.bc.gov.mal.cirras.underwriting.data.models.DopYieldContractCommodityBerries;
import ca.bc.gov.mal.cirras.underwriting.data.models.DopYieldFieldCommodityBerries;
import ca.bc.gov.mal.cirras.underwriting.data.models.DopYieldFieldVarietyBerries;
import ca.bc.gov.mal.cirras.underwriting.data.models.InventoryField;
import ca.bc.gov.mal.cirras.underwriting.data.models.InventorySeededForage;
import ca.bc.gov.mal.cirras.underwriting.data.models.InventoryUnseeded;
import ca.bc.gov.mal.cirras.underwriting.services.utils.BerriesService;


public class DeclaredYieldBerriesProductionAcresTest {

	private static final Logger logger = LoggerFactory.getLogger(DeclaredYieldBerriesProductionAcresTest.class);
	private final Integer cropVarietyIdBluejay = 1010689;
	private final Integer cropVarietyIdLegacy = 1010690;
	private final Integer cropVarietyIdElliot = 1010691;
	
	private final Integer cropCommodityIdBlueberry = 10;
	private final Integer cropCommodityIdRaspberry = 12;
	private final Integer cropCommodityIdStrawberry = 13;
	
	
	
	@Test
	public void testCalculateVarietyLevelProductionAcres() throws Exception {
		logger.debug("<testCalculateVarietyLevelProductionAcres");
		
		//Test to set production acres at field variety level
		
		List<DopYieldFieldVarietyBerries> dopYieldFieldVarietyBerriesList =  new ArrayList<DopYieldFieldVarietyBerries>();

		BerriesService berriesService = new BerriesService();

		//BLUEJAY Greater 0 Production
		DopYieldFieldVarietyBerries vbBluejay = new DopYieldFieldVarietyBerries();
		vbBluejay.setCropVarietyId(cropVarietyIdBluejay );
		vbBluejay.setPlantedAcres(10.0);
		vbBluejay.setSalesYield(10.0);
		vbBluejay.setAbandonmentYield(1.0);
		vbBluejay.setSoldShippedYield(2.0);
		Double expectedProductionBluejay = 13.0;
		dopYieldFieldVarietyBerriesList.add(vbBluejay);
		
		//ELLIOTT 0 Production
		DopYieldFieldVarietyBerries vbElliot = new DopYieldFieldVarietyBerries();
		vbElliot.setCropVarietyId(cropVarietyIdElliot );
		vbElliot.setPlantedAcres(10.0);
		vbElliot.setSalesYield(0.0);
		Double expectedProductionElliot = 0.0;
		dopYieldFieldVarietyBerriesList.add(vbElliot);
		
		//LEGACY NULL Production
		DopYieldFieldVarietyBerries vbLegacy = new DopYieldFieldVarietyBerries();
		vbLegacy.setCropVarietyId(cropVarietyIdLegacy );
		vbLegacy.setPlantedAcres(10.0);
		dopYieldFieldVarietyBerriesList.add(vbLegacy);
		
		berriesService.calculateDeclaredYieldFieldVarietyBerriesList(dopYieldFieldVarietyBerriesList);
		//BLUEJAY Greater 0 production: Production Acres = Planted Acres
		DopYieldFieldVarietyBerries vb = getDopYieldFieldVarietyBerries(cropVarietyIdBluejay, dopYieldFieldVarietyBerriesList);
		Assert.assertEquals(expectedProductionBluejay, vb.getTotalProduction());
		Assert.assertEquals(vbBluejay.getPlantedAcres(), vb.getTotalProductionAcres());

		//ELLIOT 0 production: Production Acres = Planted Acres
		vb = getDopYieldFieldVarietyBerries(cropVarietyIdElliot, dopYieldFieldVarietyBerriesList);
		Assert.assertEquals(expectedProductionElliot, vb.getTotalProduction());
		Assert.assertEquals(vbBluejay.getPlantedAcres(), vb.getTotalProductionAcres());

		//LEGACY - NULL production = NULL Production Acres
		vb = getDopYieldFieldVarietyBerries(cropVarietyIdLegacy, dopYieldFieldVarietyBerriesList);
		Assert.assertNull(vb.getTotalProduction());
		Assert.assertNull(vb.getTotalProductionAcres());

		logger.debug(">testCalculateVarietyLevelProductionAcres");
	}
	
	
	@Test
	public void testCalculateCommodityLevelProductionAcres() throws Exception {
		logger.debug("<testCalculateCommodityLevelProductionAcres");

		//Test rollup of production acres from field variety to field commodity and contract commodity
		
		BerriesService berriesService = new BerriesService();

		List<DopYieldFieldVarietyBerries> dopYieldFieldVarietyBerriesList =  new ArrayList<DopYieldFieldVarietyBerries>();
		List<DopYieldFieldCommodityBerries> dopYieldFieldCommodityBerriesList =  new ArrayList<DopYieldFieldCommodityBerries>();
		List<AnnualFieldRsrc> fields = new ArrayList<AnnualFieldRsrc>();
		AnnualFieldRsrc field1 = new AnnualFieldRsrc();
		AnnualFieldRsrc field2 = new AnnualFieldRsrc();
		AnnualFieldRsrc field3 = new AnnualFieldRsrc();
		
		//BLUEBERRY - Field 1 - With Variety Level Production Acres ****************
		//BLUEJAY Greater 0 Production
		DopYieldFieldVarietyBerries vbBluejay = new DopYieldFieldVarietyBerries();
		vbBluejay.setCropVarietyId(cropVarietyIdBluejay );
		vbBluejay.setPlantedAcres(10.0);
		vbBluejay.setSalesYield(10.0);
		dopYieldFieldVarietyBerriesList.add(vbBluejay);
		
		//ELLIOTT 0 Production
		DopYieldFieldVarietyBerries vbElliot = new DopYieldFieldVarietyBerries();
		vbElliot.setCropVarietyId(cropVarietyIdElliot );
		vbElliot.setPlantedAcres(10.0);
		vbElliot.setSalesYield(0.0);
		dopYieldFieldVarietyBerriesList.add(vbElliot);

		Double expectedProductionBlueberryField1 = 10.0;
		Double expectedProductionAcresBlueberryField1 = 20.0;

		List<DopYieldFieldCommodityBerries> dyfcbList =  new ArrayList<DopYieldFieldCommodityBerries>();
		DopYieldFieldCommodityBerries blueBerryField1 = new DopYieldFieldCommodityBerries();
		blueBerryField1.setCropCommodityId(cropCommodityIdBlueberry);
		blueBerryField1.setFieldId(1);
		blueBerryField1.setDopYieldFieldVarietyBerriesList(dopYieldFieldVarietyBerriesList);
		dopYieldFieldCommodityBerriesList.add(blueBerryField1);
		
		dyfcbList.add(blueBerryField1);
		field1.setDopYieldFieldCommodityBerriesList(dyfcbList);
		
		//BLUEBERRY - Field 2 - No Variety Level Production Acres but with Production Override ****************
		dopYieldFieldVarietyBerriesList =  new ArrayList<DopYieldFieldVarietyBerries>();
		//LEGACY NULL Production 
		DopYieldFieldVarietyBerries vb = new DopYieldFieldVarietyBerries();
		vb.setCropVarietyId(cropVarietyIdLegacy);
		vb.setPlantedAcres(10.0);
		dopYieldFieldVarietyBerriesList.add(vb);
		//LEXY NULL Production
		vb = new DopYieldFieldVarietyBerries();
		vb.setCropVarietyId(1010871); //LEXY
		vb.setPlantedAcres(5.0);
		dopYieldFieldVarietyBerriesList.add(vb);

		//Field Commodity with no variety level production acres but with production override
		dyfcbList =  new ArrayList<DopYieldFieldCommodityBerries>();
		DopYieldFieldCommodityBerries blueBerryField2 = new DopYieldFieldCommodityBerries();
		blueBerryField2.setCropCommodityId(cropCommodityIdBlueberry);
		blueBerryField2.setFieldId(2);
		blueBerryField2.setDopYieldFieldVarietyBerriesList(dopYieldFieldVarietyBerriesList);
		blueBerryField2.setTotalPlantedAcres(15.0);
		blueBerryField2.setTotalProductionOverride(5.0);
		dopYieldFieldCommodityBerriesList.add(blueBerryField2);
		
		dyfcbList.add(blueBerryField2);
		field2.setDopYieldFieldCommodityBerriesList(dyfcbList);

		
		Double expectedProductionAcresBlueberryField2 = 15.0;

		//BLUEBERRY - Field 3 - No Variety Level Production Acres No Production Override ****************
		//Production Acres = NULL
		dopYieldFieldVarietyBerriesList =  new ArrayList<DopYieldFieldVarietyBerries>();
		//LEGACY NULL Production 
		vb = new DopYieldFieldVarietyBerries();
		vb.setCropVarietyId(cropVarietyIdLegacy);
		vb.setPlantedAcres(10.0);
		dopYieldFieldVarietyBerriesList.add(vb);

		//Field Commodity with no variety level production acres but with production override
		dyfcbList =  new ArrayList<DopYieldFieldCommodityBerries>();
		DopYieldFieldCommodityBerries blueBerryField3 = new DopYieldFieldCommodityBerries();
		blueBerryField3.setCropCommodityId(cropCommodityIdBlueberry);
		blueBerryField3.setFieldId(3);
		blueBerryField3.setDopYieldFieldVarietyBerriesList(dopYieldFieldVarietyBerriesList);
		blueBerryField3.setTotalPlantedAcres(15.0);
		dopYieldFieldCommodityBerriesList.add(blueBerryField3);
		
		dyfcbList.add(blueBerryField3);
		field3.setDopYieldFieldCommodityBerriesList(dyfcbList);

		
		//Calculate production acres for each level
		for (DopYieldFieldCommodityBerries dyfcb : dopYieldFieldCommodityBerriesList) {
			// Calculate
			berriesService.calculateDeclaredYieldFieldVarietyBerriesList(dyfcb.getDopYieldFieldVarietyBerriesList());
			berriesService.calculateDeclaredYieldFieldCommodityBerries(dyfcb);
		}
		
		//Field 1 - With Variety Level Production Acres
		DopYieldFieldCommodityBerries cb = getDopYieldFieldCommodityBerries(cropCommodityIdBlueberry, 1, dopYieldFieldCommodityBerriesList);
		Assert.assertEquals(expectedProductionBlueberryField1, cb.getTotalProduction());
		Assert.assertEquals(expectedProductionAcresBlueberryField1, cb.getTotalProductionAcres());

		//Field 2 - No Variety Level Production Acres but with Production Override
		cb = getDopYieldFieldCommodityBerries(cropCommodityIdBlueberry, 2, dopYieldFieldCommodityBerriesList);
		Assert.assertEquals(expectedProductionAcresBlueberryField2, cb.getTotalProductionAcres());
		
		//Field 3 - No Variety Level Production Acres No Production Override
		cb = getDopYieldFieldCommodityBerries(cropCommodityIdBlueberry, 3, dopYieldFieldCommodityBerriesList);
		Assert.assertNull(cb.getTotalProductionAcres());
		
		//Create Contract Commodity
		DopYieldContractCommodityBerries dopYieldContractCommodityBerries = new DopYieldContractCommodityBerries();
		dopYieldContractCommodityBerries.setCropCommodityId(cropCommodityIdBlueberry);
		List<DopYieldContractCommodityBerries> dopYieldContractCommodityBerriesList = new ArrayList<DopYieldContractCommodityBerries>();
		dopYieldContractCommodityBerriesList.add(dopYieldContractCommodityBerries);
		DopYieldContractRsrc dopYieldContract = new DopYieldContractRsrc();
		dopYieldContract.setDopYieldContractCommodityBerriesList(dopYieldContractCommodityBerriesList);
		fields.add(field1);
		fields.add(field2);
		fields.add(field3);
		dopYieldContract.setFields(fields);
		
		//Calculate Contract Commodity
		berriesService.calculateDeclaredYieldContractCommodityBerriesList(dopYieldContract);
		Double expectedProductionAcresBlueberries = expectedProductionAcresBlueberryField1 + expectedProductionAcresBlueberryField2;
		
		//Check Contract Commodity
		DopYieldContractCommodityBerries dyccb = dopYieldContract.getDopYieldContractCommodityBerriesList().get(0);
		Assert.assertEquals(expectedProductionAcresBlueberries, dyccb.getTotalProductionAcres());
		
		logger.debug(">testCalculateCommodityLevelProductionAcres");
		 		
	}
	
	@Test
	public void testCalculateCommodityLevelProductionAcresNoRollupData() throws Exception {
		logger.debug("<testCalculateCommodityLevelProductionAcresNoRollupData");

		//Test with rolled up data is covered in testCalculateCommodityLevelProductionAcres

		// 3 Tests:
		// - 0 Production Acres at field commodity level
		// - NULL Production Acres at field commodity level
		//   - With production override at farm level
		//   - No production at farm level
		
		BerriesService berriesService = new BerriesService();
		
		List<AnnualFieldRsrc> fields = new ArrayList<AnnualFieldRsrc>();
		AnnualFieldRsrc field1 = new AnnualFieldRsrc();
		AnnualFieldRsrc field2 = new AnnualFieldRsrc();
		AnnualFieldRsrc field3 = new AnnualFieldRsrc();
		
		//FIELD 1 - BLUEBERRY - 0 Production ****************
		List<DopYieldFieldCommodityBerries> dyfcbList =  new ArrayList<DopYieldFieldCommodityBerries>();
		DopYieldFieldCommodityBerries blueBerryField1 = new DopYieldFieldCommodityBerries();
		blueBerryField1.setCropCommodityId(cropCommodityIdBlueberry);
		blueBerryField1.setFieldId(1);
		blueBerryField1.setTotalProductionAcres(0.0);
		
		dyfcbList.add(blueBerryField1);
		field1.setDopYieldFieldCommodityBerriesList(dyfcbList);
		
		//FIELD 2 - RASPBERRY - No Field Commodity Level Production Acres but with Production Override ****************
		dyfcbList =  new ArrayList<DopYieldFieldCommodityBerries>();
		DopYieldFieldCommodityBerries blueBerryField2 = new DopYieldFieldCommodityBerries();
		blueBerryField2.setCropCommodityId(cropCommodityIdRaspberry);
		blueBerryField2.setFieldId(2);
		
		dyfcbList.add(blueBerryField2);
		field2.setDopYieldFieldCommodityBerriesList(dyfcbList);

		//FIELD 3 - STRAWBERRY - No Field Commodity Level Production Acres and No Production Override ****************
		dyfcbList =  new ArrayList<DopYieldFieldCommodityBerries>();
		DopYieldFieldCommodityBerries blueBerryField3 = new DopYieldFieldCommodityBerries();
		blueBerryField3.setCropCommodityId(cropCommodityIdStrawberry);
		blueBerryField3.setFieldId(3);
		
		dyfcbList.add(blueBerryField3);
		field3.setDopYieldFieldCommodityBerriesList(dyfcbList);

		//Create Contract Commodity
		List<DopYieldContractCommodityBerries> dopYieldContractCommodityBerriesList = new ArrayList<DopYieldContractCommodityBerries>();
		
		DopYieldContractCommodityBerries dopYieldContractCommodityBerriesBlueberry = new DopYieldContractCommodityBerries();
		dopYieldContractCommodityBerriesBlueberry.setCropCommodityId(cropCommodityIdBlueberry);
		dopYieldContractCommodityBerriesBlueberry.setTotalPlantedAcres(10.0);
		dopYieldContractCommodityBerriesList.add(dopYieldContractCommodityBerriesBlueberry);
		
		DopYieldContractCommodityBerries dopYieldContractCommodityBerriesRaspberry = new DopYieldContractCommodityBerries();
		dopYieldContractCommodityBerriesRaspberry.setCropCommodityId(cropCommodityIdRaspberry);
		dopYieldContractCommodityBerriesRaspberry.setTotalProductionOverride(0.0);
		dopYieldContractCommodityBerriesRaspberry.setTotalPlantedAcres(10.0);
		dopYieldContractCommodityBerriesList.add(dopYieldContractCommodityBerriesRaspberry);
		
		DopYieldContractCommodityBerries dopYieldContractCommodityBerriesStrawberry = new DopYieldContractCommodityBerries();
		dopYieldContractCommodityBerriesStrawberry.setCropCommodityId(cropCommodityIdStrawberry);
		dopYieldContractCommodityBerriesStrawberry.setTotalPlantedAcres(10.0);
		dopYieldContractCommodityBerriesList.add(dopYieldContractCommodityBerriesStrawberry);
		
		DopYieldContractRsrc dopYieldContract = new DopYieldContractRsrc();
		dopYieldContract.setDopYieldContractCommodityBerriesList(dopYieldContractCommodityBerriesList);
		fields.add(field1);
		fields.add(field2);
		fields.add(field3);
		dopYieldContract.setFields(fields);
		
		//Calculate Contract Commodity
		berriesService.calculateDeclaredYieldContractCommodityBerriesList(dopYieldContract);
		
		Double expectedProductionAcresBlueberry = 0.0;
		Double expectedProductionAcresRaspberry = 10.0;

		//Check Contract Commodity
		//BLUEBERRY - 0 Production Acres
		DopYieldContractCommodityBerries ccb = getDopYieldContractCommodityBerries(cropCommodityIdBlueberry, dopYieldContract.getDopYieldContractCommodityBerriesList());
		Assert.assertEquals(expectedProductionAcresBlueberry, ccb.getTotalProductionAcres());

		//RASPBERRY - 10 Production Acres
		ccb = getDopYieldContractCommodityBerries(cropCommodityIdRaspberry, dopYieldContract.getDopYieldContractCommodityBerriesList());
		Assert.assertEquals(expectedProductionAcresRaspberry, ccb.getTotalProductionAcres());
		
		//STRAWBERRY - NULL Production Acres
		ccb = getDopYieldContractCommodityBerries(cropCommodityIdStrawberry, dopYieldContract.getDopYieldContractCommodityBerriesList());
		Assert.assertNull(ccb.getTotalProductionAcres());
		
		logger.debug(">testCalculateCommodityLevelProductionAcresNoRollupData");
		
	}
	
	private DopYieldFieldVarietyBerries getDopYieldFieldVarietyBerries(Integer cropVarietyId, List<DopYieldFieldVarietyBerries> dyfvbs) {
		
		DopYieldFieldVarietyBerries vb = null;
		
		List<DopYieldFieldVarietyBerries> filteredList = dyfvbs.stream()
				.filter(x -> x.getCropVarietyId() == cropVarietyId)
				.collect(Collectors.toList());
		
		if (filteredList != null) {
			vb = filteredList.get(0);
		}
		return vb;
	}
	
	private DopYieldFieldCommodityBerries getDopYieldFieldCommodityBerries(Integer cropCommodityId, Integer fieldId, List<DopYieldFieldCommodityBerries> dyfcbs) {
		
		DopYieldFieldCommodityBerries vb = null;
		
		List<DopYieldFieldCommodityBerries> filteredList = dyfcbs.stream()
				.filter(x -> x.getCropCommodityId() == cropCommodityId && x.getFieldId() == fieldId
						)
				.collect(Collectors.toList());
		
		if (filteredList != null) {
			vb = filteredList.get(0);
		}
		return vb;
	}
	
	private DopYieldContractCommodityBerries getDopYieldContractCommodityBerries(Integer cropCommodityId, List<DopYieldContractCommodityBerries> dyccb) {
		
		DopYieldContractCommodityBerries ccb = null;
		
		List<DopYieldContractCommodityBerries> filteredList = dyccb.stream()
				.filter(x -> x.getCropCommodityId() == cropCommodityId)
				.collect(Collectors.toList());
		
		if (filteredList != null) {
			ccb = filteredList.get(0);
		}
		return ccb;
	}
		 
}
