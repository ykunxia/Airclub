package com.airclub.model;

/**
 * @author dingxu
 * @description
 * @date 2021/9/22 13:38
 */
public class ParamCodeDTO {
    private Long codeId;

    private String paramCode;

    private String paramCodeName;

    public Long getCodeId() {
        return codeId;
    }

    public void setCodeId(Long codeId) {
        this.codeId = codeId;
    }

    public String getParamCode() {
        return paramCode;
    }

    public void setParamCode(String paramCode) {
        this.paramCode = paramCode;
    }

    public String getParamCodeName() {
        return paramCodeName;
    }

    public void setParamCodeName(String paramCodeName) {
        this.paramCodeName = paramCodeName;
    }
}
