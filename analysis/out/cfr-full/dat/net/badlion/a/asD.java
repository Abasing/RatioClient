/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akB;
import net.badlion.a.akC;
import net.badlion.a.akG;
import net.badlion.a.ase;
import net.badlion.a.asf;
import net.badlion.a.ast;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fK;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class asd
extends ait {
    private static final aCN bIq = new aCN(-1);
    private final transient MutableInt[] bHL = new MutableInt[20];
    private final transient auh bFM = new auh(this);
    private final transient cx bLI = new ase(this);
    private transient int bGI = 0;
    private transient int bGG;
    private transient int bGH;
    private transient asf bVZ;
    @aBP
    private final MutableBoolean showDungeonStats = new MutableBoolean(false);
    @aBP
    private final MutableBoolean showSeparateBox = new MutableBoolean(false);

    public asd() {
        super("Floor Stats Display", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.5f, 0.5f, 375.0f, 205.0f, 1920, 1080));
        for (int i2 = 0; i2 < this.bHL.length; ++i2) {
            this.bHL[i2] = new MutableInt(-1);
        }
    }

    @Override
    public boolean isEnabled() {
        if (this.bVZ == null) {
            this.bVZ = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCY();
        }
        return this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.showDungeonStats.isTrue() && this.showSeparateBox.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        if (this.showSeparateBox.booleanValue()) {
            this.showDungeonStats.setValue(false);
            super.setDisabled();
        }
    }

    @Override
    public String aDP() {
        return LC.b("Stats Showcase - Separate Dungeon Stats", new Object[0]);
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.SERVER_SET_SLOT);
    }

    @Override
    public void reset() {
        super.reset();
        this.graphicModeSettings.jh().setEnabled(false);
        this.graphicModeSettings.jg().setEnabled(false);
        this.showDungeonStats.setValue(false);
        this.showSeparateBox.setValue(false);
    }

    @Override
    public void onEvent(Event event) {
        if (asw.isInDungeon() && event instanceof fK) {
            akB akB2 = ais.bhD.aJe();
            if (akB2 == null) {
                return;
            }
            Wr wr2 = db.minecraft.US();
            if (wr2 != null && !wr2.afU()) {
                return;
            }
            fK fK2 = (fK)event;
            Vg vg2 = fK2.lA();
            Vg vg3 = fK2.lB();
            if (vg2.isEmpty() && !vg3.isEmpty() || !vg2.isEmpty() && !vg3.isEmpty() && vg3.getStackSize() > vg2.getStackSize()) {
                Optional<VN> optional = vg3.aaO();
                if (!optional.isPresent()) {
                    return;
                }
                VN vN2 = optional.get();
                String string = vN2.getString("id");
                for (ast ast2 : akB2.getDrops()) {
                    if (!ast2.getSkyblockID().equals(string) || asd.a(vN2, string, ast2)) continue;
                    asf.aRT().aRO().a(akB2).b(ast2);
                    if (!asf.bas()) break;
                    asf.aRT().fJ(true).a(akB2).b(ast2);
                    break;
                }
            }
        }
        super.onEvent(event);
    }

    private static boolean a(VN vN2, String string, ast ast2) {
        if (ast2.getExtraId() != null) {
            switch (string) {
                case "RUNE": {
                    VN vN3 = vN2.en("runes");
                    Set<String> set = vN3.ady();
                    if (!set.isEmpty() && ast2.getExtraId().equals(set.iterator().next())) break;
                    return true;
                }
                case "ENCHANTED_BOOK": {
                    Set<String> set;
                    VN vN4 = vN2.en("enchantments");
                    if (vN4 == null || (set = vN4.ady()).size() != 1) break;
                    String string2 = set.iterator().next();
                    if ((string2 = string2 + ";" + vN4.ek(string2)).equals(ast2.getExtraId())) break;
                    return true;
                }
                case "POTION": {
                    VN vN5;
                    String string3;
                    VO vO2 = vN2.n("effects", 10);
                    if (vO2 == null || vO2.adA() != 1 || (string3 = (vN5 = vO2.cY(0)).getString("effect") + ";" + vN5.ek("level")).equals(ast2.getExtraId())) break;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    protected void eF(boolean bl2) {
        if (ais.bhA.getProfileName() == null || this.showSeparateBox.isFalse()) {
            return;
        }
        if (this.graphicModeSettings.jp().isFalse()) {
            this.graphicModeSettings.jp().setValue(true);
        }
        asf.a a2 = this.bVZ.bal();
        boolean bl3 = db.getInstance().fD().isOpen();
        if (bl3) {
            a2 = asf.a.FLOOR_I;
        }
        if (a2 == null || !a2.name().startsWith("FLOOR")) {
            return;
        }
        List<Pair<String, String>> list = this.gc(bl3);
        int n2 = 3;
        int n3 = 3;
        double d2 = 0.0;
        double d3 = 0.0;
        boolean bl4 = db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
        this.bn(this.bGG, this.bGH);
        for (Pair<String, String> pair : list) {
            String string = pair.getA();
            String string2 = pair.getB();
            int n4 = this.bGI++;
            double d4 = this.a(this.bHL[n4], (float)n2, (float)n3, string, bl4, bIq);
            if (d4 > d2) {
                d2 = d4;
            }
            if (!string2.isEmpty()) {
                int n5 = this.bGI++;
                double d5 = this.a(this.bHL[n5], (float)((double)n2 + d2), (float)n3, string2, bl4, bIq);
                if (d5 > d3) {
                    d3 = d5;
                }
            }
            n3 += 10;
        }
        double d6 = (double)n2 + d2 + d3 + 5.0;
        int n6 = n3 * 2 + 10;
        int n7 = (int)(d6 * 2.0);
        if (this.graphicModeSettings.jg().isEnabled()) {
            this.bFM.c(0.0f, 0.0f, n7, n6, this.graphicModeSettings.jg());
        }
        if (this.bGG == 0 && this.bGH == 0) {
            this.bGG = n7;
            this.bGH = n6;
            this.bLI.update("init");
        } else if (n7 != this.bGG || n6 != this.bGH) {
            this.bGG = n7;
            this.bGH = n6;
            this.bLI.update(null);
        }
        this.bGI = 0;
        this.aDZ();
    }

    public List<Pair<String, String>> gc(boolean bl2) {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<Pair<String, String>>();
        boolean bl3 = this.bVZ.baq().booleanValue();
        akG akG2 = asf.aRT().fJ(bl3);
        boolean bl4 = ais.bhD.aJe() != null;
        akC akC2 = ais.bhD;
        this.a(arrayList, "\u00a7c\u00a7l" + (bl4 ? LC.b("Dungeon Stats", new Object[0]) : LC.b("Your Dungeon Stats", new Object[0])), "");
        if (bl4) {
            this.a(arrayList, (Object)((Object)WY.GRAY) + LC.b("Wither Doors Opened", new Object[0]) + ": ", "\u00a77" + (bl2 ? "Preview" : Integer.valueOf(akC2.aJn())));
            this.a(arrayList, (Object)((Object)WY.GOLD) + LC.b("Time Elapsed", new Object[0]) + ": ", "\u00a76" + (bl2 ? "Preview" : asf.formatTime(akC2.aJl())));
            this.a(arrayList, (Object)((Object)WY.DARK_RED) + LC.b("Blood Room Opened", new Object[0]) + ": ", "\u00a74" + (bl2 ? "Preview" : (akC2.aJf() <= 0L ? LC.b("No", new Object[0]) : asf.formatTime(akC2.aJf() - akC2.aJs()))));
            String string = bl2 ? "Preview" : (akC2.aJf() <= 0L ? LC.b("No", new Object[0]) : asf.formatTime(akC2.aJg() - akC2.aJf()));
            this.a(arrayList, (Object)((Object)WY.DARK_RED) + LC.b("Blood Room Cleared", new Object[0]) + ": ", "\u00a74" + string);
            if (akC2.aJe() != null && akC2.aJe() != akB.FLOOR_0) {
                String string2 = bl2 ? "Preview" : (akC2.aJh() == -1L || akC2.aJj() == -1L ? LC.b("No", new Object[0]) : asf.formatTime(akC2.aJj() - akC2.aJh()));
                this.a(arrayList, (Object)((Object)WY.DARK_RED) + LC.b("Boss Clear Time", new Object[0]) + ": ", "\u00a74" + string2);
            }
        } else {
            this.a(arrayList, (Object)((Object)WY.GRAY) + LC.b("Wither Doors Opened", new Object[0]) + ": ", "\u00a77" + (bl2 ? "Preview" : Integer.valueOf(akG2.aJn())));
            this.a(arrayList, (Object)((Object)WY.DARK_RED) + LC.b("Blood Rooms Opened", new Object[0]) + ": ", "\u00a74" + (bl2 ? "Preview" : Integer.valueOf(akG2.aJH())));
        }
        this.a(arrayList, (Object)((Object)WY.RED) + LC.b("Puzzle Fails", new Object[0]) + ": ", "\u00a7c" + (bl2 ? "Preview" : Integer.valueOf(bl4 ? akC2.aJo() : akG2.aJo())));
        this.a(arrayList, (Object)((Object)WY.RED) + LC.b("Deaths", new Object[0]) + ": ", "\u00a7c" + (bl2 ? "Preview" : Integer.valueOf(bl4 ? akC2.aIJ() : akG2.aJJ())));
        return arrayList;
    }

    private void a(List<Pair<String, String>> list, String string, String string2) {
        list.add(Pair.of(string, string2));
    }

    public MutableBoolean bai() {
        return this.showDungeonStats;
    }

    public MutableBoolean baj() {
        return this.showSeparateBox;
    }

    static /* synthetic */ int a(asd asd2) {
        return asd2.bGG;
    }

    static /* synthetic */ int b(asd asd2) {
        return asd2.bGH;
    }

    static /* synthetic */ f c(asd asd2) {
        return asd2.defaultBox;
    }

    static /* synthetic */ f d(asd asd2) {
        return asd2.defaultBox;
    }
}

