/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.ais;
import net.badlion.a.alB;
import net.badlion.a.alE;
import net.badlion.a.alH;
import net.badlion.a.alw;
import net.badlion.a.amb;
import net.badlion.a.ame;
import net.badlion.a.amf;
import net.badlion.a.amg;
import net.badlion.a.amh;
import net.badlion.a.ami;
import net.badlion.a.aml;
import net.badlion.a.amn;
import net.badlion.a.amr;
import net.badlion.a.ams;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class amd {
    private final ame bwP = new ame(this);
    private final amf bwQ = new amf(this);
    private final List<int[]> bwR = new ArrayList<int[]>();
    private final ami bwS;
    private Map<String, List<amb>> bwT = new HashMap<String, List<amb>>();
    private Map<String, List<amb>> bwU = new HashMap<String, List<amb>>();
    @Nullable
    private amh bwV = null;
    private amg bwW = amg.bxj;
    public ams bwX = new ams();
    private boolean bwY = false;
    private amb bwZ = null;
    private long bxa;

    public amd() {
        this.bwS = new ami();
        db.jp.l(() -> {
            this.bwT = this.bwS.aNa();
            this.bwU = this.bwS.aMY();
        });
    }

    public void aMu() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        ams ams2 = new ams();
        for (Vg vg2 : uP2.YF().getContents()) {
            Optional<VN> optional;
            String string = asA.ad(vg2);
            if (string == null) continue;
            if (!bl2 && (string.equals("ASPECT_OF_THE_END") || string.equals("ASPECT_OF_THE_VOID") || string.equals("NECRONS_BLADE") || string.equals("HYPERION") || string.equals("ASTRAEA") || string.equals("VALKYRIE") || string.equals("SCYLLA"))) {
                bl2 = true;
            }
            if ((optional = vg2.aaO()).isPresent() && !bl3 && optional.get().ek("ethermerge") == 1) {
                bl3 = true;
            }
            ams2.O(vg2);
        }
        boolean bl4 = db.getInstance().getActiveModProfile().getSkyblockAddons().secretRoutesAllowPearling.isTrue();
        this.bwW = new amg(bl2, bl3, bl4);
        this.bwX = ams2;
    }

    public Stream<amb> aMv() {
        if (!this.aMw()) {
            return Stream.empty();
        }
        List list = this.aMx().filter(amb2 -> !amb2.aMo().hidden).filter(amb2 -> amb2.a(this.bwW)).filter(amb2 -> this.bwX.h((amb)amb2)).collect(Collectors.toList());
        amg amg2 = list.stream().map(amb::aMl).reduce(amg.bxj, amg::a);
        List list2 = list.stream().filter(amb2 -> amb2.aMl().equals(amg2)).collect(Collectors.toList());
        return list.stream().filter(amb2 -> amb2.aMl().d(amg2)).filter(amb2 -> amb2.aMl().equals(amg2) || !list2.stream().anyMatch(amb3 -> {
            int[] nArray;
            if (amb3.aMf() == null || amb3.aMf().aMU().isEmpty() || amb2.aMf() == null || amb2.aMf().aMU().isEmpty()) {
                return false;
            }
            int[] nArray2 = amb3.aMf().aMU().get(0);
            return Math.pow(nArray2[0] - (nArray = amb2.aMf().aMU().get(0))[0], 2.0) + Math.pow(nArray2[1] - nArray[1], 2.0) + Math.pow(nArray2[2] - nArray[2], 2.0) < 225.0;
        }));
    }

    private boolean aMw() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        Optional<alH> optional = this.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return false;
        }
        if (!ais2.dungeonRoutesRoomWhitelist.isEmpty() && !ais2.dungeonRoutesRoomWhitelist.contains(optional.get().aLM())) {
            return false;
        }
        return ais2.dungeonRoutesRoomBlacklist.isEmpty() || !ais2.dungeonRoutesRoomBlacklist.contains(optional.get().aLM());
    }

    public Stream<amb> aMx() {
        return this.fv(false);
    }

    public Stream<amb> fv(boolean bl2) {
        Optional<alH> optional = this.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return Stream.empty();
        }
        List<amb> list = this.bwT.get(optional.get().aLM());
        if (list != null && bl2) {
            List<amb> list2 = this.bwU.get(optional.get().aLM());
            if (list2 != null) {
                list = new ArrayList<amb>(list);
                list.addAll(list2);
            }
        } else if ((list == null || list.isEmpty()) && this.aMH()) {
            list = this.bwU.get(optional.get().aLM());
        }
        if (list == null) {
            return Stream.empty();
        }
        return list.stream();
    }

    public Stream<amb> aMy() {
        Optional<alH> optional = this.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return Stream.empty();
        }
        List<amb> list = this.bwT.get(optional.get().aLM());
        if (list == null) {
            return Stream.empty();
        }
        return list.stream();
    }

    public Stream<amh> aMz() {
        Optional<amh> optional;
        List<amr> list;
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.secretRoutesEnabled.isFalse()) {
            return Stream.empty();
        }
        if (this.bwY) {
            return this.aMx().map(amb::aMf);
        }
        if (this.aMB().aMO().isPresent()) {
            return Stream.of(this.aMB().aMO().get().aMe());
        }
        if (this.bwV == null) {
            if (this.aMF().map(alH::aLG).orElse(null) == alE.COMPLETED) {
                return Stream.empty();
            }
            return this.aMv().map(amb::aMf);
        }
        if (this.bwV == this.bwV.aMW().aMe() && (list = this.bwV.aMW().aMo().aNb()) != null && (optional = this.ah(list)).isPresent()) {
            return Stream.of(this.bwV, optional.get());
        }
        return Stream.of(this.bwV);
    }

    public Optional<amh> ah(List<amr> list) {
        return list.stream().map(amr2 -> amr2.a(this)).filter(Optional::isPresent).map(Optional::get).filter(amh2 -> amh2.aMW().a(this.bwW)).filter(amh2 -> this.bwX.a(amh2.aMW(), (amh)amh2)).findFirst();
    }

    public boolean aMA() {
        return this.bwY;
    }

    public ame aMB() {
        return this.bwP;
    }

    public amf aMC() {
        return this.bwQ;
    }

    public void a(amb amb2, String string2, String string3) {
        amb2.setName(string3);
        List list = this.bwT.computeIfAbsent(string2, string -> new ArrayList());
        if (!list.contains(amb2)) {
            list.add(amb2);
        }
        this.bwV = null;
        amn amn2 = new amn(amb2);
        String string4 = db.iR.toJson((Object)amn2);
        File file = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator);
        file.mkdirs();
        File file2 = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + string3 + ".blcroute");
        int n2 = 1;
        while (!file2.createNewFile()) {
            amb2.setName(string3 + "-(" + ++n2 + ")");
            file2 = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + string3 + "-(" + n2 + ").blcroute");
        }
        FileWriter fileWriter = new FileWriter(file2);
        fileWriter.write(string4);
        fileWriter.close();
    }

    public List<int[]> aMD() {
        return this.bwR;
    }

    public void m(int[] nArray) {
        this.a(nArray, false);
    }

    public void a(int[] nArray, boolean bl2) {
        if (this.aMB().aMP()) {
            return;
        }
        amh amh2 = null;
        do {
            amh2 = this.bwV;
            this.b(nArray, bl2);
        } while (this.bwV != amh2);
    }

    private void b(int[] nArray, boolean bl2) {
        this.bwR.add(nArray);
        Optional<alH> optional = this.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            return;
        }
        int[] nArray2 = optional.get().i(nArray);
        if (this.bwV == null) {
            this.aMv().forEach(amb2 -> {
                List<Pair<aml, int[]>> list = amb2.aMf().aMV();
                if (amb2.aMh().size() > 1 && !list.isEmpty()) {
                    for (Pair<aml, int[]> pair : list) {
                        int[] nArray2 = pair.getB();
                        if (nArray2[0] != nArray2[0] || nArray2[1] != nArray2[1] || nArray2[2] != nArray2[2]) continue;
                        boolean bl2 = list.indexOf(pair) == list.size() - 1;
                        this.bwV = amb2.aMh().get(bl2 ? 1 : 0);
                        break;
                    }
                }
            });
        } else {
            Optional<amh> optional2;
            List<Object> list;
            amh amh2 = this.bwV;
            if (amh2 == amh2.aMW().aMe() && (list = amh2.aMW().aMo().aNb()) != null && (optional2 = this.ah(list)).isPresent()) {
                amh2 = optional2.get();
            }
            list = amh2.aMV();
            int n2 = amh2.getIndex();
            if (n2 < amh2.aMW().aMh().size() - 1 && !list.isEmpty()) {
                int[] nArray3 = (int[])((Pair)list.get(list.size() - 1)).getB();
                if (nArray3[0] == nArray2[0] && nArray3[1] == nArray2[1] && nArray3[2] == nArray2[2]) {
                    this.bwV = amh2.aMW().aMh().get(n2 + 1);
                    this.bxa = System.currentTimeMillis();
                } else if (bl2) {
                    int[] nArray4 = optional.get().h(nArray3);
                    boolean bl3 = false;
                    for (int[] nArray5 : this.aMD()) {
                        if (nArray4[0] != nArray5[0] || nArray4[1] != nArray5[1] || nArray4[2] != nArray5[2]) continue;
                        bl3 = true;
                        break;
                    }
                    UP uP2 = db.minecraft.UP();
                    if (bl3 && uP2 != null) {
                        Vector3i vector3i = new Vector3i(nArray4[0], nArray4[1], nArray4[2]);
                        if (uP2.a((Vector3ic)vector3i) < 49.0) {
                            this.bwV = amh2.aMW().aMh().get(n2 + 1);
                            this.bxa = System.currentTimeMillis();
                        }
                    }
                }
            }
        }
    }

    public void aMr() {
        if (this.bwV == null || System.currentTimeMillis() - this.bxa > 1000L) {
            return;
        }
        List<amr> list = this.bwV.aMX().aNc();
        if (list == null) {
            return;
        }
        Optional<amh> optional = this.ah(list);
        if (!optional.isPresent()) {
            return;
        }
        this.bwV = optional.get();
    }

    public void aME() {
        this.bwR.clear();
        this.bwV = null;
    }

    public Optional<alH> aMF() {
        return ais.bhD.aJA().map(alw::aKV).map(alB::aLk);
    }

    public boolean aMG() {
        this.bwY = !this.bwY;
        return this.bwY;
    }

    public boolean a(String string2, amb amb2) {
        File file = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + amb2.aMm() + ".blcroute");
        if (!file.exists()) {
            return false;
        }
        List list = this.bwT.computeIfAbsent(string2, string -> new ArrayList());
        list.remove(amb2);
        return file.delete();
    }

    public boolean I(String string2, String string3) {
        File file = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + string2 + File.separator + string3 + ".blcroute");
        if (!file.exists()) {
            return false;
        }
        List list = this.bwT.computeIfAbsent(string2, string -> new ArrayList());
        list.removeIf(amb2 -> amb2.aMm().equals(string3));
        return file.delete();
    }

    private boolean aMH() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.defaultSecretRoutesEnabled.isTrue();
    }

    public Optional<amb> hH(String string) {
        return this.fv(true).filter(amb2 -> amb2.aMm().equals(string)).findFirst();
    }

    public void b(amb amb2) {
        this.bwZ = amb2;
    }

    public Optional<amb> aMI() {
        return Optional.ofNullable(this.bwZ);
    }

    public Optional<amh> aMJ() {
        return Optional.ofNullable(this.bwV);
    }

    public void f(amh amh2) {
        this.bwV = amh2;
    }
}

