package com.etc.daily.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DailyReportDTO {
    private Long id;

    @NotNull(message = "填报日期不能为空")
    private LocalDate reportDate;

    @NotNull(message = "客服中心不能为空")
    private Long centerId;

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

    // 店内业务工作量
    private DailyBusinessDTO business;

    // 外拓业务工作
    private DailyOutreachDTO outreach;

    // 公司各部门业务工作量
    private DailyDepartmentDTO department;

    // 备注
    private String remark;
}
