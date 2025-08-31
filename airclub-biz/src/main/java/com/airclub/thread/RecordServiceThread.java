package com.airclub.thread;

import com.airclub.model.PortalServiceRecordDTO;
import com.airclub.service.PortalServiceRecordService;
import com.airclub.spring.SpringContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/***
 * Author:liminzhi
 * E-mail:
 * Date:2022/3/20 下午9:27
 * Description:
 ***/
public class RecordServiceThread extends Thread {
    Map addObjectsMap = new ConcurrentHashMap<>();
    Logger logger = LoggerFactory.getLogger(RecordServiceThread.class);

    private PortalServiceRecordService portalServiceRecordService = SpringContext.getApplicationContext().getBean(PortalServiceRecordService.class);

    PortalServiceRecordDTO portalServiceRecordDTO;

    public RecordServiceThread(PortalServiceRecordDTO portalServiceRecordDTO) {
        addObjectsMap.put(portalServiceRecordDTO.hashCode(), portalServiceRecordDTO);
        this.portalServiceRecordDTO = portalServiceRecordDTO;

    }

    public void run() {
        try {
            portalServiceRecordService.addEntity(portalServiceRecordDTO);
            addObjectsMap.remove(portalServiceRecordDTO.hashCode());
        }
        catch (Exception exception) {
            logger.error("===========addEntity=====Exception:", exception);
        }
    }
}
