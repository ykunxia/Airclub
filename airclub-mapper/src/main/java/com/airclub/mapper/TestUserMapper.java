package com.airclub.mapper;

import com.airclub.domain.TestUserDO;
import com.airclub.model.TestUserQueryDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TestUserMapper {

    /***
     * 新增
     * @param userDO
     * @return
     */
    Long add(TestUserDO userDO);

    /***
     * 删除
     * @param userDO
     * @return
     */
    Long delete(@Param("userDO") TestUserDO userDO);

    /***
     * 更新
     * @param userDO
     * @return
     */
    Long update(TestUserDO userDO);

    /***
     * 查询单条
     * @param userQueryDO
     * @return
     */
    TestUserDO getObj(TestUserQueryDO userQueryDO);

    /***
     * 查询总条数
     * @param userQueryDOMap
     * @return
     */
    Integer getTestUserCount(Map userQueryDOMap);

    /***
     * 查询列表
     * @param userQueryDOMap
     * @return
     */
    List<TestUserDO> getTestUserList(Map userQueryDOMap);

}
