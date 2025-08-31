package com.airclub.mapper;

import com.airclub.domain.CrStaffDO;
import com.airclub.domain.PortalEnterpriseDO;
import com.airclub.model.PortalEnterpriseDTO;
import com.airclub.mybatis.jdbc.mybatis.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface PortalEnterpriseMapper extends BaseMapper<PortalEnterpriseDO> {

    /**
     * 增加
     * @param portalEnterpriseDO
     * @return
     */
    Integer add(PortalEnterpriseDO portalEnterpriseDO);

    /***
     * 批量新增
     * @param portalEnterpriseDOList
     * @return
     */
    Integer batchAdd(List<PortalEnterpriseDO> portalEnterpriseDOList);

    /**
     * 删除
     * @param enterpriseId
     * @return
     */
    Integer delEntity(@Param("enterpriseId") Long enterpriseId);

    /**
     * 更新
     * @param portalEnterpriseDO
     * @return
     */
    Integer update(PortalEnterpriseDO portalEnterpriseDO);

    /**
     * 查是否重复
     * @param portalEnterpriseDO
     * @return
     */
    Integer checkRepeat(PortalEnterpriseDO portalEnterpriseDO);

    /**
     * 查单条
     * @param portalEnterpriseDO
     * @return
     */
    PortalEnterpriseDO findEntity(PortalEnterpriseDO portalEnterpriseDO);

    /**
     * 查询总条数
     * @param map
     * @return
     */
    Integer findCount(Map map);

    /**
     * 查列表
     * @param map
     * @return
     */
    List<PortalEnterpriseDO> findPortalEnterpriseList(Map map);

}
