package com.airclub.mapper;

import com.airclub.domain.PortalStaffDO;
import com.airclub.mybatis.jdbc.mybatis.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface PortalStaffMapper extends BaseMapper<PortalStaffDO> {
    /***
     * 新增
     * @param portalStaffDO
     * @return
     */
    Integer add(PortalStaffDO portalStaffDO);
    /***
     * 判断是否有重复
     * @param portalStaffDO
     * @return
     */
    Integer checkRepeat(PortalStaffDO portalStaffDO);

    /***
     * 删除
     * @param staffId
     * @return
     */
    Integer delEntity(@Param("staffId") Long staffId);
    /***
     * 更新
     * @param portalStaffDO
     * @return
     */
    Integer update(PortalStaffDO portalStaffDO);
    /***
     * 查询单条
     * @param portalStaffDO
     * @return
     */
    PortalStaffDO findEntity(PortalStaffDO portalStaffDO);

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
    List<PortalStaffDO> findPortalStaffList (Map map);

}
