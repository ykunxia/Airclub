package com.airclub.service.impl;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalUserDTO;
import com.airclub.service.CommonService;
import com.airclub.util.ConstantUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/6/13 下午3:52
 * Description:
 ***/
@Component
public class CommonServiceImpl implements CommonService {
    @Override
    public Long getAuthUserId() throws BaseException {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        PortalUserDTO loginUserDTO;
        if (null != object && object instanceof PortalUserDTO) {
            loginUserDTO = (PortalUserDTO) object;
            return loginUserDTO.getUserId();
        }
        else {
            throw new BaseException("login.info.get.fail");
        }
    }

    @Override
    public String getAuthUserName() throws BaseException {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        PortalUserDTO loginUserDTO;
        if (null != object && object instanceof PortalUserDTO) {
            loginUserDTO = (PortalUserDTO) object;
            return loginUserDTO.getUserName();
        }
        else {
            throw new BaseException("login.info.get.fail");
        }
    }
}
