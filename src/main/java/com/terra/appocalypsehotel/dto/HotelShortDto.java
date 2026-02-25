package com.terra.appocalypsehotel.dto;

import com.terra.appocalypsehotel.entity.Hotel;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HotelShortDto {

    private Long id;
    private String name;
    private String description;
    private String address;
    private String phone;

    public HotelShortDto(Hotel hotel) {
        this.id = hotel.getId();
        this.name = hotel.getName();
        this.description = hotel.getDescription();

        if (hotel.getAddress() != null) {
            this.address = String.format(
                    "%s %s, %s, %s, %s",
                    hotel.getAddress().getHouseNumber(),
                    hotel.getAddress().getStreet(),
                    hotel.getAddress().getCity(),
                    hotel.getAddress().getPostCode(),
                    hotel.getAddress().getCountry()
            );
        }

        if (hotel.getContacts() != null) {
            this.phone = hotel.getContacts().getPhone();
        }
    }
}