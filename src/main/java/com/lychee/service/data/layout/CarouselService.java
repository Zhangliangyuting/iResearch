package com.lychee.service.data.layout;

import com.lychee.domain.layout.Carousel;

import java.util.List;

public interface CarouselService {

    List<Carousel> getAllCarousels();

    void updateCarousel(Carousel carousel);

    void addCarousel(Carousel carousel);

    void deleteCarousel(Long id);
}
