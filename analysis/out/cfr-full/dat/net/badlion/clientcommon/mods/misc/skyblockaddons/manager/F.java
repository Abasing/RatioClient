/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UP;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fq;

public class f
extends aiP {
    private int bjR = 0;
    private int bjS = 100;
    private int bjT = 100;
    private int bjU;
    private int bjV = 100;
    private int bjW = 0;
    private boolean bjX = false;
    private Integer bjY = null;
    private int bjZ;
    private long bka = 0L;
    private int bkb = -1;
    private int bkc = 0;
    @aiG
    private final ajZ.a bkd = new ajZ.a().aHW().a(ake.STARTS_WITH, "Used ").a(() -> this.bjX).a((aka aka2, Matcher matcher) -> {
        String string = aka2.qE.ajo();
        if (!string.endsWith("Mana)")) {
            return;
        }
        String[] stringArray = aka2.qE.ajo().split(Pattern.quote("! ("));
        if (stringArray.length < 2) {
            return;
        }
        try {
            this.fg(this.aEu() - Integer.parseInt(stringArray[1].split(Pattern.quote(" Mana)"))[0]));
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    });

    @aBP
    public boolean shouldRenderFoodAndArmorBars() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return !ais2.isEnabled() || !asw.isOnSkyblock() || !ais2.hideFoodAndArmorBars.isTrue();
    }

    @aBP
    public boolean shouldRenderHealthBar() {
        asw asw2;
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.hideVanillaHealthBarInRift.isTrue() && asw.isInTheRift() && (asw2 = asw.getCurrentLocation()) != asw.OUBLIETTE && asw2 != asw.STILLGORE_CHATEAU && asw2 != asw.FAIRYLOSPHER_TOWER && asw.isInTheRift()) {
            return false;
        }
        return !ais2.isEnabled() || !asw.isOnSkyblock() || !ais2.hideVanillaHealthBar.isTrue();
    }

    @aBP
    public boolean shouldRenderExperienceBar() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return !ais2.isEnabled() || !asw.isInTheRift() || !ais2.hideExperienceBarInRift.isTrue();
    }

    @aiG
    private void a(fq fq2) {
        UP uP2;
        long l2 = System.currentTimeMillis();
        if (this.bjY != null && l2 - this.bka > 3000L) {
            this.bjY = null;
        }
        if ((uP2 = db.minecraft.UP()) != null) {
            this.bjT = Math.round((float)this.bjV * (uP2.Xs() / uP2.YB()));
        }
    }

    @aiK(aDT=20)
    private void aEt() {
        if (this.bjX) {
            this.bjR += this.bjS / 50;
            if (this.bjR > this.bjS) {
                this.bjR = this.bjS;
            }
        }
        if (this.bjT != this.bjZ) {
            this.bjY = this.bjT - this.bjZ;
            this.bka = System.currentTimeMillis();
            this.bjZ = this.bjT;
        }
    }

    public int aEu() {
        return this.bjR;
    }

    public void fg(int n2) {
        this.bjR = n2;
    }

    public int aEv() {
        return this.bjS;
    }

    public void fh(int n2) {
        this.bjS = n2;
    }

    public int aEw() {
        return this.bjT;
    }

    public int aEx() {
        return this.bjV;
    }

    public void fi(int n2) {
        this.bjV = n2;
    }

    public void fj(int n2) {
        int n3 = n2 - this.bjT;
        this.bjU = n3 >= 5 ? n3 : 0;
    }

    public int aEy() {
        return this.bjU;
    }

    public int aEz() {
        return this.bjW;
    }

    public void fk(int n2) {
        this.bjW = n2;
    }

    boolean aEA() {
        return this.bjX;
    }

    public void ff(boolean bl2) {
        this.bjX = bl2;
    }

    public Integer aEB() {
        return this.bjY;
    }

    public int aEC() {
        return this.bkb;
    }

    public void fl(int n2) {
        this.bkb = n2;
    }

    public int aED() {
        return this.bkc;
    }

    public void fm(int n2) {
        this.bkc = n2;
    }
}

