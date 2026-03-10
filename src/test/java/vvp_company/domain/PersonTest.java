package vvp_company.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Person")
class PersonTest {

    private Person arthur;

    @BeforeEach
    void setUp() {
        arthur = new Person("Артур");
    }

    @Test
    @DisplayName("Пустое имя бросает IllegalArgumentException")
    void testEmptyNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Person(""));
        assertThrows(IllegalArgumentException.class, () -> new Person("  "));
        assertThrows(IllegalArgumentException.class, () -> new Person(null));
    }

    @Test
    @DisplayName("Артур не может запереть плохо подогнанную дверь")
    void testCannotLockPoorFittedDoor() {
        var door = new Door(false);
        door.addGap(new Gap("щель"));

        var locked = arthur.leanAgainst(door);

        assertFalse(locked, "Плохо подогнанная дверь не должна запираться");
        assertSame(door, arthur.getCurrentDoor());
    }

    @Test
    @DisplayName("Артур может запереть хорошо подогнанную дверь")
    void testCanLockWellFittedDoor() {
        var door = new Door(true);

        var locked = arthur.leanAgainst(door);

        assertTrue(locked);
    }

    @Test
    @DisplayName("leanAgainst(null) бросает IllegalArgumentException")
    void testLeanAgainstNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> arthur.leanAgainst(null));
    }

    @Test
    @DisplayName("Артур слышит голос")
    void testHearVoice() {
        var creature = new Creature();
        creature.addHand(new Hand(true, true, true));
        var v = creature.makeVoice(Voice.Pitch.THIN, Voice.Manner.FRANTIC);

        arthur.hear(v);

        assertEquals(1, arthur.getHeardVoices().size());
        assertSame(v, arthur.getHeardVoices().get(0));
    }

    @Test
    @DisplayName("Артур слышит несколько голосов")
    void testHearMultipleVoices() {
        var c1 = new Creature();
        c1.addHand(new Hand(true, true, true));
        var c2 = new Creature();
        c2.addHand(new Hand(true, true, true));

        arthur.hear(c1.makeVoice(Voice.Pitch.THIN, Voice.Manner.FRANTIC));
        arthur.hear(c2.makeVoice(Voice.Pitch.THIN, Voice.Manner.FRANTIC));

        assertEquals(2, arthur.getHeardVoices().size());
    }

    @Test
    @DisplayName("hear(null) бросает IllegalArgumentException")
    void testHearNullThrows() {
        assertThrows(IllegalArgumentException.class, () -> arthur.hear(null));
    }

}