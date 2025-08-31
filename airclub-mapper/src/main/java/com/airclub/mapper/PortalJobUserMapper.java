package com.airclub.mapper;

import com.airclub.domain.PortalJobUserDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalJobUserMapper extends BaseMapper<PortalJobUserDO> {
	/***
	* 新增
	* @param portalJobUserDo
	* @return
	*/
	Integer add(PortalJobUserDO portalJobUserDo);

	/***
	* 判断是否有重复
	* @param portalJobUserDo
	* @return
	*/
	Integer checkRepeat(PortalJobUserDO portalJobUserDo);

	/***
	* 删除
	* @param jobUserId
	* @return
	*/
	Integer delEntity(@Param("jobUserId") Long jobUserId);


	Integer delEntityUserIdJobId(PortalJobUserDO portalJobUserDo);

	/***
	* 更新
	* @param portalJobUserDo
	* @return
	*/
	Integer update(PortalJobUserDO portalJobUserDo);

	/***
	* 查询单条
	* @param portalJobUserDo
	* @return
	*/
	PortalJobUserDO findEntity(PortalJobUserDO portalJobUserDo);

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
	List<PortalJobUserDO> findPortalJobUserList (Map map);
}
