package com.xg.sjtb.service;

import com.xg.sjtb.entity.RListTable;
import com.xg.sjtb.entity.SydTable;
import com.xg.sjtb.entity.XyTable;
import com.xg.sjtb.entity.ZyTable;
import com.xg.sjtb.mapper.RListMapper;
import com.xg.sjtb.mapper.SydMapper;
import com.xg.sjtb.mapper.XyMapper;
import com.xg.sjtb.mapper.ZyMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class TableDataService {

    @Resource
    private SydMapper sydMapper;

    @Resource
    private XyMapper xyMapper;

    @Resource
    private ZyMapper zyMapper;

    @Resource
    private RListMapper rListMapper;

    /**
     * 获取表1的数据列表
     */
    public List<SydTable> getSydTableList() {
        return sydMapper.selectList(null);
    }

    /**
     * 获取表2的数据列表
     */
    public List<XyTable> getXyTableList() {
        return xyMapper.selectList(null);
    }

    /**
     * 获取表3的数据列表
     */
    public List<ZyTable> getZyTableList() {
        return zyMapper.selectList(null);
    }

    /**
     * 获取表4的数据列表
     */
    public List<RListTable> getRListTableList() {
        return rListMapper.selectList(null);
    }
}
