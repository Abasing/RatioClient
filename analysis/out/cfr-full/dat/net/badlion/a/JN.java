/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ac;
import net.badlion.a.Ah;
import net.badlion.a.BW;
import net.badlion.a.Bk;
import net.badlion.a.Ch;
import net.badlion.a.EN;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.Lt;
import net.badlion.a.No;
import net.badlion.a.OP;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aDc;
import net.badlion.a.aNG;
import net.badlion.a.aNM;
import net.badlion.a.dE;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.jB;
import net.badlion.a.jC;
import net.badlion.a.jD;
import net.badlion.a.jE;
import net.badlion.a.jF;
import net.badlion.a.jG;
import net.badlion.a.jH;
import net.badlion.a.jo;
import net.badlion.a.jp;
import net.badlion.a.jq;
import net.badlion.a.jr;
import net.badlion.a.js;
import net.badlion.a.jt;
import net.badlion.a.ju;
import net.badlion.a.jv;
import net.badlion.a.jw;
import net.badlion.a.jx;
import net.badlion.a.jy;
import net.badlion.a.jz;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zN;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.type.cosmetics.response.b;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class jn
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(jn.class);
    protected final EN<?> BI;
    protected final zN<aCU> BJ;
    protected zt BK;
    protected aNG BL = aNG.OTHER;
    private a BM;
    private aCU BN;
    private final BW BO;
    private final List<Bk> BP = new ArrayList<Bk>();
    private final Set<String> BQ;

    public jn(Class<? extends yM> clazz, a a2) {
        OP.aEk = true;
        this.aO(false);
        this.g(clazz);
        if (db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
        this.BM = a2;
        this.BQ = db.getInstance().fu().hj();
        zu[] zuArray = new zu[2];
        zuArray[0] = this.qd();
        zu[] zuArray2 = new zu[3];
        zuArray2[0] = this.qe();
        zu[] zuArray3 = new zu[2];
        zu[] zuArray4 = new zu[3];
        zuArray4[0] = ((IH)new IH("cosmetics-menu-submenu", (String)null, LC.b("Your Cosmetics", new Object[0])).f(new jz(this))).s(new jo(this));
        zuArray4[1] = ((IH)new IH("cosmetics-menu-submenu", (String)null, LC.b("Store", new Object[0])).f(new jC(this))).s(new jB(this));
        this.BI = this.qf();
        zuArray4[2] = this.BI;
        zuArray3[0] = ((Ab)new Ab().bT("cosmetics-menu-submenu-container")).d(zuArray4);
        this.BJ = this.qb();
        zuArray3[1] = this.BJ;
        zuArray2[1] = ((Ab)new Ab().bT("cosmetics-menu-center-container")).d(zuArray3);
        this.BO = this.qc();
        zuArray2[2] = this.a(this.BO);
        zuArray[1] = ((zt)new zt().bT("full-screen-menu-main-container")).d(zuArray2);
        zu zu2 = this.a(zuArray);
        this.p(zu2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public void pS() {
        this.BJ.m(this.pU());
        this.BI.Eg().cf("");
        this.BN = null;
    }

    public void pT() {
        for (zu<?> zu2 : this.BK.getChildren()) {
            zu2.rE();
        }
        this.BK.getChildren().clear();
        this.BK.l(this.pW());
        for (zu<?> zu2 : this.BK.getChildren()) {
            zu2.k(this);
        }
        this.BK.Bl();
    }

    private List<aCU> ac(boolean bl2) {
        aCX aCX2 = db.getInstance().eY();
        if (!bl2) {
            net.badlion.clientcommon.type.cosmetics.response.a a2 = aCX2.bsc();
            if (a2 != null) {
                return this.a(a2.buK(), true, true);
            }
        } else {
            b b2 = aCX2.bsi();
            if (b2 != null) {
                return this.a(b2.buK(), false, true);
            }
        }
        return Collections.emptyList();
    }

    private List<aCU> a(List<aCU> list, boolean bl2, boolean bl3) {
        if (bl3) {
            Collections.sort(list, new jD(this));
        }
        if (bl2) {
            Collections.sort(list, new jE(this));
        }
        ArrayList<aCU> arrayList = new ArrayList<aCU>(list);
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            aCU aCU2 = (aCU)iterator.next();
            if (aCU2.brv().getCategory() != aNG.OTHER && (this.BL == aNG.OTHER || aCU2.brv().getCategory() == this.BL)) continue;
            iterator.remove();
        }
        return arrayList;
    }

    private List<aCU> pU() {
        boolean bl2 = this.BM.equals((Object)a.STORE);
        List<aCU> list = this.ac(bl2);
        list.removeIf(aCU2 -> aCU2.getName() == null || aCU2.isLocked() && aCU2.brQ());
        return list;
    }

    private Bk a(aCU aCU2) {
        aNM aNM2 = db.getInstance().eY().a(aCU2.brK());
        Ch ch2 = null;
        switch (aCU2.brv()) {
            case CAPE: {
                ch2 = new jF(this, aCU2);
                break;
            }
            case BANDANA: {
                ch2 = new jG(this, aCU2);
                break;
            }
            case MASK: 
            case NOSE: 
            case EYES: {
                ch2 = new jH(this, aCU2);
                break;
            }
            case SHIELD: {
                ch2 = new jp(this, aCU2);
                break;
            }
            case BOW: {
                ch2 = new jq(this, aCU2);
                break;
            }
            case PLAYER_PET: 
            case PET: {
                ch2 = new jr(this, aCU2);
                break;
            }
            case BOOTS: {
                if (!aNM2.bHD()) break;
                ch2 = new js(this, aNM2);
                break;
            }
            case ARM_BAND: {
                ch2 = new jt(this, aCU2);
            }
        }
        Bk bk2 = this.a(aCU2, this.BM == a.STORE, ch2);
        this.BP.add(bk2);
        return bk2;
    }

    @Override
    public void tick() {
        net.badlion.clientcommon.type.cosmetics.response.a a2;
        super.tick();
        ArrayList<aCU> arrayList = new ArrayList<aCU>();
        if (this.BN != null) {
            arrayList.add(this.BN);
        }
        if ((a2 = db.getInstance().eY().bsc()) != null) {
            for (aCU aCU2 : a2.bwP().buE()) {
                if (this.BN != null && this.BN.brv() == aCU2.brv()) continue;
                arrayList.add(aCU2);
            }
        }
        this.BO.o(arrayList);
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2) {
            this.BN = null;
        }
        return bl2;
    }

    public void b(aCU aCU2) {
        this.BN = aCU2;
    }

    public void pV() {
        for (Bk bk2 : this.BP) {
            bk2.CB();
        }
    }

    protected Collection<zu<?>> pW() {
        ArrayList arrayList = new ArrayList();
        for (aNG aNG2 : aNG.values()) {
            if (this.BM == a.STORE && !aNG2.isStore()) continue;
            arrayList.add(this.a(aNG2));
        }
        return arrayList;
    }

    protected zu<?> a(aNG aNG2) {
        return ((IH)new IH("cosmetics-menu-category-tab", this.c(aNG2), aDc.i(aNG2)).f(new jv(this, aNG2))).s(new ju(this, aNG2));
    }

    @Override
    public void open() {
        super.open();
        this.pY();
        this.pZ();
        this.qa();
    }

    @Override
    public void render() {
        super.render();
        db.getInstance().eY().bsh().G(8.0f, 3.0f);
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        OP.aEk = false;
        db.getInstance().eY().bsg();
    }

    public aCU pX() {
        return this.BN;
    }

    protected void pY() {
        MutableBoolean mutableBoolean = this.b(this.BL);
        if (mutableBoolean != null) {
            boolean bl2;
            boolean bl3 = bl2 = this.BL == aNG.SPRAYS ? mutableBoolean.isFalse() : mutableBoolean.isTrue();
            if (!bl2) {
                qk qk2 = new qk(LC.b("Warning", new Object[0]), LC.b("You have this cosmetic type disabled! Do you want to re-enable it so you can view cosmetics of this type in game?", new Object[0]), LC.b("Enable", new Object[0]), LC.b("Cancel", new Object[0]), new jw(this, mutableBoolean));
                yM yM2 = db.getInstance().fI().f(qk2);
                if (yM2 != null) {
                    yM2.focus();
                }
            }
        }
    }

    private MutableBoolean b(aNG aNG2) {
        dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        switch (aNG2) {
            case SPRAYS: {
                return dF2.getDisableSprays();
            }
            case CLOAKS: {
                return dF2.getShowCloaks();
            }
            case WINGS: {
                return dF2.getShowWings();
            }
            case SHIELDS: {
                return dF2.getShowShield();
            }
            case BANDANAS: 
            case ACCESSORY: {
                return dF2.getShowHats();
            }
            case WEAPONS: {
                return dF2.getShowItemCosmetics();
            }
            case BOOTS: {
                return dF2.getShowBoots();
            }
            case PETS: {
                return dF2.getShowPets();
            }
        }
        return null;
    }

    protected void pZ() {
        dE dE2 = db.getInstance().fu();
        if (dE2 == null) {
            db.getInstance().eY().he(false);
            return;
        }
        b b2 = db.getInstance().eY().bsi();
        List<Object> list = new ArrayList();
        if (this.BM == a.STORE && b2 != null) {
            list = b2.buK();
        }
        if (list.isEmpty()) {
            return;
        }
        int[] nArray = new int[list.size()];
        int n2 = 0;
        for (aCU aCU2 : list) {
            nArray[n2] = aCU2.brA();
            ++n2;
        }
        dE2.b(nArray);
        db.getInstance().fB();
        db.getInstance().eY().he(false);
    }

    protected void qa() {
        Lt lt2 = db.getInstance().fn();
        lt2.a(No.CLIENT_COSMETIC_MENU_OPEN, new JsonObject());
    }

    protected zN<aCU> qb() {
        return (zN)new zN<aCU>(!db.eX() ? 50 : 8, 10, this.pU(), this::a).b((T aCU2, String string) -> aCU2.getName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))).bT("cosmetics-menu-cosmetics-container");
    }

    @NotNull
    protected Bk a(aCU aCU2, boolean bl2, Ch ch2) {
        return new Bk(this, aCU2, bl2, ch2);
    }

    protected <T extends zu<?>> zu<?> a(T ... TArray) {
        return ((Ab)new Ab().bT("full-screen-menu-container")).d((zu<?>[])TArray);
    }

    protected BW qc() {
        return (BW)new BW(-0.5f).bT("cosmetics-menu-player-preview");
    }

    protected zu<?> qd() {
        return ((Ac)new Ac(LC.b("Cosmetics", new Object[0])).bT("cosmetics-menu-header-container")).BV();
    }

    protected zu<?> qe() {
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)new Ab().bT("cosmetics-menu-outfits-container")).d(new zu[]{new AO("cosmetics-menu-outfits-button", LC.b("Outfits", new Object[0])).f(new jx(this))});
        this.BK = (zt)((zt)new zt().bT("cosmetics-menu-category-container")).l(this.pW());
        zuArray[1] = this.BK;
        return ((Ab)new Ab().bT("cosmetics-menu-left-container")).d(zuArray);
    }

    protected EN<?> qf() {
        return (EN)new EN(new jy(this)).bT("cosmetics-menu-cosmetics-search");
    }

    protected zu<?> a(zu<?> zu2) {
        return ((Ab)new Ab().bT("cosmetics-menu-right-container")).d(new zu[]{((Ab)new Ab().bT("cosmetics-menu-player-preview-header")).y((zu<?>)new Ah(LC.b("Preview Cosmetic", new Object[0])).bT("cosmetics-menu-player-preview-text")), zu2});
    }

    protected String c(aNG aNG2) {
        String string = "cosmetics-category-icon-" + aNG2.getIconName();
        if (!db.jl.md(string)) {
            db.jl.ad(string, "blc/textures/slideout/cosmetics/" + aNG2.getIconName() + ".png");
        }
        return string;
    }

    static /* synthetic */ a a(jn jn2) {
        return jn2.BM;
    }

    static /* synthetic */ a a(jn jn2, a a2) {
        jn2.BM = a2;
        return jn2.BM;
    }

    static /* synthetic */ Set b(jn jn2) {
        return jn2.BQ;
    }

    public static enum a {
        STORE,
        YOUR_COSMETICS;


        public String getNiceName() {
            return this == STORE ? "Store" : "Your Cosmetics";
        }
    }
}

