package com.airclub.service.impl;

import com.airclub.result.obj.PageInfo;
import com.airclub.domain.TestUserDO;
import com.airclub.mapper.TestUserMapper;
import com.airclub.model.TestUserDTO;
import com.airclub.model.TestUserQueryDO;
import com.airclub.service.TestUserService;
import com.airclub.util.ExtConvertUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class TestUserServiceImpl implements TestUserService {

    @Autowired
    TestUserMapper testUserMapper;

    @Override
    public TestUserDTO getObj(TestUserQueryDO userQueryDO) {
        TestUserDO testUserDO = testUserMapper.getObj(userQueryDO);
        if (testUserDO == null) {
            return null;
        }
        TestUserDTO testUserDTO = new TestUserDTO();
        BeanUtils.copyProperties(testUserDO, testUserDTO);
        return testUserDTO;
    }

    @Override
    public PageInfo<TestUserDTO> getList(TestUserQueryDO userQueryDO) {
        Map map = ExtConvertUtils.transDto2Map(userQueryDO);
        List<TestUserDO> list = testUserMapper.getTestUserList(map);
        List<TestUserDTO> userDTOList = testUserTransform(list);
        Integer totalRecord = testUserMapper.getTestUserCount(map);
        PageInfo<TestUserDTO> pageInfo = PageInfo.newPageInfo(userQueryDO.getPageSize(), userQueryDO.getCurrentPage(), totalRecord);
        pageInfo.setDataList(userDTOList);
        return pageInfo;
    }

    private List<TestUserDTO> testUserTransform(List<TestUserDO> list) {
        if (list == null) {
            return null;
        }
        List<TestUserDTO> listDTO = new ArrayList<>();
        TestUserDTO testUserDTO;
        for (TestUserDO testUserDO : list) {
            testUserDTO = new TestUserDTO();
            BeanUtils.copyProperties(testUserDO, testUserDTO);
            listDTO.add(testUserDTO);
        }
        return listDTO;
    }
}
