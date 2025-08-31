package com.airclub.mapper;

import com.airclub.domain.AppVersionDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface AppVersionMapper extends BaseMapper<AppVersionDO> {
	/***
	* 新增
	* @param appVersionDo
	* @return
	*/
	Integer add(AppVersionDO appVersionDo);

	/***
	* 判断是否有重复
	* @param appVersionDo
	* @return
	*/
	Integer checkRepeat(AppVersionDO appVersionDo);

	/***
	* 删除
	* @param appId
	* @return
	*/
	Integer delEntity(@Param("appId") Long appId);

	/***
	* 更新
	* @param appVersionDo
	* @return
	*/
	Integer update(AppVersionDO appVersionDo);

	/***
	* 查询单条
	* @param appVersionDo
	* @return
	*/
	AppVersionDO findEntity(AppVersionDO appVersionDo);

	/***
	 * 获取最新版本信息
	 * @return
	 */
	AppVersionDO getLatestVersion();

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
	List<AppVersionDO> findAppVersionList (Map map);
}
