/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Aw;
import net.badlion.a.Ay;
import net.badlion.a.Dg;
import net.badlion.a.EA;
import net.badlion.a.Er;
import net.badlion.a.Es;
import net.badlion.a.Fe;
import net.badlion.a.IB;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Iq;
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.gz;
import net.badlion.a.qk;
import net.badlion.a.wE;
import net.badlion.a.wF;
import net.badlion.a.wz;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.co;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class wD
extends wz {
    protected final gz DP = new gz();
    private Ab<?> Rr;
    private Ah<?> Rs;
    private AC<?> Rt;
    private boolean Ru;

    public wD() {
        this.zy().bg(false);
        this.zy().bf(true);
        boolean bl2 = this.Ru = db.minecraft.kA() != null;
        if (this.Ru) {
            this.aT(true);
        }
    }

    @Override
    protected wF sO() {
        return wF.NONE;
    }

    @Override
    public List<zV.a> c(wF wF2) {
        if (wF2.equals(wF.NONE)) {
            return this.xF();
        }
        return super.c(wF2);
    }

    protected Es<?> sM() {
        boolean bl2 = db.minecraft.kA() != null;
        return new EA(!bl2);
    }

    @Override
    protected Es<?> sN() {
        boolean bl2 = db.minecraft.kA() != null;
        String string = "center-blcs-menu-container";
        Es<?> es2 = this.sM();
        if (!bl2 && es2.st() != null) {
            es2.x(es2.st());
        }
        if (!bl2 || es2.st() == null) {
            string = "center-blcs-menu-container-out-game";
        }
        this.Rt = (AC)new AC("lite-cmm-mod-options-header-back", gP.wN).f(() -> {
            this.BI.Eg().cf("");
            this.b(wF.NONE, null);
        });
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[2];
        this.Rs = (Ah)new Ah(LC.b(this.Rk.getName(), new Object[0])).bT("lite-cmm-mod-options-header-title");
        this.Rr = (Ab)((Ab)new Ab().bT("lite-settings-center-blcs-menu-container-header")).y(this.Rs);
        zuArray2[0] = this.Rr;
        this.Ew = ((zV)new zV().bT("lite-settings-center-blcs-menu-container-search")).n((Collection<zV.a>)this.c(this.Rk));
        zuArray2[1] = this.Ew;
        zuArray[0] = ((zt)new zt().bT(string)).d(zuArray2);
        return (Es)es2.d(zuArray);
    }

    private void xE() {
        this.g(this.Rk.getName(), this.Rk != wF.NONE);
    }

    private void g(String string, boolean bl2) {
        if (this.Rr != null) {
            this.Rr.rE();
            this.Rr.Bi();
            if (bl2) {
                this.Rr.y(this.Rt);
            }
            this.Rr.y(this.Rs);
            this.Rs.ca(string);
            this.Rr.k(this);
            this.Rr.bm(true);
        }
    }

    @Override
    protected void b(wF wF2, List<zV.a> list) {
        super.b(wF2, list);
        this.g(this.Rk.getName(), this.Rk != wF.NONE);
    }

    @Override
    protected void sP() {
        if (db.minecraft.kA() == null) {
            return;
        }
        if (this.FJ instanceof EA) {
            ((EA)this.FJ).DJ();
            ((EA)this.FJ).ss();
        }
    }

    @Override
    protected zV.a a(String string, String string2, String string3, MutableBoolean mutableBoolean, cx<MutableBoolean> cx2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Aw(mutableBoolean, cx2).bT("lite-blcs-menu-mod-option-toggle"), new Ah(LC.b(string2, new Object[0])).bT("lite-blcs-menu-mod-option-label")});
        if (mutableBoolean instanceof az && ((az)mutableBoolean).bBu() && ((az)mutableBoolean).getForceReason() != null) {
            this.a((zu<?>)t2, ((az)mutableBoolean).getForceReason());
        } else if (string3 != null) {
            this.a((zu<?>)t2, string3);
        }
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    @Override
    protected zV.a a(String string, String string2, String string3, MutableBoolean mutableBoolean, cx<MutableBoolean> cx2, co<List<String>> co2) {
        List<String> list;
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Aw(mutableBoolean, cx2).bT("lite-blcs-menu-mod-option-toggle"), new Ah(LC.b(string2, new Object[0])).bT("lite-blcs-menu-mod-option-label")});
        boolean bl2 = false;
        if (mutableBoolean instanceof az && ((az)mutableBoolean).bBu() && ((az)mutableBoolean).getForceReason() != null) {
            this.a((zu<?>)t2, ((az)mutableBoolean).getForceReason());
            bl2 = true;
        } else if (string3 != null) {
            this.a((zu<?>)t2, string3);
        }
        if (!bl2 && (list = co2.get()) != null && !list.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(LC.b("Conflicts", new Object[0]));
            stringBuilder.append(":\n");
            for (String string4 : list) {
                stringBuilder.append(string4);
                stringBuilder.append("\n");
            }
            ((zu)t2).y((zu<?>)new Er(this.ED, gP.uT.nz(), stringBuilder.toString(), new aCN(W.E(1.0f, 0.8627f, 0.3765f, 0.1412f))).bT("mod-option-error-icon"));
        }
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    @Override
    protected zV.a a(String string, String string2, DecimalFormat decimalFormat, float f2, float f3, float f4, MutableDouble mutableDouble, Iq.a a2) {
        return this.a(string, string2, null, decimalFormat, f2, f3, f4, mutableDouble, a2);
    }

    @Override
    protected zV.a a(String string, String string2, String string3, DecimalFormat decimalFormat, float f3, float f4, float f5, MutableDouble mutableDouble, Iq.a a2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(string2).bT("lite-blcs-menu-mod-option-label"), ((Ir)new Ir((iq2, f2) -> {
            mutableDouble.setValue((double)f2);
            if (a2 != null) {
                a2.slide(iq2, f2);
            }
        }).D(f3, f4)).aQ(mutableDouble.floatValue()).aR(f5).bT("lite-blcs-menu-mod-option-slider")});
        if (string3 != null) {
            this.a((zu<?>)t2, string3);
        }
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    @Override
    protected <T> zV.a a(String string, String string2, String string3, T t2, T[] TArray, cx<T> cx2, Function<T, String> function) {
        if (TArray.length <= 5) {
            return this.b(string, string2, string3, t2, TArray, cx2, function);
        }
        Object t3 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(string2).bT("lite-blcs-menu-mod-option-label"), new Dg<T>(t2, TArray, cx2, function).bT("lite-blcs-menu-mod-option-dropdown")});
        if (string3 != null) {
            this.a((zu<?>)t3, string3);
        }
        return new zV.a(string2, (zu<?>)t3, string);
    }

    @Override
    protected zV.a a(String string, String string2, String string3, gm gm2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(string3).bT("lite-blcs-menu-mod-option-label"), new AC(this.ED + "-mod-option-reset", gP.vL).f(() -> {
            qk qk2 = new qk(LC.b("Reset keybind", new Object[0]), LC.b("Are you sure you want to reset the keybind for \"{0}.\"", string3), LC.b("Confirm", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.CONFIRM, new wE(this, gm2));
            db.getInstance().fI().a((yM)qk2, true);
        }), new Fe(gm2, string2).c("mod-option-keybind", this.ED + "-mod-option-keybind")});
        return new zV.a(string3, (zu<?>)t2, string);
    }

    @Override
    protected zV.a a(String string, String string2, String string3, At.a a2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(LC.b(string2, new Object[0])).bT("lite-blcs-menu-mod-option-label"), new AO(this.ED + "-mod-option", string3).f(a2)});
        return new zV.a(string2, (zu<?>)t2, string).bY("");
    }

    @Override
    protected void a(zu<?> zu2, String string) {
        for (zu<?> zu3 : zu2.getChildren()) {
            if (!(zu3 instanceof Ah)) continue;
            zu3.y((zu<?>)new II(string, "mod-options").a(IJ.a.MOUSE_BOTTOM));
        }
    }

    @Override
    protected void bw(String string) {
        super.bw(string);
        this.g(LC.b("Searching...", new Object[0]), true);
    }

    @Override
    protected void xv() {
        super.xv();
        this.xE();
    }

    @Override
    protected void qr() {
        super.qr();
        if (this.Ru) {
            this.DP.render();
        }
    }

    @Override
    public boolean e(int n2, int n3, boolean bl2) {
        boolean bl3 = super.e(n2, n3, bl2);
        if (this.Ru) {
            this.DP.c(n2, n3, bl3 || this.H(n2, n3));
        }
        return bl3;
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (this.Ru && !bl2 && !this.H(n2, n3)) {
            this.DP.z(n2, n3);
        }
        return bl2;
    }

    @Override
    public gG.a B(int n2, int n3) {
        gG.a a2 = super.B(n2, n3);
        if (a2 == null) {
            a2 = this.DP.B(n2, n3);
        }
        return a2;
    }

    protected <T> zV.a b(String string, String string2, String string3, T t2, T[] TArray, cx<T> cx2, Function<T, String> function) {
        Object t3 = ((zt)new zt().c("mod-option-parent", this.ED + "-mod-option-parent")).d(new zu[]{new Ah(string2).bT("lite-blcs-menu-mod-option-label"), new IB(t2, TArray, cx2, function).bT("lite-blcs-menu-mod-option-swipe")});
        if (string3 != null) {
            this.a((zu<?>)t3, string3);
        }
        return new zV.a(string2, (zu<?>)t3, string);
    }

    private List<zV.a> xF() {
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        for (wF wF2 : wF.settings()) {
            if (wF2.equals(wF.NONE)) continue;
            arrayList.add(this.e(wF2));
        }
        return arrayList;
    }

    private zV.a e(wF wF2) {
        Ay ay2 = (Ay)((Ay)((zu)new Ay().f(() -> this.b(wF2, null))).bT("lite-mods-container-setting")).d(new zu[]{((zt)new zt().bT("lite-mods-container-setting-spacer")).d(new zu[]{new Ah(wF2.getName()).bT("lite-mods-container-setting-text")}), ((zu)((Ae)new Ae(wF2.getLiteTexture()).bx(true)).a(Ae.a.HORIZONTAL)).bT("lite-mods-container-setting-icon"), new zt().bT("lite-mods-container-setting-spacer")});
        return new zV.a(wF2.getName(), ay2, wF.NONE.getName());
    }
}

