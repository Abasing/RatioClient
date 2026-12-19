/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Wf;
import net.badlion.a.aCN;
import net.badlion.a.db;

public class ale {
    public static void b(double d2, double d3, double d4, double d5, aCN aCN2) {
        double d6;
        if (d2 < d4) {
            d6 = d2;
            d2 = d4;
            d4 = d6;
        }
        if (d3 < d5) {
            d6 = d3;
            d3 = d5;
            d5 = d6;
        }
        int n2 = aCN2.Z((float)d2, (float)d3);
        int n3 = aCN2.Z((float)d4, (float)d3);
        int n4 = aCN2.Z((float)d4, (float)d5);
        int n5 = aCN2.Z((float)d2, (float)d5);
        float f2 = (float)(n2 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n2 & 0xFF) / 255.0f;
        float f6 = (float)(n3 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n3 & 0xFF) / 255.0f;
        float f10 = (float)(n4 >> 24 & 0xFF) / 255.0f;
        float f11 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n4 & 0xFF) / 255.0f;
        float f14 = (float)(n5 >> 24 & 0xFF) / 255.0f;
        float f15 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n5 & 0xFF) / 255.0f;
        Wf wf2 = db.ja;
        wf2.A(d4, d3, 0.0).B(f7, f8, f9, f6).endVertex();
        wf2.A(d2, d3, 0.0).B(f3, f4, f5, f2).endVertex();
        wf2.A(d2, d5, 0.0).B(f15, f16, f17, f14).endVertex();
        wf2.A(d4, d5, 0.0).B(f11, f12, f13, f10).endVertex();
    }

    public static void aKu() {
        db.iW.aen();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.dg(7425);
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_COLOR);
    }

    public static void aKv() {
        Wf wf2 = db.ja;
        wf2.RH();
        db.iW.dg(7424);
        db.iW.aea();
        db.iW.aem();
    }
}

