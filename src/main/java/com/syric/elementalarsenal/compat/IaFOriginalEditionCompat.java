package com.syric.elementalarsenal.compat;

import com.syric.elementalarsenal.enums.TEADragonType;
import com.github.alexthe666.iceandfire.misc.IafDamageRegistry;
import net.minecraft.world.damagesource.DamageSource;

public class IaFOriginalEditionCompat {
    public static TEADragonType getDragonDamageType(DamageSource source) {
        if (source.is(IafDamageRegistry.DRAGON_FIRE_TYPE)) return TEADragonType.FIRE;
        if (source.is(IafDamageRegistry.DRAGON_ICE_TYPE)) return TEADragonType.ICE;
        if (source.is(IafDamageRegistry.DRAGON_LIGHTNING_TYPE)) return TEADragonType.LIGHTNING;
        return null;
    }
}
