package com.airclub.mapper;

import com.airclub.domain.SyCourseSchedulingDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface SyCourseSchedulingMapper {
    /***
     * 新增
     * @param syCourseSchedulingDo
     * @return
     */
    Integer add(SyCourseSchedulingDO syCourseSchedulingDo);

    /***
     * 判断是否有重复
     * @param syCourseSchedulingDo
     * @return
     */
    Integer checkRepeat(SyCourseSchedulingDO syCourseSchedulingDo);

    /***
     * 删除
     * @param schedulingId
     * @return
     */
    Integer delEntity(@Param("schedulingId") Long schedulingId);

    /***
     * 更新
     * @param syCourseSchedulingDo
     * @return
     */
    Integer update(SyCourseSchedulingDO syCourseSchedulingDo);

    /***
     * 查询单条
     * @param syCourseSchedulingDo
     * @return
     */
    SyCourseSchedulingDO findEntity(SyCourseSchedulingDO syCourseSchedulingDo);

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
    List<SyCourseSchedulingDO> findSyCourseSchedulingList (Map map);
}
