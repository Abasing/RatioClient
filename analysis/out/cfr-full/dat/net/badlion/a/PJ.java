/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.CY;
import net.badlion.a.Da;
import net.badlion.a.EN;
import net.badlion.a.Gi;
import net.badlion.a.Gj;
import net.badlion.a.Go;
import net.badlion.a.HJ;
import net.badlion.a.IH;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.No;
import net.badlion.a.VJ;
import net.badlion.a.VK;
import net.badlion.a.WY;
import net.badlion.a.aBK;
import net.badlion.a.aBW;
import net.badlion.a.ayV;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.pG;
import net.badlion.a.pI;
import net.badlion.a.pK;
import net.badlion.a.pr;
import net.badlion.a.py;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.cef.b;
import net.badlion.clientcommon.util.cx;

public class pJ
extends yM
implements pG {
    private static final pI Ky = new pI();
    private final Map<String, List<Go<?>>> Kz = new HashMap();
    private final Map<VJ, Gj> KA = new LinkedHashMap<VJ, Gj>();
    private final dE badlionSettings;
    private final zt KB;
    private final CY KC;
    private final Ab<?> KD;
    private final zV KE;
    private final Ab<?> KF;
    private boolean KG = true;
    private VK jf = db.jf;
    private String KH = "";
    private HJ Ko;

    public pJ() {
        this(db.minecraft.kA() == null ? yQ.Aj() : yQ.Am());
    }

    public pJ(Class<? extends yM> clazz) {
        this.jf.init();
        this.badlionSettings = db.getInstance().fu();
        this.g(clazz);
        this.aN(true);
        this.aM(true);
        String string = "";
        if (db.eX()) {
            string = "lite-";
        }
        zu[] zuArray = new zu[1];
        this.KD = (Ab)((Ab)new Ab().bT("multiplayer-menu-server-listing-container")).y((zu<?>)((Ab)new Ab().bT("multiplayer-menu-server-listing-title-container")).d(new zu[]{new Ah(LC.b("Play Multiplayer", new Object[0])).bT("multiplayer-menu-server-listing-title")}));
        zuArray[0] = this.KD;
        Object t2 = ((Ab)new Ab().bT("multiplayer-menu-server-wrapper")).d(zuArray);
        if (MG.dh("pockethost_servers")) {
            this.KD.y((zu<?>)((Ab)new Ab().bT("multiplayer-menu-server-listing-header-buttons-container")).d(((IH)new IH(string + "multiplayer-menu-server-listing-header", (String)null, LC.b("My Servers", new Object[0])).f(() -> this.b(aBW.OWN))).s(() -> this.badlionSettings.hx() == aBW.OWN), ((IH)new IH(string + "multiplayer-menu-server-listing-header", (String)null, LC.b("Pockethost", new Object[0])).f(() -> this.b(aBW.POCKETHOST))).s(() -> this.badlionSettings.hx() == aBW.POCKETHOST)));
        }
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = ((Ab)new Ab().bT("multiplayer-menu-server-listing-search-container")).d(new zu[]{new EN(LC.b("Search servers...", new Object[0]), (cx<String>)new pK(this)).bT("multiplayer-menu-server-listing-search")});
        this.KB = (zt)new zt().bT("multiplayer-menu-server-listing-servers-container");
        zuArray2[1] = this.KB;
        this.KF = (Ab)new Ab().bT("multiplayer-menu-server-listing-buttons-container" + (this.KG ? "-extra" : ""));
        zuArray2[2] = this.KF;
        this.KD.d(zuArray2);
        this.KC = (CY)new CY().bT("multiplayer-menu-server-listing-servers-container-sub");
        this.KE = (zV)new zV().bT("multiplayer-menu-server-listing-servers-container-sub");
        if (this.badlionSettings.hx() == aBW.OWN || this.badlionSettings.hx() == aBW.ALL) {
            this.KB.y(this.KC);
        } else {
            this.KB.y(this.KE);
        }
        this.p((zu<?>)t2);
        this.a(this.jf);
        if (!MG.dh("pockethost_servers")) {
            if (this.badlionSettings.hx() != aBW.OWN) {
                this.b(aBW.OWN);
            }
        } else {
            this.vl();
        }
        this.vj();
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.aL(true);
    }

    @Override
    public void close(boolean bl2) {
        this.jf.cleanUp();
        super.close(bl2);
    }

    @Override
    public void tick() {
        HashSet<String> hashSet = new HashSet<String>();
        for (VJ object : this.jf.adq()) {
            if (!hashSet.add(object.Vy())) continue;
            if (!this.Kz.containsKey(object.Vy())) {
                this.a(object);
                this.vo();
                break;
            }
            for (Go<?> go2 : this.Kz.get(object.Vy())) {
                if (go2 == null) continue;
                BufferedImage bufferedImage = object.adf();
                if (bufferedImage != null) {
                    go2.e(bufferedImage);
                    go2.co(true);
                }
                go2.ct(object.getServerName());
                go2.cu(object.getVersion() == db.minecraft.getProtocolVersion() ? object.adg() : "\u00a74" + object.ade());
                go2.cv(object.adh());
                go2.b(object.adi() ? -2L : object.adj(), object.getVersion());
                go2.a(object.adc(), object.add());
                go2.d(object.adk(), object.adl());
            }
        }
        if (!this.isClosed()) {
            this.jf.update();
        }
        boolean bl2 = false;
        for (Map.Entry<VJ, Gj> entry : this.KA.entrySet()) {
            if (entry.getKey().adj() == -3L || entry.getKey().adi()) {
                db.jf.c(entry.getKey());
                break;
            }
            if (!entry.getValue().EV()) continue;
            bl2 = true;
            entry.getValue().cm(false);
        }
        if (bl2 && this.KE.isRegistered()) {
            this.KE.Bl();
        }
        super.tick();
    }

    @Override
    public void a(Go<?> go2, boolean bl2, int n2, int n3) {
        if (this.Ko != null) {
            this.Ko.rE();
            this.getElements().remove(this.Ko);
            this.Ko = null;
        }
        if (go2 != null) {
            this.Ko = (HJ)((HJ)new HJ(250, 400, () -> this.a(null, false, 0, 0)).a(new Ku(n2), new Ku(n3 + 10))).bT("right-click-right-margin");
            this.Ko.a(() -> {
                if (!db.minecraft.VC()) {
                    this.close();
                    go2.EX().connect();
                }
            }, new zu[]{new Ah(LC.b("Connect", new Object[0])).bT("right-click-option-text")});
            if (bl2) {
                boolean bl3 = db.getInstance().fu().K(go2.EX().getServerName());
                this.Ko.a(() -> {
                    db.getInstance().fu().L(go2.EX().getServerName());
                    this.vs();
                }, new zu[]{new Ah(bl3 ? LC.b("Unfavorite", new Object[0]) : LC.b("Favorite", new Object[0])).bT("right-click-option-text")});
            } else {
                this.Ko.a(() -> {
                    this.close();
                    yM yM2 = db.getInstance().fI().d(new pr(go2.EX(), true));
                    yM2.g(pJ.class);
                }, new zu[]{new Ah(LC.b("Edit", new Object[0])).bT("right-click-option-text")});
                this.Ko.a(() -> {
                    int n2 = this.b(go2);
                    if (n2 != -1) {
                        this.jf.cX(n2);
                        this.vo();
                    }
                }, new zu[]{new Ah(LC.b("Delete", new Object[0])).bT("right-click-option-text")});
            }
            this.p(this.Ko);
            this.Ko.k(this);
            this.Ko.Bl();
        }
    }

    private void vj() {
        String string = "";
        if (db.eX()) {
            string = "lite-";
        }
        if (this.KG) {
            this.KF.y((zu<?>)((zt)new zt().bT("multiplayer-menu-server-listing-buttons-row-container")).y((zu<?>)((AO)new AO(string + "multiplayer-menu-server-listing-manage-button-extra", LC.b("+ Create Badlion Server", new Object[0])).f(() -> {
                if (MG.dh("ShowPixelhostButton") || !b.gE()) {
                    db.getInstance().fn().a(No.POCKETHOST_BROWSER, new JsonObject());
                    db.minecraft.dI("https://badlion.pockethost.app/");
                } else {
                    db.getInstance().fn().a(No.POCKETHOST_SERVERMOD, new JsonObject());
                    db.getInstance().fI().c(new ayV(null, "https://badlion.pockethost.app/"), true);
                }
            })).y((zu<?>)new II(LC.b("{0}PLAY WITH YOUR FRIENDS{1}Create your own Badlion Minecraft-Server.{2}Starting at $6,99 per Month", new Object[]{WY.BOLD, "\n", "\n\n"}), new String[0]).a(IJ.a.MOUSE_TOP))));
        }
        zu[] zuArray = new zu[2];
        zt zt2 = (zt)((zt)new zt().bT("multiplayer-menu-server-listing-buttons-row-container")).d(new zu[]{new AO(string + "multiplayer-menu-server-listing-manage-button", LC.b("Join Server", new Object[0])).f(() -> {
            Go<?> go2 = this.vk();
            if (go2 != null) {
                this.close();
                go2.EX().connect();
            }
        }), new AO(string + "multiplayer-menu-server-listing-manage-button", LC.b("Direct Connect", new Object[0])).f(() -> {
            this.close();
            yM yM2 = db.getInstance().fI().k(py.class);
            yM2.g(pJ.class);
        })});
        zuArray[0] = zt2;
        zt zt3 = (zt)new zt().bT("multiplayer-menu-server-listing-buttons-row-container");
        zuArray[1] = zt3;
        this.KF.d(zuArray);
        if (this.badlionSettings.hx() != aBW.POCKETHOST) {
            zt2.y((zu<?>)new AO(string + "multiplayer-menu-server-listing-manage-button", LC.b("Add Server", new Object[0])).f(() -> {
                this.close();
                yM yM2 = db.getInstance().fI().k(pr.class);
                yM2.g(pJ.class);
            }));
            zt3.d(new zu[]{new AO(string + "multiplayer-menu-server-listing-manage-button", LC.b("Edit", new Object[0])).f(() -> {
                Go<?> go2 = this.vk();
                if (go2 != null) {
                    this.close();
                    yM yM2 = db.getInstance().fI().d(new pr(go2.EX(), true));
                    yM2.g(pJ.class);
                }
            }), new AO(string + "multiplayer-menu-server-listing-manage-button", LC.b("Delete", new Object[0])).f(() -> {
                int n2;
                Go<?> go2 = this.vk();
                if (go2 != null && (n2 = this.b(this.vk())) != -1) {
                    this.jf.cX(n2);
                    this.vo();
                }
            })});
        }
        zt3.d(new zu[]{new AO(string + "multiplayer-menu-server-listing-manage-button", LC.b("Refresh", new Object[0])).f(() -> {
            if (this.badlionSettings.hx() != aBW.POCKETHOST) {
                this.vn();
            } else {
                this.vs();
            }
        }), new AO(string + "multiplayer-menu-server-listing-manage-button", yQ.Aj().equals(this.zI()) ? LC.b("Cancel", new Object[0]) : LC.b("Back to Game", new Object[0])).f(() -> {
            this.close();
            db.getInstance().fI().k(this.zI());
        })});
    }

    public void b(aBW aBW2) {
        this.badlionSettings.a(aBW2);
        db.getInstance().fB();
        this.KB.getChildren().clear();
        if (aBW2 != aBW.POCKETHOST) {
            this.KE.rE();
            this.KB.d(this.KC);
            this.KC.k(this);
        } else {
            this.KC.rE();
            this.KB.d(this.KE);
            this.KE.k(this);
        }
        for (zu<?> zu2 : this.KF.getChildren()) {
            zu2.rE();
        }
        this.KF.getChildren().clear();
        this.vj();
        for (zu<?> zu2 : this.KF.getChildren()) {
            zu2.k(this);
        }
        this.KB.Bl();
        this.KF.Bl();
    }

    private Go<?> vk() {
        for (Map.Entry<String, List<Go<?>>> entry : this.Kz.entrySet()) {
            for (Go<?> go2 : entry.getValue()) {
                if (!go2.isSelected()) continue;
                return go2;
            }
        }
        return null;
    }

    private void a(VK vK2) {
        this.KC.c((Da da2, Da da3, CY cY2) -> {
            if (da2.Ds() == cY2 && da2.BP() instanceof Go && (da3 == null || da3.BP() instanceof Go)) {
                Collection<VJ> collection = this.jf.adq();
                VJ vJ2 = ((Go)da2.BP()).EX();
                VJ vJ3 = null;
                if (da3 != null) {
                    vJ3 = ((Go)da3.BP()).EX();
                }
                int n2 = -1;
                int n3 = -1;
                int n4 = -1;
                for (VJ vJ4 : collection) {
                    ++n4;
                    if (vJ2.Vy().equals(vJ4.Vy()) && vJ2.getServerName().equals(vJ4.getServerName())) {
                        n2 = n4;
                        continue;
                    }
                    if (vJ3 == null || !vJ3.Vy().equals(vJ4.Vy()) || !vJ3.getServerName().equals(vJ4.getServerName())) continue;
                    n3 = n4;
                }
                if (n2 > n3) {
                    ++n3;
                    for (int i2 = n2; i2 > n3; --i2) {
                        this.jf.aT(i2, i2 - 1);
                    }
                } else if (n2 < n3) {
                    for (int i3 = n2; i3 < n3; ++i3) {
                        this.jf.aT(i3, i3 + 1);
                    }
                }
                this.jf.update();
                return true;
            }
            return false;
        });
        this.KC.o(this.b(vK2));
    }

    private Collection<Da> b(VK vK2) {
        ArrayList<Da> arrayList = new ArrayList<Da>();
        for (VJ vJ2 : vK2.adq()) {
            String string = vJ2.getServerName() + zV.Xn + vJ2.Vy();
            if (!string.toLowerCase(Locale.ROOT).contains(this.KH.toLowerCase(Locale.ROOT))) continue;
            Go<?> go2 = this.a(vJ2);
            this.KC.d(new Da(go2));
        }
        return arrayList;
    }

    private Go<?> a(VJ vJ2) {
        Go go2 = new Go(vJ2);
        go2.j(() -> go2.isSelected());
        go2.b(this);
        List<Go<?>> list = this.Kz.get(vJ2.Vy());
        if (list == null) {
            list = new ArrayList();
            this.Kz.put(vJ2.Vy(), list);
        }
        list.add(go2);
        return go2;
    }

    public void a(Go<?> go2) {
        for (List<Go<?>> object : this.Kz.values()) {
            for (Go<?> go3 : object) {
                go3.cn(go3.equals(go2));
            }
        }
        for (Gj gj2 : this.KA.values()) {
            gj2.cl(false);
        }
    }

    public void a(Gj gj2) {
        for (List<Go<?>> object : this.Kz.values()) {
            for (Go<?> go2 : object) {
                go2.cn(false);
            }
        }
        for (Gj gj3 : this.KA.values()) {
            gj3.cl(gj3.equals(gj2));
        }
    }

    private void vl() {
        Ky.a(this);
    }

    private void vm() {
        List<aBK> list = db.getInstance().getWrapper().getBacServers();
        Collections.sort(list, (aBK2, aBK3) -> {
            boolean bl2;
            boolean bl3 = this.badlionSettings.K(aBK2.getServerName());
            if (bl3 != (bl2 = this.badlionSettings.K(aBK3.getServerName()))) {
                return Boolean.compare(bl2, bl3);
            }
            return aBK3.vg() - aBK2.vg();
        });
        for (aBK aBK4 : list) {
            VJ vJ2 = db.jf.o(aBK4.getServerName(), aBK4.bpU()[0]);
            vJ2.o(-3L);
            Gi gi2 = new Gi(this, aBK4, vJ2);
            gi2.a(this);
            this.KA.put(vJ2, gi2);
            this.KE.a(new zV.a(aBK4.getServerName(), gi2));
        }
    }

    public void vn() {
        this.vp();
        this.vr();
        this.jf = db.jf;
        this.jf.init();
        this.vq();
    }

    public void vo() {
        this.vp();
        this.vq();
    }

    private void vp() {
        for (zu<?> zu2 : this.KC.getChildren()) {
            zu2.rE();
        }
        this.KC.Df().clear();
        this.KC.refresh();
    }

    private void vq() {
        this.KC.o(this.b(this.jf));
        this.KC.refresh();
        if (this.badlionSettings.hx() != aBW.POCKETHOST) {
            for (zu<?> zu2 : this.KC.getChildren()) {
                zu2.k(this);
            }
            this.KC.Bl();
        }
    }

    private void vr() {
        for (VJ vJ2 : this.jf.adr()) {
            this.Kz.remove(vJ2.Vy());
        }
    }

    public void vs() {
        this.KE.BN();
        this.KA.clear();
        this.vl();
        this.KE.aK(this.KH);
    }

    private int b(Go<?> go2) {
        int n2 = 0;
        for (Da da2 : this.KC.Df()) {
            if (da2.BP().equals(go2)) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    public dE fu() {
        return this.badlionSettings;
    }

    public void a(VJ vJ2, Gj gj2, zV.a a2) {
        this.KA.put(vJ2, gj2);
        this.KE.a(new zV.a[]{a2});
        if (this.KE.isRegistered()) {
            this.KE.Bl();
        }
    }

    static /* synthetic */ String a(pJ pJ2, String string) {
        pJ2.KH = string;
        return pJ2.KH;
    }

    static /* synthetic */ dE d(pJ pJ2) {
        return pJ2.badlionSettings;
    }

    static /* synthetic */ zV e(pJ pJ2) {
        return pJ2.KE;
    }
}

