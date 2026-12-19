/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 */
package net.badlion.a;

import net.badlion.a.MT;
import net.badlion.a.UP;
import net.badlion.a.Wf;
import net.badlion.a.aCN;
import net.badlion.a.avQ;
import net.badlion.a.awa;
import net.badlion.a.awk;
import net.badlion.a.axJ;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.ayv;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.clientcommon.util.aF;
import org.joml.Vector2f;
import org.joml.Vector2fc;

public class awl {
    private final awk ckg;

    public awl(awk awk2) {
        this.ckg = awk2;
    }

    public void L(int n2, int n3, int n4, int n5) {
        this.N(n2, n3, n4, n5);
        this.O(n2, n3, n4, n5);
        this.M(n2, n3, n4, n5);
    }

    private void M(int n2, int n3, int n4, int n5) {
        UP uP2 = db.minecraft.UP();
        if (this.ckg.bka() != uP2.kA().ani()) {
            return;
        }
        aCN aCN2 = this.ckg.bjZ().bjE().bjI();
        float f2 = (float)uP2.lO();
        float f3 = (float)uP2.lQ();
        Vector2f vector2f = this.ckg.a((Vector2fc)new Vector2f(f2, f3), n4, n5);
        aF.glPushMatrix();
        aF.glTranslated((float)n2 + vector2f.x(), (float)n3 + vector2f.y(), 0.0);
        float f4 = 5.0f * Math.max(4.0f, this.ckg.bjW()) * this.ckg.bjZ().bjE().bjJ().floatValue();
        gI.a(aCN2.Ay());
        awa awa2 = this.ckg.bjZ().bjE().bjM();
        if (awa2 == awa.CROSS) {
            db.iW.aen();
            db.iW.adZ();
            float f5 = this.ckg.bjZ().bjE().bjJ().floatValue();
            float f6 = (float)n2 - vector2f.x();
            float f7 = (float)n4 - vector2f.x();
            float f8 = (float)n3 - vector2f.y();
            float f9 = (float)n5 - vector2f.y();
            Wf wf2 = db.ja;
            wf2.a(7, Wf.a.POSITION);
            wf2.A(f6, -f5, 0.0).endVertex();
            wf2.A(f6, f5, 0.0).endVertex();
            wf2.A(f7, f5, 0.0).endVertex();
            wf2.A(f7, -f5, 0.0).endVertex();
            wf2.A(-f5, f8, 0.0).endVertex();
            wf2.A(-f5, f9, 0.0).endVertex();
            wf2.A(f5, f9, 0.0).endVertex();
            wf2.A(f5, f8, 0.0).endVertex();
            wf2.RH();
        } else if (awa2 == awa.ARROW) {
            aF.glScalef(f4, f4, 1.0f);
            aF.glRotatef(uP2.WG(), 0.0f, 0.0f, 1.0f);
            db.iW.aen();
            db.iW.adZ();
            Wf wf3 = db.ja;
            wf3.a(4, Wf.a.POSITION);
            wf3.A(0.0, 1.0, 0.0).endVertex();
            wf3.A(0.75, -1.0, 0.0).endVertex();
            wf3.A(-0.75, -1.0, 0.0).endVertex();
            wf3.RH();
        } else if (awa2 == awa.DOT) {
            aF.glScalef(f4, f4, 1.0f);
            db.iW.aem();
            db.iW.adZ();
            db.minecraft.UM().q(avQ.ciY);
            db.iY.b(-1, -1, 0.0f, 0.0f, 52, 52, 1, 1, 52.0f, 52.0f);
            db.iW.aea();
            db.iW.aen();
        } else if (awa2 == awa.HEAD) {
            aF.glScalef(f4, f4, 1.0f);
            aF.glRotatef(uP2.WG(), 0.0f, 0.0f, 1.0f);
            db.iW.aem();
            db.iW.adZ();
            aF.glPushMatrix();
            aF.glRotatef(-uP2.WG(), 0.0f, 0.0f, 1.0f);
            this.ckg.bjZ().b(uP2, -1.0f, -1.0f, 1.5f);
            aF.glPopMatrix();
            db.iW.aea();
            db.iW.aen();
        }
        aF.glPopMatrix();
    }

