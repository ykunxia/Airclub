//package com.airclub.console;
//
//import com.airclub.util.ParamUtil;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.Map;
//
//
//public class CmdApplication {
//    static Logger logger = LoggerFactory.getLogger(CmdApplication.class);
//    public static void main(String[] argss) {
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
//        logger.info("============Time:{}", sdf.format(new Date()));
//
//        Map<String, Object> map = ParamUtil.transStringToMap(argss, "=");
//
//        //遍历参数
//        for (String key : map.keySet()) {
//            logger.info("=================={}:{}", key, map.get(key));
//        }
//    }
//}
