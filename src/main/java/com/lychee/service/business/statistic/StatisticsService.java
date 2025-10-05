package com.lychee.service.business.statistic;

import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;


public interface StatisticsService {

    ResponseEntity<Result> getDashboardStats();

    ResponseEntity<Result> getLast7DaysActivity();

    ResponseEntity<Result> getMonthlyRegistrationAndActiveStats();

}
