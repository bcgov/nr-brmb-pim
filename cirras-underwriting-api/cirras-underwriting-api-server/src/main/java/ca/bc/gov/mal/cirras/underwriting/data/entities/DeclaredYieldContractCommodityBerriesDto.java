package ca.bc.gov.mal.cirras.underwriting.data.entities;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ca.bc.gov.nrs.wfone.common.persistence.dto.BaseDto;
import ca.bc.gov.nrs.wfone.common.persistence.utils.DtoUtils;

public class DeclaredYieldContractCommodityBerriesDto extends BaseDto<DeclaredYieldContractCommodityBerriesDto> {

	private static final long serialVersionUID = 1L;

	private static final Logger logger = LoggerFactory.getLogger(DeclaredYieldContractCommodityBerriesDto.class);

	private String declaredYieldContractCommodityBerriesGuid;
	private String declaredYieldContractGuid;
	private Integer cropCommodityId;
	private Double totalProduction;
	private Double totalProductionOverride;
	private Double totalPlantedAcres;
	private Double totalMatureEquivalentAcres;
	private Double totalSoldShippedYield;
	private Double totalSalesYield;
	private Double totalAbandonmentYield;
	private Double totalProductionAcres;
	private String createUser;
	private Date createDate;
	private String updateUser;
	private Date updateDate;
	
	private String cropCommodityName;
	private Integer contractId;
	private Integer cropYear;

	public DeclaredYieldContractCommodityBerriesDto() {
	}
	
	
	public DeclaredYieldContractCommodityBerriesDto(DeclaredYieldContractCommodityBerriesDto dto) {

		this.declaredYieldContractCommodityBerriesGuid = dto.declaredYieldContractCommodityBerriesGuid;
		this.declaredYieldContractGuid = dto.declaredYieldContractGuid;
		this.cropCommodityId = dto.cropCommodityId;
		this.totalProduction = dto.totalProduction;
		this.totalProductionOverride = dto.totalProductionOverride;
		this.totalPlantedAcres = dto.totalPlantedAcres;
		this.totalMatureEquivalentAcres = dto.totalMatureEquivalentAcres;
		this.totalSoldShippedYield = dto.totalSoldShippedYield;
		this.totalSalesYield = dto.totalSalesYield;
		this.totalAbandonmentYield = dto.totalAbandonmentYield;
		this.totalProductionAcres = dto.totalProductionAcres;
		this.createUser = dto.createUser;
		this.createDate = dto.createDate;
		this.updateUser = dto.updateUser;
		this.updateDate = dto.updateDate;
		
		this.cropCommodityName = dto.cropCommodityName;
		this.contractId = dto.contractId;
		this.cropYear = dto.cropYear;

	}
	

	@Override
	public boolean equalsBK(DeclaredYieldContractCommodityBerriesDto other) {
		throw new UnsupportedOperationException("Not Implemented");
	}

	@Override
	public boolean equalsAll(DeclaredYieldContractCommodityBerriesDto other) {
		boolean result = false;
		
		if(other!=null) {
			Integer decimalPrecision = 4;
			result = true;
			DtoUtils dtoUtils = new DtoUtils(getLogger());
			result = result&&dtoUtils.equals("declaredYieldContractCommodityBerriesGuid", declaredYieldContractCommodityBerriesGuid, other.declaredYieldContractCommodityBerriesGuid);
			result = result&&dtoUtils.equals("declaredYieldContractGuid", declaredYieldContractGuid, other.declaredYieldContractGuid);
			result = result&&dtoUtils.equals("cropCommodityId", cropCommodityId, other.cropCommodityId);
			result = result&&dtoUtils.equals("totalProduction", totalProduction, other.totalProduction, decimalPrecision);
			result = result&&dtoUtils.equals("totalProductionOverride", totalProductionOverride, other.totalProductionOverride, decimalPrecision);
			result = result&&dtoUtils.equals("totalPlantedAcres", totalPlantedAcres, other.totalPlantedAcres, decimalPrecision);
			result = result&&dtoUtils.equals("totalMatureEquivalentAcres", totalMatureEquivalentAcres, other.totalMatureEquivalentAcres, decimalPrecision);
			result = result&&dtoUtils.equals("totalSoldShippedYield", totalSoldShippedYield, other.totalSoldShippedYield, decimalPrecision);
			result = result&&dtoUtils.equals("totalSalesYield", totalSalesYield, other.totalSalesYield, decimalPrecision);
			result = result&&dtoUtils.equals("totalAbandonmentYield", totalAbandonmentYield, other.totalAbandonmentYield, decimalPrecision);
			result = result&&dtoUtils.equals("totalProductionAcres", totalProductionAcres, other.totalProductionAcres, decimalPrecision);
		}
		
		return result;
	}
	
