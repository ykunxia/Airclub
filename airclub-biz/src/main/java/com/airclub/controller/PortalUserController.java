package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.model.PortalUserDTO;
import com.airclub.result.obj.RetResult;
import com.airclub.service.PortalUserService;
import com.airclub.service.ThreadI18NMessage;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2021/11/27 下午7:29
 * Description:
 ***/

@Api(tags = "Interface", description = "/job/user")
@Transactional
@RestController
@RequestMapping("/portal/user")
public class PortalUserController {

    @Autowired
    PortalUserService portalUserService;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @ApiOperation("修改头像")
    @RequestMapping(value = "modify_user_photo", method = RequestMethod.POST)
    public RetResult modify(@RequestBody PortalUserDTO portalUserDTO)  throws BaseException {
        PortalUserDTO portalUserDTOUpdate = new PortalUserDTO();
        portalUserDTOUpdate.setUserId(portalUserDTO.getUserId());
        portalUserDTOUpdate.setUserPhoto(portalUserDTO.getUserPhoto());
        int record = portalUserService.updatePortalUser(portalUserDTOUpdate);
        if (record == 1) {
            return RetResponse.makeOKRsp(portalUserService.findPortalUserById(portalUserDTO.getUserId()));
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("modify.fail"));
        }
    }

    @ApiOperation("查单条数据")
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public RetResult getPortalUserById(@RequestBody PortalUserDTO portalUserDTO) throws BaseException {
        portalUserDTO = portalUserService.findPortalUserById(portalUserDTO.getUserId());
        if (null != portalUserDTO) {
            return RetResponse.makeOKRsp(portalUserDTO);
        }
        else {
            return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
        }
    }
}
