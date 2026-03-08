package com.etc.daily.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.dto.AuditDTO;
import com.etc.daily.dto.DailyReportDTO;
import com.etc.daily.dto.DailyBusinessDTO;
import com.etc.daily.dto.DailyOutreachDTO;
import com.etc.daily.dto.DailyDepartmentDTO;
import com.etc.daily.entity.*;
import com.etc.daily.exception.BusinessException;
import com.etc.daily.mapper.*;
import com.etc.daily.service.DailyReportService;
import com.etc.daily.vo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DailyReportServiceImpl implements DailyReportService {

    private final EtcDailyReportMapper reportMapper;
    private final EtcDailyBusinessMapper businessMapper;
    private final EtcDailyOutreachMapper outreachMapper;
    private final EtcDailyDepartmentMapper departmentMapper;
    private final EtcServiceCenterMapper centerMapper;
    private final SysUserMapper userMapper;

    @Override
    public PageResult<DailyReportVO> getReportPage(PageQuery query, Long centerId, LocalDate startDate, 
                                                    LocalDate endDate, Integer status) {
        Page<EtcDailyReport> page = new Page<>(query.getCurrent(), query.getSize());
        
        LambdaQueryWrapper<EtcDailyReport> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EtcDailyReport::getDeleted, 0);
        
        if (centerId != null) {
            wrapper.eq(EtcDailyReport::getCenterId, centerId);
        }
        
        if (startDate != null) {
            wrapper.ge(EtcDailyReport::getReportDate, startDate);
        }
        
        if (endDate != null) {
            wrapper.le(EtcDailyReport::getReportDate, endDate);
        }
        
        if (status != null) {
            wrapper.eq(EtcDailyReport::getStatus, status);
        }
        
        wrapper.orderByDesc(EtcDailyReport::getReportDate);
        
        Page<EtcDailyReport> reportPage = reportMapper.selectPage(page, wrapper);
        
        List<DailyReportVO> records = reportPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        
        return PageResult.of(reportPage.getTotal(), query.getCurrent(), query.getSize(), records);
    }

    @Override
    public DailyReportVO getReportById(Long id) {
        EtcDailyReport report = reportMapper.selectById(id);
        if (report == null || report.getDeleted() == 1) {
            throw new BusinessException("日报不存在");
        }
        return convertToVOWithDetail(report);
    }

    @Override
    public DailyReportVO getReportByDateAndCenter(LocalDate date, Long centerId) {
        EtcDailyReport report = reportMapper.selectByDateAndCenter(date, centerId);
        if (report == null) {
            return null;
        }
        return convertToVOWithDetail(report);
    }

    @Override
    @Transactional
    public Long saveReport(DailyReportDTO reportDTO, Long userId) {
        // 检查是否已存在
        EtcDailyReport existReport = reportMapper.selectByDateAndCenter(
            reportDTO.getReportDate(), reportDTO.getCenterId());
        
        EtcDailyReport report;
        if (existReport != null) {
            // 更新
            if (existReport.getStatus() != 0 && existReport.getStatus() != 4) {
                throw new BusinessException("当前状态不允许编辑");
            }
            report = existReport;
            BeanUtils.copyProperties(reportDTO, report, "id", "createTime", "createBy");
        } else {
            // 新增
            report = new EtcDailyReport();
            BeanUtils.copyProperties(reportDTO, report);
            report.setReportYear(reportDTO.getReportDate().getYear());
            report.setReportMonth(reportDTO.getReportDate().getMonthValue());
            report.setReportDay(reportDTO.getReportDate().getDayOfMonth());
            report.setStatus(0); // 草稿
            report.setCreateBy(userId);
        }
        
        // 计算总客流量
        report.setTotalTraffic(
            (report.getMorningTraffic() != null ? report.getMorningTraffic() : 0) +
            (report.getNoonTraffic() != null ? report.getNoonTraffic() : 0) +
            (report.getAfternoonTraffic() != null ? report.getAfternoonTraffic() : 0)
        );
        
        report.setUpdateBy(userId);
        
        if (report.getId() != null) {
            reportMapper.updateById(report);
        } else {
            reportMapper.insert(report);
        }
        
        // 保存业务数据
        saveBusinessData(report.getId(), reportDTO.getBusiness());
        saveOutreachData(report.getId(), reportDTO.getOutreach());
        saveDepartmentData(report.getId(), reportDTO.getDepartment());
        
        return report.getId();
    }

    @Override
    @Transactional
    public void submitReport(Long reportId, Long userId) {
        EtcDailyReport report = reportMapper.selectById(reportId);
        if (report == null || report.getDeleted() == 1) {
            throw new BusinessException("日报不存在");
        }
        
        if (report.getStatus() != 0 && report.getStatus() != 4) {
            throw new BusinessException("当前状态不允许提交");
        }
        
        report.setStatus(1); // 已提交
        report.setSubmitTime(LocalDateTime.now());
        report.setSubmitBy(userId);
        report.setUpdateBy(userId);
        
        reportMapper.updateById(report);
    }

    @Override
    @Transactional
    public void auditReport(AuditDTO auditDTO, Long userId) {
        EtcDailyReport report = reportMapper.selectById(auditDTO.getReportId());
        if (report == null || report.getDeleted() == 1) {
            throw new BusinessException("日报不存在");
        }
        
        if (report.getStatus() != 1 && report.getStatus() != 2) {
            throw new BusinessException("当前状态不允许审核");
        }
        
        if (auditDTO.getApproved()) {
            report.setStatus(3); // 已通过
        } else {
            report.setStatus(4); // 已驳回
        }
        
        report.setAuditTime(LocalDateTime.now());
        report.setAuditBy(userId);
        report.setAuditRemark(auditDTO.getRemark());
        report.setUpdateBy(userId);
        
        reportMapper.updateById(report);
    }

    @Override
    @Transactional
    public void deleteReport(Long id, Long userId) {
        EtcDailyReport report = reportMapper.selectById(id);
        if (report == null || report.getDeleted() == 1) {
            throw new BusinessException("日报不存在");
        }
        
        if (report.getStatus() == 3) {
            throw new BusinessException("已通过的日报不能删除");
        }
        
        reportMapper.deleteById(id);
        
        // 删除关联数据
        businessMapper.delete(
            new LambdaQueryWrapper<EtcDailyBusiness>()
                .eq(EtcDailyBusiness::getReportId, id)
        );
        outreachMapper.delete(
            new LambdaQueryWrapper<EtcDailyOutreach>()
                .eq(EtcDailyOutreach::getReportId, id)
        );
        departmentMapper.delete(
            new LambdaQueryWrapper<EtcDailyDepartment>()
                .eq(EtcDailyDepartment::getReportId, id)
        );
    }

    @Override
    public List<Map<String, Object>> getMonthlyStatistics(Integer year) {
        return reportMapper.selectMonthlyStatistics(year);
    }

    @Override
    public List<Map<String, Object>> getCenterComparison(Integer year, Integer month) {
        return reportMapper.selectCenterComparison(year, month);
    }

    private void saveBusinessData(Long reportId, DailyBusinessDTO businessDTO) {
        if (businessDTO == null) return;
        
        EtcDailyBusiness business = businessMapper.selectByReportId(reportId);
        if (business == null) {
            business = new EtcDailyBusiness();
            business.setReportId(reportId);
            BeanUtils.copyProperties(businessDTO, business);
            businessMapper.insert(business);
        } else {
            BeanUtils.copyProperties(businessDTO, business);
            businessMapper.updateById(business);
        }
    }

    private void saveOutreachData(Long reportId, DailyOutreachDTO outreachDTO) {
        if (outreachDTO == null) return;
        
        EtcDailyOutreach outreach = outreachMapper.selectByReportId(reportId);
        if (outreach == null) {
            outreach = new EtcDailyOutreach();
            outreach.setReportId(reportId);
            BeanUtils.copyProperties(outreachDTO, outreach);
            outreachMapper.insert(outreach);
        } else {
            BeanUtils.copyProperties(outreachDTO, outreach);
            outreachMapper.updateById(outreach);
        }
    }

    private void saveDepartmentData(Long reportId, DailyDepartmentDTO departmentDTO) {
        if (departmentDTO == null) return;
        
        EtcDailyDepartment department = departmentMapper.selectByReportId(reportId);
        if (department == null) {
            department = new EtcDailyDepartment();
            department.setReportId(reportId);
            BeanUtils.copyProperties(departmentDTO, department);
            departmentMapper.insert(department);
        } else {
            BeanUtils.copyProperties(departmentDTO, department);
            departmentMapper.updateById(department);
        }
    }

    private DailyReportVO convertToVO(EtcDailyReport report) {
        DailyReportVO vo = new DailyReportVO();
        BeanUtils.copyProperties(report, vo);
        
        // 设置状态名称
        vo.setStatusName(getStatusName(report.getStatus()));
        
        // 设置客服中心名称
        EtcServiceCenter center = centerMapper.selectById(report.getCenterId());
        if (center != null) {
            vo.setCenterName(center.getCenterName());
        }
        
        // 设置提交人、审核人名称
        if (report.getSubmitBy() != null) {
            SysUser submitUser = userMapper.selectById(report.getSubmitBy());
            if (submitUser != null) {
                vo.setSubmitByName(submitUser.getRealName());
            }
        }
        
        if (report.getAuditBy() != null) {
            SysUser auditUser = userMapper.selectById(report.getAuditBy());
            if (auditUser != null) {
                vo.setAuditByName(auditUser.getRealName());
            }
        }
        
        return vo;
    }

    private DailyReportVO convertToVOWithDetail(EtcDailyReport report) {
        DailyReportVO vo = convertToVO(report);
        
        // 加载详情
        EtcDailyBusiness business = businessMapper.selectByReportId(report.getId());
        if (business != null) {
            DailyBusinessVO businessVO = new DailyBusinessVO();
            BeanUtils.copyProperties(business, businessVO);
            vo.setBusiness(businessVO);
        }
        
        EtcDailyOutreach outreach = outreachMapper.selectByReportId(report.getId());
        if (outreach != null) {
            DailyOutreachVO outreachVO = new DailyOutreachVO();
            BeanUtils.copyProperties(outreach, outreachVO);
            vo.setOutreach(outreachVO);
        }
        
        EtcDailyDepartment department = departmentMapper.selectByReportId(report.getId());
        if (department != null) {
            DailyDepartmentVO departmentVO = new DailyDepartmentVO();
            BeanUtils.copyProperties(department, departmentVO);
            vo.setDepartment(departmentVO);
        }
        
        return vo;
    }

    private String getStatusName(Integer status) {
        if (status == null) return "未知";
        switch (status) {
            case 0: return "草稿";
            case 1: return "已提交";
            case 2: return "审核中";
            case 3: return "已通过";
            case 4: return "已驳回";
            default: return "未知";
        }
    }
}
