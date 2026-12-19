/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Future;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ac;
import net.badlion.a.Ah;
import net.badlion.a.BW;
import net.badlion.a.Dz;
import net.badlion.a.EI;
import net.badlion.a.HR;
import net.badlion.a.IH;
import net.badlion.a.Id;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.aAn;
import net.badlion.a.aBV;
import net.badlion.a.db;
import net.badlion.a.xb;
import net.badlion.a.xc;
import net.badlion.a.xd;
import net.badlion.a.xe;
import net.badlion.a.xf;
import net.badlion.a.xg;
import net.badlion.a.xh;
import net.badlion.a.xi;
import net.badlion.a.xj;
import net.badlion.a.xl;
import net.badlion.a.xm;
import net.badlion.a.xo;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yX;
import net.badlion.a.zV;
import net.badlion.a.zc;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class xa
extends yM {
    @aBV
    public static final String RK = LC.b("Skin Changer", new Object[0]);
    private static final Logger LOGGER = LogManager.getLogger(xa.class);
    protected final EI<?> RL;
    protected final zV BX;
    private final BW BZ;
    private final Future<Set<aAn>> RM;
    private final Ah<?> RN;
    private final Future<aAn> RO;
    private Set<aAn> RP;
    private aAn RQ;
    private a RR = a.ALL;
    private Id RS;
    private xo RT = xo.NAME_ASC;

    public xa() {
        String string = db.minecraft.lT().getUsername();
        this.RM = db.getInstance().fb().bpf();
        this.RO = db.jp.b(new xb(this, string));
        if (db.minecraft.kA() == null) {
            this.aN(true);
            this.g(yQ.Aj());
        }
        this.aO(false);
        this.aM(true);
        this.RN = new Ah(string);
        this.BZ = this.qc();
        this.RL = this.xX();
        zu[] zuArray = new zu[2];
        zuArray[0] = this.qd();
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = this.xY();
        this.BX = this.yb();
        zuArray3[1] = this.BX;
        zuArray2[0] = ((Ab)new Ab().bT("skin-changer-skin-menu-center-container")).d(zuArray3);
        zuArray2[1] = this.a(this.BZ);
        zuArray[1] = ((zt)new zt().bT("full-screen-menu-main-container")).d(zuArray2);
        zu<?> zu2 = this.b(zuArray);
        this.p(zu2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.a(new yX(zc.CENTER, 100L));
        this.xZ();
    }

    protected zu<?> b(zu<?> ... zuArray) {
        return ((Ab)new Ab().bT("full-screen-menu-container")).d(zuArray);
    }

    protected zu<?> qd() {
        return ((Ac)new Ac(RK).bT("skin-changer-menu-header-element")).BV();
    }

    private zu<?> xY() {
        return ((Ab)new Ab().bT("skin-changer-menu-submenu-container")).d(new zu[]{((IH)new IH("skin-changer-menu-submenu", (String)null, LC.b("All", new Object[0])).f(new xf(this))).s(new xe(this)), ((IH)new IH("skin-changer-menu-submenu", (String)null, LC.b("Favorites", new Object[0])).f(new xh(this))).s(new xg(this)), this.wS(), this.RL, ((AO)new AO(LC.b("Add", new Object[0])).f(new xi(this))).bT("skin-changer-menu-submenu-btn-sml")});
    }

    public void xZ() {
        this.BX.BN();
        db.jp.l(new xj(this));
    }

    public void ya() {
        Iterator<zu<?>> iterator;
        Cloneable cloneable;
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        aAn aAn2 = this.RQ;
        boolean bl2 = this.yf();
        if (aAn2 != null) {
            cloneable = this.a(this.BZ, aAn2, true);
            if (bl2) {
                ((Id)cloneable).Gi();
            }
            this.a((Id)cloneable);
            iterator = new zV.a(aAn2.getName(), (zu<?>)cloneable);
            arrayList.add((zV.a)((Object)iterator));
        }
        cloneable = new ArrayList<aAn>(this.RP);
        Collections.sort(cloneable, this.RT.skinComparator());
        iterator = cloneable.iterator();
        while (iterator.hasNext()) {
            aAn object = (aAn)iterator.next();
            if (this.RR == a.FAVORITES && !object.isFavorite() || Objects.equals(object, aAn2) && bl2) continue;
            Id id2 = this.a(this.BZ, object, false);
            zV.a a2 = new zV.a(object.getName(), id2);
            arrayList.add(a2);
        }
        this.BX.n((Collection<zV.a>)arrayList);
        for (zu<?> zu2 : this.BX.getChildren()) {
            zu2.k(this);
        }
        this.BX.Bl();
    }

    protected EI<?> xX() {
        return (EI)((zu)((EI)new EI(LC.b("Search...", new Object[0])).A(new xl(this))).bk(16)).bT("skin-changer-menu-skin-search");
    }

    private void bz(String string) {
        db.jp.l(new xm(this, string));
    }

    private zV yb() {
        return (zV)new zV().bT((db.eX() ? "lite-" : "") + "skin-changer-menu-skin-container");
    }

    protected zu<?> wS() {
        return new Dz<xo>(this.RT, xo.values(), new xc(this), new xd(this)).bT("skin-changer-menu-submenu-btn-sml");
    }

    protected Id a(BW bW2, aAn aAn2, boolean bl2) {
        return bl2 ? new HR(bW2, aAn2, this) : new Id(bW2, aAn2, this);
    }

    protected zu<?> a(zu<?> zu2) {
        return ((Ab)new Ab().bT("skin-changer-menu-right-container")).d(new zu[]{((Ab)new Ab().bT("skin-changer-menu-player-preview-header")).y((zu<?>)this.RN.bT("skin-changer-menu-player-preview-text")), zu2});
    }

    protected BW qc() {
        return (BW)new BW(-0.5f).bQ(false).bP(true).ay(15.0f).bT("skin-changer-menu-player-preview");
    }

    public Ah<?> yc() {
        return this.RN;
    }

    public Id yd() {
        return this.RS;
    }

    public void a(Id id2) {
        this.RS = id2;
        this.RS.bT("skin-element-active-outline");
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().fb().i(this.RP);
    }

    public void a(aAn aAn2, boolean bl2) {
        if (bl2) {
            this.RP.remove(aAn2);
        }
        this.xZ();
    }

    public void ye() {
        if (this.RQ == null || this.RP == null) {
            return;
        }
        this.RP.add(this.RQ);
        this.xZ();
    }

    public boolean yf() {
        return this.RP != null && this.RP.contains(this.RQ);
    }

    public zV yg() {
        return this.BX;
    }

    public void a(aAn aAn2) {
        this.RQ = aAn2;
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Skins").Qr());
    }

    static /* synthetic */ a a(xa xa2) {
        return xa2.RR;
    }

    static /* synthetic */ a a(xa xa2, a a2) {
        xa2.RR = a2;
        return xa2.RR;
    }

    static /* synthetic */ void a(xa xa2, String string) {
        xa2.bz(string);
    }

    static /* synthetic */ Set b(xa xa2) {
        return xa2.RP;
    }

    static /* synthetic */ Set a(xa xa2, Set set) {
        xa2.RP = set;
        return xa2.RP;
    }

    static /* synthetic */ Future c(xa xa2) {
        return xa2.RM;
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    static /* synthetic */ aAn d(xa xa2) {
        return xa2.RQ;
    }

    static /* synthetic */ aAn a(xa xa2, aAn aAn2) {
        xa2.RQ = aAn2;
        return xa2.RQ;
    }

    static /* synthetic */ Future e(xa xa2) {
        return xa2.RO;
    }

    static /* synthetic */ BW f(xa xa2) {
        return xa2.BZ;
    }

    static /* synthetic */ xo a(xa xa2, xo xo2) {
        xa2.RT = xo2;
        return xa2.RT;
    }

    private static enum a {
        ALL,
        FAVORITES;

    }
}

