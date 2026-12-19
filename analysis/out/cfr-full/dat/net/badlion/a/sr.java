/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.Hk;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Wr;
import net.badlion.a.afR;
import net.badlion.a.agW;
import net.badlion.a.ahV;
import net.badlion.a.ahX;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.ss;
import net.badlion.a.st;
import net.badlion.a.su;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.aP;

public class sr
extends qH {
    public static final int WIDTH = 1500;
    public static final int HEIGHT = 1234;
    private final ahV Nh;
    private final Ar Ni;
    private final Ar Nj;
    private final List<Hk<?>> Nk = new ArrayList();
    private boolean Nl = true;
    private boolean Nm = false;

    public sr() {
        this.aM(true);
        this.Nh = db.getInstance().fC().wr();
        this.wp();
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[4];
        zuArray2[0] = new Aa().BU();
        zuArray2[1] = ((Ab)new Ab().bT("replay-players-menu-top-container")).d(new zu[]{new Ah(LC.b("Spectate Player", new Object[0])).bT("replay-players-menu-font"), new Ah(LC.b("Visible", new Object[0])).bT("replay-players-menu-font")});
        zuArray2[2] = ((Ab)new Ab().bT("replay-players-menu-center-container")).l(this.Nk);
        zu[] zuArray3 = new zu[3];
        zuArray3[0] = ((zt)new zt().bT("replay-players-menu-option")).d(new zu[]{new Ar(new ss(this), this.wq()).bT("replay-players-menu-checkbox"), new Ah(LC.b("Remember Hidden Players", new Object[0])).bT("replay-players-menu-font")});
        zu[] zuArray4 = new zu[2];
        this.Nj = (Ar)new Ar(new st(this), this.Nl).bT("replay-players-menu-checkbox");
        zuArray4[0] = this.Nj;
        zuArray4[1] = new Ah(LC.b("Show All", new Object[0])).bT("replay-players-menu-font");
        zuArray3[1] = ((zt)new zt().bT("replay-players-menu-option")).d(zuArray4);
        zu[] zuArray5 = new zu[2];
        this.Ni = (Ar)new Ar(new su(this), !this.Nm).bT("replay-players-menu-checkbox");
        zuArray5[0] = this.Ni;
        zuArray5[1] = new Ah(LC.b("Hide All", new Object[0])).bT("replay-players-menu-font");
        zuArray3[2] = ((zt)new zt().bT("replay-players-menu-option")).d(zuArray5);
        zuArray2[3] = ((Ab)new Ab().bT("replay-players-menu-bottom-container")).d(zuArray3);
        zuArray[0] = ((zt)new zt().bT("replay-players-menu-main-container")).d(zuArray2);
        Ab ab2 = (Ab)((Ab)new Ab().bT("replay-players-menu-container")).d(zuArray);
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (this.wq()) {
            afR afR2 = db.getInstance().fC();
            agW agW2 = afR2.bcp;
            if (agW2 != null) {
                agW2.aAD().e(afR2.wr().aBQ());
            }
        }
        db.getInstance().getModProfileManager().aoe();
        db.minecraft.k((Wr)null);
    }

    private void wp() {
        boolean bl2 = aP.bBE();
        for (UP uP2 : db.minecraft.kA().ang()) {
            boolean bl3;
            if (uP2.Za() instanceof ahX || bl2 && ((bl3 = uP2.WI().version()) < 3 != 0 || bl3 > 4 != 0)) continue;
            bl3 = this.Nh.w(uP2.WI());
            if (bl3) {
                this.Nl = false;
            } else {
                this.Nm = true;
            }
            this.Nk.add(new Hk(this, uP2, bl3));
        }
    }

    private boolean wq() {
        return db.getInstance().getActiveModProfile().getReplay().azu().booleanValue();
    }

    public ahV wr() {
        return this.Nh;
    }

    public void ax(boolean bl2) {
        this.Nj.value = bl2;
    }

    public void ay(boolean bl2) {
        this.Ni.value = bl2;
    }

    static /* synthetic */ Ar a(sr sr2) {
        return sr2.Ni;
    }

    static /* synthetic */ List b(sr sr2) {
        return sr2.Nk;
    }

    static /* synthetic */ Ar c(sr sr2) {
        return sr2.Nj;
    }
}

