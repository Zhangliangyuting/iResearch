package com.lychee.controller.layout;

import com.lychee.dto.admin.AddCarouselDTO;
import com.lychee.dto.admin.UpdateCarouselDTO;
import com.lychee.result.Result;
import com.lychee.service.business.layout.LayoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/layout")
@RequiredArgsConstructor
public class LayoutController {

    private final LayoutService layoutService;

    @GetMapping
    public ResponseEntity<Result> getCarousel(){

        return layoutService.getAllCarousels();
    }

    @PreAuthorize("hasAnyAuthority('carousel:update:any')")
    @PutMapping("/carousel")
    public ResponseEntity<Result> updateCarousel(
            @Validated @RequestBody UpdateCarouselDTO updateCarouselDTO
            ){

        return layoutService.updateCarousel(updateCarouselDTO);
    }

    @PreAuthorize("hasAnyAuthority('carousel:add:any')")
    @PostMapping("/carousel")
    public ResponseEntity<Result> addCarousel(
            @Validated @RequestBody AddCarouselDTO addCarouselDTO
    ){

        return layoutService.addCarousel(addCarouselDTO);
    }

    @PreAuthorize("hasAnyAuthority('carousel:delete:any')")
    @DeleteMapping("/carousel/{id}")
    public ResponseEntity<Result> deleteCarousel(
            @PathVariable(value = "id") Long id
    ){

        return layoutService.deleteCarousel(id);
    }
}
