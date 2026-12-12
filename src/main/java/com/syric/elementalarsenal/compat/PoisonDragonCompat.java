package com.syric.elementalarsenal.compat;

import com.menoxd.poisondragons.entity.PoisonDragonEntity;
import com.menoxd.poisondragons.registry.PDDamageTypes;
import com.syric.elementalarsenal.ElementalArsenal;
import net.minecraft.world.damagesource.DamageSource;

public class PoisonDragonCompat {
    public static boolean isPoisonDamage(DamageSource source) {
        if (source.is(PDDamageTypes.POISON_DRAGON) && source.getEntity() instanceof PoisonDragonEntity dragon1 && dragon1.isActuallyBreathingFire()) ElementalArsenal.LOGGER.debug("Poison dragon damage detected");
        return source.is(PDDamageTypes.POISON_DRAGON) && source.getEntity() instanceof PoisonDragonEntity dragon && dragon.isActuallyBreathingFire();
    }
}
