package com.airclub.util;

import com.airclub.common.Const;
import com.airclub.core.ret.BaseException;

import java.util.Collection;
import java.util.Map;

/***
 * 入参检验工具类
 */
public final class AssertUtil {
    private AssertUtil() {
    }

    public static void notNull(Object param) throws BaseException {
        if (param == null) {
            throw new BaseException("parameter cannot be null");
        }
    }

    public static void notNull(Object param, String errorMsg) throws BaseException {
        if (param == null) {
            throw new BaseException(Const.ErrorCodeEnum.PARAM_ERROR.getErrorCode(), errorMsg);
        }
    }

    public static void notEmpty(String param) throws BaseException {
        if (param == null || param.isEmpty()) {
            throw new BaseException("parameter cannot be empty");
        }
    }

    public static void notEmpty(String param, String errorMsg) throws BaseException {
        if (param == null || param.isEmpty()) {
            throw new BaseException(errorMsg);
        }
    }


    public static void notEmpty(Long param, String errorMsg) throws BaseException {
        if (param == null) {
            throw new BaseException(errorMsg);
        }
    }

    public static void notEmpty(Collection param) throws BaseException {
        if (param == null || param.isEmpty()) {
            throw new BaseException("parameter cannot be empty");
        }
    }

    public static void notEmpty(Collection param, String errorMsg) throws BaseException {
        if (param == null || param.isEmpty()) {
            throw new BaseException(errorMsg);
        }
    }

    public static void notEmpty(Map param) throws BaseException {
        if (param == null || param.isEmpty()) {
            throw new BaseException("parameter cannot be empty");
        }
    }

    public static void notEmpty(Map param, String errorMsg) throws BaseException {
        if (param == null || param.isEmpty()) {
            throw new BaseException(errorMsg);
        }
    }

    public static void isTrue(boolean isTrue, String errorMsg) throws BaseException {
        if (isTrue) {
            return;
        }
        throw new BaseException(errorMsg);
    }

}
