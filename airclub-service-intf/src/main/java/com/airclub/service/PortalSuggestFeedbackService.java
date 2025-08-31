package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.result.obj.PageInfo;
import com.airclub.model.PortalSuggestFeedbackDTO;
import java.util.Map;

public interface PortalSuggestFeedbackService {

	/***
	 * 增加实体
	 * @param portalSuggestFeedbackDto
	 * @return
	 * @throws Exception
	 */
	PortalSuggestFeedbackDTO addEntity(PortalSuggestFeedbackDTO portalSuggestFeedbackDto) throws BaseException;

	/***
	 * 删除实体
	 * @param feedbackId
	 * @return
	 * @throws Exception
	 */
	boolean deleteEntity(Long feedbackId) throws BaseException;

	/***
	 * 修改实体
	 * @param portalSuggestFeedbackDto
	 * @return
	 * @throws Exception
	 */
	Integer updateEntity(PortalSuggestFeedbackDTO portalSuggestFeedbackDto) throws BaseException;

	/***
	 * 查询实体
	 * @param  feedbackId
	 * @return
	 * @throws Exception
	 */
	PortalSuggestFeedbackDTO findEntity(Long feedbackId) throws BaseException;

	/***
	 * 查询实体List
	 * @param map
	 * @return
	 * @throws Exception
	 */
	PageInfo<PortalSuggestFeedbackDTO> findEntityList(Map map) throws BaseException;

}
