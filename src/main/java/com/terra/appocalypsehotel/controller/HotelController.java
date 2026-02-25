package com.terra.appocalypsehotel.controller;

import com.terra.appocalypsehotel.dto.CreateHotelDto;
import com.terra.appocalypsehotel.entity.Hotel;
import com.terra.appocalypsehotel.dto.HotelShortDto;
import com.terra.appocalypsehotel.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService service;

    @GetMapping("/hotels")
    public List<HotelShortDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/hotels/{id}")
    public Hotel getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/search")
    public List<HotelShortDto> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String amenities
    ) {
        return service.search(name, brand, city, country, amenities);
    }

    @PostMapping("/hotels")
    public HotelShortDto create(@RequestBody CreateHotelDto dto) {
        return service.create(dto);
    }

    @PostMapping("/hotels/{id}/amenities")
    public void addAmenities(@PathVariable Long id,
                             @RequestBody List<String> amenities) {
        service.addAmenities(id, amenities);
    }

    @GetMapping("/histogram/{param}")
    public Map<String, Long> histogram(@PathVariable String param) {
        return service.histogram(param);
    }
}
