package com.airclub.constant;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2022/1/28 下午1:01
 * Description:
 ***/
public enum SmsInfoEnum {

    VERIFICATION_CODE_REGISTER("8aaf07087e7b9872017e9556ccad04d6", "1160165", 120L, "R", "注册场景发送的验证码短信"),
    MODIFY_PASSWORD("8aaf07087e7b9872017e9556ccad04d6", "1160165", 120L, "M", "修改密码"),

    UN_KNOW(null, null, null, null, null);
    /***
     * 应用标识
     */
    private String appId;

    /***
     * 短信模板标识
     */
    private String templateId;

    /***
     * 有效时长
     */
    private Long duration;

    /***
     * 业务模块
     */
    private String moduleCode;

    /***
     * 备注描述
     */
    private String describe;


    SmsInfoEnum(String appId, String templateId, Long duration, String moduleCode, String describe) {
        this.appId = appId;
        this.templateId = templateId;
        this.duration = duration;
        this.moduleCode = moduleCode;
        this.describe = describe;
    }

    public String getAppId() {
        return appId;
    }

    public String getTemplateId() {
        return templateId;
    }

    public Long getDuration() {
        return duration;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public static SmsInfoEnum getSmsInfoByModuleCode(String moduleCode) {
        if (null == moduleCode) {
            return SmsInfoEnum.UN_KNOW;
        }
        for (SmsInfoEnum smsInfoEnum : SmsInfoEnum.values()) {
            if (moduleCode.equals(smsInfoEnum.getModuleCode())) {
                return smsInfoEnum;
            }
        }
        return SmsInfoEnum.UN_KNOW;
    }
}
