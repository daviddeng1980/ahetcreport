package com.etc.daily.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ServiceCenterVO {
    private Long id;
    private String centerCode;
    private String centerName;
    private String province;
    private String city;
    private String district;
    private String address;
    private String contactPerson;
    private String contactPhone;
    private Integer status;
    private Integer sortOrder;
    private LocalDateTime createTime;
}
