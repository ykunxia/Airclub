package com.airclub.mapper;

import com.airclub.domain.PortalShareRecordDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

/**
 * @author dingxu
 * @description
 * @date 2021/12/31 19:00
 */
public interface PortalShareRecordMapper extends BaseMapper<PortalShareRecordDO> {
    /***
     * 新增
     * @param portalShareRecordDO
     * @return
     */
    Integer add(PortalShareRecordDO portalShareRecordDO);


    /***
     * 判断是否有重复
     * @param portalShareRecordDO
     * @return
     */
    Integer checkRepeat(PortalShareRecordDO portalShareRecordDO);

    /***
     * 删除
     * @param record
     * @return
     */
    Integer delEntity(@Param("record") Long record);

    /***
     * 更新
     * @param portalShareRecordDO
     * @return
     */
    Integer update(PortalShareRecordDO portalShareRecordDO);


    /***
     * 查询单条
     * @param portalShareRecordDO
     * @return
     */
    PortalShareRecordDO findEntity(PortalShareRecordDO portalShareRecordDO);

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
    List<PortalShareRecordDO> getPortalShareRecordList(Map map);
}
