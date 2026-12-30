package com.syric.elementalarsenal.compat;

import com.iafenvoy.iceandfire.registry.IafDamageTypes;
import com.syric.elementalarsenal.enums.TEADragonType;
import net.minecraft.world.damagesource.DamageSource;

public class IaFCommunityEditionCompat {
    public static TEADragonType getDragonDamageType(DamageSource source) {
        if (source.is(IafDamageTypes.DRAGON_FIRE_TYPE)) return TEADragonType.FIRE;
        if (source.is(IafDamageTypes.DRAGON_ICE_TYPE)) return TEADragonType.ICE;
        if (source.is(IafDamageTypes.DRAGON_LIGHTNING_TYPE)) return TEADragonType.LIGHTNING;
        return null;
    }
}
