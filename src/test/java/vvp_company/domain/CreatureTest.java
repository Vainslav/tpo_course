package vvp_company.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Creature")
class CreatureTest {

    private Creature creature;

    @BeforeEach
    void setUp() {
        creature = new Creature();
    }

    @Test
    @DisplayName("Ручки маленькие и мохнатые")
    void testHandsAreFurryAnd() {
        Hand hand = new Hand(true, true, true);
        creature.addHand(hand);

        Hand added = creature.getHands().get(0);
        assertTrue(added.isFurry(), "Ручка должна быть мохнатой");
        assertTrue(added.isSmall(), "Ручка должна быть маленькой");
    }

    @Test
    @DisplayName("addHand(null) бросает IllegalArgumentException")
    void testAddNullHandThrows() {
        assertThrows(IllegalArgumentException.class, () -> creature.addHand(null));
    }

    @Test
    @DisplayName("Существо создаёт тонкий безумный голос")
    void testMakeVoice() {
        var v = creature.makeVoice(Voice.Pitch.THIN, Voice.Manner.FRANTIC);

        assertEquals(Voice.Pitch.THIN,    v.getPitch());
        assertEquals(Voice.Manner.FRANTIC, v.getManner());
        assertSame(creature, v.getVoiceSource());
    }

    @Test
    @DisplayName("Голос нельзя создать без источника — исключение")
    void testVoiceWithoutMakerThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Voice(Voice.Pitch.THIN, Voice.Manner.FRANTIC, null));
    }

    @Test
    @DisplayName("Голос добавляется в список голосов существа")
    void testVoiceAddedToList() {
        creature.makeVoice(Voice.Pitch.THIN, Voice.Manner.FRANTIC);
        creature.makeVoice(Voice.Pitch.THIN, Voice.Manner.FRANTIC);

        assertEquals(2, creature.getVoices().size());
    }

    @Test
    @DisplayName("Маленькое существо пролезает в щель")
    void testReachThroughGap() {
        creature.addHand(new Hand(true, true, true));
        var gap = new Gap("левый край");

        assertTrue(creature.reachThrough(gap));
    }

    @Test
    @DisplayName("Существо без маленьких ручек не пролезает")
    void testCannotReachThroughWithBigHands() {
        creature.addHand(new Hand(true, false, true));
        var gap = new Gap("щель");

        assertFalse(creature.reachThrough(gap));
    }

    @Test
    @DisplayName("reachThrough(null) бросает исключение")
    void testReachThroughNullThrows() {
        creature.addHand(new Hand(true, true, true));
        assertThrows(IllegalArgumentException.class, () -> creature.reachThrough(null));
    }
}