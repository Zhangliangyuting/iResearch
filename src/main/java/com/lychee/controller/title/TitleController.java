package com.lychee.controller.title;

import com.lychee.dto.title.AddTitleDTO;
import com.lychee.dto.title.UpdateTitleDTO;
import com.lychee.result.Result;
import com.lychee.service.business.title.TitleBusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/title")
@RequiredArgsConstructor
public class TitleController {

    private final TitleBusinessService titleBusinessService;

    @PreAuthorize("hasAnyAuthority('title:list:own')")
    @GetMapping("/my")
    public ResponseEntity<Result> getMyTitles() {

        return titleBusinessService.getUserTitleList(null);
    }

    @PreAuthorize("hasAnyAuthority('title:update:own')")
    @PutMapping("/my/{titleId}")
    public ResponseEntity<Result> setMyTitle(
            @PathVariable Long titleId) {

        return titleBusinessService.setUserTitle(titleId);
    }

    @PreAuthorize("hasAnyAuthority('title:user-info:any')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<Result> getUserTitles(
            @PathVariable Long userId) {

        return titleBusinessService.getUserTitleList(userId);
    }


    @PreAuthorize("hasAnyAuthority('title:list:any')")
    @GetMapping("/list")
    public ResponseEntity<Result> getTitleListWithoutExp() {

        return titleBusinessService.getTitleListWithoutExp();
    }

    @PreAuthorize("hasAnyAuthority('title:update:any')")
    @PutMapping("/update")
    public ResponseEntity<Result> updateTitle(
            @Validated @RequestBody UpdateTitleDTO dto
    ) {

        return titleBusinessService.updateTitle(dto);
    }

    @PreAuthorize("hasAnyAuthority('title:delete:any')")
    @DeleteMapping("/{titleId}")
    public ResponseEntity<Result> deleteTitle(
            @PathVariable Long titleId) {

        return titleBusinessService.deleteTitle(titleId);
    }

    @PreAuthorize("hasAnyAuthority('title:grant:any')")
    @PutMapping("/grant/{userId}/{titleId}")
    public ResponseEntity<Result> grantTitle(
            @PathVariable Long userId,
            @PathVariable Long titleId) {

        return titleBusinessService.grantTitle(userId, titleId);
    }

    @PreAuthorize("hasAnyAuthority('title:add:any')")
    @PostMapping("/add")
    public ResponseEntity<Result> addTitle(
            @Validated @RequestBody AddTitleDTO dto
            ) {

        return titleBusinessService.addTitle(dto);
    }
}
