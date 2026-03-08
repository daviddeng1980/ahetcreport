package com.etc.daily.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ServiceCenterDTO {
    private Long id;

    @NotBlank(message = "中心编码不能为空")
    private String centerCode;

    @NotBlank(message = "中心名称不能为空")
    private String centerName;

    private String province;

    private String city;

    private String district;

    private String address;

    private String contactPerson;

    private String contactPhone;

    private Integer status;

    private Integer sortOrder;
}
