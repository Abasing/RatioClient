/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Objects;
import java.util.Optional;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.ana;
import net.badlion.a.and;
import net.badlion.a.ane;
import net.badlion.a.asH;
import net.badlion.a.asI;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.cJ;
import net.badlion.clientcommon.util.ci;

public class anc {
    private final Xk bAu;
    private int bAv;
    private int bAw;
    private boolean bAx;
    private int bAy;

    public anc(Xk xk2) {
        this.bAv = -ana.aPn().miningDelay.intValue();
        this.bAu = xk2;
    }

    public void aPq() {
        if (this.bAx) {
            this.bAx = false;
            this.bAv = 0;
        }
        ++this.bAv;
        this.bAw = 0;
        this.aPt();
    }

    private int fS(int n2) {
        int n3 = this.getBlockStrength();
        if (n3 <= 0) {
            return 0;
        }
        int n4 = anc.a(n3, n2, false, false);
        return XG.O((int)((float)this.bAv * 9.0f / (float)n4), 0, 9);
    }

    public boolean aPr() {
        ++this.bAw;
        if (this.bAw > 1) {
            this.bAx = true;
        }
        return (double)this.bAw >= (double)(cJ.bgo() * 2 + 100) / 1000.0 * 20.0;
    }

    public boolean aPs() {
        return this.bAx && this.bAy != 9;
    }

    public void cM(float f2) {
        ci.a((double)this.bAu.getX() + 0.5, (double)this.bAu.getY() + 0.5, (double)this.bAu.getZ() + 0.5, String.valueOf(this.bAv), false, true, false, f2);
    }

    public Xk ZB() {
        return this.bAu;
    }

    public int fT(int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        if (n2 >= 0 && (n6 = (n5 = n2 * (n4 = anc.a(n3 = this.getBlockStrength(), ana.bAq, false, false)) / 9) + cJ.bgo() / 50 - 2) > this.bAv) {
            this.bAv = n6;
            this.aPt();
        }
        return this.bAy;
    }

    private void aPt() {
        int n2 = this.bAy;
        this.bAy = this.fS(ana.bAq);
        if (ana.aPn().clientSideSound.isTrue() && this.bAy == 9 && n2 < 9) {
            ane ane2 = null;
            if (ana.aPn().customSound.isTrue()) {
                ane2 = new ane(asI.bbn().stream().filter(asH2 -> Objects.equals(asH2.bbk(), ana.aPn().customSoundSound)).findFirst().map(asH::getResourceLocation).orElse(null), ana.aPn().customSoundVolume.getValue().floatValue(), 1.0f);
            } else if (db.minecraft.kA() != null) {
                XX xX2 = db.minecraft.kA().k(this.ZB());
                ane2 = xX2.amD();
            }
            if (ane2 != null && ane2.WC != null) {
                db.minecraft.a(ane2.WC, (ane2.bAz + 1.0f) / 2.0f, ane2.pitch * 0.8f, (float)this.ZB().getX() + 0.5f, (float)this.ZB().getY() + 0.5f, (float)this.ZB().getZ() + 0.5f);
            }
        }
    }

    private Optional<and> h(XX xX2) {
        return and.getType(xX2);
    }

    private int getBlockStrength() {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return 0;
        }
        XX xX2 = yc2.k(this.ZB());
        return this.h(xX2).map(and::getBlockStrength).orElseGet(() -> xX2.alW().akE() ? (int)(xX2.b(yc2, this.ZB()) * 10.0f) : 0);
    }

    private static int a(int n2, float f2, boolean bl2, boolean bl3) {
        int n3;
        if (bl2) {
            f2 *= 1.3f;
        }
        if (bl3) {
            f2 /= 5.0f;
        }
        if ((n3 = (int)Math.ceil((float)n2 * 30.0f / f2)) <= 4 && n3 >= 1) {
            return 4;
        }
        return n3;
    }

    public boolean aPu() {
        return !this.aPs() && this.getBlockStrength() > 0;
    }

    public boolean aPv() {
        return this.bAy == 9;
    }
}

