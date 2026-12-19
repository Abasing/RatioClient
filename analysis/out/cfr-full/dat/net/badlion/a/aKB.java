/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Supplier;
import net.badlion.a.aKv;
import net.badlion.a.asw;
import net.badlion.a.db;

public final class akb {
    public static final Supplier<Boolean> bqA = () -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled();
    public static final Supplier<Boolean> bqB = asw::isOnSkyblock;
    public static final Supplier<Boolean> bqC = asw::isInDungeon;
    public static final Supplier<Boolean> bqD = asw::isInTheRift;
    public static final Supplier<Boolean> bqE = () -> db.minecraft.kA() != null;
    public static final Supplier<Boolean> bqF = () -> db.minecraft.UP() != null;
    public static final Supplier<Boolean> bqG = () -> db.minecraft.Vt();
    public static final Supplier<Boolean> bqH = () -> !db.minecraft.Vt();
    public static final Supplier<Boolean> bqI = () -> {
        aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        aKv.b b2 = aKv2.bEb();
        return b2 != null && b2.beL() != null && b2.bEk() != null && b2.bEk().equalsIgnoreCase("bedwars");
    };
}

