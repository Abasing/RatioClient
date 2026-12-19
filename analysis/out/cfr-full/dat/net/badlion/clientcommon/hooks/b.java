/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.util.Iterator;
import java.util.List;
import net.badlion.a.Uw;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;

public class b {
    public static void a(XX xX2, Xk xk2, double d2, double d3, double d4) {
        Object object;
        Uw uw2;
        List<List<Xk>> list = ais.bhn.b(xX2, xk2);
        Xe xe2 = db.minecraft.UU().ajX();
        boolean bl2 = db.iW.adU();
        if (bl2) {
            db.iW.adW();
        }
        db.iW.aen();
        db.iW.adZ();
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        aCN aCN2 = ais2.jungleAxeAOEIndicatorColor;
        if (list != null) {
            for (Xk object22 : list.get(0)) {
                uw2 = new Uw(object22).u(0.002f, 0.002f, 0.002f).v(-d2, -d3, -d4);
                b.a(xe2, uw2, aCN2, true);
            }
            for (Xk xk3 : list.get(1)) {
                object = ais2.jungleAxeAOEIndicatorColor.brk();
                ((aCN)object).dL(aCN2.getAlpha());
                uw2 = new Uw(xk3).u(0.002f, 0.002f, 0.002f).v(-d2, -d3, -d4);
                b.a(xe2, uw2, aCN2, true);
            }
        }
        Object object3 = ais.bhn.a(xk2, xe2);
        aCN2 = ais2.showBuildersWandOverlayColor;
        Iterator iterator = object3.iterator();
        while (iterator.hasNext()) {
            object = (Xk)iterator.next();
            uw2 = new Uw((Xk)object).u(0.002f, 0.002f, 0.002f).v(-d2, -d3, -d4);
            b.a(xe2, uw2, aCN2, false);
        }
        float f2 = db.minecraft.Vj().WG();
        object = Xe.getHorizontal(XG.w((double)(f2 * 4.0f / 360.0f) + 0.5) & 3);
        aCN2 = ais2.showBuildersRulerOverlayColor;
        if (db.minecraft.UP().lL()) {
            aCN2 = ais2.showBuildersRulerOverlayRemoveColor;
        }
        if (!(object3 = ais.bhn.b(xk2, (Xe)((Object)object))).isEmpty()) {
            Xk xk4 = (Xk)object3.get(object3.size() - 1);
            Uw uw3 = new Uw(xk4).u(0.002f, 0.002f, 0.002f);
            uw2 = new Uw((Xk)object3.get(0)).u(0.002f, 0.002f, 0.002f).a(uw3).v(-d2, -d3, -d4);
            b.a((Xe)((Object)object), uw2, aCN2, false);
        }
        db.iW.aem();
        if (bl2) {
            db.iW.adV();
        }
    }

    private static void a(Xe xe2, Uw uw2, aCN aCN2, boolean bl2) {
        Wf wf2 = db.ja;
        boolean bl3 = !bl2 && db.getInstance().getWrapper().getActiveModProfile().getBlockOverlay().getOneSideOnly().booleanValue();
        float f2 = aCN2.bqZ();
        float f3 = aCN2.bra();
        float f4 = aCN2.brb();
        float f5 = aCN2.getAlpha();
        if (aCN2.brj()) {
            f2 = (float)(W.getChromaColor(aCN2.brd(), uw2.minX, uw2.minY, uw2.minZ) >> 16 & 0xFF) / 255.0f;
            f3 = (float)(W.getChromaColor(aCN2.brd(), uw2.maxX, uw2.minY, uw2.maxZ) >> 8 & 0xFF) / 255.0f;
            f4 = (float)(W.getChromaColor(aCN2.brd(), uw2.minX, uw2.maxY, uw2.maxZ) & 0xFF) / 255.0f;
        }
        wf2.a(7, Wf.a.POSITION_COLOR);
        if (xe2 == Xe.SOUTH || !bl3) {
            wf2.A(uw2.maxX, uw2.minY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.maxY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.maxY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.minY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            if (bl3) {
                wf2.RH();
                return;
            }
        }
        if (xe2 == Xe.NORTH || !bl3) {
            wf2.A(uw2.minX, uw2.minY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.maxY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.maxY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.minY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            if (bl3) {
                wf2.RH();
                return;
            }
        }
        if (xe2 == Xe.UP || !bl3) {
            wf2.A(uw2.minX, uw2.maxY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.maxY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.maxY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.maxY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            if (bl3) {
                wf2.RH();
                return;
            }
        }
        if (xe2 == Xe.DOWN || !bl3) {
            wf2.A(uw2.minX, uw2.minY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.minY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.minY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.minY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            if (bl3) {
                wf2.RH();
                return;
            }
        }
        if (xe2 == Xe.EAST || !bl3) {
            wf2.A(uw2.maxX, uw2.minY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.minY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.maxY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.maxX, uw2.maxY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            if (bl3) {
                wf2.RH();
                return;
            }
        }
        if (xe2 == Xe.WEST || !bl3) {
            wf2.A(uw2.minX, uw2.minY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.minY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.maxY, uw2.maxZ).B(f2, f3, f4, f5).endVertex();
            wf2.A(uw2.minX, uw2.maxY, uw2.minZ).B(f2, f3, f4, f5).endVertex();
        }
        wf2.RH();
    }
}

