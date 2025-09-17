package com.xg.sjtb.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("s_rlist")
public class RListTable {
//    @TableId(type = IdType.AUTO)
//    private Long id;
    private String xm;
    private String zy;
    private String xb;
}
    