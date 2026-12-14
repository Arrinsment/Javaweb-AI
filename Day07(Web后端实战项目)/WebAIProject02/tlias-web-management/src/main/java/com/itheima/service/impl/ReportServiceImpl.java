package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.JobOption;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {


    @Autowired
    private EmpMapper empMapper;

    @Override
    public JobOption getEmpJobData() {

        //1. 调用mapper接口,获取统计数据
        List<Map<String, Object>> list = empMapper.countEmpJobData();

        //2.组装结果,并返回
        List<String> jobList = list.stream().map(dataMap -> (String)dataMap.get("pos")).toList();
        List<Long> dataList = list.stream().map(dataMap -> (Long)dataMap.get("num")).toList();

        //2.组装结果,并返回
        //2.1 先建两个空列表,准备装数据
        //List<String> jobList = new ArrayList<>();
        //List<Long> dataList = new ArrayList<>();

        //2.2 遍历查询结果:每个dataMap就是一行记录 {pos:xx, num:xx}
        //for (Map<String, Object> dataMap : list) {
        //    //取职位名:get出来是Object,强转成String再add
        //    String pos = (String) dataMap.get("pos");
        //    jobList.add(pos);
        //
        //    //取人数:同理强转成Long
        //    Long num = (Long) dataMap.get("num");
        //    dataList.add(num);
        //}

        //2.3 装进JobOption返回
        //return new JobOption(jobList, dataList);
        return new JobOption(jobList ,dataList);


    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {

        return empMapper.countEmpGenderData();
    }
}
