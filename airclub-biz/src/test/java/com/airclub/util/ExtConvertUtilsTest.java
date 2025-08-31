package com.airclub.util;

import com.airclub.model.CityDTO;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ExtConvertUtilsTest {

    Logger logger = LoggerFactory.getLogger(this.getClass());

    @Test
    public void testTransMap2DTO(){

        CityDTO cityDTO;
        Map cityMap = new HashMap<>();
        cityMap.put("cityName", "南京");
        cityMap.put("queryStartDate", "2019-08-27 21:18:05");
        cityMap.put("queryEndDate", new Date().getTime());
        cityDTO = ExtConvertUtils.transMap2DTO(cityMap, CityDTO.class);
        logger.info("==========cityDTO:{}", cityDTO);
    }
}
