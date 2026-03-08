package com.etc.daily.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.etc.daily.entity.EtcDailyReport;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EtcDailyReportMapper extends BaseMapper<EtcDailyReport> {

    @Select("SELECT * FROM etc_daily_report WHERE report_date = #{date} AND center_id = #{centerId} AND deleted = 0")
    EtcDailyReport selectByDateAndCenter(@Param("date") LocalDate date, @Param("centerId") Long centerId);

    @Select("SELECT " +
            "  report_year as year, " +
            "  report_month as month, " +
            "  SUM(total_traffic) as totalTraffic, " +
            "  SUM(work_count) as totalWorkCount, " +
            "  COUNT(*) as reportCount " +
            "FROM etc_daily_report " +
            "WHERE report_year = #{year} AND status = 3 AND deleted = 0 " +
            "GROUP BY report_year, report_month")
    List<Map<String, Object>> selectMonthlyStatistics(@Param("year") Integer year);

    @Select("SELECT " +
            "  c.center_name as centerName, " +
            "  SUM(r.total_traffic) as totalTraffic, " +
            "  SUM(r.work_count) as totalWorkCount, " +
            "  COUNT(*) as reportCount " +
            "FROM etc_daily_report r " +
            "INNER JOIN etc_service_center c ON r.center_id = c.id " +
            "WHERE r.report_year = #{year} AND r.report_month = #{month} AND r.status = 3 AND r.deleted = 0 " +
            "GROUP BY r.center_id, c.center_name")
    List<Map<String, Object>> selectCenterComparison(@Param("year") Integer year, @Param("month") Integer month);
}
