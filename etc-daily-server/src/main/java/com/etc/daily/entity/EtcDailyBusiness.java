package com.etc.daily.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("etc_daily_business")
public class EtcDailyBusiness implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long reportId;

    // 窗口大厅业务
    private Integer windowNewObu;

    private Integer windowRenewObu;

    private Integer windowReplaceObu;

    private Integer windowCancelObu;

    private Integer windowReissueCard;

    private Integer windowActivate;

    private Integer windowUnbind;

    private Integer windowInfoChange;

    private Integer windowRecharge;

    private Integer windowInvoice;

    private Integer windowInquiry;

    private Integer windowComplaint;

    // 后台办公业务
    private Integer backAudit;

    private Integer backDataEntry;

    private Integer backExceptionHandle;

    private Integer backRefund;

    private Integer backBlacklist;

    // 互联网线上业务
    private Integer onlineNewObu;

    private Integer onlineRenewObu;

    private Integer onlineActivate;

    private Integer onlineRecharge;

    private Integer onlineInvoice;

    private Integer onlineInquiry;

    // 现场管理业务
    private Integer sceneInspection;

    private Integer sceneEquipmentMaintain;

    private Integer sceneTroubleShoot;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
