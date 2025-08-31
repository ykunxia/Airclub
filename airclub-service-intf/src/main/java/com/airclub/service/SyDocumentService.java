package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyDocumentDTO;
import java.util.Map;

public interface SyDocumentService {

	/***
	 * 增加实体
	 * @param syDocumentDto
	 * @return
	 * @throws Exception
	 */
	SyDocumentDTO addEntity(SyDocumentDTO syDocumentDto) throws BaseException;

	/***
	 * 删除实体
	 * @param documentId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long documentId) throws BaseException;

	/***
	 * 修改实体
	 * @param syDocumentDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyDocumentDTO syDocumentDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  documentId
	 * @return
	 * @throws Exception
	 */
	SyDocumentDTO findEntity(Long documentId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyDocumentDTO> findEntityList(Map map) throws BaseException;

}
