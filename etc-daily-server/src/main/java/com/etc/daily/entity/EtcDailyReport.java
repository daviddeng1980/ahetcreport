package com.etc.daily.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("etc_daily_report")
public class EtcDailyReport implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private LocalDate reportDate;

    private Long centerId;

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

    private LocalDateTime submitTime;

    private Long submitBy;

    private LocalDateTime auditTime;

    private Long auditBy;

    private String auditRemark;

    // 备注
    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(fill = FieldFill.INSERT)
    private Long createBy;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Long updateBy;

    @TableLogic
    private Integer deleted;
}
