package com.lychee.service.business.report;

import com.lychee.dto.report.HandleReportDTO;
import com.lychee.dto.report.ReportDTO;
import com.lychee.enums.StatusEnum;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface ReportBusinessService {

    ResponseEntity<Result> submitReport(ReportDTO dto);

    ResponseEntity<Result> getAllReport(Integer currentPage, Integer pageSize, StatusEnum status);

    ResponseEntity<Result> handleReport(HandleReportDTO dto);
}
