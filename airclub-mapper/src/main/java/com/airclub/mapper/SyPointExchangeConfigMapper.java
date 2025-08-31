package com.airclub.mapper;

import com.airclub.domain.SyPointExchangeConfigDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface SyPointExchangeConfigMapper extends BaseMapper<SyPointExchangeConfigDO> {
    /***
     * 新增
     * @param syPointExchangeConfigDo
     * @return
     */
    Integer add(SyPointExchangeConfigDO syPointExchangeConfigDo);

    /***
     * 判断是否有重复
     * @param syPointExchangeConfigDo
     * @return
     */
    Integer checkRepeat(SyPointExchangeConfigDO syPointExchangeConfigDo);

    /***
     * 删除
     * @param exchangeConfigId
     * @return
     */
    Integer delEntity(@Param("exchangeConfigId") Long exchangeConfigId);

    /***
     * 更新
     * @param syPointExchangeConfigDo
     * @return
     */
    Integer update(SyPointExchangeConfigDO syPointExchangeConfigDo);

    /***
     * 查询单条
     * @param syPointExchangeConfigDo
     * @return
     */
    SyPointExchangeConfigDO findEntity(SyPointExchangeConfigDO syPointExchangeConfigDo);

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
    List<SyPointExchangeConfigDO> findSyPointExchangeConfigList (Map map);
}
