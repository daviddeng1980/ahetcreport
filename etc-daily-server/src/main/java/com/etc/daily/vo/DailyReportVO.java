package com.etc.daily.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DailyReportVO {
    private Long id;
    private LocalDate reportDate;
    private Long centerId;
    private String centerName;
    private Integer reportYear;
    private Integer reportMonth;
    private Integer reportDay;

    // 人数配置
    private Integer establishmentCount;
    private Integer borrowedCount;
    private Integer actualCount;

    // 当天人数
    private Integer workCount;
    private Integer outCount;
    private Integer frontCount;
    private Integer backCount;
    private Integer stationCount;

    // 到店客流量
    private Integer morningTraffic;
    private Integer noonTraffic;
    private Integer afternoonTraffic;
    private Integer totalTraffic;

    // 状态
    private Integer status;
    private String statusName;
    private LocalDateTime submitTime;
    private String submitByName;
    private LocalDateTime auditTime;
    private String auditByName;
    private String auditRemark;

    // 备注
    private String remark;

    // 详情
    private DailyBusinessVO business;
    private DailyOutreachVO outreach;
    private DailyDepartmentVO department;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
