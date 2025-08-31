package com.airclub.util;

import com.airclub.core.ret.obj.BasePageQuery;
import com.airclub.model.PortalUserDTO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class ServletUtil {

    static Logger logger = LoggerFactory.getLogger(ServletUtil.class);

    public ServletUtil() {
    }

    public static Map getArrayParams(HttpServletRequest request) {
        Map<String, Object> inputParams = new HashMap();
        return getArrayParams(request, inputParams);
    }

    public static Map getArrayParams(HttpServletRequest request, Map outParams) {
        if ("GET".equalsIgnoreCase(request.getMethod())) {
            Map<String, String[]> params = request.getParameterMap();
            Iterator var3 = params.entrySet().iterator();
            while (var3.hasNext()) {
                Map.Entry<String, String[]> entry = (Map.Entry) var3.next();
                String key = entry.getKey();
                if (key.endsWith("[]")) {
                    String[] value = params.get(key);
                    outParams.remove(key);
                    key = key.substring(0, key.length() - 2);
                    outParams.put(key, value);
                }
                else {
                    outParams.put(key, (entry.getValue())[0]);
                }
            }
        }
        else if ("POST".equalsIgnoreCase(request.getMethod())) {
            String str = "";
            String wholeStr = "";
            try {
                BufferedReader reader = new BufferedReader(new InputStreamReader(request.getInputStream(), "utf-8"));
                //一行一行的读取body体里面的内容；
                while (str != null) {
                    wholeStr += str;
                    str = reader.readLine();
                }
                //转化成json对象
                JSONObject jsonObject = JSONObject.parseObject(wholeStr);
                if (null != jsonObject) {
                    //循环转换
                    Iterator iterator = jsonObject.entrySet().iterator();
                    while (iterator.hasNext()) {
                        Map.Entry<String, Object> entry = (Map.Entry<String, Object>) iterator.next();
                        outParams.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            catch (IOException ioException) {
                logger.error("====IOException:", ioException);
            }
        }
        outParams = outParamsPageInfo(outParams);


//        if (null != MapUtils.getInteger(outParams, "pageSize") && null != MapUtils.getInteger(outParams, "currentPage")) {
//
//
//            outParams.put("offset", basePageQuery.getOffset());
//        }
//        if (null != MapUtils.getInteger(outParams, "pageSize") && null != MapUtils.getInteger(outParams, "pageNum")) {
//            basePageQuery.setCurrentPage(MapUtils.getInteger(outParams, "pageNum"));
//            basePageQuery.setPageSize(MapUtils.getInteger(outParams, "pageSize"));
//            outParams.put("offset", basePageQuery.getOffset());
//        }

        Object object = request.getSession().getAttribute(ConstantUtils.USER_SESSION_KEY);
        if (null != object && object instanceof PortalUserDTO) {
            PortalUserDTO portalUserDTO = (PortalUserDTO) object;
            logger.info("==roleId:{},==tenantId:{}", portalUserDTO.getRoleId(), portalUserDTO.getTenantId());
            outParams.put("tenantId", portalUserDTO.getTenantId());
        }
        return outParams;
    }

    public synchronized static Map outParamsPageInfo(Map outParams) {
        BasePageQuery basePageQuery = new BasePageQuery();
        if (null != MapUtils.getInteger(outParams, "pageSize")) {
            basePageQuery.setPageSize(MapUtils.getInteger(outParams, "pageSize"));
        }
        if (null != MapUtils.getInteger(outParams, "currentPage")) {
            basePageQuery.setCurrentPage(MapUtils.getInteger(outParams, "currentPage"));
        }
        else if (null != MapUtils.getInteger(outParams, "pageNum")) {
            basePageQuery.setCurrentPage(MapUtils.getInteger(outParams, "pageNum"));
        }
        if (null != MapUtils.getInteger(outParams, "pageSize") || 0 != basePageQuery.getCurrentPage()) {
            // 默认分页设置
            int defaultPageSize = 10;
            int defaultCurrentPage = 1;
            if (null == MapUtils.getInteger(outParams, "pageSize")) {
                basePageQuery.setPageSize(defaultPageSize);
                outParams.put("pageSize", defaultPageSize);
            }
            if (0 == basePageQuery.getCurrentPage()) {
                basePageQuery.setCurrentPage(1);
                outParams.put("currentPage", defaultCurrentPage);
            }
            outParams.put("offset", basePageQuery.getOffset());
        }
        return outParams;
    }

    /***
     * 从请求对象中提取所有参数放到一个Map当中
     * @param request
     * @return
     */
    public static Map<String, String> readRequestMap(HttpServletRequest request) {
        Map returnMap = null;

        try {
            StringBuffer content = new StringBuffer();
            BufferedReader bufferedReader = request.getReader();
            for (String s = bufferedReader.readLine(); s != null; s = bufferedReader.readLine()) {
                content.append(s);
            }
            JSONObject jsonObject = JSON.parseObject(content.toString());
            returnMap = jsonObject.toJavaObject(Map.class);
        }
        catch (Exception var5) {
            logger.error("Fali to get request.[{}]", var5.getMessage());
        }
        return returnMap;
    }

    public static void sendResponse(HttpServletResponse response, String responseText) {
        if (StringUtils.isEmpty(response.getCharacterEncoding())) {
            response.setCharacterEncoding("UTF-8");
        }

        if (StringUtils.isEmpty(response.getContentType())) {
            response.setContentType("text/html;charset=" + response.getCharacterEncoding());
        }

        PrintWriter out = null;

        try {
            out = response.getWriter();
            out.print(responseText);
        }
        catch (IOException var7) {
            logger.error("Error in send response.[{}]", var7.getMessage());
        }
        finally {
            if (null != out) {
                out.close();
            }
        }
    }
}

