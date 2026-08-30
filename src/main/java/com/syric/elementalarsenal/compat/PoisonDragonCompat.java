package com.syric.elementalarsenal.compat;

import com.menoxd.poisondragons.entity.PoisonDragonEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;

public class PoisonDragonCompat {
    public static boolean isPoisonDamage(DamageSource source) {
        return source.is(DamageTypes.MOB_ATTACK) && source.getEntity() instanceof PoisonDragonEntity dragon && dragon.isActuallyBreathingFire();
    }

}
