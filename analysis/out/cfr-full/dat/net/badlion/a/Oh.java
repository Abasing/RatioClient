/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.db;
import net.badlion.a.ol;

public enum oh {
    ALL(Vl.PAPER, LC.cW("All Items"), "all", ol.ALL),
    COMBAT(Vl.GOLDEN_SWORD, LC.cW("Combat"), "weapon", ol.ALL_COMBAT, ol.SWORDS, ol.BOWS, ol.ARMOR, ol.ACCESSORIES),
    TOOLS(Vl.DIAMOND_PICKAXE, LC.cW("Tools"), "", ol.ALL_TOOLS, ol.FISHING_RODS, ol.PICKAXES, ol.AXES, ol.SHOVELS),
    PETS(Vl.BONE, LC.cW("Pets"), "pet", ol.ALL_PETS, ol.PET_ITEMS),
    CONSUMABLES(Vl.APPLE, LC.cW("Consumables"), "consumables", ol.ALL_CONSUMABLES, ol.POTIONS, ol.TRAVEL_SCROLLS),
    BLOCKS(UX.COBBLESTONE, LC.cW("Blocks"), "blocks", ol.ALL_BLOCKS),
    MISC(Vl.STICK, LC.cW("Misc"), "misc", ol.ALL_MISC, ol.REFORGE_STONE, ol.RUNES, ol.FURNITURE);

    private final Vg item;
    private final String name;
    private final List<ol> subCategories;
    private final String categoryMatch;

    private oh(Vl vl2, String string2, String string3, ol ... olArray) {
        this.item = db.minecraft.UW().a(vl2, 1);
        this.name = string2;
        this.categoryMatch = string3;
        this.subCategories = Arrays.asList(olArray);
    }

    private oh(UX uX2, String string2, String string3, ol ... olArray) {
        this.item = db.minecraft.UW().a(uX2, 1);
        this.name = string2;
        this.categoryMatch = string3;
        this.subCategories = Arrays.asList(olArray);
    }

    public String getCategoryMatch() {
        return this.categoryMatch;
    }

    public Vg getItem() {
        return this.item;
    }

    public String getName() {
        return LC.translate(this.name, new Object[0]);
    }

    public List<ol> getSubCategories() {
        return this.subCategories;
    }
}

