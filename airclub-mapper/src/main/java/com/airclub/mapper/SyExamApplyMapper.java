package com.airclub.mapper;

import com.airclub.domain.SyExamApplyDO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface SyExamApplyMapper {
    /***
     * 新增
     * @param syExamApplyDO
     * @return
     */
    Integer add(SyExamApplyDO syExamApplyDO);

    /***
     * 判断是否有重复
     * @param syExamApplyDO
     * @return
     */
    Integer checkRepeat(SyExamApplyDO syExamApplyDO);

    /***
     * 删除
     * @param applyId
     * @return
     */
    Integer delEntity(@Param("applyId") Long applyId);

    /***
     * 删除
     * @param syExamApplyDO
     * @return
     */
    Integer delEntity(SyExamApplyDO syExamApplyDO);
    /***
     * 更新
     * @param syExamApplyDO
     * @return
     */
    Integer update(SyExamApplyDO syExamApplyDO);

    /***
     * 查询单条
     * @param syExamApplyDO
     * @return
     */
    SyExamApplyDO findEntity(SyExamApplyDO syExamApplyDO);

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
    List<SyExamApplyDO> findSyExamApplyList (Map map);

}
