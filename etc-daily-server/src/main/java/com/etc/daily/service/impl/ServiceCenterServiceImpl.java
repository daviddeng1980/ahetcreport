package com.etc.daily.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.dto.ServiceCenterDTO;
import com.etc.daily.entity.EtcServiceCenter;
import com.etc.daily.exception.BusinessException;
import com.etc.daily.mapper.EtcServiceCenterMapper;
import com.etc.daily.service.ServiceCenterService;
import com.etc.daily.vo.ServiceCenterVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceCenterServiceImpl implements ServiceCenterService {

    private final EtcServiceCenterMapper centerMapper;

    @Override
    public PageResult<ServiceCenterVO> getCenterPage(PageQuery query, String keyword, String city) {
        Page<EtcServiceCenter> page = new Page<>(query.getCurrent(), query.getSize());
        
        LambdaQueryWrapper<EtcServiceCenter> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EtcServiceCenter::getDeleted, 0);
        
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(EtcServiceCenter::getCenterCode, keyword)
                    .or()
                    .like(EtcServiceCenter::getCenterName, keyword));
        }
        
        if (city != null && !city.isEmpty()) {
            wrapper.eq(EtcServiceCenter::getCity, city);
        }
        
        wrapper.orderByAsc(EtcServiceCenter::getSortOrder);
        
        Page<EtcServiceCenter> centerPage = centerMapper.selectPage(page, wrapper);
        
        List<ServiceCenterVO> records = centerPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of(centerPage.getTotal(), query.getCurrent(), query.getSize(), records);
    }

    @Override
    public List<ServiceCenterVO> getCenterList(String city) {
        LambdaQueryWrapper<EtcServiceCenter> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EtcServiceCenter::getDeleted, 0)
               .eq(EtcServiceCenter::getStatus, 1);
        
        if (city != null && !city.isEmpty()) {
            wrapper.eq(EtcServiceCenter::getCity, city);
        }
        
        wrapper.orderByAsc(EtcServiceCenter::getSortOrder);
        
        return centerMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public ServiceCenterVO getCenterById(Long id) {
        EtcServiceCenter center = centerMapper.selectById(id);
        if (center == null || center.getDeleted() == 1) {
            throw new BusinessException("客服中心不存在");
        }
        return convertToVO(center);
    }

    @Override
    public void createCenter(ServiceCenterDTO centerDTO) {
        // 检查编码是否已存在
        EtcServiceCenter existCenter = centerMapper.selectOne(
            new LambdaQueryWrapper<EtcServiceCenter>()
                .eq(EtcServiceCenter::getCenterCode, centerDTO.getCenterCode())
                .eq(EtcServiceCenter::getDeleted, 0)
        );
        
        if (existCenter != null) {
            throw new BusinessException("中心编码已存在");
        }
        
        EtcServiceCenter center = new EtcServiceCenter();
        BeanUtils.copyProperties(centerDTO, center);
        
        if (center.getStatus() == null) {
            center.setStatus(1);
        }
        if (center.getSortOrder() == null) {
            center.setSortOrder(0);
        }
        
        centerMapper.insert(center);
    }

    @Override
    public void updateCenter(ServiceCenterDTO centerDTO) {
        EtcServiceCenter center = centerMapper.selectById(centerDTO.getId());
        if (center == null || center.getDeleted() == 1) {
            throw new BusinessException("客服中心不存在");
        }
        
        // 检查编码是否被其他中心使用
        EtcServiceCenter existCenter = centerMapper.selectOne(
            new LambdaQueryWrapper<EtcServiceCenter>()
                .eq(EtcServiceCenter::getCenterCode, centerDTO.getCenterCode())
                .ne(EtcServiceCenter::getId, centerDTO.getId())
                .eq(EtcServiceCenter::getDeleted, 0)
        );
        
        if (existCenter != null) {
            throw new BusinessException("中心编码已存在");
        }
        
        BeanUtils.copyProperties(centerDTO, center);
        centerMapper.updateById(center);
    }

    @Override
    public void deleteCenter(Long id) {
        EtcServiceCenter center = centerMapper.selectById(id);
        if (center == null || center.getDeleted() == 1) {
            throw new BusinessException("客服中心不存在");
        }
        
        centerMapper.deleteById(id);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        EtcServiceCenter center = centerMapper.selectById(id);
        if (center == null || center.getDeleted() == 1) {
            throw new BusinessException("客服中心不存在");
        }
        
        center.setStatus(status);
        centerMapper.updateById(center);
    }

    private ServiceCenterVO convertToVO(EtcServiceCenter center) {
        ServiceCenterVO vo = new ServiceCenterVO();
        BeanUtils.copyProperties(center, vo);
        return vo;
    }
}
