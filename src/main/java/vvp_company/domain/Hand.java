package vvp_company.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Hand {

    private final boolean isFurry;
    private final boolean isSmall;
    private final boolean areFingersInked;

    public boolean reachThrough(Gap gap) {
        if (gap == null) throw new IllegalArgumentException("Щель не может быть null");
        return isSmall;
    }
}
