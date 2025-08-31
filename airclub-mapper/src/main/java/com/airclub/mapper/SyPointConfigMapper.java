package com.airclub.mapper;

import com.airclub.domain.SyPointConfigDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface SyPointConfigMapper extends BaseMapper<SyPointConfigDO>{
    /***
     * 新增
     * @param syPointConfigDo
     * @return
     */
    Integer add(SyPointConfigDO syPointConfigDo);

    /***
     * 判断是否有重复
     * @param syPointConfigDo
     * @return
     */
    Integer checkRepeat(SyPointConfigDO syPointConfigDo);

    /***
     * 删除
     * @param pointConfigId
     * @return
     */
    Integer delEntity(@Param("pointConfigId") Long pointConfigId);

    /***
     * 更新
     * @param syPointConfigDo
     * @return
     */
    Integer update(SyPointConfigDO syPointConfigDo);

    /***
     * 查询单条
     * @param syPointConfigDo
     * @return
     */
    SyPointConfigDO findEntity(SyPointConfigDO syPointConfigDo);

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
    List<SyPointConfigDO> findSyPointConfigList (Map map);
}
