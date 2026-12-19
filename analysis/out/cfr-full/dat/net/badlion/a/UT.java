/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.CX;
import net.badlion.a.CY;
import net.badlion.a.DK;
import net.badlion.a.Da;
import net.badlion.a.Dw;
import net.badlion.a.Dz;
import net.badlion.a.EN;
import net.badlion.a.HA;
import net.badlion.a.HB;
import net.badlion.a.HE;
import net.badlion.a.HJ;
import net.badlion.a.Ht;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.OJ;
import net.badlion.a.OK;
import net.badlion.a.WK;
import net.badlion.a.aBS;
import net.badlion.a.aBV;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.uU;
import net.badlion.a.uV;
import net.badlion.a.uW;
import net.badlion.a.uX;
import net.badlion.a.uZ;
import net.badlion.a.vA;
import net.badlion.a.vB;
import net.badlion.a.vb;
import net.badlion.a.vc;
import net.badlion.a.vd;
import net.badlion.a.ve;
import net.badlion.a.vf;
import net.badlion.a.vg;
import net.badlion.a.vh;
import net.badlion.a.vi;
import net.badlion.a.vj;
import net.badlion.a.vk;
import net.badlion.a.vl;
import net.badlion.a.vm;
import net.badlion.a.vn;
import net.badlion.a.vo;
import net.badlion.a.vp;
import net.badlion.a.vq;
import net.badlion.a.vs;
import net.badlion.a.vt;
import net.badlion.a.vu;
import net.badlion.a.vv;
import net.badlion.a.vw;
import net.badlion.a.vx;
import net.badlion.a.vy;
import net.badlion.a.vz;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.x;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class uT
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(uT.class);
    @aBV
    public static final String PC = LC.b("Resource Packs", new Object[0]);
    @aBV
    public static final String PD = LC.b("Find New Packs", new Object[0]);
    @aBV
    public static final String PE = LC.b("Open Pack Folder", new Object[0]);
    protected final cx<File> PF;
    private final DK PG;
    private CY PH;
    private final CY PI;
    private final Dw<String> PJ;
    protected File PK;
    protected a PL;
    private final Map<String, List<String>> PM;
    private WatchService PN;
    private WatchKey PO;
    private long PP;
    private HJ Dw;
    private final LinkedHashSet<HE> PQ = new LinkedHashSet();
    private final List<Da> PR = new ArrayList<Da>();
    private String PS = "";
    protected boolean PT = false;
    protected boolean PU = false;
    protected boolean PV = false;
    protected boolean PW;
    private List<String> PX;
    private Map<String, WK> PY = new HashMap<String, WK>();

    public uT() {
        this(db.minecraft.kA() == null ? yQ.Aj() : yQ.Am());
    }

    private uT(Class<? extends yM> clazz) {
        Object object;
        Object object2;
        List<Object> list;
        Object object3;
        File file;
        if (clazz != null) {
            this.g(clazz);
        }
        this.PL = db.getInstance().fu().hC();
        this.aM(true);
        this.PK = file = db.minecraft.UZ().acF();
        this.PF = new uU(this);
        this.PW = !db.eX();
        this.PM = db.getInstance().fu().hg();
        this.xi();
        if (this.PM.isEmpty()) {
            object3 = db.minecraft.UZ().acC();
            list = new ArrayList();
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (WK)object2.next();
                list.add(object.aix());
            }
            this.PM.put(db.getInstance().fu().hh(), list);
        }
        if ((list = this.PM.get(object3 = db.getInstance().fu().hh())) == null) {
            list = new ArrayList();
        }
        this.PX = new ArrayList<String>(list);
        try {
            LOGGER.info("Setting up watch service for resource packs");
            this.PN = FileSystems.getDefault().newWatchService();
            this.xk();
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch service for resource packs!");
            LOGGER.catching((Throwable)exception);
        }
        zu[] zuArray = new zu[3];
        zuArray[0] = new Aa().d(new vh(this));
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = ((Ab)new Ab().bT("resource-pack-menu-column-header-container")).d(new zu[]{new Ah(LC.b("Available", new Object[0])).bT("resource-pack-menu-column-header-title"), ((EN)new EN().bT("resource-pack-menu-column-header-search")).B(new vk(this)), this.wS()});
        zu[] zuArray4 = new zu[2];
        this.PG = new DK(file, this.PK, this.PF);
        zuArray4[0] = this.PG;
        zuArray4[1] = this.wW();
        zuArray3[1] = ((Ab)new Ab().bT("resource-pack-menu-column-body-anchor")).d(zuArray4);
        zuArray2[0] = ((Ab)new Ab().bT("resource-pack-menu-column-container")).d(zuArray3);
        zu[] zuArray5 = new zu[2];
        zu[] zuArray6 = new zu[3];
        zuArray6[0] = new Ah(LC.b("Active", new Object[0])).bT("resource-pack-menu-column-header-title");
        zuArray6[1] = this.xm();
        this.PJ = this.xn();
        zuArray6[2] = this.PJ;
        zuArray5[0] = ((Ab)new Ab().bT("resource-pack-menu-column-header-container")).d(zuArray6);
        zu[] zuArray7 = new zu[1];
        this.PI = ((CY)new CY().bT("resource-pack-menu-column-body-container")).o(this.xb()).D(new Ht(this, "lite-resource-pack-menu-column-resource-pack-title")).e(new vn(this)).d(new vm(this)).c(new vl(this));
        zuArray7[0] = this.PI;
        zuArray5[1] = ((Ab)new Ab().bT("resource-pack-menu-column-body-anchor")).d(zuArray7);
        zuArray2[1] = ((Ab)new Ab().bT("resource-pack-menu-column-container")).d(zuArray5);
        zuArray[1] = ((Ab)new Ab().bT("resource-pack-menu-main-container")).d(zuArray2);
        object2 = this.wQ();
        zuArray[2] = object2;
        object = (zt)((zt)new zt().bT("resource-pack-menu-container")).d(zuArray);
        if (db.minecraft.kA() != null) {
            boolean bl2 = db.getInstance().fu().hD();
            this.aN(!bl2);
            ((zu)object2).y(this.wR());
        } else {
            this.aN(true);
        }
        for (String string : this.PM.keySet()) {
            this.bv(string);
        }
        this.k((zu<?>)object);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.PH.Bj().Bt();
        this.aL(true);
    }

    private CY wW() {
        this.PH = ((CY)new CY().bT("resource-pack-menu-column-body-container")).o(this.xc()).e((da2, da3, cY2) -> {
            HB hB2;
            this.wY();
            if (da3 != null && cY2.equals(this.PH) && da3.BP() instanceof HE && da2.BP() instanceof HB && (hB2 = (HB)da2.BP()).FT().getResourcePackFile() != null) {
                HE hE2 = (HE)da3.BP();
                hE2.bX(true);
            }
            return true;
        }).d((da2, da3, cY2) -> {
            this.i(da2, da3, cY2);
            this.wY();
            return true;
        }).c((Da da2, Da da3, CY cY2) -> {
            if (this.PI.equals(cY2)) {
                WK wK2 = ((HB)da2.BP()).FT();
                if (da3 == null) {
                    this.a(wK2, 0);
                } else {
                    WK wK3 = ((HB)da3.BP()).FT();
                    this.a(wK2, this.PX.indexOf(wK3.aix()) + 1);
                }
            }
            return true;
        });
        return this.PH;
    }

    private void i(Da da2, Da da3, CY cY2) {
        WK wK2 = ((HB)da2.BP()).FT();
        if (da3 != null && cY2.equals(this.PH) && da3.BP() instanceof HE) {
            if (wK2.getResourcePackFile() != null) {
                File file = new File(((HE)da3.BP()).FX(), wK2.getResourcePackFile().getName());
                try {
                    if (wK2.getResourcePackFile().isDirectory()) {
                        FileUtils.moveDirectory((File)wK2.getResourcePackFile(), (File)file);
                    } else {
                        FileUtils.moveFile((File)wK2.getResourcePackFile(), (File)file);
                    }
                    this.xj();
                }
                catch (Exception exception) {
                    LOGGER.error("An error occurred while attempting to move a resource pack!", (Throwable)exception);
                }
            }
            if (da2.Ds().equals(this.PI)) {
                this.a(wK2, -1);
            }
        }
    }

    public void a(String string, String string2, boolean bl2) {
        if (this.PW) {
            this.PT = true;
            this.PJ.clean();
            for (String string3 : this.PM.keySet()) {
                this.bv(string3);
            }
            this.PJ.Bl();
            if (((String)this.PJ.getSelectedValue()).equals(string)) {
                if (bl2) {
                    if (this.PM.size() == 0) {
                        this.wX();
                    }
                    this.PJ.aX(0);
                    this.wZ();
                } else {
                    this.PJ.i(string2);
                }
            }
        } else {
            this.PT = true;
        }
    }

    private void wX() {
        String string = "Default Profile";
        if (this.PW) {
            this.PM.put("Default Profile", new ArrayList());
            this.bv("Default Profile");
            this.PJ.Bl();
        } else {
            this.PM.put("Default Profile", new ArrayList());
        }
    }

    private void wY() {
        for (Da da2 : this.PH.Df()) {
            if (!(da2.BP() instanceof HE)) continue;
            HE hE2 = (HE)da2.BP();
            hE2.bX(false);
        }
    }

    private void bu(String string) {
        if (this.PW) {
            this.bv(string);
            this.PJ.i(string);
            this.PJ.Bl();
            this.wZ();
        }
    }

    private void bv(String string) {
        if (this.PW) {
            this.PJ.a(string, LC.b("Edit", new Object[0]), new vo(this, string));
        }
    }

    private void wZ() {
        if (this.PW) {
            String string = (String)this.PJ.getSelectedValue();
            this.PX = new ArrayList<String>((Collection)this.PM.get(string));
            this.xe();
            this.xf();
            this.PT = true;
        }
    }

    protected void xa() {
        if (this.PW) {
            if (this.PM.containsKey(this.PJ.getSelectedValue())) {
                this.PM.put((String)this.PJ.getSelectedValue(), this.PX);
            } else {
                this.PM.put("Default Profile", this.PX);
            }
        } else {
            this.PM.put("Default Profile", this.PX);
        }
        this.PT = true;
        ArrayList<WK> arrayList = new ArrayList<WK>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        ArrayList<Object> arrayList3 = new ArrayList<Object>();
        for (String object : this.PX) {
            WK wK2 = this.PY.get(object);
            if (wK2 == null) continue;
            arrayList.add(wK2);
            arrayList2.add(wK2.aiu());
        }
        for (WK wK3 : db.minecraft.UZ().acC()) {
            arrayList3.add(wK3.aiu());
        }
        Collections.reverse(arrayList);
        Collections.reverse(arrayList2);
        if (arrayList3.equals(arrayList2)) {
            return;
        }
        db.minecraft.UZ().E(arrayList);
        db.minecraft.getGameSettings().agv().clear();
        db.minecraft.getGameSettings().agw().clear();
        if (db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal()) {
            db.minecraft.getGameSettings().agv().add("vanilla");
        }
        for (WK wK4 : arrayList) {
            db.minecraft.getGameSettings().agv().add(wK4.getId());
            if (wK4.aiy() == 1) continue;
            db.minecraft.getGameSettings().agw().add(wK4.getId());
        }
        db.getInstance().getWrapper().checkResourcePacks();
        db.minecraft.getGameSettings().ago();
        try {
            db.jg.cT();
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
    }

    public void l(zu<?> zu2) {
        ArrayList<Da> arrayList = new ArrayList<Da>(this.PH.Df());
        arrayList.addAll(this.PI.Df());
        for (Da da2 : arrayList) {
            if (da2.BP().equals(zu2) || !(da2.BP() instanceof HA)) continue;
            ((HA)da2.BP()).FS();
        }
    }

    private List<Da> xb() {
        ArrayList<Da> arrayList = new ArrayList<Da>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        MutableInt mutableInt = new MutableInt(this.PX.size());
        for (int i2 = 0; i2 < this.PX.size(); ++i2) {
            String string = this.PX.get(i2);
            WK wK2 = this.PY.get(string);
            if (wK2 != null) {
                arrayList.add(new Da(this.a(wK2, i2, mutableInt)));
                continue;
            }
            arrayList2.add(string);
        }
        this.PX.removeAll(arrayList2);
        mutableInt.setValue(this.PX.size());
        return arrayList;
    }

    private List<Da> xc() {
        Object object;
        String string = this.PS.toLowerCase(Locale.ROOT);
        HashSet<String> hashSet = new HashSet<String>(this.PX);
        ArrayList<Da> arrayList = new ArrayList<Da>();
        if (this.PK == null) {
            return arrayList;
        }
        OJ oJ2 = OK.j(this.PK);
        if (oJ2 == null) {
            return arrayList;
        }
        File file = db.minecraft.UZ().acF();
        if (!this.PK.equals(file)) {
            Iterator<Object> iterator = this.PK.getParentFile();
            arrayList.add(new Da(this.a((File)((Object)iterator), LC.b("Up ({0})", ((File)((Object)iterator)).getName())).cw(false)).bV(true).bT(false).bU(false));
        }
        Collections.sort(oJ2.FP(), this.PL.getFolderComparator());
        for (OJ object2 : oJ2.FP()) {
            object = object2.getFile();
            this.PQ.add(this.a((File)object, ((File)object).getName()));
        }
        for (HE hE2 : this.PQ) {
            arrayList.add(new Da(hE2).bT(false).bU(false));
            if (!hE2.FY() && string.isEmpty() || (object = OK.j(hE2.FX())) == null) continue;
            List<WK> list = ((OJ)object).RA();
            Collections.sort(list, this.PL.getItemComparator());
            for (WK wK2 : list) {
                if (hashSet.contains(wK2.aix()) || !wK2.aix().toLowerCase(Locale.ROOT).contains(string)) continue;
                arrayList.add(new Da(this.a(wK2)).bU(false));
            }
        }
        if (arrayList.size() > 0) {
            arrayList.add(new Da((zu<?>)new CX().bT("resource-pack-menu-column-resource-folder-packs-divider")).bT(false).bU(false));
        }
        Collections.sort(oJ2.RA(), this.PL.getItemComparator());
        for (WK wK3 : oJ2.RA()) {
            if (wK3.aiA() || hashSet.contains(wK3.aix()) || !wK3.aix().toLowerCase(Locale.ROOT).contains(string) || ((object = wK3.getResourcePackFile()) != null || !this.PK.equals(file)) && (object == null || !((File)object).getParentFile().equals(this.PK))) continue;
            arrayList.add(new Da(this.a(wK3)));
        }
        return arrayList;
    }

    public Map<String, List<String>> xd() {
        return this.PM;
    }

    private void xe() {
        for (zu<?> zu2 : this.PI.getChildren()) {
            zu2.rE();
        }
        this.PI.Df().clear();
        this.PI.getChildren().clear();
        this.PI.o(this.xb());
        this.PI.D(new Ht(this, "lite-resource-pack-menu-column-resource-pack-title"));
        for (zu<?> zu2 : this.PI.getChildren()) {
            zu2.k(this);
        }
        this.PI.Bl();
        this.PI.Bj().Bt();
    }

    public void xf() {
        zu<CY> zu2 = this.PH.Bd();
        zu2.x(this.PH);
        this.PH.getChildren().forEach(zu::rE);
        this.PH.Bi();
        this.PH.rE();
        zu2.y(this.wW());
        zu2.Bl();
    }

    private void xg() {
        for (Da da2 : this.PR) {
            da2.BP().rE();
            da2.Ds().Df().remove(da2);
            da2.Ds().x(da2.BP());
            this.PH.Bl();
        }
        this.PR.clear();
    }

    private void f(File file) {
        this.PK = file;
        this.PG.setFile(file);
        this.xk();
        this.xf();
    }

    public void a(WK wK2, int n2) {
        if (n2 >= 0) {
            this.PX.add(n2, wK2.aix());
        } else {
            this.PX.remove(wK2.aix());
        }
        this.PV = true;
    }

    public void b(WK wK2, int n2) {
        boolean bl2 = this.PX.remove(wK2.aix());
        if (n2 >= 0 && n2 <= this.PX.size()) {
            this.PX.add(n2, wK2.aix());
        } else {
            LOGGER.info("Attempted to move pack to {} when active pack size is {}, pack was removed: {}", (Object)n2, (Object)this.PX.size(), (Object)bl2);
            this.PX.add(wK2.aix());
        }
        this.xe();
    }

    private void xh() {
        List<WatchEvent<?>> list;
        if (this.PO != null && (list = this.PO.pollEvents()).size() > 0) {
            this.xj();
        }
    }

    private void xi() {
        for (WK object2 : this.PY.values()) {
            x.M(object2);
        }
        db.minecraft.UZ().acH();
        List<WK> list = db.minecraft.UZ().acE();
        HashMap<String, WK> hashMap = new HashMap<String, WK>();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            WK wK2 = (WK)iterator.next();
            hashMap.put(wK2.aix(), wK2);
        }
        this.PY = hashMap;
    }

    private void xj() {
        OK.p(new vp(this));
    }

    public void xk() {
        try {
            LOGGER.info("Setting up watch key for path " + this.PK.getPath());
            if (this.PO != null) {
                this.PO.cancel();
            }
            this.PO = this.PK.toPath().register(this.PN, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.OVERFLOW);
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch key for resource packs!");
            LOGGER.catching((Throwable)exception);
        }
    }

    public void xl() {
        try {
            LOGGER.error("Closing watch service for resource packs!");
            if (this.PN != null) {
                this.PN.close();
                this.PN = null;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to close watch service for resource packs!");
            LOGGER.catching((Throwable)exception);
        }
    }

    @Override
    public void close(boolean bl2) {
        String string = "Default Profile";
        if (this.PW && this.PT) {
            db.getInstance().fu().N((String)this.PJ.getSelectedValue());
        } else {
            db.getInstance().fu().N("Default Profile");
        }
        db.getInstance().fB();
        this.PQ.clear();
        this.xl();
        for (WK wK2 : this.PY.values()) {
            x.M(wK2);
        }
        super.close(bl2);
    }

    @Override
    public void render() {
        this.xh();
        this.xg();
        super.render();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.PV) {
            this.xf();
            this.xe();
            this.e(yQ.aD(db.minecraft.kY()), yQ.aE(db.minecraft.UG() - db.minecraft.kZ()), false);
            this.PV = false;
        }
    }

    private zu<?> xm() {
        if (!db.eX()) {
            return ((AC)new AC("resource-pack-menu-column-header-add-profile", gP.vt).f(new vq(this))).d(new zu[]{new II(LC.b("Add Profile", new Object[0]), new String[0]).a(IJ.a.UP)});
        }
        return null;
    }

    private Dw<String> xn() {
        if (!db.eX()) {
            return (Dw)new Dw<String>(db.getInstance().fu().hh(), new uV(this)).bT("resource-pack-menu-column-header-profiles-dropdown");
        }
        return null;
    }

    private void a(int n2, int n3, HE hE2) {
        if (this.PP + 100L > System.currentTimeMillis()) {
            return;
        }
        this.PP = System.currentTimeMillis();
        if (this.Dw != null) {
            this.Dw.rE();
            this.getElements().remove(this.Dw);
            this.Dw = null;
        } else {
            this.Dw = (HJ)((HJ)new HJ(1000, 1000, new uW(this, hE2)).a(new Ku(n2), new Ku(n3))).bT("right-click-right-margin");
            this.Dw.a(new uX(this), new zu[]{new Ah(LC.b("Create Folder", new Object[0])).bT("right-click-option-text")});
            if (hE2 != null && hE2.isEditable()) {
                this.Dw.FZ();
                this.Dw.a(new uZ(this, hE2), new zu[]{new Ah(LC.b("Delete Folder", new Object[0])).bT("right-click-option-text")});
                this.Dw.FZ();
                this.Dw.a(new vb(this, hE2), new zu[]{new Ah(LC.b("Rename Folder", new Object[0])).bT("right-click-option-text")});
            }
            this.p(this.Dw);
            this.Dw.k(this);
            this.Dw.Bl();
        }
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        if (n4 == 1 && this.PH.H(n2, n3)) {
            HA hA2 = null;
            for (zu<?> zu2 : this.PH.getChildren()) {
                if (!(zu2 instanceof HE) || !zu2.H(n2, n3)) continue;
                hA2 = (HE)zu2;
            }
            this.a(n2, n3, (HE)hA2);
            if (hA2 != null) {
                hA2.focus();
                this.l(hA2);
            }
            return true;
        }
        return super.p(n2, n3, n4);
    }

    protected void k(zu<?> zu2) {
        this.p(zu2);
    }

    protected zu<?> wQ() {
        return ((Ab)new Ab().bT("resource-pack-menu-footer-container")).d(new zu[]{((AO)new AO(PD).bT("resource-pack-menu-footer-button")).f(new vc(this)), ((AO)new AO(PE).bT("resource-pack-menu-footer-button")).f(new vd(this)), ((AO)new AO(LC.b("Apply", new Object[0])).bT("resource-pack-menu-footer-button")).f(new ve(this)), ((AO)new AO(LC.b("Done", new Object[0])).bT("resource-pack-menu-footer-button")).f(new vf(this))});
    }

    protected zu<?> wS() {
        return new Dz<a>(this.PL, a.values(), new vg(this), new vi(this)).bT("resource-pack-menu-column-header-sort-dropdown");
    }

    protected HE a(File file, String string) {
        return new HE(this, file, this.PF, string);
    }

    protected zu<?> wR() {
        return ((AC)((AC)new AC("resource-pack-menu-background-toggle", gP.vS).bT("resource-pack-menu-background-toggle-btn")).f(new vj(this))).d(new zu[]{new II(LC.b("Toggle Panorama Background", new Object[0]), new String[0])});
    }

    protected HB a(WK wK2) {
        return this.a(wK2, -1, new MutableInt(-1));
    }

    protected HB a(WK wK2, int n2, MutableInt mutableInt) {
        return new HB(this, wK2, n2, mutableInt);
    }

    public LinkedHashSet<HE> xo() {
        return this.PQ;
    }

    static /* synthetic */ LinkedHashSet a(uT uT2) {
        return uT2.PQ;
    }

    static /* synthetic */ void a(uT uT2, File file) {
        uT2.f(file);
    }

    static /* synthetic */ String a(uT uT2, String string) {
        uT2.PS = string;
        return uT2.PS;
    }

    static /* synthetic */ CY b(uT uT2) {
        return uT2.PH;
    }

    static /* synthetic */ void c(uT uT2) {
        uT2.xj();
    }

    static /* synthetic */ Logger access$500() {
        return LOGGER;
    }

    static /* synthetic */ List d(uT uT2) {
        return uT2.PX;
    }

    static /* synthetic */ void a(uT uT2, Da da2, Da da3, CY cY2) {
        uT2.i(da2, da3, cY2);
    }

    static /* synthetic */ void e(uT uT2) {
        uT2.wY();
    }

    static /* synthetic */ Dw f(uT uT2) {
        return uT2.PJ;
    }

    static /* synthetic */ void g(uT uT2) {
        uT2.xi();
    }

    static /* synthetic */ void h(uT uT2) {
        uT2.xe();
    }

    static /* synthetic */ Map i(uT uT2) {
        return uT2.PM;
    }

    static /* synthetic */ void b(uT uT2, String string) {
        uT2.bu(string);
    }

    static /* synthetic */ void j(uT uT2) {
        uT2.wZ();
    }

    static /* synthetic */ void a(uT uT2, int n2, int n3, HE hE2) {
        uT2.a(n2, n3, hE2);
    }

    public static enum a {
        NAME_ASC(LC.cW("A-Z"), new vs(), new vu()),
        NAME_DESC(LC.cW("Z-A"), new vv(), new vw()),
        FAVORITES(LC.cW("Favorites"), new vx(), new vy()),
        LAST_USED_DESC(LC.cW("Newest"), new vz(), new vA()),
        LAST_USED_ASC(LC.cW("Oldest"), new vB(), new vt());

        private final String niceName;
        private final Comparator<OJ> folderComparator;
        private final Comparator<WK> itemComparator;

        private a(String string2, Comparator<OJ> comparator, Comparator<WK> comparator2) {
            this.niceName = string2;
            this.folderComparator = comparator;
            this.itemComparator = comparator2;
        }

        public String getNiceName() {
            return LC.translate(this.niceName, new Object[0]);
        }

        public Comparator<OJ> getFolderComparator() {
            return this.folderComparator;
        }

        public Comparator<WK> getItemComparator() {
            return this.itemComparator;
        }
    }
}

