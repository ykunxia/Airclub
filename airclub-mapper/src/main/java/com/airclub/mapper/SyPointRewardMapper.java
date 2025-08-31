package com.airclub.mapper;

import com.airclub.domain.SyPointRewardDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface SyPointRewardMapper extends BaseMapper<SyPointRewardDO> {
    /***
     * 新增
     * @param syPointRewardDo
     * @return
     */
    Integer add(SyPointRewardDO syPointRewardDo);

    /***
     * 判断是否有重复
     * @param syPointRewardDo
     * @return
     */
    Integer checkRepeat(SyPointRewardDO syPointRewardDo);

    /***
     * 删除
     * @param rewardId
     * @return
     */
    Integer delEntity(@Param("rewardId") Long rewardId);

    /***
     * 更新
     * @param syPointRewardDo
     * @return
     */
    Integer update(SyPointRewardDO syPointRewardDo);

    /***
     * 查询单条
     * @param syPointRewardDo
     * @return
     */
    SyPointRewardDO findEntity(SyPointRewardDO syPointRewardDo);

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
    List<SyPointRewardDO> findSyPointRewardList (Map map);
}
