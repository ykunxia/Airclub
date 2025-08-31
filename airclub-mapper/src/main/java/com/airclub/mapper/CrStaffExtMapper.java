package com.airclub.mapper;

import com.airclub.domain.CrStaffExtDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/9/25 15:30
 * @Description
 */

public interface CrStaffExtMapper {

    /***
     * 新增
     * @param crStaffExtDO
     * @return
     */
    Integer add(CrStaffExtDO crStaffExtDO);

    /***
     * 判断是否有重复
     * @param crStaffExtDO
     * @return
     */
    Integer checkRepeat(CrStaffExtDO crStaffExtDO);

    /***
     * 删除
     * @param extId
     * @return
     */
    Integer delEntity(@Param("extId") Long extId);

    /***
     * 删除-根据员工标识来删
     * @param staffId
     * @return
     */
    Integer delEntityByStaffId(@Param("staffId") Long staffId);


    /***
     * 更新
     * @param crStaffExtDO
     * @return
     */
    Integer update(CrStaffExtDO crStaffExtDO);

    /***
     * 查询单条
     * @param crStaffExtDO
     * @return
     */
    CrStaffExtDO findEntity(CrStaffExtDO crStaffExtDO);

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
    List<CrStaffExtDO> findCrStaffExtList(Map map);

}
