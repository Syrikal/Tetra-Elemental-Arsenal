package com.syric.elementalarsenal.enums;

import com.syric.elementalarsenal.tetra_effects.EATetraItemEffects;
import se.mickelus.tetra.effect.ItemEffect;

public enum TEADragonType { FIRE, ICE, LIGHTNING, POISON;

    public ItemEffect protectionEffect() {
        return switch (this) {
            case FIRE -> EATetraItemEffects.FIRE_DRAGON_PROTECTION;
            case ICE -> EATetraItemEffects.ICE_DRAGON_PROTECTION;
            case LIGHTNING -> EATetraItemEffects.LIGHTNING_DRAGON_PROTECTION;
            case POISON -> EATetraItemEffects.POISON_DRAGON_PROTECTION;
        };
    }

}
