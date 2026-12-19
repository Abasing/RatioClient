/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Au;
import net.badlion.a.Aw;
import net.badlion.a.CX;
import net.badlion.a.Fa;
import net.badlion.a.IB;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.IR;
import net.badlion.a.IS;
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.xH;
import net.badlion.a.xI;
import net.badlion.a.xJ;
import net.badlion.a.xK;
import net.badlion.a.xL;
import net.badlion.a.xM;
import net.badlion.a.xU;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class xG
extends xU {
    private zu<?> a(IR iR2, String string, aCN aCN2, aCN aCN3) {
        aCN aCN4;
        IS iS2 = db.getInstance().fI().zX();
        aCN aCN5 = aCN4 = this.TW.Hx() ? null : aCN.afV.brk();
        if (aCN4 != null) {
            aCN4.dL(0.45f);
        }
        return ((zt)new zt().bT("theme-manager-left-container-line")).d(new zu[]{((zt)new zt().bT("theme-manager-lite-left-container-line-anchor")).d(((AY)new AY(aCN2).g(new xJ(this, aCN2)).i(new xI(this, iS2, iR2)).bT("theme-manager-lite-left-container-line-color")).bK(!this.TW.Hx()).k(new xH(this)), ((Ah)new Ah(string).bT("theme-manager-left-container-line-text")).e(aCN4 == null ? null : new xK(this, aCN4)), !this.TW.Hx() || !aCN2.isEnabled() ? null : ((AC)((AC)new AC(gP.vL).bT("theme-manager-left-container-color-reset")).d(new zu[]{new II(LC.b("Reset this color to default", new Object[0]), new String[0])})).f(new xL(this, aCN3, aCN2, iS2, iR2)), this.TW.Hx() ? null : new II(LC.b("Built-in themes cannot be customized!", new Object[0]), new String[0]).a(IJ.a.MOUSE_BOTTOM))});
    }

    @Override
    protected zt yj() {
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[7];
        zuArray2[0] = ((zt)new zt().bT("theme-manager-lite-header-container")).d(new zu[]{new Ah(LC.b("Themes", new Object[0])).bT("theme-manager-lite-left-header")});
        zuArray2[1] = ((zt)new zt().bT("theme-manager-lite-header-container")).d(new zu[]{new Ah(LC.b("Customize and make your own theme", new Object[0])).bT("theme-manager-lite-left-sub-header")});
        zuArray2[2] = new CX().bT("theme-manager-lite-divider");
        zuArray2[3] = this.Sq;
        this.Ss = ((AO)new AO(LC.b("Create New Theme", new Object[0])).bj(true)).f(new xM(this));
        zuArray2[4] = this.Ss;
        zuArray2[5] = this.bA(LC.b("Colors", new Object[0]));
        this.Sr = ((Fa)new Fa(!Sp).bT("theme-manager-insider-container")).e(this.a(this.TW, LC.b("Toggle Button", new Object[0]), this.TW.HR(), this.TW.Hy().HR()), this.a(this.TW, LC.b("Toggle Button Hover", new Object[0]), this.TW.HS(), this.TW.Hy().HS()), this.a(this.TW, LC.b("Slider", new Object[0]), this.TW.HT(), this.TW.Hy().HT()), this.a(this.TW, LC.b("Toggle Switch", new Object[0]), this.TW.HQ(), this.TW.Hy().HQ()), this.a(this.TW, LC.b("Buttons & Tabs", new Object[0]), this.TW.HM(), this.TW.Hy().HM()), this.a(this.TW, LC.b("Buttons & Tabs Hover", new Object[0]), this.TW.HN(), this.TW.Hy().HN()), this.a(this.TW, LC.b("Scrollbar", new Object[0]), this.TW.HO(), this.TW.Hy().HO()), this.a(this.TW, LC.b("Selected Outline", new Object[0]), this.TW.HP(), this.TW.Hy().HP()));
        zuArray2[6] = this.Sr;
        zuArray[0] = ((Ab)new Ab().bT("theme-manager-lite-left-container")).d(zuArray2);
        zuArray[1] = ((zt)new zt().bT("theme-manager-center-container")).d(new zu[]{((Ab)new Ab().bT("theme-manager-lite-example-container")).d(new zu[]{new Ah(LC.b("Example Elements", new Object[0])).bT("theme-manager-example-header"), ((zt)new zt().bT("theme-manager-lite-example-row")).d(new zu[]{((zt)new zt().bT("theme-manager-lite-example-element")).d(new zu[]{new Ah(LC.b("Toggle Switch: ", new Object[0])).bT("theme-manager-example-label"), new Aw(new MutableBoolean(true)).bT("theme-manager-example-switch")}), ((zt)new zt().bT("theme-manager-lite-example-element")).d(new zu[]{new Ah(LC.b("Toggle Button: ", new Object[0])).bT("theme-manager-example-label"), new Au(new MutableBoolean(true)).bT("theme-manager-example-toggle")}), new AO(LC.b("Example Button", new Object[0])).bT("theme-manager-lite-example-button tab-active")}), ((zt)new zt().bT("theme-manager-lite-example-row")).d(new zu[]{((zt)new zt().bT("theme-manager-lite-example-double-row")).d(new zu[]{new Ah(LC.b("Example Slider", new Object[0])).bT("theme-manager-example-label"), ((Ir)((Ir)new Ir(new MutableDouble(10.0)).bT("theme-manager-example-slider")).D(0.0f, 20.0f)).aR(1.0f).aQ(10.0f), new IB(LC.b("Example Tabs", new Object[0]), new String[]{LC.b("Example Tabs", new Object[0]), LC.b("Example Tabs", new Object[0]), LC.b("Example Tabs", new Object[0])}).bT("theme-manager-example-tabs")})}), ((zt)((zt)new zt().bT("theme-manager-lite-example-row")).bT("theme-manager-lite-example-row-container")).d(new zu[]{((Ab)new Ab().bT("theme-manager-example-scroll")).d(new zu[]{new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new Ah(LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text")}), ((Ab)new Ab().bT("theme-manager-example-outline")).d(new zu[]{new Ah(LC.b("Example Selected Outline", new Object[0])).bT("theme-manager-example-scroll-text")})})})});
        return (zt)((zt)new zt().bT("theme-manager-content-container")).d(zuArray);
    }

    @Override
    protected void yk() {
        super.yk();
        this.Ss.bT("theme-manager-lite-left-container-header-button");
    }

    static /* synthetic */ IR a(xG xG2) {
        return xG2.TW;
    }
}

