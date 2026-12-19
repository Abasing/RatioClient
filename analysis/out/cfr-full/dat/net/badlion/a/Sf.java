/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.PO;
import net.badlion.a.PP;
import net.badlion.a.PY;
import net.badlion.a.Qa;
import net.badlion.a.Qd;
import net.badlion.a.Qg;
import net.badlion.a.Qi;
import net.badlion.a.SA;
import net.badlion.a.SB;
import net.badlion.a.SC;
import net.badlion.a.SD;
import net.badlion.a.SE;
import net.badlion.a.SF;
import net.badlion.a.SG;
import net.badlion.a.SH;
import net.badlion.a.SI;
import net.badlion.a.SJ;
import net.badlion.a.SK;
import net.badlion.a.SL;
import net.badlion.a.SM;
import net.badlion.a.SN;
import net.badlion.a.SO;
import net.badlion.a.SP;
import net.badlion.a.SQ;
import net.badlion.a.SR;
import net.badlion.a.Sg;
import net.badlion.a.Sh;
import net.badlion.a.Si;
import net.badlion.a.Sj;
import net.badlion.a.Sk;
import net.badlion.a.Sl;
import net.badlion.a.Sm;
import net.badlion.a.Sn;
import net.badlion.a.So;
import net.badlion.a.Sp;
import net.badlion.a.Sq;
import net.badlion.a.Sr;
import net.badlion.a.Ss;
import net.badlion.a.St;
import net.badlion.a.Su;
import net.badlion.a.Sw;
import net.badlion.a.Sx;
import net.badlion.a.Sy;
import net.badlion.a.Sz;
import net.badlion.a.Ui;
import net.badlion.a.Um;
import net.badlion.a.Up;
import net.badlion.a.Wr;
import net.badlion.a.db;

public class Sf {
    private static final Um<Integer> aIP = new Sg();
    private static final Ui<Integer> aIQ = new Sr();
    private static final Up aIR = new SD(true);
    private static final Um<Float> aIS = new SM();
    private static final Ui<Float> aIT = new SN();
    private static final Um<Float> aIU = new SO();
    private static final Ui<Float> aIV = new SP();
    private static final Um<Float> aIW = new SQ();
    private static final Ui<Float> aIX = new SR();
    private static final Um<Integer> aIY = new Sh();
    private static final Ui<Integer> aIZ = new Si();
    private static final Um<Float> aJa = new Sj();
    private static final Ui<Float> aJb = new Sk();
    private static final Um<Integer> aJc = new Sl();
    private static final Um<Integer> aJd = new Sm();
    private static final Ui<Integer> aJe = new Sn();
    private static final Um<Float> aJf = new So();
    private static final Ui<Float> aJg = new Sp();
    private static final Um<Boolean> aJh = new Sq();
    private static final Ui<Boolean> aJi = new Ss();
    private static final Um<Integer> aJj = new St();
    private static final Ui<Integer> aJk = new Su();
    private static final Um<Boolean> aJl = new Sw();
    private static final Ui<Boolean> aJm = new Sx();
    private int y;
    private boolean aJn;
    public final AtomicReference<Wr> aJo = new AtomicReference();
    public final Wr aJp;

