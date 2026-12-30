package com.syric.elementalarsenal;

import com.syric.elementalarsenal.registry.EAItems;
import com.syric.elementalarsenal.registry.EALootModifiers;
import com.syric.elementalarsenal.registry.EAMobEffects;
import com.syric.elementalarsenal.registry.EASounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(ElementalArsenal.MODID)
public class ElementalArsenal {
    public static final String MODID = "elementalarsenal";
    public static final Logger LOGGER = LogManager.getLogger();

    public ElementalArsenal(FMLJavaModLoadingContext context) {

        IEventBus modEventBus = context.getModEventBus();
        EAItems.ITEMS.register(modEventBus);
        EAMobEffects.MOB_EFFECTS.register(modEventBus);
        EASounds.SOUND_EVENTS.register(modEventBus);
        EALootModifiers.LOOT_MODIFIER_SERIALIZERS.register(modEventBus);

    }

}
