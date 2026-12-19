/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.ast;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.a;

@aBN
public class DwarvenMinesData {
    public static final List<ast> CRYSTAL_HOLLOW_GEMSTONES = Arrays.asList(ast.ROUGH_AMBER_GEM, ast.ROUGH_AMETHYST_GEM, ast.ROUGH_JADE_GEM, ast.ROUGH_JASPER_GEM, ast.ROUGH_AMETHYST_GEM, ast.ROUGH_RUBY_GEM, ast.ROUGH_SAPPHIRE_GEM, ast.ROUGH_TOPAZ_GEM);
    private int voltaDrops;
    private int sorrowDrops;
    private int plasmaDrops;
    private int ghostlyBoots;
    private int bagsOfCash;
    private final Map<ast, Integer> dropCount = new HashMap<ast, Integer>();
    private int glacitePowder;
    private int gemstonePowder;
    private int mithrilPowder;
    private boolean isTutorialCommisions = false;
    private Map<ast, State> automatonDrops = DwarvenMinesData.aOW();

    public int aOK() {
        return this.voltaDrops;
    }

    public void fK(int n2) {
        this.voltaDrops = n2;
    }

    public int aOL() {
        return this.sorrowDrops;
    }

    public void fL(int n2) {
        this.sorrowDrops = n2;
    }

    public int aOM() {
        return this.plasmaDrops;
    }

    public void fM(int n2) {
        this.plasmaDrops = n2;
    }

    public int aON() {
        return this.ghostlyBoots;
    }

    public void fN(int n2) {
        this.ghostlyBoots = n2;
    }

    public int aOO() {
        return this.bagsOfCash;
    }

    public void fO(int n2) {
        this.bagsOfCash = n2;
    }

    public void aOP() {
        this.voltaDrops = 0;
        this.sorrowDrops = 0;
        this.plasmaDrops = 0;
        this.ghostlyBoots = 0;
        this.bagsOfCash = 0;
    }

    public int a(ast ast2) {
        Integer n2 = this.dropCount.get((Object)ast2);
        if (n2 == null) {
            n2 = 0;
            this.dropCount.put(ast2, n2);
        }
        return n2;
    }

    public void c(ast ast2) {
        Integer n2 = this.dropCount.get((Object)ast2);
        if (n2 == null) {
            this.dropCount.put(ast2, 1);
        } else {
            this.dropCount.put(ast2, n2 + 1);
        }
    }

    public Map<ast, Integer> aOQ() {
        return this.dropCount;
    }

    public int aOR() {
        return this.glacitePowder;
    }

    public void fP(int n2) {
        this.glacitePowder = n2;
    }

    public int aOS() {
        return this.gemstonePowder;
    }

    public void fQ(int n2) {
        this.gemstonePowder = n2;
    }

    public int aOT() {
        return this.mithrilPowder;
    }

    public void fR(int n2) {
        this.mithrilPowder = n2;
    }

    public void aOU() {
        this.dropCount.clear();
        this.gemstonePowder = 0;
        this.mithrilPowder = 0;
    }

    public Map<ast, State> aOV() {
        return this.automatonDrops;
    }

    public void w(Map<ast, State> map) {
        this.automatonDrops = map;
    }

    public static Map<ast, State> aOW() {
        HashMap<ast, State> hashMap = new HashMap<ast, State>();
        for (ast ast2 : a.bQW) {
            hashMap.put(ast2, State.MISSING);
        }
        return hashMap;
    }

    public boolean aOX() {
        return this.isTutorialCommisions;
    }

    public void fE(boolean bl2) {
        this.isTutorialCommisions = bl2;
    }

    @aBP
    public static enum State {
        MISSING,
        COLLECTED,
        GIVEN;

    }
}

