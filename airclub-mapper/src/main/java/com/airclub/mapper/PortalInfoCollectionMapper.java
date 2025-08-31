package com.airclub.mapper;

import com.airclub.domain.PortalInfoCollectionDO;
import com.airclub.domain.PortalStaffDO;
import com.airclub.mybatis.jdbc.mybatis.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface PortalInfoCollectionMapper  extends BaseMapper<PortalInfoCollectionDO> {
    /***
     * 新增
     * @param portalInfoCollectionDO
     * @return
     */
    Integer add(PortalInfoCollectionDO portalInfoCollectionDO);
    /***
     * 判断是否有重复
     * @param portalInfoCollectionDO
     * @return
     */
    Integer checkRepeat(PortalInfoCollectionDO portalInfoCollectionDO);

    /***
     * 删除
     * @param infoId
     * @return
     */
    Integer delEntity(@Param("infoId") Long infoId);
    /***
     * 更新
     * @param portalInfoCollectionDO
     * @return
     */
    Integer update(PortalInfoCollectionDO portalInfoCollectionDO);
    /***
     * 查询单条
     * @param portalInfoCollectionDO
     * @return
     */
    PortalInfoCollectionDO findEntity(PortalInfoCollectionDO portalInfoCollectionDO);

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
    List<PortalInfoCollectionDO> findPortalInfoList (Map map);

}
