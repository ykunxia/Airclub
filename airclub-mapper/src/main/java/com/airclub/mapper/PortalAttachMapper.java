package com.airclub.mapper;

import com.airclub.domain.PortalAttachDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * @Author laiyong email:laiyong1999@163.com
 * @create 2021/11/30 19:03
 * @Description
 */

public interface PortalAttachMapper extends BaseMapper<PortalAttachDO> {

    /***
     * 新增
     * @param portalAttachDO
     * @return
     */
    Integer add(PortalAttachDO portalAttachDO);

    /***
     * 判断是否有重复
     * @param portalAttachDO
     * @return
     */
    Integer checkRepeat(PortalAttachDO portalAttachDO);

    /***
     * 删除
     * @param attachId
     * @return
     */
    Integer delEntity(@Param("attachId") Long attachId);

    /***
     * 删除
     * @param attachFkId
     * @return
     */
    Integer delEntityByFkId(@Param("attachFkId") Long attachFkId);

    /***
     * 更新
     * @param portalAttachDO
     * @return
     */
    Integer update(PortalAttachDO portalAttachDO);

    /***
     * 查询单条
     * @param portalAttachDO
     * @return
     */
    PortalAttachDO findEntity(PortalAttachDO portalAttachDO);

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
    List<PortalAttachDO> findPortalAttachList (Map map);
}
