package com.lychee.converter;

import com.lychee.domain.layout.Carousel;
import com.lychee.dto.admin.AddCarouselDTO;
import com.lychee.dto.admin.UpdateCarouselDTO;

public class CarouselConverter {

    public static Carousel toCarousel(UpdateCarouselDTO dto){
        Carousel carousel = new Carousel();
        carousel.setId(dto.getId());
        carousel.setImageUrl(dto.getImageUrl());
        carousel.setTitle(dto.getTitle());
        carousel.setDescription(dto.getDescription());
        carousel.setTargetUrl(dto.getTargetUrl());
        return carousel;
    }

    public static Carousel toCarousel(AddCarouselDTO dto) {
        Carousel carousel = new Carousel();
        carousel.setImageUrl(dto.getImageUrl());
        carousel.setTitle(dto.getTitle());
        carousel.setDescription(dto.getDescription());
        carousel.setTargetUrl(dto.getTargetUrl());
        return carousel;
    }
}
