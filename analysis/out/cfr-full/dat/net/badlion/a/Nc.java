/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Aq;
import net.badlion.a.CY;
import net.badlion.a.Da;
import net.badlion.a.EN;
import net.badlion.a.FA;
import net.badlion.a.FH;
import net.badlion.a.FN;
import net.badlion.a.FT;
import net.badlion.a.FZ;
import net.badlion.a.HJ;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.Lt;
import net.badlion.a.No;
import net.badlion.a.YB;
import net.badlion.a.YC;
import net.badlion.a.YJ;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ayS;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.nb;
import net.badlion.a.nd;
import net.badlion.a.ne;
import net.badlion.a.np;
import net.badlion.a.oU;
import net.badlion.a.qk;
import net.badlion.a.qp;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.a.zw;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.bn;
import net.badlion.clientcommon.util.bo;
import net.badlion.clientcommon.util.ck;

public abstract class nc
extends yM {
    public static Yq Gl = null;
    protected static YB Gm = null;
    protected static final Map<String, Float> Gn = new HashMap<String, Float>();
    protected final List<Yq> Go = new ArrayList<Yq>();
    protected EN<?> BI;
    protected String Gp = "";
    protected AtomicBoolean Gq = new AtomicBoolean(false);
    protected Yq Gr = null;
    protected String Gs = "";
    public static String Gt = "";
    protected Yv Gu;
    protected Yv Gv = this.Gu = Yv.ALL;
    protected zt Gw;
    protected zt Gx;
    protected zt Gy;
    protected CY Gz;
    protected Yq GA;
    protected zt GB;
    protected zV GC;
    protected String GD;
    protected HJ Dw;
    protected boolean GE = true;
    protected Map<String, FN> GF = new LinkedHashMap<String, FN>();
    protected boolean GH = false;
    protected bo GI = null;
    public int GJ = W.c(db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arp().Ay());

    public nc() {
        this.sd();
        this.aM(true);
        this.zy().bf(false);
        if (ThreadLocalRandom.current().nextFloat() < 0.1f && Calendar.getInstance().get(5) == 1 && Calendar.getInstance().get(2) == 3) {
            db.minecraft.a(ck.CREEPER_PRIMED, 0.5f);
        }
    }

    public void aK(String string) {
        string = string.toLowerCase(Locale.ROOT);
        if (this.Gy != null && this.Gy.isRegistered()) {
            if (!this.Gp.equalsIgnoreCase(string)) {
                this.Gp = string;
                this.sd();
                this.Gq.set(true);
            }
        } else if (this.GC != null && this.GC.isRegistered()) {
            this.Gr = this.GA;
            this.Gs = string;
            this.GC.aK(string);
        }
    }

    @Override
    public void render() {
        if (this.sb() || this.sc()) {
            for (zu<?> zu2 : this.Gy.getChildren()) {
                zu2.rE();
            }
            this.Gy.getChildren().clear();
            this.Gy.d(this.rK());
            for (zu<?> zu2 : this.Gy.getChildren()) {
                this.o(zu2);
            }
            this.Gy.Bl();
        }
        super.render();
    }

    @Override
    protected void open() {
        super.open();
        if (Gl != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == Gm) {
            this.d(Gl);
        }
        this.qa();
        db.getInstance().fn().b("badlion_opened_mod_menu", new JsonObject());
    }

    private void qa() {
        Lt lt2 = db.getInstance().fn();
        lt2.a(No.CLIENT_MOD_MENU_OPEN, new JsonObject());
    }

    public void ah(boolean bl2) {
        this.se();
        this.GA = null;
        this.Gw.y(this.Gx);
        if (bl2) {
            this.Gx.k(this);
            this.Gw.Bl();
        }
        this.BI.Eg().cf(this.Gp);
        this.Gr = null;
        this.Gs = "";
        if (bl2) {
            Gl = null;
        }
    }

    public void sa() {
        this.Gy.rE();
        this.Gy.getChildren().clear();
        this.Gy.d(this.rK());
        this.Gy.k(this);
        this.Gy.Bl();
    }

    public boolean sb() {
        return this.Gq.getAndSet(false);
    }

    public boolean sc() {
        if (this.Gv != this.Gu) {
            this.Gv = this.Gu;
            this.sd();
            return true;
        }
        return false;
    }

    protected boolean d(Yq yq2, String string) {
        if (!yq2.isShowInModslist()) {
            return false;
        }
        if (!string.isEmpty()) {
            Object object;
            boolean bl2 = false;
            ArrayList<String> arrayList = new ArrayList<String>(yq2.getNames());
            if (db.eX() && (object = yq2.getSection()) != null) {
                arrayList.add(((ayS)object).getName());
            }
            for (String string2 : arrayList) {
                if (!(string2 = string2.toLowerCase(Locale.ROOT).replaceAll(" ", "")).contains(string)) continue;
                bl2 = true;
                break;
            }
            if (!bl2) {
                return false;
            }
        }
        return this.Gu == Yv.ALL || yq2.getModFilters().contains(this.Gu);
    }

    public void sd() {
        List<Yq> list = db.getInstance().getWrapper().getActiveModProfile().getAllMods();
        this.Go.clear();
        String string = this.sg();
        for (Yq yq2 : list) {
            if (!this.d(yq2, string)) continue;
            this.Go.add(yq2);
        }
    }

    public boolean J(int n2, int n3) {
        return this.Gy != null && this.Gy.isRegistered() && this.Gy.H(n2, n3);
    }

    public bo K(int n2, int n3) {
        for (Da da2 : this.Gz.Df()) {
            if (!(da2.BP() instanceof FA) || !da2.BP().H(n2, n3)) continue;
            return ((FA)da2.BP()).getCategory();
        }
        return null;
    }

    public FT<?> L(int n2, int n3) {
        for (Da da2 : this.Gz.Df()) {
            if (!(da2.BP() instanceof FT) || !da2.BP().H(n2, n3)) continue;
            return (FT)da2.BP();
        }
        return null;
    }

    protected abstract zu<?> rK();

    @Override
    public boolean p(int n2, int n3, int n4) {
        if (this.GE && n4 == 1 && this.J(n2, n3) && this.Dw == null) {
            boolean bl2;
            bn bn2 = db.getInstance().getWrapper().getActiveModProfile().getModCategories();
            this.Dw = (HJ)((HJ)new HJ(400, 250, () -> {
                this.Dw.rE();
                this.getElements().remove(this.Dw);
                this.Dw = null;
            }).bT("right-click-right-margin")).a(new Ku(n2), new Ku(n3 + 10));
            FT<?> fT2 = this.L(n2, n3);
            if (fT2 != null && db.eX() && !fT2.sy().isForceAdded()) {
                this.Dw.a(() -> {
                    fT2.sy().setModAdded(false);
                    this.sd();
                    this.sa();
                }, new zu[]{new Ah(LC.b("Remove mod", new Object[0])).bT("right-click-option-text")});
            }
            this.Dw.a(() -> db.getInstance().fI().a((yM)new qp(LC.b("Create New Category", new Object[0]), LC.b("Category Name:", new Object[0]), LC.b("Cancel", new Object[0]), LC.b("Create", new Object[0]), null, string -> {
                bo bo2 = bn2.mw((String)string);
                if (bo2 != null) {
                    this.sa();
                    this.GH = true;
                }
            }).ay(30), true), new zu[]{new Ah(LC.b("Create Category", new Object[0])).bT("right-click-option-text")});
            bo bo2 = this.K(n2, n3);
            boolean bl3 = bl2 = bo2 != null && bn2.bCj() != bo2 && bn2.bCk() != bo2;
            if (bl2) {
                this.Dw.FZ();
                this.Dw.a(() -> db.getInstance().fI().a((yM)new qp(bo2.getName(), LC.b("Edit Category Name", new Object[0]), LC.b("Category Name:", new Object[0]), LC.b("Cancel", new Object[0]), LC.b("Edit", new Object[0]), null, string -> {
                    if (!string.isEmpty() && bn2.my((String)string) == null) {
                        bn2.a(bo2, (String)string);
                        this.GH = true;
                        this.sa();
                    }
                }).ay(30), true), new zu[]{new Ah(LC.b("Edit Category Name", new Object[0])).bT("right-click-option-text")});
                this.Dw.a(() -> db.getInstance().fI().a((yM)new qk(LC.b("Delete Category", new Object[0]), LC.b("Are you sure you would like to delete category {0}?", bo2.getName()), LC.b("Confirm", new Object[0]), LC.b("Cancel", new Object[0]), bl2 -> {
                    if (bl2.booleanValue()) {
                        bn2.f(bo2);
                        this.GH = true;
                        this.sa();
                    }
                }), true), new zu[]{new Ah(LC.b("Delete Category", new Object[0])).bT("right-click-option-text")});
            }
            if (fT2 != null) {
                this.Dw.FZ();
                HJ hJ2 = this.Dw.g(new zu[]{new Ah(LC.b("Move to", new Object[0])).bT("right-click-option-text")});
                Yq yq2 = fT2.sy();
                for (bo bo3 : bn2.bCi()) {
                    if (bo3.equals(fT2.getCategory())) continue;
                    hJ2.a(() -> {
                        fT2.getCategory().w(yq2);
                        bo3.u(yq2);
                        yq2.setFavorite("Favorites".equals(bo3.getName()));
                        this.sa();
                    }, new zu[]{new Ah(bo3.getName()).bT("right-click-option-text")});
                }
            }
            this.p(this.Dw);
            this.Dw.k(this);
            this.Dw.Bl();
        }
        return super.p(n2, n3, n4);
    }

    public void se() {
        if (this.GB != null) {
            Object object;
            if (this.GA != null) {
                object = db.getInstance().getWrapper().getModProfileManager();
                if (!db.getInstance().fu().a(this.GA)) {
                    if (((YC)object).aok().containsKey(this.GA.getClass())) {
                        db.getInstance().fu().b(this.GA);
                    } else if (((YC)object).v(this.GA.getClass()) && db.getInstance().fu().c(this.GA)) {
                        db.getInstance().fu().b(this.GA);
                    }
                }
            }
            object = this.GB.Bj();
            for (zu<?> zu2 : ((zu)object).getChildren()) {
                if (!(zu2 instanceof zV)) continue;
                zV zV2 = (zV)zu2;
                Gn.put(this.GD, Float.valueOf(zV2.Bj().Bz().nD()));
            }
            this.GB.nQ();
            this.GC.BN();
            this.GB.rE();
            this.Gw.getChildren().remove(this.GB);
            this.GC = null;
            this.GB = null;
        }
    }

    public void d(Yq yq2) {
        if (this.j(yq2)) {
            return;
        }
        Gl = yq2;
        Gm = db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
        this.GA = yq2;
        this.GH = true;
        this.GD = yq2.getCurrentOptionsKey();
        Float f2 = Gn.get(this.GD);
        if (f2 != null && f2.floatValue() > 0.0f) {
            zw zw2 = this.GB.Bj();
            for (zu<?> zu2 : zw2.getChildren()) {
                if (!(zu2 instanceof zV)) continue;
                zV zV2 = (zV)zu2;
                zV2.Bj().Bz().c(f2.floatValue(), false);
            }
        }
        if (this.GA.equals(this.Gr)) {
            this.BI.Eg().a(this.Gs, false, !this.Gs.isEmpty());
        } else {
            this.BI.Eg().a("", false, false);
        }
    }

    public void sf() {
        if (this.GA != null) {
            this.d(this.GA);
        }
    }

    public void e(Yq yq2, String string) {
        if (!this.j(yq2)) {
            this.d(yq2);
            this.BI.Eg().a(string, false, !string.isEmpty());
        }
    }

    private boolean j(Yq yq2) {
        yM yM2 = yq2.anz();
        if (yM2 != null) {
            this.close(false);
            db.getInstance().fI().a(yM2, true);
            return true;
        }
        return false;
    }

    protected boolean a(Da da2, Da da3) {
        if (da2.BP() instanceof FT) {
            return da3 != null;
        }
        if (da2.BP() instanceof FA) {
            return da3 == null || da3.BP() instanceof FA;
        }
        return true;
    }

    protected boolean b(Da da2, Da da3) {
        if (da2.BP() instanceof FT) {
            FT fT2 = (FT)da2.BP();
            if (da3 == null) {
                return false;
            }
            if (da3.BP() instanceof FA) {
                FA fA2 = (FA)da3.BP();
                this.a(fT2.sy(), fT2.getCategory(), null, fA2.getCategory());
                fT2.e(fA2.getCategory());
                return true;
            }
            if (da3.BP() instanceof FT) {
                FT fT3 = (FT)da3.BP();
                this.a(fT2.sy(), fT2.getCategory(), fT3.sy(), fT3.getCategory());
                fT2.e(fT3.getCategory());
                return true;
            }
            return false;
        }
        if (da2.BP() instanceof FA) {
            if (da3 == null) {
                this.a(null, ((FA)da2.BP()).getCategory(), null, null);
                return true;
            }
            if (da3.BP() instanceof FA) {
                this.a(null, ((FA)da2.BP()).getCategory(), null, ((FA)da3.BP()).getCategory());
                return true;
            }
            if (da3.BP() instanceof FT) {
                this.a(null, ((FA)da2.BP()).getCategory(), null, ((FT)da3.BP()).getCategory());
                return true;
            }
        }
        return false;
    }

    protected void a(Yq yq2, bo bo2, Yq yq3, bo bo3) {
        if (yq2 != null) {
            bo2.w(yq2);
            yq2.setFavorite(db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCk().equals(bo3));
            if (yq3 != null) {
                bo3.a(bo3.v(yq3) + 1, yq2);
                this.GH = true;
                return;
            }
            if (!bo3.isOpen()) {
                bo3.s(yq2);
            } else {
                bo3.a(0, yq2);
            }
            this.GH = true;
            return;
        }
        if (bo2.equals(bo3)) {
            return;
        }
        LinkedList<bo> linkedList = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCi();
        linkedList.remove(bo2);
        if (bo3 != null) {
            linkedList.add(linkedList.indexOf(bo3) + 1, bo2);
            this.GH = true;
            return;
        }
        linkedList.add(0, bo2);
        this.GH = true;
    }

    public void b(bo bo2) {
        bo2.bX(!bo2.isOpen());
        this.GH = true;
        this.GI = bo2;
        this.sa();
    }

    protected void a(Yq yq2, Aq<?> aq2) {
        if (yq2.isForceEnabled()) {
            aq2.y((zu<?>)new II(LC.b("This mod is force enabled", new Object[0]), new String[0]).a(IJ.a.DOWN));
        } else if (yq2.isForceDisabled()) {
            aq2.y((zu<?>)new II(LC.b("This mod is force disabled", new Object[0]), new String[0]).a(IJ.a.DOWN));
        }
    }

    protected zu<?> k(Yq yq2) {
        return this.f(yq2, "");
    }

    protected zu<?> f(Yq yq2, String string) {
        String string2 = (string.isEmpty() ? "" : string + "-") + "mod-options-info-container";
        zt zt2 = (zt)new zt().bT(string2);
        List<Yu> list = yq2.getModCredits();
        if (!list.isEmpty()) {
            IJ iJ2 = new IJ();
            AC aC2 = (AC)new AC("mod-options-info-mod-credits", gP.wD).y((zu<?>)((IJ)((IJ)((IJ)((IJ)iJ2.a(zw.c.CENTER, zw.d.HIDDEN, zw.d.HIDDEN)).h(1.0f, 1.0f, Float.MAX_VALUE, Float.MAX_VALUE)).cF(true)).a(IJ.a.MOUSE_LEFT)).cH(true));
            for (Yu yu2 : list) {
                iJ2.y((zu<?>)((Ah)new Ah(yu2.getDescription()).oA()).bT("mod-options-info-mod-credits-text"));
            }
            for (Yu yu2 : list) {
                for (Map.Entry<Yu.a, String> entry : yu2.anE().entrySet()) {
                    iJ2.y((zu<?>)((AC)((AC)new AC(entry.getKey().getTextureKey()).bT("mod-options-info-mod-credits-social-icon")).f(() -> db.minecraft.dI((String)entry.getValue()))).b(Ae.a.BOTH));
                }
            }
            zt2.y(aC2);
        }
        if (yq2.getWikiUrl() != null && !yq2.getWikiUrl().isEmpty()) {
            zt2.y(this.h(yq2));
        }
        zt2.y(this.g(yq2));
        return zt2;
    }

    protected void l(Yq yq2) {
        this.a(yq2, (String string) -> true);
    }

    protected void a(Yq yq2, Function<String, Boolean> function) {
        this.GF.clear();
        Ys ys2 = (Ys)yq2;
        boolean bl2 = ys2.isShouldUseSettingsCategorySquares();
        float f2 = this.Gw.width - 20.0f;
        Map<String, Map<zu<?>, String>> map = yq2.getSettings(this.TW, f2 /= db.getInstance().fu().hy().getScaleFactor());
        if (bl2) {
            String string = ys2.getCurrentCategoryShown();
            Map<zu<?>, String> object2 = map.get(YJ.NONE.getName());
            if (string.isEmpty()) {
                for (Map.Entry<zu<?>, String> bl4 : object2.entrySet()) {
                    zu<?> zu2;
                    if (!function.apply(bl4.getValue()).booleanValue()) continue;
                    FN fN2 = (FN)bl4.getKey();
                    boolean bl3 = false;
                    Iterator<zu<?>> iterator = fN2.EJ().getElements().iterator();
                    while (!(!iterator.hasNext() || (zu2 = iterator.next()) instanceof FH && (bl3 = ((FH)zu2).EE() && !db.getInstance().fu().a(yq2, ((FH)zu2).getFieldName())))) {
                    }
                    FZ fZ2 = new FZ(ys2, this, fN2, bl3);
                    this.a(fZ2);
                    this.GC.a(new zV.a(bl4.getValue(), fZ2));
                }
            } else {
                for (Map.Entry<zu<?>, String> bl4 : object2.entrySet()) {
                    if (!bl4.getValue().equals(string)) continue;
                    FN fN3 = (FN)bl4.getKey();
                    for (zu<?> zu3 : fN3.EJ().getElements()) {
                        if (zu3 instanceof zV.b) {
                            this.GC.a(new zV.a(((zV.b)((Object)zu3)).BS(), zu3));
                            continue;
                        }
                        if (!(zu3 instanceof FH)) continue;
                        this.GC.a(new zV.a(((FH)zu3).ED().toLowerCase(Locale.ROOT), zu3));
                    }
                    break;
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!((String)entry.getKey()).equals(YJ.NONE.getName())) {
                boolean bl4;
                FN fN4 = ((String)entry.getKey()).equals(LC.b("Advanced Settings", new Object[0])) ? new FN((Ys)yq2, this, (String)entry.getKey(), f2) : new FN((Ys)yq2, this, (String)entry.getKey(), f2, null, db.eX());
                for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                    fN4.a((String)entry2.getValue(), (zu)entry2.getKey());
                }
                if (((String)entry.getKey()).equals(YJ.ADVANCED.getName()) && (bl4 = FN.a(yq2, (Map)entry.getValue()))) {
                    fN4.EL();
                }
                this.GC.a(new zV.a(fN4.BS(), fN4));
                this.GF.put((String)entry.getKey(), fN4);
                continue;
            }
            for (Map.Entry<zu<Object>, String> entry3 : ((Map)entry.getValue()).entrySet()) {
                if (entry3.getKey() instanceof zV.b) {
                    if (!bl2) {
                        this.GC.a(new zV.a(((zV.b)((Object)entry3.getKey())).BS(), entry3.getKey()));
                    }
                    if (!(entry3.getKey() instanceof FN)) continue;
                    this.GF.put(((FN)entry3.getKey()).mq(), (FN)entry3.getKey());
                    continue;
                }
                if (bl2) continue;
                this.GC.a(new zV.a[]{new zV.a(entry3.getValue(), entry3.getKey())});
            }
        }
    }

    protected void a(FZ<?> fZ2) {
    }

    protected zu<?> g(Yq yq2) {
        return (zu)((AB)new AB("mod-options").f(() -> {
            Ys ys2 = (Ys)yq2;
            if (ys2.isShouldUseSettingsCategorySquares()) {
                if (ys2.getCurrentCategoryShown().isEmpty()) {
                    this.ah(true);
                } else {
                    ys2.setCurrentCategoryShown("");
                    this.d(yq2);
                }
                return;
            }
            this.ah(true);
        })).R(8.0f);
    }

    protected zu<?> h(Yq yq2) {
        return new AC("lite-mod-options-info-mod-help", gP.vD).f(() -> db.minecraft.dI(yq2.getWikiUrl()));
    }

    public void aT(String string) {
        FN fN2 = this.GF.get(string);
        if (fN2 != null) {
            float f2 = fN2.nq() - this.GC.getY();
            float f3 = f2 - this.GC.Bj().Bz().nC();
            this.GC.Bj().Bz().z(f3);
            if (fN2.BY()) {
                fN2.bI(true);
            }
        }
    }

    public String sg() {
        return this.Gp.toLowerCase(Locale.ROOT).replaceAll(" ", "");
    }

    public void ak(boolean bl2) {
        this.GE = bl2;
    }

    public FN aU(String string) {
        return this.GF.get(string);
    }

    public void sh() {
        this.GH = true;
    }

    public zt si() {
        return this.GB;
    }

    public zV sj() {
        return this.GC;
    }

    public EN<?> sk() {
        return this.BI;
    }

    public void sl() {
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.x(this.Gx);
        }
        this.Gx = null;
    }

    public Yq sm() {
        return this.GA;
    }

    public static Class<? extends nc> rb() {
        return nc.al(true);
    }

    public static Class<? extends nc> al(boolean bl2) {
        Set<Class<? extends Yq>> set;
        nd nd2 = db.getInstance().fu().hl();
        dE dE2 = db.getInstance().fu();
        if (bl2 && !dE2.gS().equals("4.4.4") && !(set = db.getInstance().getWrapper().getModProfileManager().aol()).isEmpty()) {
            db.getInstance().getWrapper().getModProfileManager().fe(dE2.gS());
            dE2.E("4.4.4");
            return ne.class;
        }
        if (ais.aDz()) {
            return oU.class;
        }
        if (nd2 != null) {
            return nd2 == nd.CENTER ? np.class : nb.class;
        }
        return np.class;
    }

    @Override
    public void close(boolean bl2) {
        this.se();
        if (this.GH) {
            db.getInstance().getWrapper().getModProfileManager().aoe();
        }
        super.close(bl2);
        if (this.GJ != W.c(db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arp().Ay()) && db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().ard()) {
            db.jg.cT();
            db.minecraft.Vg();
        }
    }
}

