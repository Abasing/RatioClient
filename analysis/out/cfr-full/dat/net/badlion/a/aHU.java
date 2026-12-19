/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.WC;
import net.badlion.a.afR;
import net.badlion.a.agB;
import net.badlion.a.ahX;
import net.badlion.a.ahZ;
import net.badlion.a.db;
import net.badlion.a.yQ;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;

public abstract class ahU {
    private static float bfV = 0.0f;
    private static float bfW = 70.0f;
    protected ahX bfX;
    protected long tL;
    private boolean bfY = false;
    private boolean bfZ = false;

    protected abstract void aBB();

    protected abstract void endUpdate();

    protected abstract void P(float var1, float var2);

    protected abstract void Q(float var1, float var2);

    protected abstract void R(float var1, float var2);

    protected abstract void S(float var1, float var2);

    protected abstract void T(float var1, float var2);

    protected abstract void U(float var1, float var2);

    public static float aBC() {
        return bfV;
    }

    public static void cS(float f2) {
        bfV = f2;
    }

    public static void aBD() {
        bfV = 0.0f;
    }

    public static float aBE() {
        return bfW;
    }

    public static void cT(float f2) {
        bfW = f2;
    }

    public static void aBF() {
        bfW = 0.0f;
    }

    public ahU(ahX ahX2) {
        this.bfX = ahX2;
    }

    public void aBG() {
        WC wC2 = db.minecraft.getGameSettings();
        boolean bl2 = wC2.agG().ahW();
        boolean bl3 = wC2.agH().ahW();
        boolean bl4 = wC2.agI().ahW();
        boolean bl5 = wC2.agJ().ahW();
        boolean bl6 = wC2.agK().ahW();
        boolean bl7 = wC2.agL().ahW();
        yQ yQ2 = db.getInstance().fI();
        if (yQ2.Ab() != null) {
            if (bl2) {
                wC2.agG().setPressed(false);
            } else if (bl3) {
                wC2.agH().setPressed(false);
            } else if (bl4) {
                wC2.agI().setPressed(false);
            } else if (bl5) {
                wC2.agJ().setPressed(false);
            } else if (bl6) {
                wC2.agK().setPressed(false);
            } else if (bl7) {
                wC2.agL().setPressed(false);
            }
            return;
        }
        UI uI2 = db.minecraft.Vj();
        if (bl7 && !uI2.lb()) {
            UP uP2 = db.minecraft.UP();
            uP2.x(uI2.lO(), uI2.lP(), uI2.lQ());
            db.minecraft.d(uP2);
        }
        this.aBB();
        float f2 = db.minecraft.UP().WH();
        float f3 = db.minecraft.UP().WG();
        if (bl2 != bl4) {
            if (bl2) {
                this.P(f2, f3);
            } else {
                this.Q(f2, f3);
            }
        }
        if (bl3 != bl5) {
            if (bl5) {
                this.R(f2, f3);
            } else {
                this.S(f2, f3);
            }
        }
        if (bl6 != bl7) {
            if (bl6) {
                this.T(f2, f3);
            } else {
                this.U(f2, f3);
            }
        }
        this.endUpdate();
        this.aBI();
        this.tL = System.currentTimeMillis();
    }

    public ahX aBH() {
        return this.bfX;
    }

    public void eY(boolean bl2) {
        this.bfY = bl2;
    }

    public void eZ(boolean bl2) {
        this.bfZ = bl2;
    }

    private void aBI() {
        if (this.bfY == this.bfZ) {
            return;
        }
        long l2 = System.currentTimeMillis() - this.tL;
        double d2 = Math.min(1.0, (double)l2 / 1000.0);
        if (this.bfY) {
            bfV = aP.bBE() ? (float)((double)bfV + 80.0 * d2) : (float)((double)bfV + 16.0 * d2);
        }
        if (this.bfZ) {
            bfV = aP.bBE() ? (float)((double)bfV - 80.0 * d2) : (float)((double)bfV - 16.0 * d2);
        }
    }

    public void tick() {
        boolean bl2 = db.minecraft.getGameSettings().agR().ahW();
        if (bl2) {
            this.bfX.dO();
        }
    }

    public void disable() {
    }

    public static void aBJ() {
        if (ahU.aBK()) {
            db.iW.A(bfV, 0.0f, 0.0f, 1.0f);
            aF.glRotatef(bfV, 0.0f, 0.0f, 1.0f, false);
        }
    }

    public static boolean aBK() {
        ahX ahX2;
        if (!db.getInstance().fC().ayv()) {
            return false;
        }
        return bfV != 0.0f && (ahX2 = db.getInstance().fC().wr().aBL()) != null && !ahX2.dK();
    }

    public static void cU(float f2) {
        afR afR2 = db.getInstance().fC();
        ahU ahU2 = afR2.wr().aBO();
        if (ahU2 instanceof ahZ) {
            ((ahZ)ahU2).cV(f2);
        }
    }

    public static float lY() {
        afR afR2 = db.getInstance().fC();
        agB agB2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
        if (afR2.ayt().ayU() && !agB2.bdQ) {
            agB2.bdQ = true;
        }
        return agB2.lY();
    }

    public static int aAi() {
        agB agB2 = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
        return agB2.aAi();
    }
}

