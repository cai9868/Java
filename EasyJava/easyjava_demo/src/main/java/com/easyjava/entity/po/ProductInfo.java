package com.easyjava.entity.po;

import java.io.Serializable;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import org.springframework.format.annotation.DateTimeFormat;

/**
 * @Description: 商品信息
 *
 * @auther: 蔡博威
 * @date: 2025-07-24
 */
public class ProductInfo implements Serializable {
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

}