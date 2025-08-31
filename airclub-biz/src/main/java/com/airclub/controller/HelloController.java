package com.airclub.controller;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.obj.RetResponse;
import com.airclub.service.RandomValueService;
import com.airclub.service.SequenceService;
import com.alibaba.fastjson.JSON;
import com.airclub.anno.IgnoreSession;
import com.airclub.anno.SysLog;
import com.airclub.result.obj.PageInfo;
import com.airclub.result.obj.RetResult;
import com.airclub.model.TestUserDTO;
import com.airclub.model.TestUserQueryDO;
import com.airclub.model.ValidatorDTO;
import com.airclub.service.MyAspectDoService;
import com.airclub.service.RedisSingletonService;
import com.airclub.service.TestUserService;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.util.ServletUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jdk.nashorn.internal.ir.annotations.Reference;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.validation.Errors;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;


@Api(tags = "Demo Interface", description = "/demo")
@RestController
@RequestMapping("/demo")
public class HelloController {
    Logger logger = LoggerFactory.getLogger(HelloController.class);

    String pattern = "yyyy-MM-dd HH:mm:ss";
    SimpleDateFormat sdf = new SimpleDateFormat(pattern);

    /***
     * 加载的环境
     */
    @Value("${load.environment}")
    private String environment;

    @Value("${attach.upload.repository}")
    private String attachUploadRepository;

    @Autowired
    private RedisSingletonService redisService;

    @Autowired
    private TestUserService testUserService;

    @Value("${server.port}")
    private String serverPort;

    @Autowired
    private ApplicationArguments applicationArguments;

    @Autowired
    ThreadI18NMessage threadI18NMessage;

    /****
     * 触发自定义的切面程序
     */
    @Autowired
    MyAspectDoService myAspectDoService;

    @Reference
    RandomValueService randomValueService;

    @Autowired
    SequenceService sequenceService;

    @Autowired(required = false)
    RestTemplate restTemplate;

    @SysLog("测试切面编程-Aspect")
    @ResponseBody
    @RequestMapping(value = "/hello", method = RequestMethod.GET)
    @ApiOperation("测试示例")
    public RetResult<String> hello(String param) {
        logger.info("==hello({})", param);
        logger.info("==serverPort({})", serverPort);
        logger.info("==restTemplate:{}", restTemplate);
//        String url = "http://127.0.0.1:8088/demo/getUserList";
//        Map paramMap = new HashMap<String, Object>(5);
//        paramMap.put("userName", "liminzhi");
//        paramMap.put("pageSize", "10");
//        paramMap.put("currentPage", "1");
//        ResponseEntity<Map> responseEntity = restTemplate.postForEntity(url, paramMap, Map.class);
//        if (responseEntity.getStatusCode().equals(HttpStatus.OK)) {
//            Map bodyMap = responseEntity.getBody();
//            logger.info("==responseBody:{}", bodyMap);
//        }
//        else {
//            logger.warn("==StatusCode:{}", responseEntity.getStatusCode());
//        }

        List<String> listString = applicationArguments.getNonOptionArgs();
        logger.info("===应用参数:{}", JSON.toJSONString(listString));
        String string;
        try {
            string = "Hello World..." + param;
        }
        catch (Exception ex) {
            return RetResponse.makeRsp(500, ex.getMessage());
        }
        return RetResponse.makeOKRsp(string);
    }

    @ResponseBody
    @RequestMapping(value = "/getI18N", method = RequestMethod.GET)
    @ApiOperation("国际化")
    public RetResult<String> getI18N(String code) {
        String i18nMessage;
        if ("paramMessage".equalsIgnoreCase(code)) {
            String[] args = {"小明"};
            i18nMessage = threadI18NMessage.getMessage(code, args);
        }
        else {
            i18nMessage = threadI18NMessage.getMessage(code);
        }
        return RetResponse.makeOKRsp(i18nMessage);
    }

