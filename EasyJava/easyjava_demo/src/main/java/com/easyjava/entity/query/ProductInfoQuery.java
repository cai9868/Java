package com.easyjava.entity.query;

import java.math.BigDecimal;
import java.util.Date;
/**
 * @Description: 商品信息查询对象
 *
 * @author: 蔡博威
 * @date: 2025-08-05
 */
public class ProductInfoQuery{
	/**
	 * 自增ID
	 */
	private Integer Id;

	/**
	 * 公司ID
	 */
	private Integer CompanyId;

	/**
	 * 商品编号
	 */
	private Integer Code;

	/**
	 * 商品名称
	 */
	private String ProductName;

	private String ProductNameFuzzy;

	/**
	 * 价格
	 */
	private BigDecimal Price;

	/**
	 * sku类型
	 */
	private Integer SkuType;

	/**
	 * 颜色
	 */
	private String ColorType;

	private String ColorTypeFuzzy;

	/**
	 * 创建时间
	 */
	private Date CreateTime;

	private String CreateTimeStart;

	private String CreateTimeEnd;

	/**
	 * 结束时间
	 */
	private Date EndTime;

	private String EndTimeStart;

	private String EndTimeEnd;

	public void setId(Integer Id) {
		this.Id = Id;
	}

	public Integer getId() {
		return this.Id;
	}

	public void setCompanyId(Integer CompanyId) {
		this.CompanyId = CompanyId;
	}

	public Integer getCompanyId() {
		return this.CompanyId;
	}

	public void setCode(Integer Code) {
		this.Code = Code;
	}

	public Integer getCode() {
		return this.Code;
	}

	public void setProductName(String ProductName) {
		this.ProductName = ProductName;
	}

	public String getProductName() {
		return this.ProductName;
	}

	public void setPrice(BigDecimal Price) {
		this.Price = Price;
	}

	public BigDecimal getPrice() {
		return this.Price;
	}

	public void setSkuType(Integer SkuType) {
		this.SkuType = SkuType;
	}

	public Integer getSkuType() {
		return this.SkuType;
	}

	public void setColorType(String ColorType) {
		this.ColorType = ColorType;
	}

	public String getColorType() {
		return this.ColorType;
	}

	public void setCreateTime(Date CreateTime) {
		this.CreateTime = CreateTime;
	}

	public Date getCreateTime() {
		return this.CreateTime;
	}

	public void setEndTime(Date EndTime) {
		this.EndTime = EndTime;
	}

	public Date getEndTime() {
		return this.EndTime;
	}

	public void setProductNameFuzzy(String ProductNameFuzzy) {
		this.ProductNameFuzzy = ProductNameFuzzy;
	}

	public String getProductNameFuzzy() {
		return this.ProductNameFuzzy;
	}

	public void setColorTypeFuzzy(String ColorTypeFuzzy) {
		this.ColorTypeFuzzy = ColorTypeFuzzy;
	}

	public String getColorTypeFuzzy() {
		return this.ColorTypeFuzzy;
	}

	public void setCreateTimeStart(String CreateTimeStart) {
		this.CreateTimeStart = CreateTimeStart;
	}

	public String getCreateTimeStart() {
		return this.CreateTimeStart;
	}

	public void setCreateTimeEnd(String CreateTimeEnd) {
		this.CreateTimeEnd = CreateTimeEnd;
	}

	public String getCreateTimeEnd() {
		return this.CreateTimeEnd;
	}

	public void setEndTimeStart(String EndTimeStart) {
		this.EndTimeStart = EndTimeStart;
	}

	public String getEndTimeStart() {
		return this.EndTimeStart;
	}

	public void setEndTimeEnd(String EndTimeEnd) {
		this.EndTimeEnd = EndTimeEnd;
	}

	public String getEndTimeEnd() {
		return this.EndTimeEnd;
	}

}