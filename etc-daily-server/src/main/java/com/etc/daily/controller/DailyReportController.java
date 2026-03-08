package com.etc.daily.controller;

import com.etc.daily.common.PageQuery;
import com.etc.daily.common.PageResult;
import com.etc.daily.common.Result;
import com.etc.daily.dto.AuditDTO;
import com.etc.daily.dto.DailyReportDTO;
import com.etc.daily.service.DailyReportService;
import com.etc.daily.utils.JwtUtil;
import com.etc.daily.vo.DailyReportVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/report")
@RequiredArgsConstructor
public class DailyReportController {

    private final DailyReportService reportService;
    private final JwtUtil jwtUtil;

    @GetMapping("/page")
    @PreAuthorize("hasAnyRole('admin', 'auditor', 'reporter')")
    public Result<PageResult<DailyReportVO>> getReportPage(PageQuery query,
            @RequestParam(required = false) Long centerId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) Integer status) {
        return Result.success(reportService.getReportPage(query, centerId, startDate, endDate, status));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('admin', 'auditor', 'reporter')")
    public Result<DailyReportVO> getReportById(@PathVariable Long id) {
        return Result.success(reportService.getReportById(id));
    }

    @GetMapping("/by-date")
    @PreAuthorize("hasAnyRole('admin', 'auditor', 'reporter')")
    public Result<DailyReportVO> getReportByDateAndCenter(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam Long centerId) {
        return Result.success(reportService.getReportByDateAndCenter(date, centerId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('admin', 'reporter')")
    public Result<Long> saveReport(@Valid @RequestBody DailyReportDTO reportDTO, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        return Result.success(reportService.saveReport(reportDTO, userId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('admin', 'reporter')")
    public Result<Long> updateReport(@PathVariable Long id, @Valid @RequestBody DailyReportDTO reportDTO, 
                                          HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        reportDTO.setId(id);
        return Result.success(reportService.saveReport(reportDTO, userId));
    }

    @PostMapping("/{id}/submit")
    @PreAuthorize("hasAnyRole('admin', 'reporter')")
    public Result<Void> submitReport(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        reportService.submitReport(id, userId);
        return Result.success();
    }

    @PostMapping("/audit")
    @PreAuthorize("hasAnyRole('admin', 'auditor')")
    public Result<Void> auditReport(@Valid @RequestBody AuditDTO auditDTO, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        reportService.auditReport(auditDTO, userId);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('admin', 'reporter')")
    public Result<Void> deleteReport(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getCurrentUserId(request);
        reportService.deleteReport(id, userId);
        return Result.success();
    }

    @GetMapping("/statistics/monthly")
    @PreAuthorize("hasAnyRole('admin', 'auditor')")
    public Result<List<Map<String, Object>>> getMonthlyStatistics(@RequestParam Integer year) {
        return Result.success(reportService.getMonthlyStatistics(year));
    }

    @GetMapping("/statistics/center-comparison")
    @PreAuthorize("hasAnyRole('admin', 'auditor')")
    public Result<List<Map<String, Object>>> getCenterComparison(
            @RequestParam Integer year,
            @RequestParam Integer month) {
        return Result.success(reportService.getCenterComparison(year, month));
    }

    private Long getCurrentUserId(HttpServletRequest request) {
        String token = jwtUtil.extractToken(request.getHeader(jwtUtil.getHeader()));
        return jwtUtil.getUserIdFromToken(token);
    }
}