    private void N(int n2, int n3, int n4, int n5) {
        boolean bl2 = this.ckg.bjZ().getGraphicModeSettings().iG().isTrue();
        axJ axJ2 = db.getInstance().getActiveModProfile().getWaypoints();
        if (axJ2.isEnabled() && !axJ2.isForceDisabled()) {
            axJ2.blE().forEach(axS2 -> {
                if (!axS2.isEnabled() || axS2.getName().equals("Deaths")) {
                    return;
                }
                for (axR axR2 : axS2.bmu()) {
                    axR2.i((axS)axS2).a(ayv.WORLD_DIMENSION, axR2.i((axS)axS2).a(ayv.WORLD_DIMENSION) == this.ckg.bka());
                    axR2.i((axS)axS2).a(ayv.SERVER_DIMENSION, axR2.i((axS)axS2).a(ayv.SERVER_DIMENSION) == this.ckg.bka());
                    if (!axR2.h((axS)axS2) || axR2.g((axS)axS2).bmh().isFalse()) {
                        axR2.i((axS)axS2).c(ayv.WORLD_DIMENSION);
                        axR2.i((axS)axS2).c(ayv.SERVER_DIMENSION);
                        continue;
                    }
                    axR2.i((axS)axS2).c(ayv.WORLD_DIMENSION);
                    axR2.i((axS)axS2).c(ayv.SERVER_DIMENSION);
                    Vector2f vector2f = this.ckg.a((Vector2fc)new Vector2f((float)axR2.getX(), (float)axR2.lg()), n4, n5);
                    aF.glPushMatrix();
                    aF.glTranslated((float)n2 + vector2f.x(), (float)n3 + vector2f.y(), 0.0);
                    float f2 = 5.0f * Math.max(4.0f, this.ckg.bjW());
                    aF.glScalef(f2, f2, 1.0f);
                    Wf wf2 = db.ja;
                    gI.a(axR2.g((axS)axS2).bmi().Ay());
                    wf2.a(6, Wf.a.POSITION);
                    wf2.A(-1.0, 0.0, 0.0).endVertex();
                    wf2.A(0.0, 1.0, 0.0).endVertex();
                    wf2.A(1.0, 0.0, 0.0).endVertex();
                    wf2.A(0.0, -1.0, 0.0).endVertex();
                    wf2.RH();
                    aF.glScalef(0.1f, 0.1f, 1.0f);
                    this.b(axR2.getName(), 0.0f, 15.0f, bl2);
                    aF.glPopMatrix();
                }
            });
        }
    }

    private void O(int n2, int n3, int n4, int n5) {
        axJ axJ2 = db.getInstance().getActiveModProfile().getWaypoints();
        axS axS3 = axJ2.blH().stream().filter(axS2 -> axS2.getName().equals("Deaths")).findFirst().orElse(null);
        if (axS3 == null || axS3.bmu().isEmpty()) {
            return;
        }
        db.iW.adZ();
        db.iW.aem();
        db.jl.c(gP.zA);
        for (axR axR2 : axS3.bmu()) {
            axR2.i(axS3).a(ayv.WORLD_DIMENSION, axR2.i(axS3).a(ayv.WORLD_DIMENSION) == this.ckg.bka());
            axR2.i(axS3).a(ayv.SERVER_DIMENSION, axR2.i(axS3).a(ayv.SERVER_DIMENSION) == this.ckg.bka());
            if (axR2.h(axS3) && axR2.g(axS3).bmh().isTrue()) {
                this.a(n2, n3, n4, n5, axR2);
            }
            axR2.i(axS3).c(ayv.WORLD_DIMENSION);
            axR2.i(axS3).c(ayv.SERVER_DIMENSION);
        }
        db.iW.aen();
        db.iW.aea();
    }

    private void a(int n2, int n3, int n4, int n5, axR axR2) {
        boolean bl2 = this.ckg.bjZ().getGraphicModeSettings().iG().isTrue();
        Vector2f vector2f = this.ckg.a((Vector2fc)new Vector2f((float)axR2.getX(), (float)axR2.lg()), n4, n5);
        float f2 = 10.0f * Math.max(4.0f, this.ckg.bjW());
        Wf wf2 = db.ja;
        gI.bindHexColorRGBA(-1);
        aF.glPushMatrix();
        aF.glTranslatef((float)n2 + vector2f.x() - f2 / 2.0f, (float)n3 + vector2f.y() - f2 / 2.0f, 1.0f);
        aF.glScalef(f2, f2, 1.0f);
        wf2.a(7, Wf.a.POSITION_TEX);
        wf2.A(0.0, 0.0, 0.0).b(0.0, 0.0).endVertex();
        wf2.A(1.0, 0.0, 0.0).b(1.0, 0.0).endVertex();
        wf2.A(1.0, 1.0, 0.0).b(1.0, 1.0).endVertex();
        wf2.A(0.0, 1.0, 0.0).b(0.0, 1.0).endVertex();
        wf2.RH();
        aF.glScalef(0.05f, 0.05f, 1.0f);
        this.b(axR2.getName(), 0.0f, 25.0f, bl2);
        aF.glPopMatrix();
    }

    private void b(String string, float f2, float f3, boolean bl2) {
        db.iW.aem();
        if (bl2) {
            float f4 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f, string);
            float f5 = 11.0f;
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2 - f4 / 2.0f, f3 - f5 / 2.0f, f5, string);
        } else {
            int n2 = db.minecraft.UO().cq(string);
            int n3 = db.minecraft.UO().abU();
            db.minecraft.UO().a(string, (int)f2 - n2 / 2, (int)f3 - n3 / 2, aCN.afV, 1.0f, true);
        }
        db.iW.aen();
    }
}

