package com.airclub.mapper;

import com.airclub.domain.PortalJobDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalJobMapper extends BaseMapper<PortalJobDO> {
	/***
	* 新增
	* @param portalJobDo
	* @return
	*/
	Integer add(PortalJobDO portalJobDo);

	/***
	* 判断是否有重复
	* @param portalJobDo
	* @return
	*/
	Integer checkRepeat(PortalJobDO portalJobDo);

	/***
	* 删除
	* @param jobId
	* @return
	*/
	Integer delEntity(@Param("jobId") Long jobId);

	/***
	* 更新
	* @param portalJobDo
	* @return
	*/
	Integer update(PortalJobDO portalJobDo);

	/***
	* 查询单条
	* @param portalJobDo
	* @return
	*/
	PortalJobDO findEntity(PortalJobDO portalJobDo);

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
	List<PortalJobDO> findPortalJobList (Map map);
}
