package com.airclub.demo;

import com.airclub.util.DigitalUtils;
import com.alibaba.fastjson.JSON;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/***
 * Author:liminzhi
 * E-mail:dd
 * Date:2020/8/10 13:47
 * Description:dd
 ***/
public class JavaTest {
    private static ThreadLocal<Map<String, Object>> tl = new InheritableThreadLocal<>();

    public static boolean isNumeric(String str){
        Pattern pattern = Pattern.compile("-?[0-9]+.?[0-9]*");
        return pattern.matcher(str).matches();
    }

    public static void main(String[] args) throws Exception {

        System.out.println("//////////" + DigitalUtils.doubleFormat(120));

        String string = "233222222.2323232";
        System.out.println(isNumeric(string));

        // 取反操作
        Long xx =  -0l;
        Long _xx = ~xx;
        _xx += 1;
        System.out.println(_xx);

        Double yy = -3d;
        Double _yy = -(yy);
//        _xx += 1;
        System.out.println("_yy" + _yy);

        //对数据做分组（分组条件：组织+对象）
        List<Map<String,Object>> list2 = new ArrayList<>();
        Map<String,Object> map1 = new HashMap<>();
        map1.put("organization", "北京");
        map1.put("object", "故宫");
        map1.put("score", "90");
        list2.add(map1);
        Map<String,Object> map2 = new HashMap<>();
        map2.put("organization", "北京");
        map2.put("object", "故宫");
        map2.put("personQty", "8万");
        list2.add(map2);
        Map<String,Object> map3 = new HashMap<>();
        map3.put("organization", "南京");
        map3.put("object", "博物院");
        map3.put("score", "80");
        list2.add(map3);
        Map<String,Object> map4 = new HashMap<>();
        map4.put("organization", "南京");
        map4.put("object", "博物院");
        map4.put("personQty", "3万");
        list2.add(map4);
        List<Map<String, Object>> groupList = list2.stream().collect(Collectors.groupingBy(d -> d.get("organization")
                + "||" + d.get("object"))).entrySet()
                .stream().map(d -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("entrustList", d.getValue());
                    map.put("groupKey", d.getKey());
                    return map;
                }).collect(Collectors.toList());

        System.out.println("=========:" + JSON.toJSONString(groupList));

//        final String KEY = "abcdefgabcdefg12";
//        String content = "bbb";
//        System.out.println("加密前：" + content);
//        System.out.println("加密密钥和解密密钥：" + KEY);
//        String encrypt = AesUtil.aesEncrypt(content, KEY);
//        System.out.println("加密后：" + encrypt);
//        String decrypt = AesUtil.aesDecrypt(encrypt, KEY);
//        System.out.println("解密后：" + decrypt);

//        System.out.println(AesUtil.("12345678", "abcde12345"));

//        Map userMap = new HashMap();
//        userMap.put("user_id", 32);
//        tl.set(userMap);
//        System.out.println(String.format("当前线程名称: %s, main方法内获取线程内数据为: %s",
//                Thread.currentThread().getName(), tl.get()));
//        fc();
//        for (int i = 0; i < 30; i++ ) {
//            new Thread(() -> {
//                fc();
//            }).start();
//            Thread.sleep(500L); //保证下面fc执行一定在上面异步代码之后执行
//        }
//        fc(); //继续在主线程内执行，验证上面那一步是否对主线程上下文内容造成影响
    }

    private static void fc() {
        System.out.println(String.format("-当前线程名称: %s, fc方法内获取线程内数据为: %s",
                Thread.currentThread().getName(), tl.get()));
    }
}