	@Override
	public Logger getLogger() {
		return logger;
	}

	@Override
	public DeclaredYieldContractCommodityBerriesDto copy() {
		return new DeclaredYieldContractCommodityBerriesDto(this);
	}
	 
 	public String getDeclaredYieldContractCommodityBerriesGuid() {
		return declaredYieldContractCommodityBerriesGuid;
	}

	public void setDeclaredYieldContractCommodityBerriesGuid(String declaredYieldContractCommodityBerriesGuid) {
		this.declaredYieldContractCommodityBerriesGuid = declaredYieldContractCommodityBerriesGuid;
	}

	public String getDeclaredYieldContractGuid() {
		return declaredYieldContractGuid;
	}

	public void setDeclaredYieldContractGuid(String declaredYieldContractGuid) {
		this.declaredYieldContractGuid = declaredYieldContractGuid;
	}

	public Integer getCropCommodityId() {
		return cropCommodityId;
	}

	public void setCropCommodityId(Integer cropCommodityId) {
		this.cropCommodityId = cropCommodityId;
	}

	public Double getTotalProduction() {
		return totalProduction;
	}

	public void setTotalProduction(Double totalProduction) {
		this.totalProduction = totalProduction;
	}

	public Double getTotalProductionOverride() {
		return totalProductionOverride;
	}

	public void setTotalProductionOverride(Double totalProductionOverride) {
		this.totalProductionOverride = totalProductionOverride;
	}

	public Double getTotalPlantedAcres() {
		return totalPlantedAcres;
	}

	public void setTotalPlantedAcres(Double totalPlantedAcres) {
		this.totalPlantedAcres = totalPlantedAcres;
	}

	public Double getTotalMatureEquivalentAcres() {
		return totalMatureEquivalentAcres;
	}

	public void setTotalMatureEquivalentAcres(Double totalMatureEquivalentAcres) {
		this.totalMatureEquivalentAcres = totalMatureEquivalentAcres;
	}
	
	public Double getTotalSoldShippedYield() {
		return totalSoldShippedYield;
	}

	public void setTotalSoldShippedYield(Double totalSoldShippedYield) {
		this.totalSoldShippedYield = totalSoldShippedYield;
	}

	public Double getTotalSalesYield() {
		return totalSalesYield;
	}

	public void setTotalSalesYield(Double totalSalesYield) {
		this.totalSalesYield = totalSalesYield;
	}

	public Double getTotalAbandonmentYield() {
		return totalAbandonmentYield;
	}

	public void setTotalAbandonmentYield(Double totalAbandonmentYield) {
		this.totalAbandonmentYield = totalAbandonmentYield;
	}

	public Double getTotalProductionAcres() {
		return totalProductionAcres;
	}

	public void setTotalProductionAcres(Double totalProductionAcres) {
		this.totalProductionAcres = totalProductionAcres;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}
 
 	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
 
 	public String getUpdateUser() {
		return updateUser;
	}

	public void setUpdateUser(String updateUser) {
		this.updateUser = updateUser;
	}
 
 	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}
 
	public String getCropCommodityName() {
		return cropCommodityName;
	}

	public void setCropCommodityName(String cropCommodityName) {
		this.cropCommodityName = cropCommodityName;
	}

 	public Integer getContractId() {
		return contractId;
	}
	public void setContractId(Integer contractId) {
		this.contractId = contractId;
	}
 
 	public Integer getCropYear() {
		return cropYear;
	}
	public void setCropYear(Integer cropYear) {
		this.cropYear = cropYear;
	}
	
}
