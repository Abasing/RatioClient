/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@aBN
public class afl {
    private final MutableBoolean enabled = new MutableBoolean(true);
    private final MutableBoolean customDefaultColor = new MutableBoolean(false);
    private final MutableBoolean customMaxColor = new MutableBoolean(false);
    private final MutableBoolean customHypermaxColor = new MutableBoolean(false);
    private final aCN defaultColor;
    private final aCN maxColor;
    private final aCN hyperMaxColor;
    private final MutableInt maxLevel;
    private final MutableInt hypermaxlevel;
    private final MutableBoolean makeHypermaxBold = new MutableBoolean(true);
    private asu enchant;
    private String customEnchantName = "";

    public afl(asu asu2) {
        this.enchant = asu2;
        this.maxLevel = new MutableInt(asu2.getMaxLevel());
        this.hypermaxlevel = new MutableInt(asu2.getHypermaxLevel());
        ais ais2 = aiP.getSkyblockAddons();
        this.defaultColor = ais2.globalColor.brk();
        this.maxColor = ais2.globalMaxColor.brk();
        this.hyperMaxColor = ais2.globalHyperMaxColor.brk();
    }

    public String getName() {
        if (this.enchant != asu.CUSTOM) {
            return this.enchant.getDisplayName();
        }
        return this.customEnchantName;
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public aCN axa() {
        return this.defaultColor;
    }

    public aCN axb() {
        return this.maxColor;
    }

    public aCN axc() {
        return this.hyperMaxColor;
    }

    public MutableBoolean axd() {
        return this.customDefaultColor;
    }

    public MutableBoolean axe() {
        return this.customMaxColor;
    }

    public MutableBoolean axf() {
        return this.customHypermaxColor;
    }

    public MutableInt axg() {
        return this.maxLevel;
    }

    public MutableInt axh() {
        return this.hypermaxlevel;
    }

    public MutableBoolean axi() {
        return this.makeHypermaxBold;
    }

    public asu awZ() {
        return this.enchant;
    }

    public void a(asu asu2) {
        this.enchant = asu2;
    }

    public String axj() {
        return this.customEnchantName;
    }

    public void fN(String string) {
        this.customEnchantName = string;
    }
}

