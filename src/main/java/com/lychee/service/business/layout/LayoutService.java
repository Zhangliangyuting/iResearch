package com.lychee.service.business.layout;

import com.lychee.dto.admin.AddCarouselDTO;
import com.lychee.dto.admin.UpdateCarouselDTO;
import com.lychee.result.Result;
import org.springframework.http.ResponseEntity;

public interface LayoutService {

    ResponseEntity<Result> getAllCarousels();

    ResponseEntity<Result> updateCarousel(UpdateCarouselDTO updateCarouselDTO);

    ResponseEntity<Result> addCarousel(AddCarouselDTO addCarouselDTO);

    ResponseEntity<Result> deleteCarousel(Long id);
}
