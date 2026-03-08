package com.etc.daily.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.etc.daily.entity.EtcDailyOutreach;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EtcDailyOutreachMapper extends BaseMapper<EtcDailyOutreach> {

    @Select("SELECT * FROM etc_daily_outreach WHERE report_id = #{reportId}")
    EtcDailyOutreach selectByReportId(@Param("reportId") Long reportId);
}
