package com.airclub.mapper;

import com.airclub.domain.PortalMessageBoardDO;
import com.airclub.domain.SyHarvestDiscussDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * @Author LiuXinrong
 * @Date 2022/3/20 17:21
 * @Version 1.0
 */
public interface PortalMessageBoardMapper extends BaseMapper<PortalMessageBoardDO> {
    /***
     * 新增
     * @param portalMessageBoardDO
     * @return
     */
    Integer add(PortalMessageBoardDO portalMessageBoardDO);

    /***
     * 判断是否有重复
     * @param portalMessageBoardDO
     * @return
     */
    Integer checkRepeat(PortalMessageBoardDO portalMessageBoardDO);

    /***
     * 删除
     * @param messageId
     * @return
     */
    Integer delEntity(@Param("messageId") Long messageId);

    /***
     * 更新
     * @param portalMessageBoardDO
     * @return
     */
    Integer update(PortalMessageBoardDO portalMessageBoardDO);

    /***
     * 查询单条
     * @param portalMessageBoardDO
     * @return
     */
    PortalMessageBoardDO findEntity(PortalMessageBoardDO portalMessageBoardDO);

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
    List<PortalMessageBoardDO> findMessageBoardList (Map map);
}
