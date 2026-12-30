package com.syric.elementalarsenal.client;

import com.syric.elementalarsenal.ElementalArsenal;
import com.syric.elementalarsenal.enums.TEADragonType;
import com.syric.elementalarsenal.tetra_effects.DragonProtectionStatGetter;
import com.syric.elementalarsenal.tetra_effects.EATetraItemEffects;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import se.mickelus.tetra.blocks.workbench.gui.WorkbenchStatsGui;
import se.mickelus.tetra.effect.ItemEffect;
import se.mickelus.tetra.gui.stats.bar.GuiStatBar;
import se.mickelus.tetra.gui.stats.getter.IStatGetter;
import se.mickelus.tetra.gui.stats.getter.LabelGetterBasic;
import se.mickelus.tetra.gui.stats.getter.TooltipGetterPercentage;
import se.mickelus.tetra.items.modular.impl.holo.gui.craft.HoloStatsGui;

@Mod.EventBusSubscriber(modid = ElementalArsenal.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class IFCompatClient {

    @SubscribeEvent
    public static void addBars(FMLClientSetupEvent event) {
        if (ModList.get().isLoaded("dragonslayers_armory")) return;
        if (ModList.get().isLoaded("iceandfire")) {
            handleBars(TEADragonType.FIRE, "fire", EATetraItemEffects.FIRE_DRAGON_PROTECTION);
            handleBars(TEADragonType.ICE, "ice", EATetraItemEffects.ICE_DRAGON_PROTECTION);
            handleBars(TEADragonType.LIGHTNING, "lightning", EATetraItemEffects.LIGHTNING_DRAGON_PROTECTION);
        }
        if (ModList.get().isLoaded("poison_dragons")) {
            handleBars(TEADragonType.POISON, "poison", EATetraItemEffects.POISON_DRAGON_PROTECTION);
        }
    }

    private static void handleBars(TEADragonType type, String type_name, ItemEffect effect) {
        IStatGetter statGetter = new DragonProtectionStatGetter(type, effect);
        GuiStatBar protectionBar = new GuiStatBar(0, 0, 59,
                "tetra.stats." + type_name + "_dragon_protection",
                0.0, 100.0, false, statGetter,
                LabelGetterBasic.noLabel,
                new TooltipGetterPercentage("tetra.stats." + type_name + "_dragon_protection.tooltip", statGetter));

        WorkbenchStatsGui.addBar(protectionBar);
        HoloStatsGui.addBar(protectionBar);
    }

}
