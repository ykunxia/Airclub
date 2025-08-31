package com.airclub.service;

import com.airclub.result.obj.PageInfo;
import com.airclub.model.TestUserDTO;
import com.airclub.model.TestUserQueryDO;

public interface TestUserService {

    /***
     * 查询单条
     * @param userQueryDO
     * @return
     */
    TestUserDTO getObj(TestUserQueryDO userQueryDO);

    /***
     * 查询列表
     * @param userQueryDO
     * @return
     */
    PageInfo<TestUserDTO> getList(TestUserQueryDO userQueryDO);
}
