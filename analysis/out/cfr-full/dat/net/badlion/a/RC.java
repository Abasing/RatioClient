/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.PP;
import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.RD;
import net.badlion.a.RE;
import net.badlion.a.RF;
import net.badlion.a.RG;
import net.badlion.a.RH;
import net.badlion.a.RI;
import net.badlion.a.RJ;
import net.badlion.a.RK;
import net.badlion.a.RL;
import net.badlion.a.RM;
import net.badlion.a.RN;
import net.badlion.a.RO;
import net.badlion.a.RP;
import net.badlion.a.RQ;
import net.badlion.a.RR;
import net.badlion.a.RS;
import net.badlion.a.RT;
import net.badlion.a.RU;
import net.badlion.a.RV;
import net.badlion.a.RW;
import net.badlion.a.RX;
import net.badlion.a.RY;
import net.badlion.a.RZ;
import net.badlion.a.ST;
import net.badlion.a.SY;
import net.badlion.a.Sa;
import net.badlion.a.Sb;
import net.badlion.a.Sc;
import net.badlion.a.Sd;
import net.badlion.a.Se;
import net.badlion.a.Uh;
import net.badlion.a.Ui;
import net.badlion.a.Um;
import net.badlion.a.Wr;
import net.badlion.a.Yl;
import net.badlion.a.aKC;
import net.badlion.a.aKF;
import net.badlion.a.aKN;
import net.badlion.a.aMa;
import net.badlion.a.abq;
import net.badlion.a.azX;
import net.badlion.a.db;

