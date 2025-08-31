package com.airclub.controller;

import com.airclub.common.LoginSessionUtil;
import com.airclub.config.ConfigProperties;
import com.airclub.constant.SmsInfoEnum;
import com.airclub.constant.TenantExtAttrKeyDef;
import com.airclub.core.pot.utils.ThreadLocalMap;
import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.domain.PortalLoginRecordDO;
import com.airclub.mapper.PortalLoginRecordMapper;
import com.airclub.model.PortalDepartmentDTO;
import com.airclub.model.PortalJobDTO;
import com.airclub.model.PortalJobUserDTO;
import com.airclub.model.PortalRoleDTO;
import com.airclub.model.PortalSmsRecordDTO;
import com.airclub.model.PortalTenantDTO;
import com.airclub.result.obj.RetResult;
import com.airclub.model.PortalUserDTO;
import com.airclub.service.HttpGrabService;
import com.airclub.service.PortalJobUserService;
import com.airclub.service.PortalRoleService;
import com.airclub.service.PortalSmsRecordService;
import com.airclub.service.PortalTenantService;
import com.airclub.service.PortalUserService;
import com.airclub.service.SequenceService;
import com.airclub.service.SmsService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.spring.SpringContext;
import com.airclub.util.ACDateUtils;
import com.airclub.util.AesUtil;
import com.airclub.util.ConstantUtils;
import com.airclub.util.RandomValueUtil;
import com.airclub.util.ServletUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static com.airclub.constant.ErrorCodeDef.FIRST_LOGIN_NEED_MODIFY_PWD;
import static com.airclub.constant.ErrorCodeDef.PWD_EXP_NEED_MODIFY_PWD;

@Api(tags = "Demo Interface", description = "/demo")
@RestController
@RequestMapping("/user")
@Transactional
public class PortalLoginController {
    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    HttpGrabService httpGrabService;

    //获取IoC容器中JdbcTemplate实例
    JdbcTemplate jdbcTemplate;

    @Autowired
    SequenceService sequenceService;

    @Autowired
    PortalUserService portalUserService;

    @Autowired
    private PortalTenantService portalTenantService;

    @Resource
    PortalLoginRecordMapper portalLoginRecordMapper;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    @Autowired
    ConfigProperties configProperties;

    @Autowired
    PortalJobUserService portalJobUserService;

    @Autowired
    PortalRoleService portalRoleService;

    @Autowired
    PortalSmsRecordService portalSmsRecordService;

    @Autowired
    RandomValueUtil randomValueUtil;

    @Autowired
    @Qualifier(value = "smsServiceYunTongXun")
    SmsService smsService;

//    // session过期时间，单位是秒，默认600秒（10分钟）
//    @Value("${app.server.session.max.inactive.interval.timeout:600}")
//    int sessionMaxInactiveInterval;
//
//    @Value("${aes.encrypt.keyword:abcdefgabcdefg12}")
//    String aesKeyWorld;
//
//    @Value("${default.password:1234567}")
//    String defaultPassWord;

    private Lock lock = new ReentrantLock();

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Autowired
    private TransactionDefinition transactionDefinition;

