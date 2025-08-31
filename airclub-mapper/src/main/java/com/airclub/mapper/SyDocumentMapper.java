package com.airclub.mapper;

import com.airclub.domain.SyDocumentDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface SyDocumentMapper extends BaseMapper<SyDocumentDO> {
	/***
	* 新增
	* @param syDocumentDo
	* @return
	*/
	Integer add(SyDocumentDO syDocumentDo);

	/***
	* 判断是否有重复
	* @param syDocumentDo
	* @return
	*/
	Integer checkRepeat(SyDocumentDO syDocumentDo);

	/***
	* 删除
	* @param documentId
	* @return
	*/
	Integer delEntity(@Param("documentId") Long documentId);

	/***
	* 更新
	* @param syDocumentDo
	* @return
	*/
	Integer update(SyDocumentDO syDocumentDo);

	/***
	* 查询单条
	* @param syDocumentDo
	* @return
	*/
	SyDocumentDO findEntity(SyDocumentDO syDocumentDo);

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
	List<SyDocumentDO> findSyDocumentList (Map map);
}
