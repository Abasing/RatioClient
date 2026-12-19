/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.Vj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHf;
import net.badlion.a.db;

public class awx
implements aHf {
    @aBP
    private int effectId;
    @aBP
    private boolean enabled = true;
    @aBP
    private String displayName;
    @aBP
    private String customName;
    @aBP
    private final aCN nameColor = new aCN(-1, false);
    @aBP
    private final aCN timerColor = new aCN(-5592321, false);
    @aBP
    private int order = 99;
    private transient boolean subMenuOpen = false;

    public awx(Vj vj2) {
        this.effectId = vj2.getID();
        this.displayName = this.customName = db.minecraft.d(vj2.getName(), new Object[0]);
    }

    public void reset() {
        this.nameColor.setColor(-1);
        this.nameColor.setEnabled(false);
        this.timerColor.setColor(-5592321);
        this.timerColor.setEnabled(false);
        this.order = 99;
    }

    public int ZX() {
        return this.effectId;
    }

    public void fO(String string) {
        this.customName = string;
    }

    public String bkE() {
        return this.customName;
    }

    public aCN bkF() {
        if (!this.nameColor.isEnabled()) {
            return db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfn();
        }
        return this.nameColor;
    }

    public aCN bkG() {
        return this.nameColor;
    }

    public aCN bkH() {
        if (!this.timerColor.isEnabled()) {
            return db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfm();
        }
        return this.timerColor;
    }

    public aCN bkI() {
        return this.timerColor;
    }

    public int getOrder() {
        return this.order;
    }

    public void hs(int n2) {
        this.order = n2;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void setEnabled(boolean bl2) {
        this.enabled = bl2;
    }

    @Override
    public String apv() {
        return this.displayName.toUpperCase(Locale.ROOT);
    }

    @Override
    public String aqI() {
        return this.displayName.toUpperCase(Locale.ROOT);
    }

    @Override
    public String getName() {
        return this.displayName;
    }

    @Override
    public void setName(String string) {
        this.displayName = string;
    }

    @Override
    public boolean aqJ() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl2) {
        this.subMenuOpen = bl2;
    }

    @Override
    public boolean aqK() {
        return false;
    }

    @Override
    public void eI(boolean bl2) {
    }
}

