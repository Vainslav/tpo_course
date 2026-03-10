package vvp_company.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Door")
class DoorTest {

    @Test
    @DisplayName("Плохо подогнанная дверь не запирается")
    void testPoorFittedCannotLock() {
        Door door = new Door(false);
        assertFalse(door.tryLock());
    }

    @Test
    @DisplayName("Хорошо подогнанная дверь запирается")
    void testWellFittedCanLock() {
        Door door = new Door(true);
        assertTrue(door.tryLock());
    }

    @Test
    @DisplayName("Добавление щелей к плохо подогнанной двери")
    void testAddGapsToPoorDoor() {
        var door = new Door(false);
        door.addGap(new Gap("верх"));
        door.addGap(new Gap("низ"));
        door.addGap(new Gap("левый край"));

        var gaps = door.getGaps();

        assertFalse(gaps.isEmpty());
        assertEquals(3, gaps.size());
    }

    @Test
    @DisplayName("Хорошо подогнанная дверь не может иметь щелей")
    void testAddGapToWellFittedDoorThrows() {
        var door = new Door(true);
        assertThrows(IllegalStateException.class, () -> door.addGap(new Gap("щель")));
    }

    @Test
    @DisplayName("addGap(null) бросает IllegalArgumentException")
    void testAddNullGapThrows() {
        var door = new Door(false);
        assertThrows(IllegalArgumentException.class, () -> door.addGap(null));
    }
}