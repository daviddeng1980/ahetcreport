package com.etc.daily.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("etc_daily_outreach")
public class EtcDailyOutreach implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long reportId;

    // 上门安装
    private Integer doorInstallCount;

    private Integer doorInstallObu;

    private Integer doorInstallUser;

    // ETC推广活动
    private Integer etcActivityCount;

    private Integer etcActivityParticipant;

    private Integer etcActivityNewObu;

    // 招生推广
    private Integer recruitVisitCount;

    private Integer recruitPotentialUser;

    private Integer recruitActualUser;

    // 客户拜访
    private Integer customerVisitCount;

    private Integer customerVisitUnit;

    private Integer customerCooperationCount;

    // 银行合作
    private Integer bankVisitCount;

    private Integer bankCooperationCount;

    private Integer bankBusinessVolume;

    // 高速路口推广
    private Integer highwayPromoCount;

    private Integer highwayNewObu;

    // 停车场推广
    private Integer parkingPromoCount;

    private Integer parkingCooperationCount;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
