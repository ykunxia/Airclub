package com.airclub.mapper;

import com.airclub.domain.PortalSuggestFeedbackDO;
import tk.mybatis.mapper.common.BaseMapper;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
public interface PortalSuggestFeedbackMapper extends BaseMapper<PortalSuggestFeedbackDO> {
	/***
	* 新增
	* @param portalSuggestFeedbackDo
	* @return
	*/
	Integer add(PortalSuggestFeedbackDO portalSuggestFeedbackDo);

	/***
	* 判断是否有重复
	* @param portalSuggestFeedbackDo
	* @return
	*/
	Integer checkRepeat(PortalSuggestFeedbackDO portalSuggestFeedbackDo);

	/***
	* 删除
	* @param feedbackId
	* @return
	*/
	Integer delEntity(@Param("feedbackId") Long feedbackId);

	/***
	* 更新
	* @param portalSuggestFeedbackDo
	* @return
	*/
	Integer update(PortalSuggestFeedbackDO portalSuggestFeedbackDo);

	/***
	* 查询单条
	* @param portalSuggestFeedbackDo
	* @return
	*/
	PortalSuggestFeedbackDO findEntity(PortalSuggestFeedbackDO portalSuggestFeedbackDo);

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
	List<PortalSuggestFeedbackDO> findPortalSuggestFeedbackList (Map map);
}
