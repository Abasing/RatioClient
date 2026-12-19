/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aow;
import net.badlion.a.aoy;
import net.badlion.a.asw;
import net.badlion.a.db;

public abstract class aox {
    private final transient Map<asw.a, aow[]> bEl = new HashMap<asw.a, aow[]>();
    private final transient Map<String, aow> bEm = new HashMap<String, aow>();
    protected transient aCN color = null;
    protected transient boolean bEn = false;
    protected transient List<String> bEo = new ArrayList<String>();
    @aBP
    private final Map<String, b> collectionStatusSave = new HashMap<String, b>();

    public abstract void aRs();

    public abstract boolean shouldRender();

    public void aRu() {
        this.aRs();
        for (aow[] aowArray : this.bEl.values()) {
            for (aow aow2 : aowArray) {
                this.bEm.put(aow2.getIngameName(), aow2);
            }
        }
    }

    public void aRv() {
        this.aRw();
    }

    private void aRw() {
        b b2 = this.collectionStatusSave.get(asw.getProfileName());
        if (b2 == null) {
            return;
        }
        for (aow[] aowArray : this.bEl.values()) {
            for (aow aow2 : aowArray) {
                aow.a a2 = b2.io(aow2.getApiName());
                if (a2 == null) continue;
                aow2.a(a2);
            }
        }
    }

    private void aRx() {
        b b2 = this.collectionStatusSave.get(asw.getProfileName());
        if (b2 == null) {
            b2 = new b(null);
            this.collectionStatusSave.put(asw.getProfileName(), b2);
        }
        b2.clear();
        for (aow[] aowArray : this.bEl.values()) {
            for (aow aow2 : aowArray) {
                b2.a(aow2.getApiName(), aow2.aRt());
            }
        }
    }

    public void cZ(float f2) {
        if (!asw.isInTheRift() || !this.shouldRender()) {
            return;
        }
        asw.a a2 = asw.getCurrentRiftArea();
        if (a2 == null) {
            return;
        }
        aow[] aowArray = this.bEl.get((Object)a2);
        if (aowArray == null) {
            return;
        }
        for (aow aow2 : aowArray) {
            aow2.a(f2, this.color);
        }
    }

    public void in(String string) {
        if (this.bEo.contains(string)) {
            aow aow2 = this.t(this.bEl.values());
            if (aow2 == null) {
                return;
            }
            aow2.a(aow.a.COLLECTED);
            this.aRx();
        }
    }

    public void KO() {
        Object object;
        if (!asw.isInTheRift() || db.minecraft.UP() == null || db.minecraft.UP().Zb() == null || !(db.minecraft.UP().Zb() instanceof UZ)) {
            return;
        }
        List<a> list = this.aRy();
        List<asw.a> list2 = this.fI(this.bEn);
        boolean bl2 = false;
        List<asw.a> list3 = this.aRz();
        for (asw.a object2 : list3) {
            if (!this.bEl.containsKey((Object)object2)) continue;
            for (aow aow2 : this.bEl.get((Object)object2)) {
                aow2.a(aow.a.UNKNOWN);
                bl2 = true;
            }
        }
        for (a a2 : list) {
            object = this.bEm.get(a2.getName());
            if (object == null) continue;
            ((aow)object).a(a2.isCompleted() ? aow.a.COLLECTED : aow.a.NOT_COLLECTED);
            bl2 = true;
        }
        for (asw.a a3 : list2) {
            if (!this.bEl.containsKey((Object)a3)) continue;
            for (aow aow3 : this.bEl.get((Object)a3)) {
                aow3.a(aow.a.COLLECTED);
                bl2 = true;
            }
        }
        for (asw.a a4 : list3) {
            object = this.bEl.get((Object)a4);
            if (object == null) continue;
            for (Object object2 : object) {
                if (((aow)object2).aRt() != aow.a.UNKNOWN) continue;
                ((aow)object2).a(aow.a.COLLECTED);
                bl2 = true;
            }
        }
        if (bl2) {
            this.aRx();
        }
    }

