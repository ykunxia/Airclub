package com.airclub.mapper;

import com.airclub.domain.SyExamConfigDO;

import java.util.List;
import java.util.Map;

public interface SyExamConfigMapper {
    /***
     * 新增
     * @param syExamConfigDO
     * @return
     */
    Integer add(SyExamConfigDO syExamConfigDO);

    /***
     * 判断是否有重复
     * @param syExamConfigDO
     * @return
     */
    Integer checkRepeat(SyExamConfigDO syExamConfigDO);

    /***
     * 删除
     * @param syExamConfigDO
     * @return
     */
    Integer delEntity(Long syExamConfigDO);

    /***
     * 更新
     * @param syExamConfigDO
     * @return
     */
    Integer update(SyExamConfigDO syExamConfigDO);

    /***
     * 查询单条
     * @param syExamConfigDO
     * @return
     */
    SyExamConfigDO findEntity(SyExamConfigDO syExamConfigDO);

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
    List<SyExamConfigDO> findSyExamConfigList (Map map);

}