    @ResponseBody
    @RequestMapping(value = "/getSequenceId", method = RequestMethod.GET)
    @ApiOperation("获取索引")
    public RetResult<Long> getSequenceId(String sequenceName) {
        Long sequenceId = sequenceService.getSequenceId(sequenceName);
        return RetResponse.makeOKRsp(sequenceId);
    }
    @ResponseBody
    @RequestMapping(value = "/getRedis", method = RequestMethod.GET)
    @ApiOperation("根据Key值获取Redis中对应的记录")
    public RetResult<String> getRedis(String key) {
        logger.info("getRedis({})", key);
        String keyValue;
        try {
            keyValue = redisService.getValue(key);
        }
        catch (Exception ex) {
            return RetResponse.makeRsp(500, ex.getMessage());
        }
        if (StringUtils.isBlank(keyValue)) {
            return RetResponse.makeRsp(404, "NOT FOUND", key);
        }
        return RetResponse.makeOKRsp(keyValue);
    }

    @ResponseBody
    @RequestMapping(value = "/setRedis", method = RequestMethod.POST)
    @ApiOperation("设置Redis值")
    public RetResult<String> setRedis(String key, String keyValue) {
        logger.info("setRedis({},{})", key, keyValue);
        String returnString;
        try {
            returnString = redisService.setValue(key, keyValue);
            return RetResponse.makeOKRsp(returnString);
        }
        catch (Exception ex) {
            return RetResponse.makeRsp(500, ex.getMessage());
        }
    }

    @IgnoreSession
    @ResponseBody
    @RequestMapping(value = "/getUser", method = RequestMethod.GET)
    @ApiOperation("查询用户信息")
    public RetResult<TestUserDTO> getUser(Long userId) {
        logger.info("getUser({})", userId);
        logger.trace("===TRACE");
        logger.debug("===DEBUG");
        logger.info("===INFO");
        logger.warn("===WARN");
        logger.error("===ERROR");
        TestUserDTO userDTO;
        TestUserQueryDO userQueryDO = new TestUserQueryDO();
        userQueryDO.setUserId(userId);
        try {
            userDTO = testUserService.getObj(userQueryDO);
        }
        catch (Exception ex) {
            return RetResponse.makeRsp(500, ex.getMessage());
        }
        if (userDTO != null) {
            return RetResponse.makeOKRsp(userDTO);
        }
        else {
            return RetResponse.makeRsp(404, "NOT FOUND");
        }
    }

    @ResponseBody
    @RequestMapping(value = "/getUserList", method = RequestMethod.POST)
    @ApiOperation("查询用户信息")
    public RetResult<PageInfo> getUserList(@RequestBody TestUserQueryDO userQueryDO) {
        logger.info("userQueryDO({})", userQueryDO);
        String result = myAspectDoService.doTransaction();
        logger.info("======result:{}", result);
        PageInfo<TestUserDTO> userDTOListPageInfo;
        try {
            userDTOListPageInfo = testUserService.getList(userQueryDO);
        }
        catch (Exception ex) {
            return RetResponse.makeRsp(500, ex.getMessage());
        }
        if (userDTOListPageInfo != null) {
            return RetResponse.makeOKRsp(userDTOListPageInfo);
        }
        else {
            return RetResponse.makeRsp(404, "NOT FOUND");
        }
    }

    @ResponseBody
    @RequestMapping(value = "receiveTestUser", method = RequestMethod.GET)
    @ApiOperation("通过自定义转换器-接收用户信息")
    public RetResult<TestUserDTO> getTestUsers(TestUserDTO testUserDTO, HttpServletRequest request) {
        logger.info("paramMap({})", ServletUtil.readRequestMap(request));
        if (testUserDTO != null) {
            return RetResponse.makeOKRsp(testUserDTO);
        }
        return RetResponse.makeErrRsp("no data");
    }

