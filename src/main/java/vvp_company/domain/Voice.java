package vvp_company.domain;

import lombok.Data;

import java.util.Objects;

@Data
public class Voice {

    public enum Pitch   { THIN, NORMAL, DEEP }
    public enum Manner  { FRANTIC, CALM, LOUD, QUIET }

    private final Pitch pitch;
    private final Manner manner;
    private Creature voiceSource;

    public Voice(Pitch pitch, Manner manner, Creature voiceSource) {
        if (Objects.isNull(pitch) && Objects.isNull(manner)) {
            throw new IllegalArgumentException("Либо pitch != null, либо manner != null");
        }
        if (Objects.isNull(voiceSource)) throw new IllegalArgumentException("Голос должен иметь источник (maker)");
        this.pitch  = pitch;
        this.manner = manner;
        this.voiceSource = voiceSource;
    }
}
