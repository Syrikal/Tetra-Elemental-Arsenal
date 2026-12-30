package com.syric.elementalarsenal.events;

import com.syric.elementalarsenal.ElementalArsenal;
import com.syric.elementalarsenal.compat.IaFCommunityEditionCompat;
import com.syric.elementalarsenal.compat.IaFOriginalEditionCompat;
import com.syric.elementalarsenal.compat.PoisonDragonCompat;
import com.syric.elementalarsenal.enums.TEADragonType;
import com.syric.elementalarsenal.tetra_effects.DragonProtectionStatGetter;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import se.mickelus.tetra.items.modular.impl.shield.ModularShieldItem;

//This class is safe to load even if Ice & Fire and/or Poison Dragons are not present.
@Mod.EventBusSubscriber(
        modid = ElementalArsenal.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class DragonProtectionShell {

    @SubscribeEvent
    public static void dragonscaleShieldCheck(LivingHurtEvent event) {
        if (!event.getEntity().level().isClientSide()
                && event.getEntity() instanceof Player player
                && (event.getEntity().getMainHandItem().getItem() instanceof ModularShieldItem
                    || event.getEntity().getOffhandItem().getItem() instanceof  ModularShieldItem)
                && !ModList.get().isLoaded("dragonslayers_armory") //Dragonslayer's Armory handles this on its own
                && (isIAFCELoaded() || isIAFOriginalLoaded() || isPoisonDragonsLoaded())
                && getDragonDamageType(event.getSource()) != null
        ) {
            double main_hand_protection = event.getEntity().getMainHandItem().getItem() instanceof ModularShieldItem ? getProtectionLevel(player, event.getEntity().getMainHandItem(), event.getSource()) : 0;
            double off_hand_protection = event.getEntity().getOffhandItem().getItem() instanceof ModularShieldItem ? getProtectionLevel(player, event.getEntity().getOffhandItem(), event.getSource()) : 0;

            double dragonscale_protection = Math.max(main_hand_protection, off_hand_protection);

            if (dragonscale_protection > 0) {
//                if (!FMLLoader.isProduction()) SendMessageUtil.sendMessage(player, String.format("Runic protection reduced dragon breath damage from %s to %s", event.getAmount(), (event.getAmount() * (1 - dragonscale_protection))));
//                ElementalArsenal.LOGGER.debug("Runic protection reduced dragon breath  damage from {} to {}", event.getAmount(), (event.getAmount() * (1 - dragonscale_protection)));
                event.setAmount((float) (event.getAmount() * (1 - dragonscale_protection)));
            }
        }
    }

    //Gets the appropriate level of protection.
    private static double getProtectionLevel(Player player, ItemStack stack, DamageSource source) {
        TEADragonType dragonType = getDragonDamageType(source);
        if (stack.getItem() instanceof ModularShieldItem && dragonType != null) {
            DragonProtectionStatGetter dragonProtectionStatGetter = new DragonProtectionStatGetter(dragonType, dragonType.protectionEffect());
            //Maximum protection level is 50%. Theoretically unreachable, but just in case.
            //Minimum is 0% to prevent ever increasing damage.
            return Math.max(0, Math.min(0.5, 0.01 * dragonProtectionStatGetter.getValue(player, stack)));
        }
        return 0;
    }

    public static boolean isIAFOriginalLoaded() {
        try {
            Class.forName("com.github.alexthe666.iceandfire.IceAndFire");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public static boolean isIAFCELoaded() {
        try {
            Class.forName("com.iafenvoy.iceandfire.IceAndFire");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    public static boolean isPoisonDragonsLoaded() {
        return ModList.get().isLoaded("poison_dragons");
    }

    private static TEADragonType getDragonDamageType(DamageSource source) {
        if (isPoisonDragonsLoaded() && PoisonDragonCompat.isPoisonDamage(source)) return TEADragonType.POISON;
        if (isIAFCELoaded()) return IaFCommunityEditionCompat.getDragonDamageType(source);
        if (isIAFOriginalLoaded()) return IaFOriginalEditionCompat.getDragonDamageType(source);
        return null;
    }

}
