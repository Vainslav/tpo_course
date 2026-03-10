package vvp_company.domain;

import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public class Creature {

    private final List<Hand> hands  = new ArrayList<>();
    private final List<Voice> voices = new ArrayList<>();

    public void addHand(Hand hand) {
        if (hand == null) throw new IllegalArgumentException("Рука не может быть null");
        hands.add(hand);
    }

    public Voice makeVoice(Voice.Pitch pitch, Voice.Manner manner) {
        var v = new Voice(pitch, manner, this);
        voices.add(v);
        return v;
    }

    public boolean reachThrough(Gap gap) {
        if (gap == null) throw new IllegalArgumentException("Щель не может быть null");
        return hands.stream().anyMatch(h -> h.reachThrough(gap));
    }

    public List<Voice> getVoices() {
        return List.copyOf(voices);
    }

    public List<Hand> getHands() {
        return List.copyOf(hands);
    }
}
