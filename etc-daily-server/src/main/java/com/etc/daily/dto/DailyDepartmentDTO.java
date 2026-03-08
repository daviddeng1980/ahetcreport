package com.etc.daily.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DailyDepartmentDTO {
    // 客服部
    private Integer serviceHotlineCount;
    private Integer serviceOnlineCount;
    private Integer serviceComplaintHandle;
    private BigDecimal serviceSatisfactionRate;

    // 技术部
    private Integer techSystemMaintain;
    private Integer techBugFix;
    private Integer techUpgradeDeploy;
    private Integer techSupportCount;

    // 运营部
    private Integer operationDataReport;
    private Integer operationActivityPlan;
    private Integer operationPromotionExec;
    private Integer operationAnalysisReport;

    // 财务部
    private Integer financeBillCount;
    private Integer financeReconcileCount;
    private BigDecimal financeSettlementAmount;
    private Integer financeInvoiceCount;

    // 市场部
    private Integer marketSurveyCount;
    private Integer marketPromoMaterial;
    private Integer marketChannelExpand;
    private Integer marketBrandActivity;
}
