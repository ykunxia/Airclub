package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/10/7 15:06
 */
public class PositionTypeDTO {
    private Long positionTypeId;

    private String positionType;

    private String positionTypeName;

    public Long getPositionTypeId() {
        return positionTypeId;
    }

    public void setPositionTypeId(Long positionTypeId) {
        this.positionTypeId = positionTypeId;
    }

    public String getPositionType() {
        return positionType;
    }

    public void setPositionType(String positionType) {
        this.positionType = positionType;
    }

    public String getPositionTypeName() {
        return positionTypeName;
    }

    public void setPositionTypeName(String positionTypeName) {
        this.positionTypeName = positionTypeName;
    }
}
