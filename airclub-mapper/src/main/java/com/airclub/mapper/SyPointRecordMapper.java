package com.airclub.mapper;

import com.airclub.domain.SyPointRecordDO;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Map;

public interface SyPointRecordMapper extends BaseMapper<SyPointRecordDO> {
    /***
     * 新增
     * @param syPointRecordDo
     * @return
     */
    Integer add(SyPointRecordDO syPointRecordDo);

    /***
     * 判断是否有重复
     * @param syPointRecordDo
     * @return
     */
    Integer checkRepeat(SyPointRecordDO syPointRecordDo);

    /***
     * 删除
     * @param recordId
     * @return
     */
    Integer delEntity(@Param("recordId") Long recordId);

    /***
     * 更新
     * @param spPointRecordDo
     * @return
     */
    Integer update(SyPointRecordDO spPointRecordDo);

    /***
     * 查询单条
     * @param spPointRecordDo
     * @return
     */
    SyPointRecordDO findEntity(SyPointRecordDO spPointRecordDo);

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
    List<SyPointRecordDO> findSyPointRecordList (Map map);
}
