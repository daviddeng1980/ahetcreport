package com.etc.daily.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.etc.daily.entity.EtcDailyDepartment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EtcDailyDepartmentMapper extends BaseMapper<EtcDailyDepartment> {

    @Select("SELECT * FROM etc_daily_department WHERE report_id = #{reportId}")
    EtcDailyDepartment selectByReportId(@Param("reportId") Long reportId);
}
