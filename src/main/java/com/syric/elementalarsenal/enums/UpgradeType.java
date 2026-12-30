package com.syric.elementalarsenal.enums;

import com.syric.elementalarsenal.tetra_effects.EATetraItemEffects;
import se.mickelus.tetra.effect.ItemEffect;

public enum UpgradeType {
    CORRUPT("corrupt", EATetraItemEffects.corrupt, EATetraItemEffects.corrupt_tool, EATetraItemEffects.corrupt_weapon, EATetraItemEffects.corrupt_both, "blood"),
    ECHO("echo", EATetraItemEffects.echo, EATetraItemEffects.echo_tool, EATetraItemEffects.echo_weapon, EATetraItemEffects.echo_both, "eldritch"),
    ENDER("ender", EATetraItemEffects.ender, EATetraItemEffects.ender_tool, EATetraItemEffects.ender_weapon, EATetraItemEffects.ender_both, "ender"),
    FEATHER("feather", EATetraItemEffects.feather, EATetraItemEffects.feather_tool, EATetraItemEffects.feather_weapon, EATetraItemEffects.feather_both, "evocation"),
    FIRE("fire", EATetraItemEffects.fire, EATetraItemEffects.fire_tool, EATetraItemEffects.fire_weapon, EATetraItemEffects.fire_both, "fire"),
    FROST("frost", EATetraItemEffects.frost, EATetraItemEffects.frost_tool, EATetraItemEffects.frost_weapon, EATetraItemEffects.frost_both, "ice"),
    LIGHTNING("lightning", EATetraItemEffects.lightning, EATetraItemEffects.lightning_tool, EATetraItemEffects.lightning_weapon, EATetraItemEffects.lightning_both, "lightning"),
    GOLD("gold", EATetraItemEffects.gold, EATetraItemEffects.gold_tool, EATetraItemEffects.gold_weapon, EATetraItemEffects.gold_both, "evocation"),
    PHANTOM("phantom", EATetraItemEffects.phantom, EATetraItemEffects.phantom_tool, EATetraItemEffects.phantom_weapon, EATetraItemEffects.phantom_both, "evocation"),
    POISON("poison", EATetraItemEffects.poison, EATetraItemEffects.poison_tool, EATetraItemEffects.poison_weapon, EATetraItemEffects.poison_both, "nature"),
    RADIANT("radiant", EATetraItemEffects.radiant, EATetraItemEffects.radiant_tool, EATetraItemEffects.radiant_weapon, EATetraItemEffects.radiant_both, "holy"),
    WATER("water", EATetraItemEffects.water, EATetraItemEffects.water_tool, EATetraItemEffects.water_weapon, EATetraItemEffects.water_both, "aqua"),
    WITHER("wither", EATetraItemEffects.wither, EATetraItemEffects.wither_tool, EATetraItemEffects.wither_weapon, EATetraItemEffects.wither_both, "blood"),
    ULTIMATE("ultimate", EATetraItemEffects.ultimate, EATetraItemEffects.ultimate_tool, EATetraItemEffects.ultimate_weapon, EATetraItemEffects.ultimate_both, ""),
    AETHERIC("aetheric", EATetraItemEffects.aetheric, EATetraItemEffects.aetheric_tool, EATetraItemEffects.aetheric_weapon, EATetraItemEffects.aetheric_both, "lightning"),
    FORGOTTEN("forgotten", EATetraItemEffects.forgotten, EATetraItemEffects.forgotten_tool, EATetraItemEffects.forgotten_weapon, EATetraItemEffects.forgotten_both, "nature"),
    ARCANE("arcane", EATetraItemEffects.arcane, EATetraItemEffects.arcane_tool, EATetraItemEffects.arcane_weapon, EATetraItemEffects.arcane_both, "arcane");

    public final String name;
    public final ItemEffect base;
    public final ItemEffect tool;
    public final ItemEffect weapon;
    public final ItemEffect both;
    public final String spell_school;
    UpgradeType(String name, ItemEffect base, ItemEffect tool, ItemEffect weapon, ItemEffect both, String spell_school) {
        this.name = name;
        this.base = base;
        this.tool = tool;
        this.weapon = weapon;
        this.both = both;
        this.spell_school = spell_school;
    }
}
