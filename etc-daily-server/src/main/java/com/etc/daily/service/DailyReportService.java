package com.etc.daily.service;

import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.dto.AuditDTO;
import com.etc.daily.dto.DailyReportDTO;
import com.etc.daily.vo.DailyReportVO;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface DailyReportService {
    PageResult<DailyReportVO> getReportPage(PageQuery query, Long centerId, LocalDate startDate, LocalDate endDate, Integer status);
    DailyReportVO getReportById(Long id);
    DailyReportVO getReportByDateAndCenter(LocalDate date, Long centerId);
    Long saveReport(DailyReportDTO reportDTO, Long userId);
    void submitReport(Long reportId, Long userId);
    void auditReport(AuditDTO auditDTO, Long userId);
    void deleteReport(Long id, Long userId);
    List<Map<String, Object>> getMonthlyStatistics(Integer year);
    List<Map<String, Object>> getCenterComparison(Integer year, Integer month);
}
