/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.LC;
import net.badlion.a.PO;
import net.badlion.a.PP;
import net.badlion.a.Qa;
import net.badlion.a.Qd;
import net.badlion.a.Qk;
import net.badlion.a.Ql;
import net.badlion.a.TA;
import net.badlion.a.TB;
import net.badlion.a.TC;
import net.badlion.a.TD;
import net.badlion.a.TE;
import net.badlion.a.TF;
import net.badlion.a.TG;
import net.badlion.a.TH;
import net.badlion.a.TI;
import net.badlion.a.TJ;
import net.badlion.a.TK;
import net.badlion.a.TL;
import net.badlion.a.TM;
import net.badlion.a.Ts;
import net.badlion.a.Tt;
import net.badlion.a.Tu;
import net.badlion.a.Tv;
import net.badlion.a.Tw;
import net.badlion.a.Tx;
import net.badlion.a.Ty;
import net.badlion.a.Tz;
import net.badlion.a.Uh;
import net.badlion.a.Ui;
import net.badlion.a.Um;
import net.badlion.a.Wr;
import net.badlion.a.aKC;
import net.badlion.a.aMJ;
import net.badlion.a.aMQ;
import net.badlion.a.db;
import net.badlion.a.gP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class Tr {
    private static final Logger LOGGER = LogManager.getLogger(Tr.class);
    private static final Um<Integer> aJZ = new Ts();
    private static final Um<Boolean> aKa = new TD();
    private static final Um<Boolean> aKb = new TG();
    private static final Um<Float> aKc = new TH();
    private static final Um<Float> aKd = new TI();
    private static final Um<Float> aKe = new TJ();
    private static final Um<a> aKf = new TK();
    private static final Ui<a> aKg = new TL();
    private static final Um<a> aKh = new TM();
    private static final Ui<a> aKi = new Tt();
    private int y = 15;
    private final PP aJI;

    public Tr(Wr wr2) {
        Float[] floatArray;
        Uh uh2 = PP.aGA;
        this.aJI = db.jd.abS().Tn().dw(uh2.translate("of.options.shadersTitle", new Object[0]));
        AtomicReference<PO> atomicReference = new AtomicReference<PO>();
        PP.a a2 = PP.a.aGK;
        Qk qk2 = this.aJI.a(new Tu(this, a2), 35, 45);
        Qd qd2 = (Qd)this.aJI.a(uh2.translate("of.options.shaders.shaderOptions", new Object[0]), new Qa(-a2.width / 2 - 10, -13).TG().TF().TB(), a2, new Tv(this, atomicReference)).Tp();
        this.b(qd2);
        Float[] floatArray2 = null;
        Float[] floatArray3 = null;
        for (aMQ booleanArray2 : db.jV.bGA()) {
            floatArray = new Ql(booleanArray2.cRw);
            qk2.a((Ql)floatArray);
            if (db.jV.bGz() == booleanArray2) {
                floatArray2 = floatArray;
            }
            if (booleanArray2 != aMJ.cRl) continue;
            floatArray3 = floatArray;
        }
        qk2.f(new Tw(this, qd2));
        if (!aKC.bEz()) {
            qk2.dy(LC.b("Support for shaders is work in progress", new Object[0]));
        }
        qk2.c((Ql)(floatArray2 == null ? floatArray3 : floatArray2));
        this.aJI.a(uh2.translate("of.options.shaders.shadersFolder", new Object[0]), new Qa(10, -13).TG().TA(), a2, new Tx(this));
        this.aJI.a("", new Qa(10 + a2.width, -13).TG().TA(), PP.a.aGN, new Ty(this));
        this.aJI.a(gP.yV, new Qa(20 + a2.width, -12).TG().TB(), new PP.a(PP.a.aGN.width - 8, PP.a.aGN.height - 8));
        this.aJI.a(uh2.translate("gui.done", new Object[0]), new Qa(0, -13).TG().TB().TC(), a2, new Tz(this, wr2));
        String string = "OpenGL: " + GL11.glGetString((int)7938) + ", " + GL11.glGetString((int)7936) + ", " + GL11.glGetString((int)7937);
        if (db.minecraft.UO().cq(string) + 3 >= db.minecraft.UJ()) {
            this.aJI.b(string, 0x808080, new Qa(3, -35).TA().TG());
        } else {
            this.aJI.b(string, 0x808080, new Qa(0, -35).TC().TB().TG());
        }
        Boolean[] booleanArray = new Boolean[]{Boolean.TRUE, Boolean.FALSE};
        floatArray = new Float[]{Float.valueOf(0.5f), Float.valueOf(0.6f), Float.valueOf(0.66f), Float.valueOf(0.75f), Float.valueOf(0.83f), Float.valueOf(0.9f), Float.valueOf(1.0f), Float.valueOf(1.16f), Float.valueOf(1.33f), Float.valueOf(1.5f), Float.valueOf(1.66f), Float.valueOf(1.8f), Float.valueOf(2.0f)};
        Qd<Integer> qd3 = this.a(new Integer[]{0, 2, 4}, 0, aJZ, this.dB("antialiasingLevel"), "ANTIALIASING", 7);
        Qd<Boolean> qd4 = this.a(booleanArray, true, aKa, this.dB("normalMapEnabled"), "NORMAL_MAP", 7);
        Qd<Boolean> qd5 = this.a(booleanArray, true, aKb, this.dB("specularMapEnabled"), "SPECULAR_MAP", 7);
        Qd<Float> qd6 = this.a(floatArray, Float.valueOf(1.0f), aKc, this.dB("renderResMul"), "RENDER_RES_MUL", 8);
        Qd<Float> qd7 = this.a(floatArray, Float.valueOf(1.0f), aKd, this.dB("shadowResMul"), "SHADOW_RES_MUL", 8);
        Qd<Float> qd8 = this.a(new Float[]{Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f)}, Float.valueOf(1.0f), aKe, this.dB("handDepthMul"), "HAND_DEPTH_MUL", 8);
        Qd<a> qd9 = this.a(a.values(), a.DEFAULT, aKf, aKg, "OLD_HAND_LIGHT", 7);
        Qd<a> qd10 = this.a(a.values(), a.DEFAULT, aKh, aKi, "OLD_LIGHTING", 8);
        if (qk2.TV() != null) {
            qd3.setDisabled(true);
            qd4.setDisabled(true);
            qd5.setDisabled(true);
            qd6.setDisabled(true);
            qd7.setDisabled(true);
            qd8.setDisabled(true);
            qd9.setDisabled(true);
            qd10.setDisabled(true);
            qd2.setDisabled(true);
        }
        qd3.s(db.getInstance().fM().C("antialiasingLevel", 0));
        qd4.s(db.getInstance().fM().q("normalMapEnabled", true));
        qd5.s(db.getInstance().fM().q("specularMapEnabled", true));
        qd6.s(db.getInstance().fM().f("renderResMul", 1.0f));
        qd7.s(db.getInstance().fM().f("shadowResMul", 1.0f));
        qd8.s(db.getInstance().fM().f("handDepthMul", 0.125f));
        String string2 = db.getInstance().fM().ac("oldHandLight", "default");
        String string3 = db.getInstance().fM().ac("oldLighting", "default");
        qd9.s("default".equals(string2) ? a.DEFAULT : ("true".equals(string2) ? a.ON : a.OFF));
        qd10.s("default".equals(string3) ? a.DEFAULT : ("true".equals(string3) ? a.ON : a.OFF));
        this.aJI.b(new TA(this, wr2));
        this.aJI.b(new TB(this));
        PO pO2 = this.aJI.Tq();
        pO2.setId("shaders");
        atomicReference.set(pO2);
        db.minecraft.k(((PO)atomicReference.get()).dd());
    }

    private void b(Qd qd2) {
        aMQ aMQ2 = db.jV.bGz();
        qd2.setDisabled(aMQ2 == aMJ.cRl || aMQ2 == aMJ.cRm);
    }

    private Qa a(PP.a a2) {
        return new Qa(-a2.width - 10, this.y += a2.height).TF();
    }

    private <V> Qd<V> a(V[] VArray, V v2, Um<V> um2, Ui<V> ui2, String string, int n2) {
        PP.a a2 = PP.a.aGK;
        AtomicReference<Qd> atomicReference = new AtomicReference<Qd>();
        TC tC2 = new TC(this, v2, atomicReference, ui2);
        Qd qd2 = (Qd)this.aJI.b(this.a(a2), a2, VArray, um2, tC2).a(false, PP.h("of.options.shaders." + string, n2)).Tp();
        atomicReference.set(qd2);
        qd2.c(new TE(this, qd2, tC2));
        return qd2;
    }

    private <V> Ui<V> dB(String string) {
        return new TF(this, string);
    }

    static /* synthetic */ PP a(Tr tr2) {
        return tr2.aJI;
    }

    static /* synthetic */ void a(Tr tr2, Qd qd2) {
        tr2.b(qd2);
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }

    private static enum a {
        ON("options.on"),
        OFF("options.off"),
        DEFAULT("Default");

        private final String display;

        private a(String string2) {
            this.display = string2;
        }

        public String toString() {
            return PP.aGA.translate(this.display, new Object[0]);
        }
    }
}

