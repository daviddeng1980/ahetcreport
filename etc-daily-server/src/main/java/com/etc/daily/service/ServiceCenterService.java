package com.etc.daily.service;

import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.dto.ServiceCenterDTO;
import com.etc.daily.vo.ServiceCenterVO;

import java.util.List;

public interface ServiceCenterService {
    PageResult<ServiceCenterVO> getCenterPage(PageQuery query, String keyword, String city);
    List<ServiceCenterVO> getCenterList(String city);
    ServiceCenterVO getCenterById(Long id);
    void createCenter(ServiceCenterDTO centerDTO);
    void updateCenter(ServiceCenterDTO centerDTO);
    void deleteCenter(Long id);
    void updateStatus(Long id, Integer status);
}
