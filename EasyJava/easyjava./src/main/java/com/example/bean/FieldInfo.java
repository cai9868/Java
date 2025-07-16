package com.example.bean;

public class FieldInfo {
    // 字段名（数据库中的列名）
    private String fieldName;
    // 属性名（Java类中的属性名）
    private String propertyName;
    // 字段类型（数据库类型，如varchar、int等）
    private String sqlType;
    // Java类型（如String、Integer等）
    private String javaType;
    // 字段注释
    private String comment;
    // 是否自增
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
