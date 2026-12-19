/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;
import java.util.function.Predicate;
import net.badlion.a.UX;
import net.badlion.a.XU;
import net.badlion.a.XX;
import net.badlion.a.asw;

public enum and {
    HARD_STONE(50, xX2 -> (xX2.alW().alL() || xX2.alW().e(UX.MONSTER_EGG)) && xX2.t("variant", "stone"), and::isHardstoneSpawningArea),
    PURE_COAL(600, xX2 -> xX2.alW().e(UX.COAL_BLOCK), and::isMithrilSpawningArea),
    PURE_IRON(600, xX2 -> xX2.alW().e(UX.IRON_BLOCK), and::isMithrilSpawningArea),
    PURE_GOLD(600, xX2 -> xX2.alW().e(UX.GOLD_BLOCK), and::isMithrilSpawningArea),
    PURE_LAPIS(600, xX2 -> xX2.alW().e(UX.LAPIS_BLOCK), and::isMithrilSpawningArea),
    PURE_REDSTONE(600, xX2 -> xX2.alW().e(UX.REDSTONE_BLOCK), and::isMithrilSpawningArea),
    PURE_EMERALD(600, xX2 -> xX2.alW().e(UX.EMERALD_BLOCK), and::isMithrilSpawningArea),
    PURE_DIAMOND(600, xX2 -> xX2.alW().e(UX.DIAMOND_BLOCK), and::isMithrilSpawningArea),
    MITHRIL_GREY(500, xX2 -> xX2.alW().e(UX.WOOL) && xX2.amk() == XU.GRAY || xX2.alW().e(UX.GRAY_WOOL) || (xX2.alW().e(UX.STAINED_HARDENED_CLAY) || xX2.alW().e(UX.TERRACOTTA)) && xX2.amk() == XU.CYAN || xX2.alW().e(UX.CYAN_TERRACOTTA), and::isMithrilSpawningArea),
    MITHRIL_GREEN(800, xX2 -> xX2.alW().e(UX.PRISMARINE) || xX2.alW().e(UX.PRISMARINE_BRICKS) || xX2.alW().e(UX.DARK_PRISMARINE), and::isMithrilSpawningArea),
    MITHRIL_BLUE(1500, xX2 -> xX2.alW().e(UX.WOOL) && xX2.amk() == XU.LIGHT_BLUE || xX2.alW().e(UX.LIGHT_BLUE_WOOL), and::isMithrilSpawningArea),
    TITANIUM(2000, XX::amm, and::isMithrilSpawningArea),
    RUBY(2300, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.RED, and::isNormalGemstoneSpawningArea),
    AMBER(3000, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.ORANGE, and::isNormalGemstoneSpawningArea),
    AMETHYST(3000, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.PURPLE, and::isNormalGemstoneSpawningArea),
    JADE(3000, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.LIME, and::isNormalGemstoneSpawningArea),
    SAPPHIRE(3000, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.LIGHT_BLUE, and::isNormalGemstoneSpawningArea),
    OPAL(3000, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.WHITE, asw::isInNether),
    TOPAZ(3800, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.YELLOW, and::isNormalGemstoneSpawningArea),
    JASPER(4800, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.PINK, and::isNormalGemstoneSpawningArea),
    GLACITE(6000, xX2 -> xX2.alW().akQ(), and::isTunnelsArea),
    UMBER(5600, xX2 -> xX2.alW().e(UX.STAINED_HARDENED_CLAY) && xX2.amk() == XU.BROWN || xX2.alW().e(UX.HARDENED_CLAY) || xX2.alW().e(UX.DOUBLE_STONE_SLAB2), and::isTunnelsArea),
    TUNGSTEN(5600, xX2 -> xX2.alW().e(UX.MONSTER_EGG) && xX2.t("variant", "cobblestone") || xX2.alW().e(UX.CLAY), and::isTunnelsArea),
    ONYX(5200, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.BLACK, and::isNormalGemstoneSpawningArea),
    AQUAMARINE(5200, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.BLUE, and::isNormalGemstoneSpawningArea),
    CITRINE(5200, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.BROWN, and::isNormalGemstoneSpawningArea),
    PERIDOT(5200, xX2 -> xX2.alW().aaZ() && xX2.amk() == XU.GREEN, and::isNormalGemstoneSpawningArea),
    SULPHUR(500, xX2 -> xX2.alW().e(UX.SPONGE) || xX2.alW().e(UX.WET_SPONGE), asw::isInNether);

    private final int blockStrength;
    private final Predicate<XX> isType;
    private final Predicate<asw> spawnsOnIsland;

    private and(int n3, Predicate<XX> predicate) {
        this(n3, predicate, asw2 -> true);
    }

    private and(int n3, Predicate<XX> predicate, Predicate<asw> predicate2) {
        this.blockStrength = n3;
        this.isType = predicate;
        this.spawnsOnIsland = predicate2;
    }

    public int getBlockStrength() {
        return this.blockStrength;
    }

    public static Optional<and> getType(XX xX2) {
        asw asw2 = asw.getCurrentLocation();
        if (asw2 == null) {
            return Optional.empty();
        }
        for (and and2 : and.values()) {
            if (!and2.spawnsOnIsland.test(asw2) || !and2.isType.test(xX2)) continue;
            return Optional.of(and2);
        }
        return Optional.empty();
    }

    private static boolean isMithrilSpawningArea(asw asw2) {
        return asw2.isDwarvenMines() || asw2 == asw.GLACITE_MINESHAFT;
    }

    private static boolean isNormalGemstoneSpawningArea(asw asw2) {
        return asw2.isCrystalHollows() || asw2.isGlaciteMineshaftsArea() || asw2 == asw.GLACITE_MINESHAFT;
    }

    private static boolean isTunnelsArea(asw asw2) {
        return asw2.isGlaciteMineshaftsArea() || asw2 == asw.GLACITE_MINESHAFT;
    }

    private static boolean isHardstoneSpawningArea(asw asw2) {
        return asw2.isCrystalHollows() || asw2.isGlaciteMineshaftsArea() || asw2 == asw.GLACITE_MINESHAFT;
    }
}

