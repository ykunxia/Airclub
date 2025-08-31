package com.airclub.core.ret.obj;

import com.airclub.core.ret.enums.RetCode;
import com.airclub.result.obj.RetResult;
import com.airclub.service.ThreadI18NMessage;
import com.airclub.spring.SpringContext;
import org.apache.commons.lang3.StringUtils;

/**
 * @Description: 将结果转换为封装后的对象
 * @author
 * @date 2018/4/19 09:43
 */
public class RetResponse {

    private static final String SUCCESS = "success";
    private static final String FAIL = "fail";

    public static <T> RetResult<T> makeOKRsp() {
        return new RetResult<T>().setCode(RetCode.SUCCESS).setMessage(SUCCESS);
    }

    public static <T> RetResult<T> makeOKRsp(T data) {
        return new RetResult<T>().setCode(RetCode.SUCCESS).setMessage(SUCCESS).setData(data);
    }

    public static <T> RetResult<T> makeErrRsp(String message) {
        return new RetResult<T>().setCode(RetCode.FAIL).setMessage(message);
    }
    public static <T> RetResult<T> makeErrRsp(T data) {
        return new RetResult<T>().setCode(RetCode.FAIL).setMessage(FAIL).setData(data);
    }

    public static <T> RetResult<T> makeRsp(int code, String msg) {
        return new RetResult<T>().setCode(code).setMessage(msg);
    }

    public static <T> RetResult<T> makeRsp(int code, String msg, T data) {
        if (StringUtils.isBlank(msg)) {
            ThreadI18NMessage threadI18NMessage = SpringContext.getBean(ThreadI18NMessage.class);
            msg = threadI18NMessage.getMessage(String.valueOf(code));
        }
        return new RetResult<T>().setCode(code).setMessage(msg).setData(data);
    }
}
