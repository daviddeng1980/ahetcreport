package com.etc.daily.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("etc_daily_department")
public class EtcDailyDepartment implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long reportId;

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

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
