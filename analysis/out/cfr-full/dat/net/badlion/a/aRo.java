/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.KD;
import net.badlion.a.KE;
import net.badlion.a.KF;
import net.badlion.a.KG;
import net.badlion.a.KI;
import net.badlion.a.KJ;
import net.badlion.a.Ky;
import net.badlion.a.LC;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.aRe;
import net.badlion.a.aRg;
import net.badlion.a.aRh;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fK;
import net.badlion.a.fT;
import net.badlion.a.fd;
import net.badlion.a.fe;
import net.badlion.a.gI;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.bv;

public class aro
extends ait {
    private static final aCN bSB = new aCN(1.0f, 0.0f, 0.0f, 1.0f);
    private static final aCN bSC = new aCN(Integer.MIN_VALUE);
    private static final aRe bSD = new aRe().id(true).ie(false);
    private final transient List<a> bSE = new ArrayList<a>();
    private final transient List<a> bSF = new ArrayList<a>();
    private final transient KG bSG;
    private final transient KJ bSH;
    private final transient KJ bSI = new KJ().c(WY.GRAY);
    private final transient KJ bSJ = new KJ().c(WY.GOLD);
    private final transient Ky bHD;
    private transient a bSK = null;
    private transient boolean aql;
    private transient boolean bSL = false;

    public aro() {
        super("Chest Worth", "", true, new Yv[0]);
        this.bSH = new KJ("[Price Descending]").c(WY.AQUA);
        this.bSG = new KG(true);
        this.bHD = new KG(true).b(new KG().b(new KJ("Estimated Chest Value ")).b(this.bSI).b(new KJ(": ").c(WY.GRAY)).b(this.bSJ)).b(new KG().b(new KJ("Sorted By: ")).b(new KE(this.bSH).cI("Click to edit!").h(() -> {
            this.bSL = !this.bSL;
            this.aql = true;
            this.bSH.cL(this.bSL ? "[Price Ascending]" : "[Price Descending]");
        }))).b(this.bSG);
        this.setShowInModslist(false);
        this.h(new d(l.MIDDLE_LEFT, 0.1f, 0.5f, 2.0f));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_SET_SLOT);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
        this.bSE.clear();
        this.bSE.addAll(this.aZe());
    }

    private List<a> aZe() {
        aRh aRh2 = new aRh(null, false, bSD);
        aRh2.ceJ = 1000000.0;
        return Lists.newArrayList((Object[])new a[]{new a(db.minecraft.UW().b(Vl.IRON_SWORD), aRh2, 0), new a(db.minecraft.UW().b(Vl.ENDER_PEARL), aRh2, 0), new a(db.minecraft.UW().b(Vl.ENDER_PEARL), aRh2, 0), new a(db.minecraft.UW().b(Vl.ENDER_PEARL), aRh2, 0), new a(db.minecraft.UW().b(Vl.ENDER_PEARL), aRh2, 0)});
    }

    @Override
    public void onEvent(Event event) {
        boolean bl2 = db.getInstance().fD().isOpen();
        if (event instanceof fC && bl2) {
            this.a(this.bHD, false);
        }
        if (event instanceof fe && !this.bSF.isEmpty()) {
            this.a(this.bHD, true);
            KE.Lf();
        }
        if (event instanceof fK || event instanceof fd) {
            this.aql = true;
        }
        if (event instanceof fT) {
            this.KO();
        }
        super.onEvent(event);
    }

    private void KO() {
        boolean bl2 = db.getInstance().fD().isOpen();
        if (bl2) {
            this.aql = true;
            this.bSG.Lh();
            this.bSE.forEach(a2 -> this.bSG.b(a2.aZg()));
            this.bSI.cL("(" + this.bSE.size() + " items)");
            double d2 = this.bSE.stream().mapToDouble(a::aZh).sum();
            this.bSJ.cL(bv.ax(d2));
            return;
        }
        if (db.minecraft.UP() == null || !(db.minecraft.UP().Zb() instanceof UZ)) {
            this.bSK = null;
            this.aql = true;
            this.bSF.clear();
            return;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        b b2 = db.getInstance().getActiveModProfile().getSkyblockAddons().enableChestWorthWhere;
        if (b2 == b.CHESTS && uZ2.ZQ() != null && !WY.getTextWithoutFormattingCodes(uZ2.ZQ()).equals("Chest") && !WY.getTextWithoutFormattingCodes(uZ2.ZQ()).equals("Large Chest")) {
            this.bSK = null;
            this.aql = true;
            this.bSF.clear();
            return;
        }
        if (b2 == b.WHITELIST && uZ2.ZQ() != null && !this.jR(WY.getTextWithoutFormattingCodes(uZ2.ZQ()))) {
            this.bSK = null;
            this.aql = true;
            this.bSF.clear();
            return;
        }
        if (!this.aql) {
            return;
        }
        this.aql = false;
        this.bSF.clear();
        block0: for (int i2 = 0; i2 < uZ2.ZR(); ++i2) {
            aRh aRh2;
            Vg vg2 = uZ2.cJ(i2);
            if (vg2.isEmpty() || (aRh2 = ais.bgX.a(vg2.aaN(), bSD)) == null) continue;
            for (a a3 : this.bSF) {
                if (!a3.a(vg2, aRh2)) continue;
                a3.a(vg2, i2);
                continue block0;
            }
            this.bSF.add(new a(vg2, aRh2, i2));
        }
        this.bSF.sort(Comparator.comparingDouble(a::aZh));
        if (!this.bSL) {
            Collections.reverse(this.bSF);
        }
        this.bSG.Lh();
        this.bSF.stream().limit(15L).forEach(a2 -> this.bSG.b(a2.aZg()));
        if (this.bSF.size() > 15) {
            this.bSI.cL("(15/" + this.bSF.size() + " items)");
        } else {
            this.bSI.cL("(" + this.bSF.size() + " items)");
        }
        double d3 = this.bSF.stream().mapToDouble(a::aZh).sum();
        this.bSJ.cL(bv.ax(d3));
    }

    private boolean jR(String string) {
        return string.equals("Chest") || string.equals("Large Chest") || string.contains("(Slot #") || string.startsWith("Ender Chest") || string.equals("Manage Auctions") || string.startsWith("Pets") || string.startsWith("Wardrobe") || string.startsWith("Accessory Bag") && !string.equals("Accessory Bag Thaumaturgy") || string.equals("Fishing Bag") || string.equals("Quiver") || string.equals("Sack of Sacks") || string.equals("Potion Bag") || string.equals("Salvage Items") || string.equals("View Stash") || string.equals("Your Equipment and Stats");
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableChestWorth.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableChestWorth.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Chest Value", new Object[0]);
    }

    public void a(int n2, float f2, float f3, Vg vg2) {
        if (this.bSK != null) {
            if (this.bSK.gH(n2)) {
                gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, bSB);
            } else {
                gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, bSC);
            }
        }
    }

    public static enum b {
        CHESTS(LC.cW("Chests Only")),
        WHITELIST(LC.cW("Whitelisted Guis Only")),
        EVERYWHERE(LC.cW("Everywhere"));

        private final String where;

        private b(String string2) {
            this.where = string2;
        }

        public String getText() {
            return LC.translate(this.where, new Object[0]);
        }
    }

    private class a {
        private final Set<Integer> bSM = new HashSet<Integer>();
        private final KF bSN = new KF();
        private final KJ bSO = new KJ();
        private final KD bSP = new KD(new KI(new KG(KG.a.CENTER).b(new KJ(" - ").c(WY.GRAY)).b(this.bSN).b(this.bSO))).z(new aCN(0));
        private final KE bSQ = new KE(this.bSP).j(() -> {
            this.bSP.z(new aCN(-2130706433));
            aro.this.bSK = this;
        }).k(() -> {
            if (aro.this.bSK == this) {
                aro.this.bSK = null;
            }
            this.bSP.z(new aCN(0));
        });
        private final Vg item;
        private final aRh bSR;
        private int count;

        public a(Vg vg2, aRh aRh2, int n2) {
            this.count = vg2.getStackSize();
            this.item = vg2;
            this.bSR = aRh2;
            this.bSN.d(vg2);
            this.bSO.cL(this.getText());
            this.bSQ.cI(this.aZf());
            this.bSM.add(n2);
        }

        private String getText() {
            return " " + this.item.getDisplayName() + (Object)((Object)WY.GRAY) + " x" + this.count + ": " + (Object)((Object)WY.GOLD) + bv.ax(this.aZh());
        }

        private String aZf() {
            StringBuilder stringBuilder = new StringBuilder();
            ArrayList<aRg> arrayList = new ArrayList<aRg>(this.bSR.cZe.keySet());
            EnumMap<aRg, Double> enumMap = new EnumMap<aRg, Double>(aRg.class);
            for (aRg aRg4 : arrayList) {
                double d2 = 0.0;
                for (aRh.a a4 : this.bSR.cZe.get((Object)aRg4)) {
                    d2 += a4.cZh;
                }
                enumMap.put(aRg4, d2);
            }
            arrayList.sort((aRg2, aRg3) -> {
                double d2 = (Double)enumMap.get(aRg2);
                double d3 = (Double)enumMap.get(aRg3);
                return Double.compare(d3, d2);
            });
            for (aRg aRg4 : arrayList) {
                stringBuilder.append("\n");
                stringBuilder.append((Object)WY.LIGHT_PURPLE);
                stringBuilder.append(asA.kg(aRg4.name()));
                stringBuilder.append((Object)WY.GRAY);
                stringBuilder.append(": $");
                stringBuilder.append((Object)WY.GOLD);
                stringBuilder.append(String.format(Locale.ROOT, "%,.0f", enumMap.get((Object)aRg4)));
                List<aRh.a> list = this.bSR.cZe.get((Object)aRg4);
                list.sort((a2, a3) -> Double.compare(a3.cZh, a2.cZh));
                double d3 = 0.0;
                int n2 = 0;
                for (aRh.a a5 : list) {
                    if (n2++ >= 3) {
                        d3 += a5.cZh;
                        continue;
                    }
                    stringBuilder.append("\n");
                    stringBuilder.append((Object)WY.GRAY);
                    stringBuilder.append(" - ");
                    stringBuilder.append((Object)WY.WHITE);
                    stringBuilder.append(asA.kg(a5.cZg));
                    stringBuilder.append((Object)WY.GRAY);
                    if (a5.count != 1) {
                        stringBuilder.append(" x");
                        stringBuilder.append(a5.count);
                    }
                    stringBuilder.append(": $");
                    stringBuilder.append((Object)WY.GOLD);
                    stringBuilder.append(String.format(Locale.ROOT, "%,.0f", a5.cZh));
                }
                if (!(d3 >= 1.0)) continue;
                stringBuilder.append("\n");
                stringBuilder.append((Object)WY.GRAY);
                stringBuilder.append(" - ");
                stringBuilder.append("... (other): $");
                stringBuilder.append((Object)WY.GOLD);
                stringBuilder.append(String.format(Locale.ROOT, "%,.0f", d3));
            }
            return stringBuilder.toString().trim();
        }

        public boolean a(Vg vg2, aRh aRh2) {
            return this.item.l(vg2) && this.bSR.equals(aRh2);
        }

        public void a(Vg vg2, int n2) {
            this.bSM.add(n2);
            this.count += vg2.getStackSize();
            this.bSO.cL(this.getText());
            this.bSQ.cI(this.aZf());
        }

        public Ky aZg() {
            return this.bSQ;
        }

        public boolean gH(int n2) {
            return this.bSM.contains(n2);
        }

        public double aZh() {
            return (double)this.count * this.bSR.ceJ;
        }
    }
}

