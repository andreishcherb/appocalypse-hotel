package com.terra.appocalypsehotel.dto;

import com.terra.appocalypsehotel.entity.Address;
import com.terra.appocalypsehotel.entity.ArrivalTime;
import com.terra.appocalypsehotel.entity.Contacts;
import com.terra.appocalypsehotel.entity.Hotel;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateHotelDto {
    private String name;
    private String description;
    private String brand;
    private Address address;
    private Contacts contacts;
    private ArrivalTime arrivalTime;

    public Hotel toEntity() {

        Hotel hotel = new Hotel();

        hotel.setName(this.getName());
        hotel.setDescription(this.getDescription());
        hotel.setBrand(this.getBrand());

        Address address = new Address();
        address.setHouseNumber(this.getAddress().getHouseNumber());
        address.setStreet(this.getAddress().getStreet());
        address.setCity(this.getAddress().getCity());
        address.setCountry(this.getAddress().getCountry());
        address.setPostCode(this.getAddress().getPostCode());

        hotel.setAddress(address);

        Contacts contacts = new Contacts();
        contacts.setPhone(this.getContacts().getPhone());
        contacts.setEmail(this.getContacts().getEmail());

        hotel.setContacts(contacts);

        if (this.getArrivalTime() != null) {
            ArrivalTime arrivalTime = new ArrivalTime();
            arrivalTime.setCheckIn(this.getArrivalTime().getCheckIn());
            arrivalTime.setCheckOut(this.getArrivalTime().getCheckOut());
            hotel.setArrivalTime(arrivalTime);
        }

        return hotel;
    }
}
