package com.etc.daily.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.etc.daily.entity.EtcDailyBusiness;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EtcDailyBusinessMapper extends BaseMapper<EtcDailyBusiness> {

    @Select("SELECT * FROM etc_daily_business WHERE report_id = #{reportId}")
    EtcDailyBusiness selectByReportId(@Param("reportId") Long reportId);
}
