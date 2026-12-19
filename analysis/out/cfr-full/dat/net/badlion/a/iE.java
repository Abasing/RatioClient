/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.time.DateUtils
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AM;
import net.badlion.a.AT;
import net.badlion.a.AU;
import net.badlion.a.AV;
import net.badlion.a.AW;
import net.badlion.a.AX;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Ay;
import net.badlion.a.EC;
import net.badlion.a.EI;
import net.badlion.a.EO;
import net.badlion.a.HJ;
import net.badlion.a.JW;
import net.badlion.a.KV;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.WY;
import net.badlion.a.aBZ;
import net.badlion.a.aCd;
import net.badlion.a.aCi;
import net.badlion.a.aCj;
import net.badlion.a.aCl;
import net.badlion.a.aGa;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.dG;
import net.badlion.a.db;
import net.badlion.a.gL;
import net.badlion.a.gP;
import net.badlion.a.iF;
import net.badlion.a.iG;
import net.badlion.a.iH;
import net.badlion.a.iI;
import net.badlion.a.iJ;
import net.badlion.a.iK;
import net.badlion.a.iL;
import net.badlion.a.iM;
import net.badlion.a.iN;
import net.badlion.a.iO;
import net.badlion.a.iP;
import net.badlion.a.iQ;
import net.badlion.a.iR;
import net.badlion.a.iS;
import net.badlion.a.iT;
import net.badlion.a.iU;
import net.badlion.a.iV;
import net.badlion.a.iW;
import net.badlion.a.iX;
import net.badlion.a.iY;
import net.badlion.a.iZ;
import net.badlion.a.ja;
import net.badlion.a.jb;
import net.badlion.a.jc;
import net.badlion.a.yM;
import net.badlion.a.yX;
import net.badlion.a.zB;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.lang3.time.DateUtils;