    @ResponseBody
    @RequestMapping(value = "/getRandomList", method = RequestMethod.POST)
    @ApiOperation("查询随机用户信息")
    public RetResult<PageInfo> getRandomList(@RequestParam Map param, @RequestBody TestUserDTO paramTestUserDTO,
//                                             @ApiParam(required = true, value = "input param") @RequestHeader("openId") String openId,
//                                             @PathVariable("linkmanId") Long linkmanId,
                                             HttpServletRequest request) {
        logger.info("param({})", param);
        logger.info("paramTestUserDTO({})", JSON.toJSONString(paramTestUserDTO));
        logger.info("request({})", request.getQueryString());
        Enumeration enu = request.getParameterNames();
        while (enu.hasMoreElements()) {
            String paraName = (String) enu.nextElement();
            logger.info(paraName + ": " + request.getParameter(paraName));
        }
        PageInfo<TestUserDTO> userDTOListPageInfo;
        try {
            List<TestUserDTO> testUserDTOList = new ArrayList<>();
            int pageSize = 10;
            int currentPage = 1;
            TestUserDTO testUserDTO;
            for (int i = 0; i < pageSize; i++) {
                testUserDTO = new TestUserDTO();
                testUserDTO.setUserId(Long.valueOf(i));
                testUserDTO.setUserName(randomValueService.getRandomChineseName());
                testUserDTO.setAge(randomValueService.getRandomAge(18, 30));
                testUserDTO.setEmail(randomValueService.getRandomEmail(5, 10));
                testUserDTO.setPhoneNumber(randomValueService.getRandomTel());
                testUserDTOList.add(testUserDTO);
            }
            userDTOListPageInfo = PageInfo.newPageInfo(pageSize, currentPage, (pageSize * 10 + 1));
            userDTOListPageInfo.setDataList(testUserDTOList);
        }
        catch (Exception ex) {
            return RetResponse.makeRsp(500, ex.getMessage());
        }
        if (userDTOListPageInfo != null) {
            return RetResponse.makeOKRsp(userDTOListPageInfo);
        }
        else {
            return RetResponse.makeRsp(404, "NOT FOUND");
        }
    }


    @ResponseBody
    @RequestMapping(value = "/validate", method = RequestMethod.POST)
    @ApiOperation("后台参数验证")
    public RetResult<Map<String, Object>> validate(@Valid @RequestBody ValidatorDTO validatorDTO, Errors errors) {
        Map<String, Object> returnMap = new HashMap<>();
        Map<String, Object> errMap = new HashMap<>();
        //获取错误列表
        List<ObjectError> oes = errors.getAllErrors();
        for (ObjectError oe : oes) {
            String key = null;
            String msg = null;
            // 字段错误
            if (oe instanceof FieldError) {
                FieldError fe = (FieldError) oe;
                // 获取验证对象名称
                key = fe.getField();
            }
            else {
                // 非字段错误
                // 获取验证对象名称
                key = oe.getObjectName();
            }
            // 错误信息
            msg = oe.getDefaultMessage();
            errMap.put(key, msg);
        }
        returnMap.put("errMsg", errMap);
        returnMap.put("object", validatorDTO);
        return RetResponse.makeOKRsp(returnMap);
    }

    @ApiOperation(value = "文件上传")
    @PostMapping(value = "/fileUpload/{modelName}", produces = "application/json")
    public RetResult fileUpload(@RequestParam("files") MultipartFile[] files, @PathVariable String modelName, HttpServletRequest request) throws BaseException {
        logger.info("===fileUpload==modelName:{}", modelName);
        // 表单的 name="name" 属性
        String name = request.getParameter("name");
        Map uploadResult = new HashMap();
        List<Map> uploadSuccessFileList = new ArrayList<>();
        List<Map> uploadFailFileList = new ArrayList<>();

        Map uploadAttachFileInfoMap;
        // 文件后缀名
        String suffixName;
        for (MultipartFile file : files) {
            uploadAttachFileInfoMap = new HashMap();
            // 上传的文件名
            String filename = file.getOriginalFilename();
            uploadAttachFileInfoMap.put("source", filename);
            Long fileSize = file.getSize();
            uploadAttachFileInfoMap.put("fileSize", fileSize);
            suffixName = "";
            if (filename.lastIndexOf(".") > 0) {
                suffixName = filename.substring(filename.lastIndexOf("."));
            }
            // 随机生成
            filename = UUID.randomUUID() + suffixName;
            uploadAttachFileInfoMap.put("dest", filename);
            File dest = new File(attachUploadRepository);
            if (!dest.exists()) {
                dest.mkdirs();
            }
            dest = new File(attachUploadRepository + filename);
            try {
                // MultipartFile 对象的transferTo方法，用于文件保存（效率和操作比原先用FileOutStream方便和高效）
                file.transferTo(dest);
                uploadSuccessFileList.add(uploadAttachFileInfoMap);
            } catch (IOException ex) {
                uploadAttachFileInfoMap.put("msg", ex.getMessage());
                uploadFailFileList.add(uploadAttachFileInfoMap);
                logger.error("=======IOException:", ex);
            }
        }
        uploadResult.put("sucess", uploadSuccessFileList);
        uploadResult.put("fail", uploadFailFileList);
        return RetResponse.makeOKRsp(uploadResult);
    }


}
