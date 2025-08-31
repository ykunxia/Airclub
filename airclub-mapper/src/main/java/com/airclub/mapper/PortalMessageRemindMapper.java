package com.airclub.mapper;

import com.airclub.domain.PortalMessageRemindDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * @Author LiuXinrong
 * @Date 2022/3/19 17:09
 * @Version 1.0
 */
public interface PortalMessageRemindMapper extends BaseMapper<PortalMessageRemindDO> {

    /***
     * 新增
     * @param portalMessageRemindDO
     * @return
     */
    Integer add(PortalMessageRemindDO portalMessageRemindDO);

    /***
     * 判断是否有重复
     * @param portalMessageRemindDO
     * @return
     */
    Integer checkRepeat(PortalMessageRemindDO portalMessageRemindDO);

    /***
     * 删除
     * @param messageId
     * @return
     */
    Integer delEntity(@Param("messageId") Long messageId);

    /***
     * 更新
     * @param portalMessageRemindDO
     * @return
     */
    Integer update(PortalMessageRemindDO portalMessageRemindDO);

    /***
     * 查询单条
     * @param portalMessageRemindDO
     * @return
     */
    PortalMessageRemindDO findEntity(PortalMessageRemindDO portalMessageRemindDO);

    /***
     * 查询总条数
     * @param map
     * @return
     */
    Integer findCount(Map map);

    /***
     * 查询列表
     * @param portalMessageRemindDO
     * @return
     */
    List<PortalMessageRemindDO> findMessageRemindList(Map portalMessageRemindDO);

}
