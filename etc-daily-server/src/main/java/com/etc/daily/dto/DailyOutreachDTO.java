package com.etc.daily.dto;

import lombok.Data;

@Data
public class DailyOutreachDTO {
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
}
