package com.airclub.mapper;

import com.airclub.domain.PortalThumbUpRecordDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * @author dingxu
 * @description
 * @date 2022/1/20 17:38
 */
public interface PortalThumbUpRecordMapper extends BaseMapper<PortalThumbUpRecordDO> {
    /***
     * 新增
     * @param portalThumbUpRecordDO
     * @return
     */
    Integer add(PortalThumbUpRecordDO portalThumbUpRecordDO);

    /***
     * 判断是否有重复
     * @param portalThumbUpRecordDO
     * @return
     */
    Integer checkRepeat(PortalThumbUpRecordDO portalThumbUpRecordDO);

    /***
     * 删除
     * @param recordId
     * @return
     */
    Integer delEntity(@Param("recordId") Long recordId);

    /***
     * 更新
     * @param portalThumbUpRecordDO
     * @return
     */
    Integer update(PortalThumbUpRecordDO portalThumbUpRecordDO);

    /***
     * 查询单条
     * @param portalThumbUpRecordDO
     * @return
     */
    PortalThumbUpRecordDO findEntity(PortalThumbUpRecordDO portalThumbUpRecordDO);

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
    List<PortalThumbUpRecordDO> findPortalThumbUpRecordList(Map map);
}
