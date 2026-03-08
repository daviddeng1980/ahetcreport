package com.etc.daily.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AuditDTO {
    @NotNull(message = "日报ID不能为空")
    private Long reportId;

    @NotNull(message = "审核结果不能为空")
    private Boolean approved;

    private String remark;
}
