package com.lychee.service.data.statistic;

import com.lychee.domain.statistic.UserActivityStats;
import com.lychee.vo.statistics.MonthlyUserStatsVO;

import java.time.LocalDate;
import java.util.List;

public interface UserActivityStatsService {
    void recordDailyActive();
    void recordMonthlyActive();
    List<UserActivityStats> getRecentDailyStats(int days);
    Integer selectActiveCountByDate(LocalDate date);
    List<MonthlyUserStatsVO> getMonthlyActiveStats();

}