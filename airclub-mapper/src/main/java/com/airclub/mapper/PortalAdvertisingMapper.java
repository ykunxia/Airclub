package com.airclub.mapper;



import com.airclub.domain.PortalAdvertisingDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface PortalAdvertisingMapper extends BaseMapper<PortalAdvertisingDO> {
    /***
     * 新增
     * @param portalAdvertisingDO
     * @return
     */
    Integer add(PortalAdvertisingDO portalAdvertisingDO);

    /***
     * 判断是否有重复
     * @param portalAdvertisingDO
     * @return
     */
    Integer checkRepeat(PortalAdvertisingDO portalAdvertisingDO);

    /***
     * 删除
     * @param advertisingId
     * @return
     */
    Integer delEntity(@Param("advertisingId") Long advertisingId);

    /***
     * 更新
     * @param portalAdvertisingDO
     * @return
     */
    Integer update(PortalAdvertisingDO portalAdvertisingDO);

    /***
     * 查询单条
     * @param portalAdvertisingDO
     * @return
     */
    PortalAdvertisingDO findEntity(PortalAdvertisingDO portalAdvertisingDO);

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
    List<PortalAdvertisingDO> findPortalAdvertisingList(Map map);

}
