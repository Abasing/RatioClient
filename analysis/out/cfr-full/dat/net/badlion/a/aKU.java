/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.akn;
import net.badlion.a.akp;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.clientcommon.util.ci;

public class aku
extends akn {
    private static final aCN brp = new aCN(-16711936);
    private Xk brB = null;

    public aku() {
        super(akp.SWIFTNESS);
    }

    @Override
    public void aIo() {
    }

    @Override
    public void aIp() {
        this.brB = null;
    }

    @Override
    public void KO() {
    }

    @Override
    public void cM(float f2) {
        if (this.brB == null) {
            return;
        }
        ci.a(this.brB, brp, 3.0f, false, false, f2);
    }

    @Override
    public void a(eL eL2) {
        Xk xk2 = eL2.kx();
        XX xX2 = db.minecraft.kA().k(xk2);
        if (xX2.amg() == 5) {
            this.brB = xk2;
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.dojoSwiftnessHelper.isTrue();
    }
}