    @ApiOperation("根据业务模块发手机短信验证码")
    @RequestMapping(value = "/send_verification_sms_by_module_code")
    public RetResult<Boolean> sendSmsByModuleCode(HttpServletRequest request) throws BaseException {
        boolean sendSmsResult;
        Map paramsMap = ServletUtil.getArrayParams(request);
        if (logger.isInfoEnabled()) {
            logger.info("============register======:{}", JSON.toJSONString(paramsMap));
        }
        String moduleCode = MapUtils.getString(paramsMap, "moduleCode");
        SmsInfoEnum smsInfoEnum = SmsInfoEnum.getSmsInfoByModuleCode(moduleCode);
        if (SmsInfoEnum.UN_KNOW.equals(smsInfoEnum)) {
            return RetResponse.makeErrRsp("moduleCode value is wrong");
        }

        String accNbr = MapUtils.getString(paramsMap, "accNbr");
        if (StringUtils.isBlank(accNbr)) {
            return RetResponse.makeErrRsp("accNbr cannot empty");
        }

        String sixLengthVerificationCode = randomValueUtil.getRandomString(6);
        String[] dataArray = {sixLengthVerificationCode};
        
        // 记录发送短信的结果
        PortalSmsRecordDTO portalSmsRecordDto = new PortalSmsRecordDTO();
        portalSmsRecordDto.setAccNbr(accNbr);
        portalSmsRecordDto.setSmsParam(sixLengthVerificationCode);
        portalSmsRecordDto.setModuleCode(smsInfoEnum.getModuleCode());
        portalSmsRecordDto.setDuration(smsInfoEnum.getDuration());
        portalSmsRecordDto.setTenantId(MapUtils.getLong(paramsMap, "tenantId"));

        try {
            // 发送验证码短信
            sendSmsResult = smsService.sendVerificationCodeSms(accNbr, dataArray, smsInfoEnum);
        }
        catch (BaseException baseException) {
            // 发送异常了，记录失败状态
            sendSmsResult = false;
            portalSmsRecordDto.setSendResult(sendSmsResult ? "0" : "1");
            portalSmsRecordService.addEntity(portalSmsRecordDto);
            throw baseException;
        }
        // 记录成功状态
        portalSmsRecordDto.setSendResult(sendSmsResult ? "0" : "1");
        portalSmsRecordService.addEntity(portalSmsRecordDto);
        return RetResponse.makeOKRsp(sendSmsResult);
    }

