package com.airclub.mapper;

import com.airclub.domain.PortalDepartmentDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalDepartmentMapper extends BaseMapper<PortalDepartmentDO> {
	/***
	* 新增
	* @param portalDepartmentDo
	* @return
	*/
	Integer add(PortalDepartmentDO portalDepartmentDo);

	/***
	* 判断是否有重复
	* @param portalDepartmentDo
	* @return
	*/
	Integer checkRepeat(PortalDepartmentDO portalDepartmentDo);

	/***
	* 删除
	* @param departmentId
	* @return
	*/
	Integer delEntity(@Param("departmentId") Long departmentId);

	/***
	* 更新
	* @param portalDepartmentDo
	* @return
	*/
	Integer update(PortalDepartmentDO portalDepartmentDo);

	/***
	* 查询单条
	* @param portalDepartmentDo
	* @return
	*/
	PortalDepartmentDO findEntity(PortalDepartmentDO portalDepartmentDo);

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
	List<PortalDepartmentDO> findPortalDepartmentList (Map map);
}
