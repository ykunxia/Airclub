package com.airclub.common;

import com.airclub.model.PortalUserDTO;
import com.airclub.util.ConstantUtils;

import javax.servlet.http.HttpServletRequest;

/***
 * Author:liminzhi
 * E-mail:li.minzhi90@iwhalecloud.com
 * Date:2020/8/12 23:08
 * Description:登录Session工具类
 ***/
public class LoginSessionUtil {

    /***
     * 获取当前登录用户
     * @param request
     * @return
     */
    public static PortalUserDTO getCurrentLoginPortalUser(HttpServletRequest request) {
        PortalUserDTO portalUserDTO = null;
        if (null != request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY)) {
            Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
            if (object instanceof PortalUserDTO) {
                portalUserDTO = (PortalUserDTO) object;
            }
        }
        return portalUserDTO;
    }
}
