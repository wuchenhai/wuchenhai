package com.xg.sjtb.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("s_zy")
public class ZyTable {
    private String xy;
    private String zy;
    private String zrs;
    private String bdl;
    private String rl;
    private String jb;
    private String sfz;
    private String zkz;
    private String sfzys;
    private String zkzys;
    private String xf;
    private String zllq;
    private String xybd;
    private String gyrz;
    private String hkqy;
    private String rxtj;
}
    