    public Sf(Wr wr2) {
        Integer[] integerArray;
        this.aJp = wr2;
        PP pP2 = db.jd.abS();
        pP2.Tn();
        pP2.b(new Sz(this)).b(new Sy(this));
        this.y = 54;
        this.aJn = true;
        pP2.b("Betterframes 1.5 - Badlion Client", 0x808080, new Qa(3, -11).TG());
        pP2.cx(30).a(PP.aGA.translate("options.videoTitle", new Object[0]), -1, new Qa(0, 19).TC().TB());
        PY pY2 = pP2.b(this.k(false, false), PP.a.aGH, new Integer[]{0, 1, 2}, aIP, aIQ).a(aIR).Tp();
        PY pY3 = pP2.a(this.k(false, false), PP.a.aGH, 2.0f, Sf.Ue() ? 32.0f : 16.0f, true, aIS, aIT).Tp();
        Qa qa2 = this.k(false, false);
        if (db.getInstance().fr().is1_19_3AndUp()) {
            Integer[] integerArray2 = new Integer[2];
            integerArray2[0] = 0;
            integerArray = integerArray2;
            integerArray2[1] = 1;
        } else {
            Integer[] integerArray3 = new Integer[3];
            integerArray3[0] = 0;
            integerArray3[1] = 1;
            integerArray = integerArray3;
            integerArray3[2] = 2;
        }
        PY pY4 = pP2.b(qa2, PP.a.aGH, integerArray, aIY, aIZ).Tp();
        PY pY5 = pP2.a(this.k(false, false), PP.a.aGH, 5.0f, Sf.Ue() ? 32.0f : 16.0f, true, aIU, aIV).Tp();
        PY pY6 = pP2.a(this.k(false, false), PP.a.aGH, 0.0f, 100.0f, true, aIW, aIX).a(false, PP.h("of.options.AO_LEVEL", 4)).Tp();
        ((Qg)pY6).e(new SA(this));
        PY pY7 = pP2.a(this.k(false, false), PP.a.aGH, 0.0f, 260.0f, true, aJa, aJb).Tp();
        AtomicReference<PY> atomicReference = new AtomicReference<PY>();
        SB sB2 = new SB(this, atomicReference);
        SC sC2 = new SC(this, sB2);
        PY pY8 = pP2.b(this.k(false, false), PP.a.aGH, Sf.Ud(), aJc, sC2).Tp();
        atomicReference.set(pY8);
        ((Qd)pY8).c(new SE(this, pY8, sC2));
        PY pY9 = pP2.b(this.k(false, false), PP.a.aGH, new Boolean[]{false, true}, aJh, aJi).Tp();
        PY pY10 = pP2.a(this.k(false, false), PP.a.aGH, 0.0f, 100.0f, true, aJf, aJg).Tp();
        PY pY11 = pP2.b(this.k(false, false), PP.a.aGH, new Integer[]{0, 1, 2}, aJd, aJe).Tp();
        PY pY12 = pP2.b(this.k(false, false), PP.a.aGH, new Integer[]{0, 1, 2}, aJj, aJk).a(false, PP.h("of.options.DYNAMIC_LIGHTS", 7)).Tp();
        PY pY13 = pP2.b(this.k(false, false), PP.a.aGH, new Boolean[]{false, true}, aJl, aJm).Tp();
        pY13.b(false, PP.h("of.options.DYNAMIC_FOV", 5));
        pP2.a(PP.aGA.translate("of.options.shaders", new Object[0]), this.k(false, true), PP.a.aGH, new SF(this));
        pP2.a(PP.aGA.translate("of.options.quality", new Object[0]), this.k(false, true), PP.a.aGH, new SG(this));
        pP2.a(PP.aGA.translate("of.options.details", new Object[0]), this.k(false, true), PP.a.aGH, new SH(this));
        pP2.a(PP.aGA.translate("of.options.performance", new Object[0]), this.k(false, true), PP.a.aGH, new SI(this));
        pP2.a(PP.aGA.translate("of.options.animations", new Object[0]), this.k(false, true), PP.a.aGH, new SJ(this));
        pP2.a(PP.aGA.translate("of.options.other", new Object[0]), this.k(false, true), PP.a.aGH, new SK(this));
        this.y += 2;
        pP2.a(PP.aGA.translate("gui.done", new Object[0]), this.k(true, true), PP.a.aGI, new SL(this, pP2, wr2));
        ((Qd)pY2).cB(db.minecraft.getGameSettings().ahG());
        ((Qi)pY3).c(Float.valueOf(db.minecraft.getGameSettings().agq()));
        ((Qd)pY4).cB(db.minecraft.getGameSettings().ahI());
        ((Qi)pY5).c(Float.valueOf(db.minecraft.getGameSettings().agr()));
        ((Qi)pY6).c(Float.valueOf(db.getInstance().fK().f("ofAoLevel", 1.0f).floatValue() * 100.0f));
        ((Qi)pY7).c(Float.valueOf(db.minecraft.getGameSettings().ahJ() ? 0.0f : (float)db.minecraft.getGameSettings().agp()));
        ((Qd)pY8).cB(db.minecraft.getGameSettings().aho());
        ((Qd)pY9).cB(db.minecraft.getGameSettings().ahO() ? 1 : 0);
        ((Qi)pY10).c(Float.valueOf(db.minecraft.getGameSettings().ahn() * 100.0f));
        ((Qd)pY11).cB(db.minecraft.getGameSettings().ahL());
        ((Qd)pY12).s(db.getInstance().fK().C("ofDynamicLights", 3));
        ((Qd)pY13).s(db.getInstance().fK().q("ofDynamicFov", true));
        PO pO2 = pP2.Tq();
        this.aJo.set(pO2.dd());
        db.minecraft.k(this.aJo.get());
    }

    private Qa k(boolean bl2, boolean bl3) {
        Qa qa2 = new Qa(bl2 ? 0 : (this.aJn ? -80 : 80), this.y);
        qa2.TB();
        qa2.TC();
        if (!bl2) {
            boolean bl4 = this.aJn = !this.aJn;
        }
        if (bl2 || this.aJn) {
            this.y += 21;
        }
        return qa2;
    }

    private static Integer[] Ud() {
        int n2;
        int n3 = db.minecraft.UH();
        int n4 = db.minecraft.UI();
        for (n2 = 1; n2 != 0 && n2 < n3 && n2 < n4 && n3 / (n2 + 1) >= 320 && n4 / (n2 + 1) >= 240; ++n2) {
        }
        if (db.minecraft.isUnicode() && n2 % 2 != 0) {
            ++n2;
        }
        Integer[] integerArray = new Integer[n2 + 1];
        for (int i2 = 0; i2 <= n2; ++i2) {
            integerArray[i2] = i2;
        }
        return integerArray;
    }

    private static boolean Ue() {
        for (String string : new String[]{"sun.arch.data.model", "com.ibm.vm.bitmode", "os.arch"}) {
            String string2 = System.getProperty(string);
            if (string2 == null || !string2.contains("64")) continue;
            return Runtime.getRuntime().maxMemory() >= 1000000000L;
        }
        return false;
    }

    static /* synthetic */ Integer[] Uf() {
        return Sf.Ud();
    }
}