public class iE
extends yM {
    private final zt Bm;
    private final zt Bn;
    private final Ab<?> Bo;
    private final EI<?> Bp;
    private final AC<?> Bq;
    private final AC<?> Br;
    private HJ Bs;
    private HJ Bt;
    private HJ Bu;
    private HJ Bv;
    private SimpleDateFormat timestampFormat;
    private aCl Bw;

    public iE() {
        if (db.minecraft.kA() == null) {
            this.aN(true);
        }
        zu[] zuArray = new zu[4];
        zuArray[0] = ((Ab)new Ab().bT("chat-dm-menu-header")).d(new zu[]{((zt)new zt().bT("chat-dm-menu-buttons")).d(new zu[]{((AM)((AM)((Ay)((AM)new AM().bT("chat-dm-menu-header-button")).j(new iW(this))).f(new iQ(this))).y((zu<?>)new Ah(LC.b("Public Channels", new Object[0])).bT("chat-dm-menu-header-button-txt"))).c(new iF(this)), ((AM)((AM)((Ay)((AM)new AM().bT("chat-dm-menu-header-button")).j(new iZ(this))).f(new iY(this))).y((zu<?>)new Ah(LC.b("Private Messages", new Object[0])).bT("chat-dm-menu-header-button-txt"))).c(new iX(this))}), new AB("chat-dm-menu").f(new ja(this))});
        zu[] zuArray2 = new zu[3];
        this.Bm = (zt)((zt)new zt().bT("chat-dm-menu-chats")).l(this.pC());
        zuArray2[0] = this.Bm;
        this.Bq = (AC)((AC)new AC(gP.vt).bT("chat-dm-menu-chat-add")).f(new jb(this));
        zuArray2[1] = this.Bq;
        this.Br = (AC)((AC)new AC(gP.vv).bT("chat-dm-menu-chat-add")).f(new jc(this));
        zuArray2[2] = this.Br;
        zuArray[1] = ((Ab)new Ab().bT("chat-dm-menu-sub-header")).d(zuArray2);
        zu[] zuArray3 = new zu[2];
        this.Bn = (zt)((zt)new zt().bT("chat-dm-menu-center")).l(this.pD());
        zuArray3[0] = this.Bn;
        this.Bo = (Ab)((Ab)((Ab)new Ab().bT("chat-dm-menu-history")).aH(2)).y((zu<?>)new Ah(LC.b("Loading messages...", new Object[0])).bT("chat-dm-menu-history-text"));
        zuArray3[1] = this.Bo;
        zuArray[2] = ((zt)new zt().bT("chat-dm-menu-center-non-flex")).d(zuArray3);
        zu[] zuArray4 = new zu[2];
        this.Bp = ((EI)((EI)((EI)new EI().bT("chat-dm-menu-input")).bk(200)).ch(true)).A(new iG(this));
        zuArray4[0] = this.Bp;
        zuArray4[1] = ((AC)new AC(gP.vw).bT("chat-dm-menu-send")).f(new iH(this));
        zuArray[3] = ((Ab)new Ab().bT("chat-dm-menu-footer")).d(zuArray4);
        Ab ab2 = (Ab)((Ab)new Ab().bT("chat-dm-menu-container")).d(zuArray);
        this.Bp.Eg().cb(true);
        gL gL2 = this.Bn.Bj().Bz();
        gL2.y(gL2.nI() - gL2.nH());
        this.Bn.Bj().Bz().a(gL.a.END);
        this.Bn.Bj().Bz().a(new iI(this));
        this.Bo.f(true, true);
        this.p(ab2);
        this.a(new yX(zc.CENTER, 100L));
        this.aM(true);
        this.zy().v(ab2);
        this.bQ("chat-menu");
        if (db.jF.MI() == aBZ.BLC) {
            this.a(1, new JW(LC.b("Badlion Chat", new Object[0]), LC.b("Click this button to subscribe to channels and start receiving messages", new Object[0]), this.Bq));
        }
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public void pB() {
        this.Bp.Eg().cb(true);
    }

    private List<zu<?>> pC() {
        ArrayList arrayList = new ArrayList();
        if (db.jF.MI() == aBZ.BLC) {
            for (aCd aCd2 : db.jF.MM().get((Object)aBZ.BLC)) {
                if (!(aCd2 instanceof aCi) || aCd2.isHidden()) continue;
                aCi aCi2 = (aCi)aCd2;
                arrayList.add(new AW(this, aCi2));
            }
        } else {
            KV kV2 = db.getInstance().eZ();
            for (aCd aCd3 : db.jF.MM().get((Object)aBZ.BLC_DM)) {
                if (!(aCd3 instanceof aCj) || aCd3.isHidden()) continue;
                aCj aCj2 = (aCj)aCd3;
                aGa aGa2 = kV2.e(aCj2.getUuid());
                arrayList.add(new AU(this, aCj2, aGa2));
            }
        }
        return arrayList;
    }

    private List<zu<?>> pD() {
        aCd aCd2 = db.jF.MI().getSelectedChat();
        if (aCd2 == null) {
            return new ArrayList();
        }
        aCd2.bqa();
        db.jF.a(aCd2);
        ArrayList arrayList = new ArrayList();
        List<aCl> list = aCd2.atq();
        for (int i2 = Math.max(0, list.size() - 2000); i2 < list.size(); ++i2) {
            aCl aCl2 = list.get(i2);
            if (db.jF.j(aCl2.bqk())) continue;
            zu<?> zu2 = this.a(aCl2);
            if (zu2 != null) {
                arrayList.add(zu2);
            }
            arrayList.add((zu<?>)new AT(aCl2).bT("chat-dm-menu-chat-line"));
        }
        return arrayList;
    }

    private zu<?> a(aCl aCl2) {
        boolean bl2 = false;
        if (this.Bw == null || !aCl2.getUuid().equals(this.Bw.getUuid())) {
            bl2 = true;
        } else if (!DateUtils.isSameDay((Date)new Date(this.Bw.getDate()), (Date)new Date(aCl2.getDate()))) {
            bl2 = true;
        }
        this.Bw = aCl2;
        if (bl2) {
            if (aCl2.bqj().bpZ() == aBZ.BLC) {
                return new AX(aCl2);
            }
            if (aCl2.bqj().bpZ() == aBZ.BLC_DM) {
                return new AV(aCl2);
            }
        }
        return null;
    }

    private void a(aBZ aBZ2) {
        if (db.jF.MI() != aBZ2) {
            db.jF.b(aBZ2);
            this.aa(true);
            this.pF();
            this.pB();
        }
    }

    public void pE() {
        this.aa(false);
    }

    public void aa(boolean bl2) {
        for (zu<?> zu2 : this.Bm.getChildren()) {
            zu2.rE();
        }
        this.Bm.Bi();
        this.Bm.l(this.pC());
        for (zu<?> zu2 : this.Bm.getChildren()) {
            zu2.k(this);
        }
        if (bl2) {
            if (this.Bs != null) {
                this.pI();
            }
            if (this.Bt != null) {
                this.pK();
            }
        }
        this.Bm.Bl();
    }

    public void b(aCl aCl2) {
        zu<?> zu2;
        if (this.Bw != null && !this.Bw.bqj().equals(aCl2.bqj())) {
            this.Bw = null;
        }
        if ((zu2 = this.a(aCl2)) != null) {
            this.Bn.y(zu2);
            this.o(zu2);
        }
        AT aT2 = (AT)new AT(aCl2).bT("chat-dm-menu-chat-line");
        this.Bn.y(aT2);
        this.o(aT2);
        this.Bn.Bl();
    }

    public void pF() {
        this.b((gL.a)null);
    }

    public void b(gL.a a2) {
        gL gL2 = this.Bn.Bj().Bz();
        int n2 = gL2.nI();
        float f2 = gL2.nC();
        for (zu<?> zu2 : this.Bn.getChildren()) {
            zu2.rE();
        }
        this.Bw = null;
        this.Bn.Bi();
        this.Bn.l(this.pD());
        for (zu<?> zu2 : this.Bn.getChildren()) {
            zu2.k(this);
        }
        this.Bn.Bl();
        if (a2 != null && n2 != 0) {
            this.Bn.Bj().Bu();
            if (a2 == gL.a.START) {
                int n3 = gL2.nI() - n2;
                gL2.y((float)n3 + f2);
                gL2.z(-20.0f);
            } else if (a2 == gL.a.END) {
                gL2.y(f2);
            }
        } else {
            gL2.a(gL.a.END);
        }
        this.pH();
    }

    private void sendMessage() {
        String string = this.Bp.Eg().getText();
        aCd aCd2 = db.jF.MI().getSelectedChat();
        if (string == null || string.isEmpty() || aCd2 == null) {
            return;
        }
        String string2 = WY.getTextWithoutFormattingCodes(string);
        if (!string.equals(string2)) {
            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat", new Object[0])).lN(LC.b("You are not allowed to use color codes in chat!", new Object[0])).byS());
            return;
        }
        db.jF.a(aCd2, string, null);
        this.Bp.ck("");
        this.Bp.Eg().cb(true);
        gL gL2 = this.Bn.Bj().Bz();
        gL2.a(gL.a.END);
    }

    private void c(gL.a a2) {
        if (a2 == gL.a.START) {
            aCd aCd2 = db.jF.MI().getSelectedChat();
            if (aCd2.bqd() || aCd2.atq().size() >= 2000) {
                return;
            }
            this.pG();
            aCd2.bqe();
        }
    }

    public void pG() {
        this.Bo.f(false, true);
    }

    public void pH() {
        this.Bo.f(true, true);
    }

    private void pI() {
        if (this.Bs == null) {
            if (db.jF.MJ().size() == 0) {
                return;
            }
            this.pJ();
            this.p(this.Bs);
            this.Bs.k(this);
            this.Bs.Bl();
        } else {
            this.Bs.rE();
            this.getElements().remove(this.Bs);
            this.Bs = null;
        }
    }

    private void pJ() {
        this.Bs = (HJ)((HJ)new HJ(500, 400, new iJ(this)).J(this.Bq).a(new Ku(this.Bq.getX()), new Ku(this.Bq.getY() + 30.0f))).bT("right-click-right-margin");
        for (aCd aCd2 : db.jF.MJ()) {
            String string = "chat-dm-menu-chat-add-icon";
            if (!(aCd2 instanceof aCi)) continue;
            aCi aCi2 = (aCi)aCd2;
            aCi2.init();
            if (aCi2.getChannel().equals("LC:INSIDER")) {
                string = string + " chat-dm-menu-chat-add-icon-insider";
            }
            this.Bs.a(10, (At.a)new iK(this, aCd2), new zu[]{((Ae)new Ae(((aCi)aCd2).bqi()).bT(string)).bx(true), new Ah(aCd2.getName()).bT("chat-dm-menu-chat-add-text")});
        }
    }

    private void pK() {
        if (this.Bt == null) {
            this.g(db.getInstance().eZ().LE());
            if (this.Bt.Ga().isEmpty()) {
                this.Bt = null;
                return;
            }
            this.p(this.Bt);
            this.Bt.k(this);
            this.Bt.Bl();
            this.Bp.Eg().cb(false);
        } else {
            this.Bt.rE();
            this.getElements().remove(this.Bt);
            this.Bt = null;
        }
    }

    private void g(List<aGa> list) {
        this.Bt = (HJ)((HJ)new HJ(300, 50, 500, 400, new EC.a().cj(LC.b("Search Friends", new Object[0])).b(EO.aff).v(this::ax).DX(), this::pK).J(this.Bq).a(new Ku(this.Bq.getX()), new Ku(this.Bq.getY() + 30.0f))).bT("right-click-right-margin");
        this.h(list);
    }

    private void h(List<aGa> list) {
        this.Bt.Gd();
        for (aGa aGa2 : list) {
            aCd aCd2 = db.jF.i(aGa2.getUuid());
            if (aCd2 != null && !aCd2.isHidden()) continue;
            this.Bt.a(10, () -> {
                if (db.jF.a(aGa2.getUsername(), aGa2.getUuid())) {
                    this.aa(true);
                    this.pF();
                }
            }, new zu[]{new zB(aGa2.getUuid()).bT("chat-dm-menu-chat-add-head"), new Ah(aGa2.getUsername()).bT("chat-dm-menu-chat-add-text")});
        }
    }

    private void ax(String string) {
        ArrayList<aGa> arrayList = new ArrayList<aGa>();
        for (aGa aGa2 : db.getInstance().eZ().LE()) {
            if (!aGa2.getUsername().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
            arrayList.add(aGa2);
        }
        this.h(arrayList);
        this.Bt.Bl();
    }

    private void pL() {
        if (this.Bu == null) {
            this.pM();
            this.p(this.Bu);
            this.Bu.k(this);
            this.Bu.Bl();
            this.Bp.Eg().cb(false);
        } else {
            this.Bu.rE();
            this.getElements().remove(this.Bu);
            this.Bu = null;
        }
    }

    private void pM() {
        this.Bu = (HJ)((HJ)new HJ(300, 50, 500, 400, new iL(this)).J(this.Br).a(new Ku(this.Br.getX()), new Ku(this.Br.getY() + 30.0f))).bT("right-click-right-margin");
        this.Bu.a(10, (At.a)new iM(this), new zu[]{new Ah(LC.b("Chat Settings", new Object[0])).bT("chat-dm-menu-chat-add-text")});
        HJ hJ2 = this.Bu.g(new zu[]{new Ah(LC.b("Blocked Users", new Object[0])).bT("chat-dm-menu-chat-add-text")});
        boolean bl2 = false;
        for (Map.Entry<UUID, String> entry : db.jF.MN().entrySet()) {
            UUID uUID = entry.getKey();
            hJ2.a(10, (At.a)new iN(this, uUID), new zu[]{new Ah(LC.b("Unblock {0}", entry.getValue())).bT("chat-dm-menu-chat-add-text")});
            bl2 = true;
        }
        if (!bl2) {
            hJ2.a(10, (At.a)null, (zu<?>[])new zu[]{new Ah(LC.b("No blocked users", new Object[0])).bT("chat-dm-menu-chat-add-text")});
        }
    }

    public void a(aCl aCl2, boolean bl2, int n2, int n3) {
        if (this.Bv != null) {
            this.Bv.rE();
            this.getElements().remove(this.Bv);
            this.Bv = null;
        }
        if (aCl2 != null) {
            aGa aGa2;
            if (aCl2.getUuid().equals(Launch.BADLION_UUID.toString()) || aCl2.getUuid().equals("__system__") || aCl2.getUuid().equals("eef55197-d8f8-46d9-bab6-57818e38484d")) {
                return;
            }
            this.Bv = (HJ)((HJ)new HJ(500, 400, new iO(this)).a(new Ku(n2), new Ku(n3 + 10))).bT("right-click-right-margin");
            this.Bv.a(10, (At.a)new iP(this, aCl2), new zu[]{new Ah(LC.b("View Profile", new Object[0])).bT("chat-dm-menu-chat-option")});
            this.Bv.a(10, (At.a)new iR(this, aCl2), new zu[]{new Ah(db.jF.j(aCl2.bqk()) ? LC.b("Unblock {0}", aCl2.getUsername()) : LC.b("Block {0}", aCl2.getUsername())).bT("chat-dm-menu-chat-option")});
            if (db.getInstance().getWrapper().hasPerm("clientmod")) {
                this.Bv.a(10, (At.a)new iS(this, aCl2), new zu[]{new Ah(LC.b("Mute {0}", aCl2.getUsername())).bT("chat-dm-menu-chat-option")});
                this.Bv.a(10, (At.a)new iT(this, aCl2), new zu[]{new Ah(LC.b("Unmute {0}", aCl2.getUsername())).bT("chat-dm-menu-chat-option")});
                if (bl2) {
                    this.Bv.a(10, (At.a)new iU(this, aCl2), new zu[]{new Ah(LC.b("Delete message", new Object[0])).bT("chat-dm-menu-chat-option")});
                }
            }
            if ((aGa2 = db.getInstance().eZ().e(UUID.fromString(aCl2.getUuid()))) == null) {
                this.Bv.a(10, (At.a)new iV(this, aCl2), new zu[]{new Ah(LC.b("Add {0}", aCl2.getUsername())).bT("chat-dm-menu-chat-option")});
            }
            this.p(this.Bv);
            this.Bv.k(this);
            this.Bv.Bl();
        }
    }

    public String a(Date date) {
        dG dG2 = db.getInstance().getWrapper().getActiveModProfile().getChatSettings();
        if (this.timestampFormat == null) {
            this.pN();
        }
        if (dG2.iE() != dG.a.NONE) {
            return dG2.iF().getColor() + this.timestampFormat.format(date);
        }
        return "";
    }

    private void pN() {
        this.ab(db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iD().isTrue());
    }

    private void ab(boolean bl2) {
        this.timestampFormat = new SimpleDateFormat(bl2 ? db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iE().getFormat24() : db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iE().getFormat12());
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("BLC Chat").Qr());
    }

    static /* synthetic */ void a(iE iE2, aBZ aBZ2) {
        iE2.a(aBZ2);
    }

    static /* synthetic */ void a(iE iE2) {
        iE2.pI();
    }

    static /* synthetic */ void b(iE iE2) {
        iE2.pK();
    }

    static /* synthetic */ void c(iE iE2) {
        iE2.pL();
    }

    static /* synthetic */ void d(iE iE2) {
        iE2.sendMessage();
    }

    static /* synthetic */ void a(iE iE2, gL.a a2) {
        iE2.c(a2);
    }
}

