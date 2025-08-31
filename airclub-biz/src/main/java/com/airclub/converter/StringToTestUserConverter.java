package com.airclub.converter;

import com.airclub.model.TestUserDTO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

/***
 * 自定义字符串用户转换器
 */
@Component
public class StringToTestUserConverter implements Converter<String, TestUserDTO> {

    @Override
    public TestUserDTO convert(String s) {
        TestUserDTO testUserDTO = new TestUserDTO();
        String[] userArr = s.split("-");
        String userId = userArr[0];
        if (StringUtils.isNotEmpty(userId) && StringUtils.isNumeric(userId)) {
            testUserDTO.setUserId(Long.valueOf(userId));
        }
        String userName = userArr[1];
        if (StringUtils.isNotEmpty(userName)) {
            testUserDTO.setUserName(userName);
        }
        String age = userArr[2];
        if (StringUtils.isNotEmpty(age) && StringUtils.isNumeric(age)) {
            testUserDTO.setAge(Integer.parseInt(age));
        }
        String email = userArr[3];
        if (StringUtils.isNotEmpty(email)) {
            testUserDTO.setEmail(email);
        }

        return testUserDTO;
    }
}
