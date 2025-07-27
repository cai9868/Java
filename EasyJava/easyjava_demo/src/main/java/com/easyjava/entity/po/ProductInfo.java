package com.easyjava.entity.po;

import java.io.Serializable;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import com.easyjava.enums.DateTimePatternEnum;
import com.easyjava.utils.DateUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;
/**
 * @Description: 商品信息
 *
 * @auther: 蔡博威
 * @date: 2025-07-27
 */
public class ProductInfo implements Serializable {
	/**
	 * 自增ID
	 */
	private Integer Id;

	/**
	 * 公司ID
	 */
	@JsonIgnore
	private Integer CompanyId;

	/**
	 * 商品编号
	 */
	@JsonIgnore
	private Integer Code;

	/**
	 * 商品名称
	 */
	private String ProductName;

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

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern ="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date CreateTime;

	/**
	 * 结束时间
	 */
	@JsonFormat(pattern ="yyyy-MM-dd",timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date EndTime;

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

	@Override
	public String toString() {
		return "自增ID:" + (Id == null ? "空" : Id) + ",公司ID:" + (CompanyId == null ? "空" : CompanyId) + ",商品编号:" + (Code == null ? "空" : Code) + ",商品名称:" + (ProductName == null ? "空" : ProductName) + ",价格:" + (Price == null ? "空" : Price) + ",sku类型:" + (SkuType == null ? "空" : SkuType) + ",颜色:" + (ColorType == null ? "空" : ColorType) + ",创建时间:" + (CreateTime == null ? "空" : DateUtils.format(CreateTime,DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern())) + ",结束时间:" + (EndTime == null ? "空" : DateUtils.format(EndTime,DateTimePatternEnum.YYYY_MM_DD.getPattern()));
	}

	public static void main(String[] args) {
		ProductInfo productInfo = new ProductInfo();
		productInfo.setCreateTime(new Date());
		System.out.println(productInfo.toString());
	}
}