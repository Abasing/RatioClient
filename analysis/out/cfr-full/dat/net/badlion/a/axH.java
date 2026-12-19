/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.auh;
import net.badlion.a.axf;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.a.nc;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class axh
extends bF {
    @aBP
    private final MutableBoolean toggled = new MutableBoolean(true);
    private final transient l quadrant;
    private final transient int clA;
    private final transient int clB;
    private final transient auh aUF = new auh(this);
    protected transient int clC;
    protected transient int clD;

    public axh(String string, l l2, int n2, int n3, int n4, int n5) {
        super(string, "", false, new Yv[0]);
        this.quadrant = l2;
        this.clA = n2;
        this.clB = n3;
        this.clC = n4;
        this.clD = n5;
        this.cdb = true;
        this.horizontalAlignment = null;
        this.verticalAlignment = null;
        this.setShowInModslist(false);
    }

    protected void a(alo<?> alo2) {
    }

    @Override
    public void refreshSettingsPage() {
        nc nc2 = db.getInstance().fI().r(nc.rb());
        if (nc2 != null) {
            nc2.d(this.getParentMod());
        }
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || this.toggled.isFalse()) {
            return;
        }
        boolean bl2 = db.getInstance().fD().isOpen();
        if (!bl2 && !db.minecraft.Vt()) {
            return;
        }
        if (this.mz() != null && event instanceof fC) {
            if (this.getGraphicModeSettings().jg().isEnabled()) {
                this.aUF.c(0.0f, 0.0f, this.clC, this.clD, this.getGraphicModeSettings().jg());
            }
            this.bn(this.clC, this.clD);
            this.eF(bl2);
            this.aDZ();
        }
    }

    protected void b(MutableInt mutableInt, float f2, float f3, String string, aCN aCN2) {
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = db.minecraft.UO().cq(string);
        l l2 = this.mz().getQuadrant();
        if (l2.isCenter()) {
            f4 = (float)((double)this.mz().getWidth() / this.getScaleX() / 2.0);
            f4 -= f6;
            f2 = 0.0f;
        }
        if (l2.isRightSide()) {
            f4 -= (float)((double)(f6 * 2.0f) - (double)this.mz().getWidth() / this.getScaleX());
            f2 *= -1.0f;
        }
        aF.glPushMatrix();
        aF.glTranslatef(f4 += f2, f5 += f3, 0.0f);
        this.a(mutableInt, 0.0f, 0.0f, string, false, aCN2);
        aF.glPopMatrix();
    }

    @Override
    public void init() {
        super.init();
        d d2 = new d(this.quadrant, (float)this.clA / 1920.0f, (float)this.clB / 1080.0f, 1.0f);
        this.h(d2);
    }

    @Override
    public void reset() {
        super.reset();
        this.toggled.setFalse();
    }

    @Override
    public boolean isCurrentlyEnabled() {
        return this.toggled.isTrue() && this.isEnabled();
    }

    @Override
    public String getName() {
        return "Speedrun-" + super.getName();
    }

    public String aMm() {
        return this.name;
    }

    @Override
    public Ys getParentMod() {
        return this.getActiveModProfile().getSpeedrunMod();
    }

    protected axf blf() {
        return (axf)this.getParentMod();
    }

    @Override
    public boolean apI() {
        return false;
    }

    public MutableBoolean aoC() {
        return this.toggled;
    }
}

