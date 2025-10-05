package com.lychee.service.business.layout.impl;

import com.lychee.converter.CarouselConverter;
import com.lychee.dto.admin.AddCarouselDTO;
import com.lychee.dto.admin.UpdateCarouselDTO;
import com.lychee.result.Result;
import com.lychee.result.ResultResponse;
import com.lychee.service.business.layout.LayoutService;
import com.lychee.service.data.layout.CarouselService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LayoutServiceImpl implements LayoutService {

    private final CarouselService carouselService;

    @Override
    public ResponseEntity<Result> getAllCarousels() {

        return ResultResponse.success(carouselService.getAllCarousels());
    }

    @Override
    public ResponseEntity<Result> updateCarousel(UpdateCarouselDTO updateCarouselDTO) {

        carouselService.updateCarousel(CarouselConverter.toCarousel(updateCarouselDTO));
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> addCarousel(AddCarouselDTO addCarouselDTO) {

        carouselService.addCarousel(CarouselConverter.toCarousel(addCarouselDTO));
        return ResultResponse.success(null);
    }

    @Override
    public ResponseEntity<Result> deleteCarousel(Long id) {

        carouselService.deleteCarousel(id);
        return ResultResponse.success(null);
    }
}
