package vvp_company.domain;

import lombok.Data;

@Data
public class Gap {

    private final String location;  // описание расположения щели
    private Door door;

    public Gap(String location) {
        if (location == null || location.isBlank())
            throw new IllegalArgumentException("Расположение щели не может быть пустым");
        this.location = location;
    }
}
