package com.airclub.mapper;

import com.airclub.domain.CrStaffDO;
import com.airclub.mybatis.jdbc.mybatis.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/20 10:12
 * @Description
 */

public interface CrStaffMapper extends BaseMapper<CrStaffDO> {

    /***
     * 新增
     * @param crStaffDO
     * @return
     */
    Integer add(CrStaffDO crStaffDO);

    /***
     * 批量新增
     * @param crStaffDOList
     * @return
     */
    Integer batchAdd(List<CrStaffDO> crStaffDOList);
    /***
     * 判断是否有重复
     * @param crStaffDO
     * @return
     */
    Integer checkRepeat(CrStaffDO crStaffDO);

    /***
     * 删除
     * @param staffId
     * @return
     */
    Integer delEntity(@Param("staffId") Long staffId);
    /***
     * 更新
     * @param crStaffDO
     * @return
     */
    Integer update(CrStaffDO crStaffDO);
    /***
     * 查询单条
     * @param crStaffDO
     * @return
     */
    CrStaffDO findEntity(CrStaffDO crStaffDO);

    /***
     * 查询单条
     * @param crStaffDO
     * @return
     */
    CrStaffDO findEntityNotClass(CrStaffDO crStaffDO);

    /***
     * 查询总条数
     * @param map
     * @return
     */
    Integer findCount(Map map);

    /***
     * 查询列表
     * @param map
     * @return
     */
    List<CrStaffDO> findCrStaffList(Map map);

    /***
     * 查询学生列表
     * @param map
     * @return
     */
    List<CrStaffDO> findCrStudentList(Map map);
}
