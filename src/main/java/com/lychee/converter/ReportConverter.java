package com.lychee.converter;

import com.lychee.domain.report.Report;
import com.lychee.dto.report.ReportDTO;
import com.lychee.enums.StatusEnum;

import java.util.Date;

public class ReportConverter {

    public static Report toReport(ReportDTO reportDTO) {
        if (reportDTO == null) {
            return null;
        }

        Report report = new Report();
        report.setTargetType(reportDTO.getTargetType());
        report.setTargetId(reportDTO.getTargetId());
        report.setReason(reportDTO.getReason());
        report.setStatus(StatusEnum.PENDING);
        report.setCreateTime(new Date());
        return report;
    }
}
