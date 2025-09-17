package com.xg.sjtb.dto;

import com.xg.sjtb.entity.RListTable;
import com.xg.sjtb.entity.SydTable;
import com.xg.sjtb.entity.XyTable;
import com.xg.sjtb.entity.ZyTable;
import lombok.Data;

import java.util.List;

@Data
public class PushDataDTO {
    private List<SydTable> sydTableList;
    private List<XyTable> xyTableList;
    private List<ZyTable> zyTableList;
    private List<RListTable> rListTableList;
    private long timestamp; // 数据推送时间戳
}
