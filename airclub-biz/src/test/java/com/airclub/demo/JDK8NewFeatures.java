package com.airclub.demo;

import com.airclub.model.CityDTO;
import com.airclub.model.KilnCarStateEnum;
import com.airclub.util.RandomValueUtil;
import com.alibaba.fastjson.JSON;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/***
 * JDK1.8新特性示例DEMO
 */
public class JDK8NewFeatures {
    Logger logger = LoggerFactory.getLogger(JDK8NewFeatures.class);

    /***
     * 遍历修改List中的对象
     * stream().parallel().map(obj->{return obj}).collect(Collectors.toList);
     */
    @Test
    public void testJDK8NewFeatures(){

        // 状态机
        KilnCarStateEnum kilnCarState = KilnCarStateEnum.F;
        System.out.println(kilnCarState.nextState());
        kilnCarState = kilnCarState.nextState();
        System.out.println(kilnCarState.nextState());

        RandomValueUtil randomValueUtil = new RandomValueUtil();
        List<CityDTO> list = new ArrayList();
        list.add(new CityDTO("南京"));
        list.add(new CityDTO("杭州"));
        list.add(new CityDTO("北京"));
        logger.info(JSON.toJSONString(list));
        list.stream().parallel().map(cityDTO -> {
            cityDTO.setCityId(Long.valueOf(randomValueUtil.getNum(0,100)));
            cityDTO.setCityGDP(Long.valueOf(randomValueUtil.getNum(1000000,100000000)));
            return cityDTO;
        }).collect(Collectors.toList());
        logger.info(JSON.toJSONString(list));
    }
}
