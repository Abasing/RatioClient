/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.util;

import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.WF;
import net.badlion.a.Wf;
import net.badlion.a.Xi;
import net.badlion.a.Yl;
import net.badlion.a.aBS;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bK;
import net.badlion.clientcommon.util.bz;
import org.joml.Vector3dc;

public class by {
    private static final boolean cHk = db.getInstance().fr().is1_12AndUp();
    private static final boolean aUw = db.getInstance().fr().is1_17AndUp();

    public static boolean ak(UI uI2) {
        db db2 = db.getInstance();
        Yl yl2 = db2.getWrapper().getActiveModProfile();
        if (yl2.getBetterframesConfig().getOcclusionCulling() == dF.f.OFF) {
            return false;
        }
        if (WF.aif()) {
            return false;
        }
        aBS aBS2 = db2.fr();
        if (aBS2.is1_7()) {
            return false;
        }
        if (aBS2.is1_18AndUp() && yl2.getShaders().isEnabled()) {
            return false;
        }
        boolean bl2 = uI2.WL();
        if (bl2 && !uI2.WM() || uI2.Xa() || uI2.WW()) {
            Object object;
            Vg vg2 = uI2.Xb();
            if (vg2 != null && (object = vg2.aaN()) != null && object.ej("CustomModelData")) {
                return false;
            }
            object = uI2.XC();
            if (bl2) {
                object = object.C(0.3, 0.3, 0.3);
                if (!cHk) {
                    object = object.B(0.0, 1.8, 0.0);
                }
                if (aUw) {
                    object = object.C(0.3, 0.3, 0.3);
                }
            }
            boolean bl3 = db.minecraft.getRenderManager().a((Xi)object);
            boolean bl4 = uI2.XH();
            uI2.dz(bl3);
            return by.a(uI2, (Xi)object, !bl4 && bl3);
        }
        return false;
    }

    private static boolean a(UI uI2, Xi xi2, boolean bl2) {
        boolean bl3 = false;
        bK bK2 = uI2.XI();
        if (bK2 == null) {
            bK2 = new bK();
            uI2.a(bK2);
            bl3 = true;
        }
        if (!bl3 && bK2.hD(bl2)) {
            return true;
        }
        if (!bK2.bCJ()) {
            Vector3dc vector3dc = db.ja.afe();
            double d2 = vector3dc.x();
            double d3 = vector3dc.y();
            double d4 = vector3dc.z();
            xi2 = xi2.D(-d2, -d3, -d4);
            bK2.start();
            by.e(xi2);
            bK2.end();
        }
        return false;
    }

    public static void update() {
        db.minecraft.q(new bz());
    }

    private static void e(Xi xi2) {
        db.iW.adS();
        db.iW.aej();
        db.iW.dM(false);
        db.iW.b(false, false, false, false);
        Wf wf2 = db.ja;
        double d2 = xi2.aje();
        double d3 = xi2.ajf();
        double d4 = xi2.ajg();
        double d5 = xi2.ajh();
        double d6 = xi2.aji();
        double d7 = xi2.ajj();
        wf2.a(8, Wf.a.POSITION);
        wf2.A(d5, d6, d7).endVertex();
        wf2.A(d5, d6, d4).endVertex();
        wf2.A(d2, d6, d7).endVertex();
        wf2.A(d2, d6, d4).endVertex();
        wf2.A(d2, d3, d7).endVertex();
        wf2.A(d2, d3, d4).endVertex();
        wf2.A(d2, d6, d4).endVertex();
        wf2.A(d2, d3, d4).endVertex();
        wf2.A(d5, d6, d4).endVertex();
        wf2.A(d5, d3, d4).endVertex();
        wf2.A(d5, d6, d7).endVertex();
        wf2.A(d5, d3, d7).endVertex();
        wf2.A(d2, d6, d7).endVertex();
        wf2.A(d2, d3, d7).endVertex();
        wf2.A(d2, d3, d7).endVertex();
        wf2.A(d5, d3, d7).endVertex();
        wf2.A(d2, d3, d4).endVertex();
        wf2.A(d5, d3, d4).endVertex();
        wf2.RH();
        db.iW.b(true, true, true, true);
        db.iW.dM(true);
        db.iW.aei();
        db.iW.adT();
    }
}

