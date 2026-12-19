/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akx;
import net.badlion.a.aky;
import net.badlion.a.akz;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;

public class p
extends ait {
    private static final aCN baT = new aCN();
    private final transient List<MutableInt> bGF = new ArrayList<MutableInt>();
    private transient List<Pair<String, String>> dH;
    private transient int bGG = 0;
    private transient int bGH = 0;
    private transient int bGI = 0;
    private transient ais skyblockAddons;

    public p() {
        super("DragonTrackerDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_RIGHT, 0.9781f, 0.0972f, 340.0f, 230.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.TICK_EVENT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT && this.isEnabled()) {
            this.aTj();
        } else if (event instanceof fC && this.isEnabled()) {
            boolean bl2 = db.getInstance().fD().isOpen();
            if (this.skyblockAddons == null) {
                this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
            }
            if (this.skyblockAddons.showDragonTrackerNestOnly.isTrue() && asw.getCurrentLocation() != asw.DRAGONS_NEST && !bl2) {
                return;
            }
            if (this.bGG == 0 || this.bGH == 0) {
                this.aTj();
            }
            this.bn(this.bGG, this.bGH);
            int n2 = 3;
            double d2 = 0.0;
            for (Pair<String, String> pair : this.dH) {
                aCN aCN2 = pair.getA().contains("\u00a7") ? baT : this.skyblockAddons.dragonTrackerColor;
                double d3 = this.a(this.go(this.bGI++), 0.0f, (float)n2, pair.getA(), this.skyblockAddons.fancyFont.booleanValue(), aCN2);
                d2 = Math.max(d3, d2);
                aCN2 = pair.getB().contains("\u00a7") ? baT : this.skyblockAddons.dragonTrackerColor;
                this.a(this.go(this.bGI++), (float)((int)d2 + 2), (float)n2, pair.getB(), this.skyblockAddons.fancyFont.booleanValue(), aCN2);
                n2 += 11;
            }
            this.aDZ();
            this.bGI = 0;
        }
        super.onEvent(event);
    }

    private MutableInt go(int n2) {
        if (n2 >= this.bGF.size()) {
            MutableInt mutableInt = new MutableInt(-1);
            this.bGF.add(mutableInt);
            return mutableInt;
        }
        return this.bGF.get(n2);
    }

    private void aTj() {
        int n2;
        if (this.skyblockAddons == null) {
            this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
        }
        List<Pair<String, String>> list = this.dH;
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        boolean bl2 = db.getInstance().fD().isOpen();
        List<aky> list2 = ais.bhH.aIA();
        if (list2.isEmpty() && bl2) {
            list2 = akx.aID();
        }
        boolean bl3 = this.skyblockAddons.dragonTrackerColorByRarity.isTrue();
        arrayList.add(Pair.of(LC.b("Recent Dragons", new Object[0]), ""));
        if (list2.size() > 0) {
            for (aky aky2 : list2) {
                arrayList.add(Pair.of((bl3 ? aky2.getColor() : "") + aky2.getDisplayName(), ""));
            }
        } else {
            arrayList.add(Pair.of((Object)((Object)WY.RED) + LC.b("No recent dragons", new Object[0]), ""));
        }
        arrayList.add(Pair.of("", ""));
        arrayList.add(Pair.of(LC.b("Dragons Since", new Object[0]), ""));
        for (akz akz2 : akz.values()) {
            n2 = ais.bhH.a(akz2);
            String string = n2 == 0 ? LC.b("Never", new Object[0]) : String.valueOf(n2);
            arrayList.add(Pair.of((bl3 ? akz2.getItemRarity().getColorCode() : "") + akz2.getDisplayName() + ": ", string));
        }
        if (bl2) {
            this.bGG = this.ayg();
            this.bGH = this.ayf();
            this.dH = arrayList;
            if (list != null && list.size() != arrayList.size()) {
                this.bGF.clear();
            }
            return;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        n2 = 3;
        for (Pair pair : arrayList) {
            double d4 = this.iJ((String)pair.getA()) + 3.0;
            d2 = Math.max(d4, d2);
            double d5 = this.iJ((String)pair.getB());
            double d6 = d2 + d5;
            d3 = Math.max(d6, d3);
            n2 += 11;
        }
        if (list != null && list.size() != arrayList.size()) {
            this.bGF.clear();
        }
        this.dH = arrayList;
        this.bGG = (int)(d3 * 2.0) + 2;
        this.bGH = n2 * 2 + 2;
    }

    public double iJ(String string) {
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.booleanValue()) {
            float f2 = this.getGraphicModeSettings().js().getValue().floatValue() * 11.0f;
            return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2, string);
        }
        return db.minecraft.UO().cq(string);
    }

    @Override
    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.showDragonTracker.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showDragonTracker.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Dragon Tracker Display", new Object[0]);
    }
}

