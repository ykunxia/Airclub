package com.airclub.service;

import com.airclub.core.ret.BaseException;
import com.airclub.core.ret.enums.RetCode;
import com.alibaba.fastjson.JSON;
import com.airclub.spring.SpringContext;
import lombok.Synchronized;
import org.apache.commons.collections.MapUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class AbstractSequenceService  implements SequenceService {
    Logger logger = LoggerFactory.getLogger(this.getClass());

    private Lock lock = new ReentrantLock();

    //获取IoC容器中JdbcTemplate实例
    JdbcTemplate jdbcTemplate;

    /***
     * Sequence 步长
     */
    @Value("${sequence.increment.by.default:10}")
    private Long sequenceIncrementBy;

    /***
     * sequence 暂驻内存
     * 示例：
     * {
     *     "PORTAL_USER.USER_ID_SEQ":{
     *         "currencySequence":23,
     *         "theLastSequence":33
     *     }
     * }
     */
    private Map<String, Map<String, Long>> sequenceMemoryMap = new HashMap<>();

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Autowired
    private TransactionDefinition transactionDefinition;

    @Override
    @Synchronized
    public synchronized Long getSequenceId(String sequenceName) {
        this.lock.lock();
        try {
            return nextSequence(sequenceName);
        }
        catch (Exception ex) {
            logger.error("==core==:{}", ex);
        }
        finally {
            this.lock.unlock();
        }
        return null;
    }

    protected Long nextSequence(String sequenceName) {
        Long nextSequenceValue = null;
        String seqComment = "";
        StringBuffer sqlStringBufferQuerySeq;
        StringBuffer sqlStringBufferAddSeq = null;
        int recordCount = 0;
        // sequenceValue
        Map<String, Long> sequenceValueMap;
        // 当前索引
        Long currencySequence;
        // 索引内存中保存的界值
        Long theLastSequence;

        sequenceValueMap = sequenceMemoryMap.get(sequenceName);
        if (MapUtils.isNotEmpty(sequenceValueMap)) {
            currencySequence = sequenceValueMap.get("currencySequence");
            theLastSequence = sequenceValueMap.get("theLastSequence");
            if (currencySequence < theLastSequence) {
                currencySequence += 1;
                sequenceValueMap.put("currencySequence", currencySequence);
                sequenceMemoryMap.put(sequenceName, sequenceValueMap);
                return currencySequence;
            }
        }

        jdbcTemplate = SpringContext.getBean("jdbcTemplate", JdbcTemplate.class);

        //开启事务
        TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
        try {
            // 更新tfm_sequences表的索引信息
            sqlStringBufferQuerySeq = new StringBuffer("select * from tfm_sequences where SEQUENCE_NAME = ?");
            List<Map<String, Object>> seqListMap;
            Object[] args = new Object[]{sequenceName};
            seqListMap = jdbcTemplate.queryForList(sqlStringBufferQuerySeq.toString(), args);
            if (null == seqListMap || seqListMap.isEmpty()) {
                nextSequenceValue = 1L;
                switch (sequenceName) {
                    case "PORTAL_USER.USER_ID_SEQ":
                        seqComment = "登录用户表的索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(user_id) from portal_user");
                        break;
                    case "PORTAL_ROLE.ROLE_ID_SEQ":
                        seqComment = "角色索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(role_id) from portal_role");
                        break;
                    case "PORTAL_TENANT.TENANT_ID_SEQ":
                        seqComment = "租户索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(TENANT_ID) from PORTAL_TENANT");
                        break;
                    case "SP_BRICK_CLASS.BRICK_CLASS_ID_SEQ":
                        seqComment = "砖块大类索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(BRICK_CLASS_ID) from SP_BRICK_CLASS");
                        break;
                    case "SP_BRICK_CLASS_SERIES.SERIES_ID_SEQ":
                        seqComment = "砖大类型下再分系列";
                        sqlStringBufferAddSeq = new StringBuffer("select max(SERIES_ID) from SP_BRICK_CLASS_SERIES");
                        break;
                    case "SP_BRICK_SERIES_TYPE.BRICK_TYPE_ID_SEQ":
                        seqComment = "砖型索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(BRICK_TYPE_ID) from SP_BRICK_SERIES_TYPE");
                        break;
                    case "SP_CARRIER.CARRIER_ID_SEQ":
                        seqComment = "运送人索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(CARRIER_ID) from SP_CARRIER");
                        break;
                    case "SP_MACHINE.MACHINE_ID_SEQ":
                        seqComment = "半成品点验-机器号索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(MACHINE_ID) from SP_MACHINE");
                        break;
                    case "SP_KILN_CAR.KILN_CAR_ID_SEQ":
                        seqComment = "窑车索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(KILN_CAR_ID) from SP_KILN_CAR");
                        break;
                    case "SP_CONSIGNEE.CONSIGNEE_ID_SEQ":
                        seqComment = "领料人、取货人管理索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(KILN_CAR_ID) from SP_CONSIGNEE");
                        break;
                    case "SP_TENANT_CUSTOMER.CUSTOMER_ID_SEQ":
                        seqComment = "租户的客户索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(CUSTOMER_ID) from SP_TENANT_CUSTOMER");
                        break;
                    case "SP_CHECK_OUT_RECORD.CHECK_OUT_ID_SEQ":
                        seqComment = "出库记录索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(CHECK_OUT_ID) from SP_CHECK_OUT_RECORD");
                        break;
                    case "SP_CHECK_OUT_DETAIL.DETAIL_ID_SEQ":
                        seqComment = "出库详细信息索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(DETAIL_ID) from SP_CHECK_OUT_DETAIL");
                        break;
                    case "SP_SEMI_FINISHED_CHECK.CHECK_ID_SEQ":
                        seqComment = "半成品点验索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(CHECK_ID) from SP_SEMI_FINISHED_CHECK");
                        break;
                    case "SP_ENCASTAGE_RECORD.ENCASTAGE_ID_SEQ":
                        seqComment = "装窑记录索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(ENCASTAGE_ID) from SP_ENCASTAGE_RECORD");
                        break;
                    case "SP_ENCASTAGE_DETAIL.DETAIL_ID_SEQ":
                        seqComment = "装窑详细索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(DETAIL_ID) from SP_ENCASTAGE_DETAIL");
                        break;
                    case "SP_WARM_AREA.WARM_AREA_ID_SEQ":
                        seqComment = "温区管理索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(WARM_AREA_ID) from SP_WARM_AREA");
                        break;
                    case "SP_WARM_RECORD.WARM_RECORD_ID_SEQ":
                        seqComment = "温度记录索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(WARM_RECORD_ID) from SP_WARM_RECORD");
                        break;
                    case "SP_UNLOADED_KILN_RECORD.UNLOADED_KILN_ID_SEQ":
                        seqComment = "卸窑记录索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(UNLOADED_KILN_ID) from SP_UNLOADED_KILN_RECORD");
                        break;
                    case "SP_UNLOADED_KILN_DETAIL.DETAIL_ID_SEQ":
                        seqComment = "卸窑详情索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(DETAIL_ID) from SP_UNLOADED_KILN_DETAIL");
                        break;
                    case "SP_CHECK_IN_RECORD.CHECK_IN_ID_SEQ":
                        seqComment = "入库记录索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(CHECK_IN_ID) from SP_CHECK_IN_RECORD");
                        break;
                    case "SP_ORDER.ORDER_ID_SEQ":
                        seqComment = "订单索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(ORDER_ID) from SP_ORDER");
                        break;
                    case "SP_CONTRACT.CONTRACT_ID_SEQ":
                        seqComment = "合同索引";
                        sqlStringBufferAddSeq = new StringBuffer("select max(CONTRACT_ID) from SP_CONTRACT");
                        break;
                }
                if (null != sqlStringBufferAddSeq) {
                    nextSequenceValue = jdbcTemplate.queryForObject(sqlStringBufferAddSeq.toString(), Long.class);
                    nextSequenceValue = (null == nextSequenceValue ? 0L : nextSequenceValue);
                }
                theLastSequence = nextSequenceValue + sequenceIncrementBy;
                nextSequenceValue += 1;
                sqlStringBufferAddSeq = new StringBuffer("insert into tfm_sequences(SEQUENCE_NAME, INCREMENT_BY, CURRENT_VALUE, MIN_VALUE, MAX_VALUE, COMMENTS, CYCLE)");
                sqlStringBufferAddSeq.append("values(?,?,?,?,?,?,?)");
                recordCount = jdbcTemplate.update(sqlStringBufferAddSeq.toString(), sequenceName, sequenceIncrementBy, theLastSequence, 1, 999999, seqComment, "N");
                if (recordCount == 0) {
                    logger.error("SEQ insert fail,please check code");
                    throw new BaseException(RetCode.INTERNAL_SERVER_ERROR.code, "SEQ insert fail,please check code");
                }
            }
            else if (seqListMap.size() == 1) {
                nextSequenceValue = MapUtils.getLong(seqListMap.get(0), "CURRENT_VALUE");
                Long customSequenceIncrementBy = MapUtils.getLong(seqListMap.get(0), "INCREMENT_BY");
                if (null != customSequenceIncrementBy) {
                    // 有自定义步长
                    theLastSequence = nextSequenceValue + customSequenceIncrementBy;
                }
                else {
                    // 没有自定义步长，取默认步长
                    theLastSequence = nextSequenceValue + sequenceIncrementBy;
                }
                nextSequenceValue += 1;
                logger.info("==CURRENT_VALUE=={}", nextSequenceValue);
            }
            else {
                logger.error("===tfm_sequence==根据主键查出多条数据，联系开发，问题检验，message:{}", JSON.toJSONString(seqListMap));
                throw new BaseException("根据主键查出多条数据，联系开发，问题检验," + sequenceName);
            }
            if (null == theLastSequence) {
                throw new BaseException("get the_last_sequence error, please check code");
            }
            sequenceValueMap = new HashMap();
            sequenceValueMap.put("currencySequence", nextSequenceValue);
            sequenceValueMap.put("theLastSequence", theLastSequence);
            sequenceMemoryMap.put(sequenceName, sequenceValueMap);

            sqlStringBufferQuerySeq = new StringBuffer("update tfm_sequences set CURRENT_VALUE=? where SEQUENCE_NAME=?");
            recordCount = jdbcTemplate.update(sqlStringBufferQuerySeq.toString(), theLastSequence, sequenceName);
            if (recordCount == 0) {
                logger.error("SEQ update fail,please check code");
            }
            transactionManager.commit(transactionStatus);
        }
        catch (Exception ex) {
            logger.error("===getSequence==Exception:", ex);
            transactionManager.rollback(transactionStatus);
        }
        return nextSequenceValue;
    }
}
