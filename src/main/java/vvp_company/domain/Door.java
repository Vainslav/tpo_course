package vvp_company.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class Door {

    private boolean fitted;
    private final List<Gap> gaps = new ArrayList<>();

    public boolean tryLock() {
        return fitted;
    }

    public void addGap(Gap gap) {
        if (gap == null) throw new IllegalArgumentException("Щель не может быть null");
        if (fitted) throw new IllegalStateException("Хорошо подогнанная дверь не имеет щелей");
        gaps.add(gap);
        gap.setDoor(this);
    }

    public boolean isValid() {
        return fitted || !gaps.isEmpty();
    }

    public List<Gap> getGaps() {
        return List.copyOf(gaps);
    }
}