public class RC
extends ST {
    private static final int aIp = db.getInstance().fK().C("ofAaLevel", 0);
    private static final Float[] aIq = new Float[]{Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), Float.valueOf(6.0f), Float.valueOf(8.0f), Float.valueOf(12.0f), Float.valueOf(16.0f)};
    private static final Um<Float> aIr = new RD();
    private static final Ui<Float> aIs = new RO();
    private static final Ui<a> aIt = new RY();
    private static final Um<Float> aIu = new RZ();
    private static final Ui<Float> aIv = new Sa();
    private static final Um<Float> aIw = new Sb();
    private static final Ui<Float> aIx = new Sc();
    private static final Ui<Boolean> aIy = new Sd();
    private static final Ui<Boolean> aIz = new Se();
    private static final Ui<Integer> aIA = new RE();
    private static final Ui<Boolean> aIB = new RF();
    private static final Ui<Boolean> aIC = new RG();
    private static final Ui<Integer> aID = new RH();
    private static final Ui<Boolean> aIE = new RI();
    private static final Ui<Boolean> aIF = new RJ();
    private static final Ui<Boolean> aIG = new RK();
    private static final Ui<Boolean> aIH = new RL();
    private static final Ui<Boolean> aII = new RM();
    private static final Um<Float> aIJ = new RN();
    private static final Ui<Float> aIK = new RP();
    private static final Um<Float> aIL = new RQ();
    private static final Ui<Float> aIM = new RR();

    public RC(Wr wr2) {
        Object object;
        Uh uh2 = PP.aGA;
        PP pP2 = db.jd.abS().Tn().dw(uh2.translate("of.options.qualityTitle", new Object[0]));
        this.a(pP2);
        Boolean[] booleanArray = new Boolean[]{Boolean.FALSE, Boolean.TRUE};
        this.a(uh2.translate("options.mipmapLevels", new Object[0]), PP.h("options.mipmapLevels", 6), true, aIr, aIs, new Float[]{Float.valueOf(0.0f), Float.valueOf(4.0f)}, Float.valueOf(db.minecraft.getGameSettings().ahN()));
        this.aJB.b(new RS(this));
        this.a(uh2.translate("of.options.MIPMAP_TYPE", new Object[0]), PP.h("of.options.MIPMAP_TYPE", 6), true, null, aIt, a.values(), a.values()[db.getInstance().fK().C("ofMipmapType", 0)]);
        this.aJB.b(new RT(this));
        this.a(uh2.translate("of.options.AF_LEVEL", new Object[0]), PP.h("of.options.AF_LEVEL", 6), true, aIu, aIv, new Float[]{Float.valueOf(0.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), Float.valueOf(8.0f), Float.valueOf(16.0f)}, Float.valueOf(0.0f));
        int n2 = db.getInstance().fK().C("ofAaLevel", 0);
        if (n2 >= aIq.length || n2 < 0) {
            n2 = 0;
        }
        this.a(uh2.translate("of.options.AA_LEVEL", new Object[0]), PP.h("of.options.AA_LEVEL", 8), true, aIw, aIx, aIq, aIq[n2]);
        this.a(uh2.translate("of.options.EMISSIVE_TEXTURES", new Object[0]), PP.h("of.options.EMISSIVE_TEXTURES", 8), false, this.dz("of.options.EMISSIVE_TEXTURES"), aIy, booleanArray, db.jW.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(uh2.translate("of.options.RANDOM_ENTITIES", new Object[0]), PP.h("of.options.RANDOM_ENTITIES", 5), false, this.dz("of.options.RANDOM_ENTITIES"), aIz, booleanArray, db.jT.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(uh2.translate("of.options.BETTER_GRASS", new Object[0]), PP.h("of.options.BETTER_GRASS", 4), false, this.dA("of.options.BETTER_GRASS"), aIA, new Integer[]{1, 2, 3}, aKF.bEH());
        this.a(uh2.translate("of.options.BETTER_SNOW", new Object[0]), PP.h("of.options.BETTER_SNOW", 5), false, this.dz("of.options.BETTER_SNOW"), aIB, booleanArray, aKN.isActive());
        this.a(uh2.translate("of.options.CUSTOM_FONTS", new Object[0]), PP.h("of.options.CUSTOM_FONTS", 5), false, this.dz("of.options.CUSTOM_FONTS"), null, booleanArray, booleanArray[0]);
        PY pY2 = this.aJB.Tp();
        pY2.setDisabled(true);
        pY2.b(false, new String[]{LC.b("This feature is no longer supported and is obsolete.", new Object[0])});
        this.a(uh2.translate("of.options.CUSTOM_COLORS", new Object[0]), PP.h("of.options.CUSTOM_COLORS", 5), false, this.dz("of.options.CUSTOM_COLORS"), aIC, booleanArray, db.jU.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(uh2.translate("of.options.CONNECTED_TEXTURES", new Object[0]), PP.h("of.options.CONNECTED_TEXTURES", 8), false, this.dA("of.options.CONNECTED_TEXTURES"), aID, new Integer[]{1, 2, 3}, db.getInstance().fK().C("ofConnectedTextures", 3));
        this.a(uh2.translate("of.options.NATURAL_TEXTURES", new Object[0]), PP.h("of.options.NATURAL_TEXTURES", 8), false, this.dz("of.options.NATURAL_TEXTURES"), aIE, booleanArray, aMa.bGo() ? booleanArray[1] : booleanArray[0]);
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (yl2 != null) {
            object = yl2.getPackTweaks();
            boolean bl2 = db.getInstance().fK().q("ofCustomSky", true);
            ((abq)object).ars().setValue(bl2);
        }
        this.a(uh2.translate("of.options.CUSTOM_SKY", new Object[0]), PP.h("of.options.CUSTOM_SKY", 5), false, this.dz("of.options.CUSTOM_SKY"), aII, booleanArray, db.getInstance().fK().q("ofCustomSky", true) != false ? booleanArray[1] : booleanArray[0]);
        if (!db.iW.aeC()) {
            object = this.aJB.Tp();
            ((PY)object).setDisabled(true);
            ((PY)object).b(false, new String[]{LC.b("Your GPU doesn't support this feature (OpenGL 3.2 is needed)", new Object[0])});
        }
        this.a(uh2.translate("of.options.CUSTOM_ITEMS", new Object[0]), PP.h("of.options.CUSTOM_ITEMS", 5), false, this.dz("of.options.CUSTOM_ITEMS"), aIF, booleanArray, db.jX.isActive() ? booleanArray[1] : booleanArray[0]);
        this.a(uh2.translate("of.options.CUSTOM_ENTITY_MODELS", new Object[0]), PP.h("of.options.CUSTOM_ENTITY_MODELS", 5), false, this.dz("of.options.CUSTOM_ENTITY_MODELS"), aIG, booleanArray, booleanArray[0]);
        this.a(uh2.translate("of.options.CUSTOM_GUIS", new Object[0]), PP.h("of.options.CUSTOM_GUIS", 4), false, this.dz("of.options.CUSTOM_GUIS"), aIH, booleanArray, db.getInstance().fK().q("ofCustomGuis", true) != false ? booleanArray[1] : booleanArray[0]);
        this.a(uh2.translate("options.screenEffectScale", new Object[0]), PP.h("options.screenEffectScale", 5), true, aIJ, aIK, new Float[]{Float.valueOf(0.0f), Float.valueOf(100.0f)}, Float.valueOf((float)db.minecraft.getGameSettings().ahP() * 100.0f));
        this.a(uh2.translate("options.fovEffectScale", new Object[0]), PP.h("options.fovEffectScale", 5), true, aIL, aIM, new Float[]{Float.valueOf(0.0f), Float.valueOf(100.0f)}, Float.valueOf((float)db.minecraft.getGameSettings().ahQ() * 100.0f));
        pP2.a(uh2.translate("gui.done", new Object[0]), new Qa(new SY(-100, 179)), PP.a.aGI, new RU(this, pP2, wr2));
        pP2.b(new RV(this));
        object = pP2.Tq();
        db.minecraft.k(object.dd());
    }

    private Um<Boolean> dz(String string) {
        return new RW(this, string);
    }

    private Um<Integer> dA(String string) {
        return new RX(this, string);
    }

    static /* synthetic */ int Ub() {
        return aIp;
    }

    static /* synthetic */ Float[] Uc() {
        return aIq;
    }

    public static enum a {
        NEAREST,
        LINEAR,
        BILINEAR,
        TRILINEAR;


        public String toString() {
            return PP.aGA.translate("of.options.mipmap." + this.name().toLowerCase(Locale.ROOT), new Object[0]);
        }

        public static int getGlConstant() {
            if (!aKC.bEy()) {
                return 9986;
            }
            azX azX2 = db.getInstance().fK();
            int n2 = azX2.C("ofMipmapType", 0);
            boolean bl2 = azX2.C("ofAfLevel", 1) > 1 || azX2.C("ofAaLevel", 0) > 0;
            switch (n2) {
                case 0: {
                    return 9984;
                }
                case 1: {
                    return 9986;
                }
                case 2: {
                    return bl2 ? 9985 : 9986;
                }
                case 3: {
                    return bl2 ? 9987 : 9986;
                }
            }
            return 9986;
        }
    }
}

