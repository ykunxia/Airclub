package com.airclub.constant;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2022/3/5 下午3:43
 * Description:
 ***/
public class TenantExtAttrKeyDef {
    /***
     * 租户会员中心的编辑、删除按钮时效过期时间，单位为小时（h）
     */
    public final static String editDeleteTimeLimit = "edit_delete_time_limit";
    /***
     * 手机顶部的颜色
     */
    public final static String mobileStyleHeadBackgroundColor = "mobile_style_head_background_color";
    /***
     * 手机底部导航颜色
     */
    public final static String mobileStyleBottomNavigateBackgroundColor = "mobile_style_bottom_navigate_background_color";
    /***
     * 手机内容主体背景色
     */
    public final static String mobileStyleBodyBackgroundColor = "mobile_style_body_background_color";
    /***
     * 密码有效时长，单位为天（d）
     */
    public final static String passwordEffectDuration = "password_effect_duration";
    /***
     * 是否支持继续出库(Y/N)
     */
    public final static String continueStorageOutFlag = "continue_storage_out_btn_flag";

    /***
     * 图表要显示的角色员工，多个角色使用英文逗号分隔，示例：223,432
     */
    public final static String CHART_SHOW_STAFF_ROLE_IDS = "chart_show_staff_role_ids";


}
