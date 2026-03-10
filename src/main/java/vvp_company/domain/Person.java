package vvp_company.domain;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Person {

    private final String name;
    private Door currentDoor;
    private final List<Voice> heardVoices = new ArrayList<>();

    public Person(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Имя персонажа не может быть пустым");
        this.name = name;
    }

    public boolean leanAgainst(Door door) {
        if (door == null) throw new IllegalArgumentException("Дверь не может быть null");
        this.currentDoor = door;
        return door.tryLock();
    }

    public void hear(Voice voice) {
        if (voice == null) throw new IllegalArgumentException("Голос не может быть null");
        heardVoices.add(voice);
    }

    public List<Voice> getHeardVoices()   { return List.copyOf(heardVoices); }
}
