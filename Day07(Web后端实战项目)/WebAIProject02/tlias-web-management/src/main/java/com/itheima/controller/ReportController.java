package com.itheima.controller;

import com.itheima.pojo.JobOption;
import com.itheima.pojo.Result;
import com.itheima.pojo.StudentCount;
import com.itheima.pojo.StudentDegreeData;
import com.itheima.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {
    @Autowired
    private ReportService reportService;

        /**
         * 统计员工职位人数
         */
        @GetMapping("/empJobData")
        public Result getEmpJobData(){
            log.info("统计员工职位人数");
         JobOption jobOption= reportService.getEmpJobData();
         return  Result.success(jobOption);
        }


      /**
       * 统计员工性别人数
       * @return
       */
    @GetMapping("/empGenderData")
        public Result getEmpGenderData(){
         List<Map<String,Object>> genderlist= reportService.getEmpGenderData();
         return  Result.success(genderlist);
        }


     /**
      *统计班级人数
      * 请求路径：/report/studentCountData
      * 请求方式：GET
      */
    @GetMapping("/studentCountData")
     public Result getstudentCountData(){
       StudentCount studentCount= reportService.getstudentCountData();
       return Result.success(studentCount);
    }


    /**
     * 学员学历统计
     * /report/studentDegreeData
     */
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){

            StudentDegreeData[]studentDegreeData= reportService.getstudentDegreeData();

            return Result.success(studentDegreeData);
    }


}
