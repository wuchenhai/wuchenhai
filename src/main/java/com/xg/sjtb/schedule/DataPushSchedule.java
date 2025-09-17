package com.xg.sjtb.schedule;

import com.xg.sjtb.config.ScheduledConfig;
import com.xg.sjtb.dto.PushDataDTO;
import com.xg.sjtb.service.TableDataService;
import com.xg.sjtb.service.ThirdPartyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class DataPushSchedule {
    private static final Logger logger = LoggerFactory.getLogger(DataPushSchedule.class);

    @Resource
    private ScheduledConfig scheduledConfig;

    @Resource
    private TableDataService tableDataService;

    @Resource
    private ThirdPartyService thirdPartyService;

    /**
     * 定时推送数据到第三方接口
     */
    @Scheduled(cron = "${scheduled.cron}")
    public void pushDataToThirdParty() {
        // 判断是否启用定时任务
        if (!scheduledConfig.isEnabled()) {
            logger.info("定时任务已禁用，不执行数据推送");
            return;
        }

        try {
            logger.info("开始执行定时数据推送任务");

            // 查询四个表的数据
            PushDataDTO pushData = new PushDataDTO();
            pushData.setSydTableList(tableDataService.getSydTableList());
            pushData.setXyTableList(tableDataService.getXyTableList());
            pushData.setZyTableList(tableDataService.getZyTableList());
            pushData.setRListTableList(tableDataService.getRListTableList());
            pushData.setTimestamp(System.currentTimeMillis());

            // 推送数据到第三方接口
            boolean result = thirdPartyService.pushDataToThirdParty(pushData);

            if (result) {
                logger.info("定时数据推送任务执行成功");
            } else {
                logger.error("定时数据推送任务执行失败");
            }
        } catch (Exception e) {
            logger.error("定时数据推送任务执行过程中发生异常", e);
        }
    }
}
