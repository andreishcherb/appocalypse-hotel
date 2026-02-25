package com.terra.appocalypsehotel.service;

import com.terra.appocalypsehotel.dto.CreateHotelDto;
import com.terra.appocalypsehotel.entity.Hotel;
import com.terra.appocalypsehotel.dto.HotelShortDto;
import com.terra.appocalypsehotel.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository repository;

    public List<HotelShortDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toShortDto)
                .toList();
    }

    public Hotel getById(Long id) {
        return repository.findById(id)
                .orElseThrow();
    }

    public List<HotelShortDto> search(
            String name, String brand,
            String city, String country,
            String amenities) {

        return repository.findAll(
                        HotelSpecification.byFilters(
                                name, brand, city, country, amenities))
                .stream()
                .map(this::toShortDto)
                .toList();
    }

    @Transactional
    public HotelShortDto create(CreateHotelDto dto) {
        Hotel hotel = dto.toEntity();
        return toShortDto(repository.save(hotel));
    }

    @Transactional
    public void addAmenities(Long id, List<String> amenities) {
        Hotel hotel = repository.findById(id)
                .orElseThrow();
        hotel.getAmenities().addAll(amenities);
    }

    public Map<String, Long> histogram(String param) {

        List<Hotel> hotels = repository.findAll();

        return switch (param) {
            case "brand" ->
                    hotels.stream()
                            .collect(Collectors.groupingBy(
                                    Hotel::getBrand,
                                    Collectors.counting()));

            case "city" ->
                    hotels.stream()
                            .collect(Collectors.groupingBy(
                                    h -> h.getAddress().getCity(),
                                    Collectors.counting()));

            case "country" ->
                    hotels.stream()
                            .collect(Collectors.groupingBy(
                                    h -> h.getAddress().getCountry(),
                                    Collectors.counting()));

            case "amenities" ->
                    hotels.stream()
                            .flatMap(h -> h.getAmenities().stream())
                            .collect(Collectors.groupingBy(
                                    a -> a,
                                    Collectors.counting()));

            default -> throw new IllegalArgumentException("Invalid param");
        };
    }

    private HotelShortDto toShortDto(Hotel h) {
        return new HotelShortDto(h);
    }
}