    @ApiOperation("注册、用户添加")
    @RequestMapping(value = "register")
    public RetResult register(HttpServletRequest request) throws BaseException {
        Map paramsMap = ServletUtil.getArrayParams(request);
        if (logger.isInfoEnabled()) {
            logger.info("============register======:{}", JSON.toJSONString(paramsMap));
        }
        String userCode = MapUtils.getString(paramsMap, "userCode");
        String userPwd = MapUtils.getString(paramsMap, "userPwd");
        String userName = MapUtils.getString(paramsMap, "userName");
        String userNbr = MapUtils.getString(paramsMap, "userNbr");
        String userEmail = MapUtils.getString(paramsMap, "userEmail");
        Long roleId = MapUtils.getLong(paramsMap, "roleId");
        Long tenantId = MapUtils.getLong(paramsMap, "tenantId");
        String verificationCode = MapUtils.getString(paramsMap, "verificationCode");
        if (StringUtils.isNotBlank(verificationCode)) {
            Map checkSmsVailCodeReq = new HashMap();
            checkSmsVailCodeReq.put("accNbr", userNbr);
            checkSmsVailCodeReq.put("smsParam", verificationCode);
            checkSmsVailCodeReq.put("moduleCode", "R");
            boolean verificationResult = portalSmsRecordService.checkSmsIsOrNotDuration(checkSmsVailCodeReq);
            if (!verificationResult) {
                return RetResponse.makeErrRsp("验证码错误或过期.");
            }
        }


        if (null == roleId) {
            // 如果没有指定角色，则用指定租户排序最大的角色作为默认角色
            Map roleQueryMap = new HashMap();
            roleQueryMap.put("tenantId", tenantId);
            List<PortalRoleDTO> roleDTOList = portalRoleService.getRoleList(roleQueryMap);
            if (CollectionUtils.isNotEmpty(roleDTOList)) {
                PortalRoleDTO portalRoleDTO = roleDTOList.get(roleDTOList.size() -1);
                roleId = portalRoleDTO.getRoleId();
            }
        }
        if (null == roleId) {
            logger.warn("========请指定角色=========paramsMap:{}", paramsMap);
            return RetResponse.makeRsp(400, "please specify roleId.", userCode);
        }

        Long userId;
        StringBuffer sqlsBuffer;
        int recordCount;
        jdbcTemplate = SpringContext.getBean("jdbcTemplate", JdbcTemplate.class);
        // 判断是否有重名的
        sqlsBuffer = new StringBuffer("select count(1) from portal_user where USER_CODE=? and USER_STATE != '0XX'");
        recordCount = jdbcTemplate.queryForObject(sqlsBuffer.toString(), Integer.class, userCode);
        if (recordCount > 0) {
            return RetResponse.makeRsp(400, "该账号已经被注册，请换一个账号.", userCode);
        }
        //开启事务
        TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            // 加索，避免取到同样的索引值
            this.lock.lock();
            userId = sequenceService.getSequenceId("PORTAL_USER.USER_ID_SEQ");
            sqlsBuffer = new StringBuffer("insert into portal_user(USER_ID,USER_CODE,USER_PWD,USER_NAME,USER_NBR,USER_EMAIL,ROLE_ID,TENANT_ID,GMT_CREATED,VERSION)");
            sqlsBuffer.append("values(?,?,?,?,?,?,?,?,?,?)");

            // 注册账号时如果没有指定密码，赋值默认密码
            if (StringUtils.isEmpty(userPwd)) {
                userPwd = configProperties.getDefaultPassWord();
            }
            // 密文的密码
            String encryptUserPwd = AesUtil.aesEncrypt(userPwd, configProperties.getAesKeyWorld());
            recordCount = jdbcTemplate.update(sqlsBuffer.toString(), userId, userCode, encryptUserPwd, userName, userNbr, userEmail, roleId, tenantId, new Date(), 0);
            logger.info("===register==insert==portal_user==recordCount:{}", recordCount);
            //提交事务
            transactionManager.commit(transactionStatus);
            return RetResponse.makeOKRsp(recordCount);
        }
        catch (Exception ex) {
            logger.error("===异常了：", ex);
            transactionManager.rollback(transactionStatus);
            return RetResponse.makeRsp(500, ex.getMessage());
        }
        finally {
            this.lock.unlock();
        }
    }

    @ApiOperation("获取登录USER_ID")
    // 不指定Method,同时支持多种调用方式
    @RequestMapping(value = "get_user_id")
    public RetResult<Long> getLoginInfo(HttpServletRequest request) {
        return RetResponse.makeOKRsp(ThreadLocalMap.getUserId());
    }

    @ApiOperation("获取最新版本")
    @RequestMapping(value = "get_latest_login_record")
    public RetResult<PortalLoginRecordDO> getLatestLoginRecord(HttpServletRequest request) throws Exception {
        Map paramsMap = ServletUtil.getArrayParams(request);
        PortalLoginRecordDO portalLoginRecordDO = new PortalLoginRecordDO();
        if (StringUtils.isNotBlank(MapUtils.getString(paramsMap, "deviceId"))) {
            portalLoginRecordDO.setDeviceId(MapUtils.getString(paramsMap, "deviceId"));
            List<PortalLoginRecordDO> portalLoginRecordDOList = portalLoginRecordMapper.getLastLoginRecordByDeviceId(portalLoginRecordDO);
            logger.info("===========portalLoginRecordDOList:{}", JSON.toJSONString(portalLoginRecordDOList));
            if (CollectionUtils.isNotEmpty(portalLoginRecordDOList)) {
                portalLoginRecordDO = portalLoginRecordDOList.get(0);
                portalLoginRecordDO.setTestDouble(2.232322321d);
                String aesDecryptUserPwd = AesUtil.aesDecrypt(portalLoginRecordDO.getUserPwd(), configProperties.getAesKeyWorld());
                portalLoginRecordDO.setUserPwd(aesDecryptUserPwd);
                return RetResponse.makeOKRsp(portalLoginRecordDO);
            }
        }
        return RetResponse.makeErrRsp(threadI18NMessage.getMessage("not.found"));
    }

    @ApiOperation("登录")
    // 不指定Method,同时支持多种调用方式
    @RequestMapping(value = "login")
    @Transactional
    public RetResult login(HttpServletRequest request) throws Exception  {
        Map cond = ServletUtil.getArrayParams(request);
        String userCode = MapUtils.getString(cond, "userCode");
        String userPwd = MapUtils.getString(cond, "userPwd");
        String deviceId = MapUtils.getString(cond, "deviceId");
        String systemName = MapUtils.getString(cond, "systemName");
        String systemVersion = MapUtils.getString(cond, "systemVersion");
        if (StringUtils.isEmpty(userCode)) {
            return RetResponse.makeRsp(400, "not found userCode");
        }
        if (StringUtils.isEmpty(userPwd)) {
            return RetResponse.makeRsp(400, "not found userPwd");
        }
        PortalUserDTO portalUserDTO;
        // 判断是否已经登录过
        if (null != request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY)) {
            Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
            if (object instanceof PortalUserDTO) {
                portalUserDTO = (PortalUserDTO) object;
                if (userCode.equalsIgnoreCase(portalUserDTO.getUserCode())) {
                    String stringMsg = String.format("[%s]用户已经登录，不用重新登录，登录的IP:[%s]，sessionId:[%s]", portalUserDTO.getUserName(), portalUserDTO.getLastLoginIp(), request.getSession().getId());
                    return RetResponse.makeRsp(401, stringMsg);
                }
                else {
                    logger.warn("==该客端已登录[{}]，现换新账号重新登录[{}]", portalUserDTO.getUserCode(), userCode);
                }
            }
            else {
                logger.warn("==保存服务类型");
                return RetResponse.makeRsp(500, "session save object class error", object);
            }
        }
        String encryptUserPwd = AesUtil.aesEncrypt(userPwd, configProperties.getAesKeyWorld());
        // 登录
        portalUserDTO = new PortalUserDTO();
        portalUserDTO.setUserCode(userCode);
        portalUserDTO.setUserPwd(encryptUserPwd);
        PortalUserDTO portalUserDTOReturn = portalUserService.findPortalUser(portalUserDTO);
        if (null != portalUserDTOReturn) {
            switch (portalUserDTOReturn.getUserState()) {
                case "0AA":
                    // 有效
                    break;
                case "0BA":
                    // 被禁用
                    return RetResponse.makeErrRsp("账号已被禁用");
                case "":
                    // 作废
                    return RetResponse.makeErrRsp("账号已经作废");
                default:
                    // 未知
                    return RetResponse.makeErrRsp("数据错误，未知状态");
            }
            // 登录成功
            if (ACDateUtils.getInstance().isToday(portalUserDTO.getLastLoginTime())) {
                portalUserDTOReturn.setTodayLoginTimes(portalUserDTOReturn.getTodayLoginTimes() + 1);
            }
            else {
                portalUserDTOReturn.setTodayLoginTimes(1);
            }
            // 租户名称
            PortalTenantDTO portalTenantDTO = portalTenantService.findEntity(portalUserDTOReturn.getTenantId());
            if (null != portalTenantDTO) {
                portalUserDTOReturn.setTenantName(portalTenantDTO.getTenantName());
                JSONObject jsonObject = JSON.parseObject(portalTenantDTO.getExtAttr());
                if (jsonObject != null) {
                    portalUserDTOReturn.setTenantExtAttrJSON(jsonObject);
                }
                // 编辑&删除按钮有效期，单位小时
                if (null != jsonObject && null != jsonObject.getLong(TenantExtAttrKeyDef.editDeleteTimeLimit)) {
                    portalUserDTOReturn.setEditDeleteTimeLimit(jsonObject.getLong(TenantExtAttrKeyDef.editDeleteTimeLimit));
                }

                // 登录密码有效时长，单位是天（day）
                if (null != jsonObject && null != jsonObject.getLong(TenantExtAttrKeyDef.passwordEffectDuration)) {
                    if (null == portalUserDTOReturn.getGmtLastModifyPwd()) {
                        return RetResponse.makeRsp(FIRST_LOGIN_NEED_MODIFY_PWD, null, portalUserDTOReturn);
                    }
                    if (jsonObject.getInteger(TenantExtAttrKeyDef.passwordEffectDuration) > 0) {
                        Date expDate = ACDateUtils.getInstance().getNextDay(portalUserDTOReturn.getGmtLastModifyPwd(), jsonObject.getInteger(TenantExtAttrKeyDef.passwordEffectDuration));
                        Date nowDate = ACDateUtils.getInstance().getCurrentDate();
                        if (expDate.compareTo(nowDate) > 0) {
                            return RetResponse.makeRsp(PWD_EXP_NEED_MODIFY_PWD, null, portalUserDTOReturn);
                        }
                    }
                }

                portalUserDTOReturn.setMobileStyleHeadBackgroundColor(portalTenantDTO.getMobileStyleHeadBackgroundColor());
                portalUserDTOReturn.setMobileStyleBottomNavigateBackgroundColor(portalTenantDTO.getMobileStyleBottomNavigateBackgroundColor());
                portalUserDTOReturn.setMobileStyleBodyBackgroundColor(portalTenantDTO.getMobileStyleBodyBackgroundColor());
                if (null != jsonObject && null != jsonObject.getBoolean("equipment_mgr")) {
                    portalUserDTOReturn.setEquipmentMgr(jsonObject.getBoolean("equipment_mgr"));
                }
                else {
                    // 默认不管理
                    portalUserDTOReturn.setEquipmentMgr(Boolean.TRUE);
                }
            }
            // 获取当前登录人的任职信息
            Map qryMap = new HashMap();
            qryMap.put("userId", portalUserDTOReturn.getUserId());
            List<PortalJobUserDTO> portalJobUserDTOList = portalJobUserService.findList(qryMap);
            if (CollectionUtils.isNotEmpty(portalJobUserDTOList)) {
                List<PortalDepartmentDTO> portalDepartmentDTOList = new ArrayList<>();
                PortalDepartmentDTO portalDepartmentDTO;
                List<PortalJobDTO> portalJobDTOList = new ArrayList<>();
                PortalJobDTO portalJobDTO;
                for (PortalJobUserDTO portalJobUserDTO : portalJobUserDTOList) {
                    portalDepartmentDTO = new PortalDepartmentDTO();
                    portalDepartmentDTO.setDepartmentId(portalJobUserDTO.getDepartmentId());
                    portalDepartmentDTO.setDepartmentName(portalJobUserDTO.getDepartmentName());
                    if (!portalDepartmentDTOList.contains(portalDepartmentDTO)) {
                        portalDepartmentDTOList.add(portalDepartmentDTO);
                    }
                    portalJobDTO = new PortalJobDTO();
                    portalJobDTO.setJobId(portalJobUserDTO.getJobId());
                    portalJobDTO.setJobName(portalJobUserDTO.getJobName());
                    portalJobDTO.setDepartmentId(portalJobUserDTO.getDepartmentId());
                    portalJobDTO.setDepartmentName(portalJobUserDTO.getDepartmentName());
                    portalJobDTOList.add(portalJobDTO);
                }
                portalUserDTOReturn.setPortalDepartmentDTOList(portalDepartmentDTOList);
                portalUserDTOReturn.setPortalJobDTOList(portalJobDTOList);
            }

            int recordCount;
            portalUserDTOReturn.setLoginSessionId(request.getSession().getId());
            portalUserDTOReturn.setLastLoginTime(new Date());
            portalUserDTOReturn.setLastLogoutTime(null);
            portalUserDTOReturn.setLoginTimes(portalUserDTOReturn.getLoginTimes() + 1);
            // 密码【密文转明文】
            portalUserDTOReturn.setUserPwd(AesUtil.aesDecrypt(portalUserDTOReturn.getUserPwd(), configProperties.getAesKeyWorld()));
            portalUserDTOReturn.setUserPwd(null);
            // 获取登录使用的IP地址
            portalUserDTOReturn.setLastLoginIp(httpGrabService.getClientIpAddress(request));
            recordCount = portalUserService.updateLoginInfo(portalUserDTOReturn);
            logger.info("==LOGIN=SUCCESS===[{}]，状态更新:[{}]", userCode, recordCount);
            request.getSession().setAttribute(ConstantUtils.USER_SESSION_KEY, portalUserDTOReturn);
            // 设置有效期
            request.getSession().setMaxInactiveInterval(configProperties.getSessionMaxInactiveInterval());

            PortalLoginRecordDO portalLoginRecordDO = new PortalLoginRecordDO();
            portalLoginRecordDO.setRecordId(sequenceService.getSequenceId("PORTAL_LOGIN_RECORD.RECORD_ID_SEQ"));
            portalLoginRecordDO.setGmtCreate(ACDateUtils.getInstance().getCurrentDate());
            portalLoginRecordDO.setUserId(portalUserDTOReturn.getUserId());
            portalLoginRecordDO.setClientIp(httpGrabService.getClientIpAddress(request));
            portalLoginRecordDO.setClientType(httpGrabService.getClientType(request));
            portalLoginRecordDO.setServerIp(httpGrabService.getServerIPAddress());
            portalLoginRecordDO.setDeviceId(deviceId);
            portalLoginRecordDO.setSystemName(systemName);
            portalLoginRecordDO.setSystemVersion(systemVersion);
            recordCount = portalLoginRecordMapper.insert(portalLoginRecordDO);
            logger.info("==LOGIN=RECORD===[{}]]", recordCount);

            return RetResponse.makeOKRsp(portalUserDTOReturn);
        }
        else {
            logger.warn("==LOGIN=FAIL==[{}]", userCode);
//            String errorMsg = String.format("用户名或密码错误,用户名【%s】,密码【%s】", userCode, userPwd);
            String errorMsg = String.format("用户名或密码错误");
            return RetResponse.makeRsp(405, errorMsg);
        }
    }

    @ApiOperation("登出")
    @RequestMapping(value = "logout", method = RequestMethod.GET)
    public RetResult logout(HttpServletRequest request) {
        Map paramsMap = ServletUtil.getArrayParams(request);
        Object sessionObj = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        if (null == sessionObj) {
            return RetResponse.makeRsp(300, "no login");
        }
        if (!(sessionObj instanceof PortalUserDTO)) {
            return RetResponse.makeRsp(500, "data structure error");
        }
        Integer recordCount;
        PortalUserDTO portalUserDTO = (PortalUserDTO) sessionObj;
        portalUserDTO.setLastLogoutTime(new Date());
        recordCount = portalUserService.updateLoginInfo(portalUserDTO);
        logger.info("==logout==update=={}", JSON.toJSONString(recordCount));
        request.getSession().removeAttribute(ConstantUtils.USER_SESSION_KEY);
        portalUserDTO = portalUserService.findPortalUserById(portalUserDTO.getUserId());
        portalUserDTO.setUserPwd(null);
        return RetResponse.makeOKRsp(portalUserDTO);
    }

    @ApiOperation("禁用账号")
    @RequestMapping(value = "account/disable", method = RequestMethod.POST)
    public RetResult disable(@RequestBody PortalUserDTO portalUserDTO) {
        if (null == portalUserDTO.getUserId()) {
            return RetResponse.makeErrRsp("参数错误");
        }
        Long userId = portalUserDTO.getUserId();
        Integer recordCount;
        recordCount = portalUserService.disablePortalUser(userId);
        if (recordCount.intValue() > 0) {
            return RetResponse.makeOKRsp("账号已经成功禁用");
        }
        return RetResponse.makeRsp(401, "账号禁用失败");
    }

    @ApiOperation("启用账号")
    @RequestMapping(value = "account/enable", method = RequestMethod.POST)
    public RetResult enable(@RequestBody Map paramsMap) {
        if (null == paramsMap.get("userId")) {
            return RetResponse.makeErrRsp("参数错误");
        }
        Long userId = Long.valueOf(paramsMap.get("userId").toString());
        Integer recordCount;
        recordCount = portalUserService.enablePortalUser(userId);
        if (recordCount.intValue() > 0) {
            return RetResponse.makeOKRsp("账号已经成功启用");
        }
        return RetResponse.makeRsp(401, "账号启用失败");
    }

    @ApiOperation("修改密码")
    @RequestMapping(value = "account/change/pwd", method = RequestMethod.POST)
    public RetResult changePwd(@RequestBody Map paramsMap, HttpServletRequest request) throws Exception{
        if (StringUtils.isEmpty(MapUtils.getString(paramsMap, "oldUserPwd")) || StringUtils.isEmpty(MapUtils.getString(paramsMap, "userPwd"))) {
            return RetResponse.makeErrRsp("参数错误");
        }
        Long userId;
        PortalUserDTO portalUserDTO;
        if(StringUtils.isNotBlank(MapUtils.getString(paramsMap, "modifyPWDUserId"))) {
            userId = MapUtils.getLong(paramsMap, "modifyPWDUserId");
        }
        else {
            portalUserDTO = LoginSessionUtil.getCurrentLoginPortalUser(request);
            if (null == portalUserDTO || null == portalUserDTO.getUserId()) {
                throw new BaseException("login.info.get.fail");
            }
            userId = portalUserDTO.getUserId();
        }
        portalUserDTO = portalUserService.findPortalUserById(userId);
        if (null == portalUserDTO) {
            throw new BaseException("not.found");
        }
        String oldUserPwd = MapUtils.getString(paramsMap, "oldUserPwd");
        oldUserPwd = AesUtil.aesEncrypt(oldUserPwd, configProperties.getAesKeyWorld());
        if (!oldUserPwd.equalsIgnoreCase(portalUserDTO.getUserPwd())) {
            throw new BaseException("old.password.error");
        }
        Integer recordCount;
        PortalUserDTO updatePortalUserDTO = new PortalUserDTO();
        updatePortalUserDTO.setUserId(portalUserDTO.getUserId());
        String userPwd = MapUtils.getString(paramsMap, "userPwd");
        // aes加密
        userPwd = AesUtil.aesEncrypt(userPwd, configProperties.getAesKeyWorld());
        updatePortalUserDTO.setUserPwd(userPwd);
        updatePortalUserDTO.setGmtLastModifyPwd(ACDateUtils.getInstance().getCurrentDate());
        recordCount = portalUserService.updatePortalUser(updatePortalUserDTO);
        if (recordCount.intValue() > 0) {
            request.getSession().removeAttribute(ConstantUtils.USER_SESSION_KEY);
            return RetResponse.makeOKRsp(threadI18NMessage.getMessage("save.success"));
        }
        return RetResponse.makeRsp(401, threadI18NMessage.getMessage("save.fail"));
    }

    @ApiOperation("密码重置")
    @RequestMapping(value = "account/reset", method = RequestMethod.POST)
    public RetResult pwReset(@RequestBody Map paramsMap) throws Exception{
        if (null == paramsMap.get("userId")) {
            return RetResponse.makeErrRsp("参数错误");
        }
        Long userId = Long.valueOf(paramsMap.get("userId").toString());
        Integer recordCount;
        PortalUserDTO portalUserDTO = new PortalUserDTO();
        portalUserDTO.setUserId(userId);
        String userPassword = configProperties.getDefaultPassWord();
        // 支持重置成指定的密码
        if (null != MapUtils.getString(paramsMap, "userPwd")) {
            userPassword = MapUtils.getString(paramsMap, "userPwd");
        }
        // aes加密
        userPassword = AesUtil.aesEncrypt(userPassword, configProperties.getAesKeyWorld());
        portalUserDTO.setUserPwd(userPassword);
        recordCount = portalUserService.updatePortalUser(portalUserDTO);
        if (recordCount.intValue() > 0) {
            return RetResponse.makeOKRsp(threadI18NMessage.getMessage("password.reset.success"));
        }
        return RetResponse.makeRsp(401, threadI18NMessage.getMessage("password.reset.fail"));
    }
}
