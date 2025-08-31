package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.model.PortalJobUserDTO;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.SyScoreDTO;

import java.util.List;
import java.util.Map;

public interface SyScoreService {

	/***
	 * 增加实体
	 * @param syScoreDto
	 * @return
	 * @throws Exception
	 */
	SyScoreDTO addEntity(SyScoreDTO syScoreDto) throws BaseException;

	/***
	 * 删除实体
	 * @param scoreId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long scoreId) throws BaseException;

	/***
	 * 修改实体
	 * @param syScoreDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(SyScoreDTO syScoreDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  scoreId
	 * @return
	 * @throws Exception
	 */
	SyScoreDTO findEntity(Long scoreId) throws BaseException;

	List<SyScoreDTO> findList(Map map) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<SyScoreDTO> findEntityList(Map map) throws BaseException;


	/***
	 * 查询同部门的员工，不包括自己的成绩
	 * @param map
	 * @return
	 * @throws BaseException
	 */
	List<SyScoreDTO> findSameDepartmentStaffScoreList(Map map) throws BaseException;

	/***
	 * 录入成绩
	 * @param syScoreDto
	 * @return
	 * @throws BaseException
	 */
	Integer saveSameDepartmentStaffScore(SyScoreDTO syScoreDto) throws BaseException;

}