    private aow t(Collection<aow[]> collection) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return null;
        }
        double d2 = uP2.lO();
        double d3 = uP2.lP();
        double d4 = uP2.lQ();
        double d5 = Double.POSITIVE_INFINITY;
        aow aow2 = null;
        for (aow[] aowArray : collection) {
            for (aow aow3 : aowArray) {
                double d6 = aow3.R(d2, d3, d4);
                if (!(d6 < d5)) continue;
                d5 = d6;
                aow2 = aow3;
            }
        }
        return aow2;
    }

    private List<a> aRy() {
        ArrayList<a> arrayList;
        block5: {
            arrayList = new ArrayList<a>();
            UZ uZ2 = (UZ)db.minecraft.UP().Zb();
            if (uZ2.ZQ() == null) break block5;
            String string = WY.getTextWithoutFormattingCodes(uZ2.ZQ());
            if (string.equals("Rift Guide")) {
                for (Vg vg2 : uZ2.getContents()) {
                    List<String> list;
                    if (vg2.isEmpty() || (list = vg2.dB(false)).size() < 10) continue;
                    for (String string2 : list) {
                        this.a(arrayList, string2);
                    }
                }
            } else {
                for (Vg vg3 : uZ2.getContents()) {
                    if (vg3.isEmpty()) continue;
                    String string3 = vg3.getDisplayName();
                    this.a(arrayList, string3);
                }
            }
        }
        return arrayList;
    }

    private void a(List<a> list, String string) {
        if ((string = WY.getTextWithoutFormattingCodes(string).trim()).startsWith("\u2714")) {
            if (!(string = string.replace("\u2714", "").trim()).startsWith("Enigma: ") && !string.startsWith("Montezuma")) {
                return;
            }
            list.add(new a(true, string));
            return;
        }
        if (string.startsWith("\u21e8")) {
            string = string.replace("\u21e8", "").trim();
        }
        if (!string.startsWith("Enigma: ") && !string.startsWith("Montezuma")) {
            return;
        }
        list.add(new a(false, string));
    }

    private List<asw.a> fI(boolean bl2) {
        String string;
        ArrayList<asw.a> arrayList = new ArrayList<asw.a>();
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        if (uZ2.ZQ() != null && (string = WY.getTextWithoutFormattingCodes(uZ2.ZQ())).equals("Rift Guide")) {
            for (Vg vg2 : uZ2.getContents()) {
                List<String> list;
                if (vg2.isEmpty() || (list = vg2.dB(false)).size() < 10) continue;
                block1: for (String string2 : list) {
                    String string3 = WY.getTextWithoutFormattingCodes(string2);
                    if (!string3.equals("IT'S ALL DONE!") && (!bl2 || !string3.equals("Enigma Souls: 8/8"))) continue;
                    String string4 = WY.getTextWithoutFormattingCodes(vg2.getDisplayName());
                    for (asw.a a2 : asw.a.values()) {
                        if (!string4.startsWith(a2.getIngameName())) continue;
                        arrayList.add(a2);
                        continue block1;
                    }
                }
            }
        }
        return arrayList;
    }

    private List<asw.a> aRz() {
        String string;
        ArrayList<asw.a> arrayList = new ArrayList<asw.a>();
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        if (uZ2.ZQ() != null && (string = WY.getTextWithoutFormattingCodes(uZ2.ZQ())).equals("Rift Guide")) {
            block0: for (Vg vg2 : uZ2.getContents()) {
                List<String> list;
                if (vg2.isEmpty() || (list = vg2.dB(false)).size() < 10) continue;
                for (String string2 : list) {
                    String string3 = WY.getTextWithoutFormattingCodes(string2);
                    if (!string3.startsWith("\u2714")) continue;
                    String string4 = WY.getTextWithoutFormattingCodes(vg2.getDisplayName());
                    for (asw.a a2 : asw.a.values()) {
                        if (!string4.startsWith(a2.getIngameName())) continue;
                        arrayList.add(a2);
                        continue block0;
                    }
                }
            }
        }
        return arrayList;
    }

    protected void a(asw.a a2, aow ... aowArray) {
        this.bEl.put(a2, aowArray);
    }

    private static class b {
        @aBP
        private final Map<String, aow.a> waypointStatus = new HashMap<String, aow.a>();

        private b() {
        }

        public aow.a io(String string) {
            return this.waypointStatus.get(string);
        }

        public void a(String string, aow.a a2) {
            this.waypointStatus.put(string, a2);
        }

        public void clear() {
            this.waypointStatus.clear();
        }

        /* synthetic */ b(aoy aoy2) {
            this();
        }
    }

    private static class a {
        private final boolean btx;
        private final String name;

        public a(boolean bl2, String string) {
            this.btx = bl2;
            this.name = string;
        }

        public boolean isCompleted() {
            return this.btx;
        }

        public String getName() {
            return this.name;
        }
    }
}

