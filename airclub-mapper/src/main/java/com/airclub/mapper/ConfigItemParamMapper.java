package com.airclub.mapper;

import com.airclub.domain.ConfigItemParamDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface ConfigItemParamMapper extends BaseMapper<ConfigItemParamDO> {
	/***
	* 新增
	* @param configItemParamDo
	* @return
	*/
	Integer add(ConfigItemParamDO configItemParamDo);

	/***
	* 判断是否有重复
	* @param configItemParamDo
	* @return
	*/
	Integer checkRepeat(ConfigItemParamDO configItemParamDo);

	/***
	* 删除
	* @param paramCode
	* @return
	*/
	Integer delEntity(@Param("paramCode") String paramCode);

	/***
	* 更新
	* @param configItemParamDo
	* @return
	*/
	Integer update(ConfigItemParamDO configItemParamDo);

	/***
	* 查询单条
	* @param configItemParamDo
	* @return
	*/
	ConfigItemParamDO findEntity(ConfigItemParamDO configItemParamDo);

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
	List<ConfigItemParamDO> findConfigItemParamList (Map map);
}
