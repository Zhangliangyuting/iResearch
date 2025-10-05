package com.lychee.service.business.title;

import com.lychee.dto.title.AddTitleDTO;
import com.lychee.dto.title.UpdateTitleDTO;
import com.lychee.enums.EntityTypeEnum;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface TitleBusinessService {
    void addExp(Long userId, int value, String reason, EntityTypeEnum relatedType, Long relatedId);
    void subtractExp(Long userId, int value, String reason, EntityTypeEnum relatedType, Long relatedId);
    void refreshUserExpTitle(Long userId);
    ResponseEntity<Result> getUserTitleList(Long userId);
    ResponseEntity<Result> getTitleListWithoutExp();
    ResponseEntity<Result> setUserTitle(Long titleId);

    ResponseEntity<Result> updateTitle(UpdateTitleDTO updateTitleDTO);
    ResponseEntity<Result> deleteTitle(Long titleId);
    ResponseEntity<Result> grantTitle(Long userId, Long titleId);
    ResponseEntity<Result> addTitle(AddTitleDTO addTitleDTO);
}
