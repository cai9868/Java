package com.easyjava.entity.po;

import java.io.Serializable;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description: 商品信息
 * @Date:
 */
public class ProductInfo implements Serializable {
	private Integer Id;

	private Integer CompanyId;

	private Integer Code;

	private String ProductName;

	private BigDecimal Price;

	private Integer SkuType;

	private String ColorType;

	private Date CreateTime;

	private Date EndTime;

}