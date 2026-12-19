/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Us;
import net.badlion.a.Vg;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aeM;
import net.badlion.a.aeN;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fX;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.ny;
import net.badlion.a.nz;
import net.badlion.a.yQ;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cb;

public class aeO
extends Ys {
    @aBP
    private final Xv.a checkRecipeKeybind = Xv.a.KEY_UNKNOWN;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final gm recipeKeybind = new gm();
    protected transient Map<String, aeN> baD = new HashMap<String, aeN>();
    protected transient List<aeN> baE = new ArrayList<aeN>();
    protected transient List<aeN> baF = new ArrayList<aeN>();
    private transient List<aeM> baG = new ArrayList<aeM>();
    private transient int ais = 1;
    private final transient int baH = 7;
    private final transient int baI = 16;
    public static aeM baJ = null;
    public static aeM baK = null;

    public aeO() {
        super(LC.cW("Just Enough Items"), LC.cW("Shows all crafting recipes per item in a simple list."), false, new Yv[0]);
        this.iconDimension = new aU(64, 86);
        this.names.add("JEI");
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.recipeKeybind.b(this.checkRecipeKeybind);
            this.migratedKeys = true;
        }
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("JustEnoughItems", new Object[0]), LC.b("Check Hovered Item's Recipe", new Object[0]), this.recipeKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue()) {
                this.awb();
                return true;
            }
            return false;
        })));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zp(LC.b("Check Hovered Item Recipe", new Object[0]), this.recipeKeybind)});
        return yO2.r(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.RENDER_GAME);
        this.registerEvent(a.WORLD_LOAD);
        this.awa();
        this.baG = this.awd();
    }

    public void awa() {
        List<aeN> list = db.minecraft.VA().acr();
        this.baE = list;
        for (aeN aeN2 : list) {
            String string = aeN2.BB().kC().aap() + "_" + aeN2.BB().aaI();
            this.baD.put(string, aeN2);
        }
    }

    @Override
    public void reset() {
        this.recipeKeybind.reset();
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fX && db.getInstance().fr().is1_14AndUp()) {
            this.baD.clear();
            this.awa();
        }
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            if (asw.isOnSkyblock() && this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
                return;
            }
            Wr wr2 = db.minecraft.US();
            if (wr2 != null && (wr2.afJ() == Wk.CONTAINER || wr2.afJ().isInventoryType()) && !db.getInstance().fI().p(nz.class)) {
                db.getInstance().fI().k(nz.class);
            } else if ((wr2 == null || wr2.afJ() != Wk.CONTAINER && !wr2.afJ().isInventoryType()) && db.getInstance().fI().p(nz.class) && !db.getInstance().fI().p(ny.class)) {
                db.getInstance().fI().o(nz.class);
            }
        }
    }

    private void awb() {
        if (asw.isOnSkyblock() && this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
            return;
        }
        Wr wr2 = db.minecraft.US();
        if (wr2 != null) {
            Us us2 = db.minecraft;
            cb cb2 = new cb();
            int n2 = cb2.bCO();
            int n3 = cb2.bCP();
            int n4 = us2.UF() == 0 ? 0 : us2.kY() * n2 / us2.UF();
            int n5 = us2.UG() == 0 ? 0 : n3 - us2.kZ() * n3 / us2.UG() - 1;
            Vg vg2 = wr2.bb(n4 = yQ.aD(n4), n5 = yQ.aE(n5));
            if (vg2 != null) {
                int n6 = vg2.aaI();
                String string = vg2.kC().aap() + "_" + n6;
                aeN aeN2 = this.fI(string);
                if (aeN2 != null) {
                    db.minecraft.k((Wr)null);
                    db.getInstance().fI().f(new ny(aeN2));
                } else {
                    string = vg2.kC().aap() + "_" + 0;
                    aeN2 = this.fI(string);
                    if (aeN2 != null) {
                        db.minecraft.k((Wr)null);
                        db.getInstance().fI().f(new ny(aeN2));
                    }
                }
            }
        }
    }

    public List<aeN> fH(String string) {
        if (string.isEmpty() || this.baF.size() > 0) {
            this.baF.clear();
        }
        for (aeN aeN2 : this.baE) {
            if (!aeN2.BB().getDisplayName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
            this.baF.add(aeN2);
        }
        this.ais = 1;
        this.baG = this.awd();
        return this.baF;
    }

    public List<aeN> awc() {
        return this.baE;
    }

    private List<aeM> awd() {
        int n2;
        int n3;
        int n4;
        int n5;
        ArrayList<aeN> arrayList = new ArrayList<aeN>();
        ArrayList<aeM> arrayList2 = new ArrayList<aeM>();
        Wr wr2 = db.minecraft.US();
        if (wr2 == null) {
            return arrayList2;
        }
        if (this.ais > 0) {
            n5 = this.baH * this.baI;
            n4 = (this.ais - 1) * n5;
            n3 = this.baF.size() > 0 ? this.baF.size() : this.baE.size();
            for (n2 = n4; n2 < n4 + n5 && n2 < n3; ++n2) {
                arrayList.add(this.baF.size() > 0 ? this.baF.get(n2) : this.baE.get(n2));
            }
        }
        n5 = 50;
        n4 = 50;
        n3 = db.minecraft.UH() - this.baH * (n5 + 3);
        n2 = n3 - (n5 + 2);
        int n6 = 95;
        boolean bl2 = false;
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            if (!bl2) {
                n2 += n5 + 2;
            } else {
                n2 = n3;
                n6 += n4 + 2;
            }
            boolean bl3 = bl2 = (i2 + 1) % this.baH == 0;
            if (arrayList.get(i2) == null) continue;
            arrayList2.add(new aeM((aeN)arrayList.get(i2), n2, n6, n2 + n5, n6 + n4));
        }
        return arrayList2;
    }

    public void a(int n2, int n3, String[] stringArray) {
        if (db.minecraft.US() != null) {
            db.minecraft.US().a(n2, n3, Arrays.asList(stringArray));
            db.iW.adW();
            db.iW.aew();
        }
    }

    public aeN fI(String string) {
        return this.baD.get(string);
    }

    public gm awe() {
        return this.recipeKeybind;
    }

    public int awf() {
        return this.baF.size() > 0 ? this.baF.size() : this.baE.size();
    }

    public int awg() {
        return this.baH;
    }

    public int awh() {
        return this.baI;
    }

    public int Fk() {
        return this.ais;
    }

    public int Gl() {
        boolean bl2 = this.awf() % (this.baI * this.baH) != 0;
        return this.awf() / (this.baI * this.baH) + (bl2 ? 1 : 0);
    }

    public void awi() {
        this.ais = this.ais >= this.Gl() ? 1 : ++this.ais;
        this.baG = this.awd();
    }

    public void awj() {
        this.ais = this.ais == 1 ? this.Gl() : --this.ais;
        this.baG = this.awd();
    }

    public boolean awk() {
        Wr wr2 = db.minecraft.US();
        return this.isEnabled() && wr2 != null && (wr2.afJ().isInventoryType() || baK != null);
    }
}

