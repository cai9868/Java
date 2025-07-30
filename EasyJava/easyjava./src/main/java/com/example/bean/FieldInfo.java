package com.example.bean;

/**
 * 数据库字段信息实体类
 * 用于存储从数据库中读取的字段信息，包括字段名、类型、注释等
 * 
 * @author 蔡博威
 * @date 2025-01-30
 */
public class FieldInfo {
    /**
     * 数据库字段名（列名）
     */
    private String fieldName;
    
    /**
     * Java属性名（驼峰命名）
     */
    private String propertyName;
    
    /**
     * 数据库字段类型（如varchar、int、datetime等）
     */
    private String sqlType;
    
    /**
     * Java类型（如String、Integer、Date等）
     */
    private String javaType;
    
    /**
     * 字段注释
     */
    private String comment;
    
    /**
     * 是否自增字段
     */
    private Boolean isAutoIncrement;

    public String getFieldName() {
        return fieldName;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public String getSqlType() {
        return sqlType;
    }

    public String getJavaType() {
        return javaType;
    }

    public String getComment() {
        return comment;
    }

    public Boolean getAutoIncrement() {
        return isAutoIncrement;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public void setSqlType(String sqlType) {
        this.sqlType = sqlType;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setJavaType(String javaType) {
        this.javaType = javaType;
    }

    public void setAutoIncrement(Boolean autoIncrement) {
        isAutoIncrement = autoIncrement;
    }
}
