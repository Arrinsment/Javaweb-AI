package com.itheima.service;

import com.itheima.pojo.JobOption;
import com.itheima.pojo.StudentCount;
import com.itheima.pojo.StudentDegreeData;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /**
     * 统计职位人数
     * @return
     */
    JobOption getEmpJobData();


    /**
     * 统计员工性别人数
     * @return
     */
    List<Map<String, Object>> getEmpGenderData();

    /**
     * 统计班级人数
     * @return
     */
    StudentCount getstudentCountData();


    /**统计学生学员学历统计
     *
     * @return
     */
    StudentDegreeData[] getstudentDegreeData();
}
