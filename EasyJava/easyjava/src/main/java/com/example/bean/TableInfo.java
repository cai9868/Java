package com.example.bean;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据库表信息实体类
 * 用于存储从数据库中读取的表信息，包括表名、字段、索引等
 * 
 * @author 蔡博威
 * @date 2025-01-30
 */
public class TableInfo {
    /**
     * 数据库表名
     */
    private String tableName;
    
    /**
     * Java实体类名称（处理后的类名）
     */
    private String beanName;
    
    /**
     * 查询参数类名称
     */
    private String beanParamName;
    
    /**
     * 表注释
     */
    private String comment;
    
    /**
     * 字段信息列表
     */
    private List<FieldInfo> fieldList;
    
    /**
     * 唯一索引集合，key为索引名称，value为索引字段列表
     */
    private Map<String, List<FieldInfo>> keyIndexMap = new LinkedHashMap<>();
    
    /**
     * 是否包含date类型字段
     */
    private Boolean haveDate;
    
    /**
     * 是否包含datetime/timestamp类型字段
     */
    private Boolean haveDateTime;
    
    /**
     * 是否包含BigDecimal类型字段
     */
    private Boolean haveBigDecimal;

    public String getTableName() {
        return tableName;
    }

    public String getBeanName() {
        return beanName;
    }

    public String getBeanParamName() {
        return beanParamName;
    }

    public String getComment() {
        return comment;
    }

    public List<FieldInfo> getFieldList() {
        return fieldList;
    }

    public Boolean getHaveDate() {
        return haveDate;
    }

    public Map<String, List<FieldInfo>> getKeyIndexMap() {
        return keyIndexMap;
    }

    public Boolean getHaveDateTime() {
        return haveDateTime;
    }

    public Boolean getHaveBigDecimal() {
        return haveBigDecimal;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    public void setBeanParamName(String beanParamName) {
        this.beanParamName = beanParamName;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setFieldList(List<FieldInfo> fieldList) {
        this.fieldList = fieldList;
    }

    public void setKeyIndexMap(Map<String, List<FieldInfo>> keyIndexMap) {
        this.keyIndexMap = keyIndexMap;
    }

    public void setHaveDate(Boolean haveDate) {
        this.haveDate = haveDate;
    }

    public void setHaveBigDecimal(Boolean haveBigDecimal) {
        this.haveBigDecimal = haveBigDecimal;
    }

    public void setHaveDateTime(Boolean haveDateTime) {
        this.haveDateTime = haveDateTime;
    }
}
