/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Fj;
import net.badlion.a.LC;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qH;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class yq
extends qH {
    private final Ae SX;
    private final Ah SY;
    private final Ah SZ;
    private final Fj Ta;
    private boolean Tb = false;

    public yq(yM yM2) {
        super(false);
        this.b(yM2);
        this.aM(true);
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[1];
        zu[] zuArray3 = new zu[4];
        zuArray3[0] = ((zu)((Ae)new Ae(gP.uA).bx(true)).a(Ae.a.VERTICAL)).bT("blc4-optimise-fps-popup-blc-icon");
        this.SY = (Ah)new Ah(LC.b("Awesome, we are now making the", new Object[0])).bT("blc4-optimise-fps-popup-text");
        zuArray3[1] = this.SY;
        this.SZ = (Ah)new Ah(LC.b("required update to your settings", new Object[0])).bT("blc4-optimise-fps-popup-text");
        zuArray3[2] = this.SZ;
        this.Ta = (Fj)new Fj().bT("blc4-optimise-fps-popup-loading-bar");
        zuArray3[3] = this.Ta;
        this.SX = (Ae)((Ae)((zu)((Ae)new Ae(gP.uP).bx(true)).a(Ae.a.VERTICAL)).bT("blc4-optimise-fps-popup-image")).d(zuArray3);
        zuArray2[0] = this.SX;
        zuArray[0] = ((zt)new zt().bT("blc4-optimise-fps-popup-image-wrapper")).d(zuArray2);
        Object t2 = ((zt)new zt().bT("blc4-optimise-fps-popup-container")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.zc();
    }

    private void zc() {
        dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        long l2 = 1000L;
        db.jp.b(() -> {
            if (db.iV.isPresent()) {
                db.iV.get().Wi();
            }
            dF2.getFpsBoost().setValue(true);
            dF2.getWorldOptimization().setValue(true);
            dF2.getTileEntityBatching().setValue(true);
            dF2.getAdvancedFpsBoost().setValue(true);
            dF2.getGpuFencingThreshold().setValue(1.0);
            dF2.getOptimizedEntityMovement().setValue(true);
            dF2.getSmoothLightning().setValue(true);
            dF2.setOcclusionCulling(dF.f.PERFORMANCE);
            dF2.setChunkLoadingSpeed(dF.b.PERFORMANCE);
            this.Ta.aG(0.33f);
        }, l2);
        db.jp.b(() -> {
            dF2.getDisablePortalTextures().setValue(true);
            this.Ta.aG(0.67f);
        }, l2 += 2000L);
        db.jp.b(() -> {
            this.Ta.aG(1.0f);
            this.SY.ca(LC.b("All done! Enjoy your optimized", new Object[0]));
            this.SY.oA();
            this.SZ.ca(LC.b("gaming experience.", new Object[0]));
            this.SZ.oA();
            this.SX.Bl();
        }, l2 += 1200L);
        db.jp.b(() -> {
            this.Tb = true;
            this.close(true);
        }, l2 += 2000L);
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
    }
}

