package com.lychee.service.business.report.impl;

import com.lychee.converter.ReportConverter;
import com.lychee.domain.report.Report;
import com.lychee.dto.report.HandleReportDTO;
import com.lychee.dto.report.ReportDTO;
import com.lychee.enums.ResultCodeEnum;
import com.lychee.enums.StatusEnum;
import com.lychee.exception.BusinessException;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.builder.VOBuilder;
import com.lychee.service.business.report.ReportBusinessService;
import com.lychee.service.data.report.ReportService;
import com.lychee.service.handler.EventHandler;
import com.lychee.util.security.SecurityUtils;
import com.lychee.vo.report.ReportListVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReportBusinessServiceImpl implements ReportBusinessService {

    private final ReportService reportService;
    private final VOBuilder voBuilder;
    private final EventHandler eventHandler;

    @Override
    public ResponseEntity<Result> submitReport(ReportDTO dto) {
        Long curUserId = SecurityUtils.mustGetLoginUserId();
        Report rep = ReportConverter.toReport(dto);
        rep.setReporterId(curUserId);
        reportService.addReport(rep);
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> getAllReport(Integer currentPage, Integer pageSize, StatusEnum status) {

        ReportListVO reportListVO = new ReportListVO();
        reportListVO.setCurrentPage(currentPage);
        reportListVO.setPageSize(pageSize);
        reportListVO.setTotalRows(reportService.countAllReports(status));
        reportListVO.setReports(
                voBuilder.assembleReportInfoVOList(reportService.getAllReports(currentPage, pageSize, status))
        );
//        System.out.println("reportListVO = " + reportListVO.getReports());
        return ResultResponse.success(reportListVO);
    }

    @Override
    public ResponseEntity<Result> handleReport(HandleReportDTO dto) {

        Report rep = reportService.getReportById(dto.getId());
        if (rep == null)
            throw new BusinessException(ResultCodeEnum.REPORT_NOT_FOUND);
        rep.setHandleNote(dto.getHandleNote());
        if (dto.getIsApproved())
            rep.setStatus(StatusEnum.APPROVED);
        else
            rep.setStatus(StatusEnum.REJECTED);

        reportService.updateReport(rep);
        // TODO: 发送系统通知给指定用户
        eventHandler.notifyHandleReport(rep.getReporterId(), rep);
        return ResultResponse.success(null);
    }

}
