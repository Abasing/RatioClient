/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.ArrayListMultimap
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Multimap
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multimap;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WY;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.Xl;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aIR;
import net.badlion.a.aIS;
import net.badlion.a.aIT;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajY;
import net.badlion.a.amQ;
import net.badlion.a.amR;
import net.badlion.a.amS;
import net.badlion.a.anK;
import net.badlion.a.aoH;
import net.badlion.a.aoJ;
import net.badlion.a.arP;
import net.badlion.a.asF;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fo;
import net.badlion.a.fq;
import net.badlion.a.nU;
import net.badlion.a.nW;
import net.badlion.a.nX;
import net.badlion.a.oE;
import net.badlion.a.oG;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.A;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.B;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.P;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class z
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(C.class);
    private static final Pattern bmX = Pattern.compile("Next Upgrade: \\+([0-9]+\u2748) \\(([0-9,]+)/([0-9,]+)\\)");
    public static final String bmY = "TOXIC_ARROW_POISON";
    public static final String bmZ = "SKELETON_HELMET";
    public static final Pattern Ct = Pattern.compile("\u00a77\\[Lvl [0-9]+] \u00a7(?<colorCode>.)(?<name>[A-Za-z ]+)");
    private final Multimap<String, amR> bna;
    private final Cache<String, aIT> bnb = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.MINUTES).build();
    private List<Vg> bnc;
    private boolean bnd = false;
    private final amS[] bne = new amS[4];
    private final List<a> bnf = new ArrayList<a>();
    private boolean bng = false;
    private boolean bnh;
    private final List<UUID> bni = new ArrayList<UUID>();

    public z() {
        this.bna = ArrayListMultimap.create();
    }

    public Map<amQ, aIR.t> a(amQ ... amQArray) {
        aIT aIT3 = (aIT)this.bnb.getIfPresent((Object)db.minecraft.UP().WI().toString());
        if (aIT3 == null || !aIT3.success) {
            UUID uUID = db.minecraft.UP().WI();
            if (this.bni.contains(uUID)) {
                return null;
            }
            this.a(uUID, (List<amQ>)ImmutableList.copyOf((Object[])amQ.values()), (aIT aIT2) -> this.bnb.put((Object)uUID.toString(), aIT2));
            return null;
        }
        List<amQ> list = Arrays.asList(amQArray);
        HashMap<amQ, aIR.t> hashMap = new HashMap<amQ, aIR.t>();
        JsonObject jsonObject = aIT3.data.get("profiles").getAsJsonObject();
        for (Map.Entry entry : jsonObject.entrySet()) {
            String string = (String)entry.getKey();
            if (!string.equals(ais.bhA.getProfileName())) continue;
            for (Map.Entry entry2 : ((JsonElement)entry.getValue()).getAsJsonObject().entrySet()) {
                Object object;
                amQ amQ2 = amQ.valueOf((String)entry2.getKey());
                if (!list.contains((Object)amQ2)) continue;
                JsonObject jsonObject2 = ((JsonElement)entry2.getValue()).getAsJsonObject();
                if (jsonObject2.has("type") || jsonObject2.has("data")) {
                    object = new aIR.t((aIR.l)db.iR.fromJson((JsonElement)jsonObject2, aIR.l.class));
                    hashMap.put(amQ2, (aIR.t)object);
                    continue;
                }
                object = (Map)db.iR.fromJson((JsonElement)jsonObject2, new A(this).getType());
                aIR.t t2 = new aIR.t();
                t2.inventories.putAll((Map<Integer, aIR.l>)object);
                hashMap.put(amQ2, t2);
            }
        }
        return hashMap;
    }

    public void a(cx<Map<amQ, aIR.t>> cx2, amQ ... amQArray) {
        this.a(db.minecraft.UP().WI(), ais.bhA.getProfileName(), cx2, Arrays.asList(amQArray));
    }

    public void a(UUID uUID, String string, cx<Map<amQ, aIR.t>> cx2, List<amQ> list) {
        aIT aIT3 = (aIT)this.bnb.getIfPresent((Object)uUID.toString());
        if (aIT3 != null) {
            db.jp.l(() -> this.a(aIT3, string, list, cx2));
            return;
        }
        this.a(uUID, (List<amQ>)ImmutableList.copyOf((Object[])amQ.values()), (aIT aIT2) -> {
            this.bnb.put((Object)uUID.toString(), aIT2);
            this.a((aIT)aIT2, string, list, cx2);
        });
    }

    private void a(aIT aIT2, String string, List<amQ> list, cx<Map<amQ, aIR.t>> cx2) {
        if (!aIT2.success) {
            cx2.update(null);
            return;
        }
        JsonObject jsonObject = aIT2.data.get("profiles").getAsJsonObject();
        HashMap<amQ, Object> hashMap = new HashMap<amQ, Object>();
        for (Map.Entry entry : jsonObject.entrySet()) {
            String string2 = (String)entry.getKey();
            if (!string2.equals(string)) continue;
            for (Map.Entry entry2 : ((JsonElement)entry.getValue()).getAsJsonObject().entrySet()) {
                Object object;
                JsonArray jsonArray;
                amQ amQ2 = amQ.valueOf((String)entry2.getKey());
                if (!list.contains((Object)amQ2)) continue;
                if (amQ2 == amQ.THAUMATURGY) {
                    ais.bhj.gI(((JsonElement)entry2.getValue()).getAsJsonObject().get("selectedPower").toString().replace("\"", ""));
                    continue;
                }
                if (amQ2 == amQ.PETS) {
                    jsonArray = ((JsonElement)entry2.getValue()).getAsJsonArray();
                    object = new ArrayList<aIR.u>();
                    for (int i2 = 0; i2 < jsonArray.size(); ++i2) {
                        aIR.u u2 = (aIR.u)db.iR.fromJson(jsonArray.get(i2), aIR.u.class);
                        object.add(u2);
                    }
                    anK.bBQ.pets = object;
                    continue;
                }
                jsonArray = ((JsonElement)entry2.getValue()).getAsJsonObject();
                if (jsonArray.has("type") || jsonArray.has("data")) {
                    object = new aIR.t((aIR.l)db.iR.fromJson((JsonElement)jsonArray, aIR.l.class));
                    hashMap.put(amQ2, object);
                    continue;
                }
                object = (Map)db.iR.fromJson((JsonElement)jsonArray, new B(this).getType());
                aIR.t t2 = new aIR.t();
                t2.inventories.putAll((Map<Integer, aIR.l>)object);
                hashMap.put(amQ2, t2);
            }
        }
        cx2.update(hashMap);
    }

    private void a(UUID uUID, List<amQ> list, cx<aIT> cx2) {
        this.bni.add(uUID);
        db.jp.l(() -> {
            LOGGER.debug("Requesting inventory types: " + StringUtils.join((Iterable)list, (String)", ") + " from: " + uUID.toString());
            aIS aIS2 = new aIS();
            aIS2.uuid = uUID;
            aIS2.inventories = list;
            String string = db.getInstance().getWrapper().getHypixelData(db.iR.toJson((Object)aIS2));
            LOGGER.debug("Received inventory response: \"" + string + "\"");
            cx2.update((aIT)db.iR.fromJson(string, aIT.class));
            db.minecraft.q(() -> this.bni.remove(uUID));
        });
    }

    @aiG(aDQ=aiG.a.HIGH)
    private void d(fq fq2) {
        P.aUg();
        Wr wr2 = db.minecraft.US();
        if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
            boolean bl2 = db.getInstance().fI().p(oE.class);
            if (!(wr2 == null || wr2.afJ() != Wk.CONTAINER && wr2.afJ() != Wk.CHEST && !wr2.afJ().isInventoryType() || bl2 || db.getInstance().fI().p(nU.class))) {
                if (arP.c(wr2.afP())) {
                    return;
                }
                if (!ais.bia.C(nW.class)) {
                    return;
                }
                db.getInstance().fI().k(nU.class);
            }
        }
        if (wr2 == null && !db.getInstance().fI().p(nX.class) && db.getInstance().fI().p(nU.class) || !ais.bia.C(nW.class)) {
            db.getInstance().fI().o(nU.class);
        }
    }

    @aiK(aDT=5)
    private void aFN() {
        Vg vg2;
        UP uP2 = db.minecraft.UP();
        if (uP2 != null && !(vg2 = uP2.cI(4)).isEmpty() && bmZ.equals(asp.ad(vg2))) {
            this.bnd = true;
            return;
        }
        this.bnd = false;
    }

    @aiK(aDT=5)
    private void aFO() {
        if (db.minecraft.US() != null || !ais.aCv() || asw.isInDungeon() && (System.currentTimeMillis() - ais.bhD.aJc() <= 1000L || System.currentTimeMillis() - ais.bhD.aJd() <= 1000L)) {
            return;
        }
        Vg[] vgArray = db.minecraft.UP().YF().getContents().toArray(new Vg[0]);
        List<Vg> list = this.b(vgArray);
        HashMap<String, Pair<Integer, Object>> hashMap = new HashMap<String, Pair<Integer, Object>>();
        HashMap<String, Pair<Integer, Object>> hashMap2 = new HashMap<String, Pair<Integer, Object>>();
        Pair<Integer, Object> pair = new Pair<Integer, Object>(0, null);
        if (this.bnc != null) {
            int n2;
            Object object;
            Object object3;
            Object object4;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                int n3;
                if (i2 == 8) continue;
                object4 = this.bnc.get(i2);
                object3 = list.get(i2);
                if (object4 != null && !object4.isEmpty()) {
                    n3 = this.a(hashMap, object4.getDisplayName(), pair).getA() + object4.getStackSize();
                    Optional<VN> optional = object4.aaO();
                    hashMap.put(object4.getDisplayName(), new Pair<Integer, Object>(n3, optional.orElse(null)));
                }
                if (object3 == null || object3.isEmpty()) continue;
                if (object3.getDisplayName().contains(" " + (Object)((Object)WY.DARK_GRAY) + "x")) {
                    String string = object3.getDisplayName().substring(0, object3.getDisplayName().lastIndexOf(" "));
                    object3.dR(string);
                }
                n3 = this.a(hashMap2, object3.getDisplayName(), pair).getA() + object3.getStackSize();
                Optional<VN> optional = object3.aaO();
                hashMap2.put(object3.getDisplayName(), new Pair<Integer, Object>(n3, optional.orElse(null)));
            }
            LinkedList<amR> linkedList = new LinkedList<amR>();
            object4 = new HashSet(hashMap.keySet());
            object4.addAll(hashMap2.keySet());
            object3 = object4.iterator();
            while (object3.hasNext()) {
                String string = (String)object3.next();
                Pair<Integer, Object> pair2 = this.a(hashMap, string, pair);
                object = this.a(hashMap2, string, pair);
                n2 = ((Pair)object).getA() - pair2.getA();
                if (n2 == 0) continue;
                linkedList.add(new amR(string, ((Pair)object).getB() != null ? (VN)((Pair)object).getB() : (VN)pair2.getB(), n2));
            }
            ais.bhF.W(linkedList);
            ais.bhH.ac(linkedList);
            ais.bhM.W(linkedList);
            object3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            ais.bhQ.a((ais)object3, linkedList);
            for (amR amR2 : linkedList) {
                object = this.bna.get((Object)amR2.getDisplayName());
                if (object.size() <= 0) {
                    this.bna.put((Object)amR2.getDisplayName(), (Object)amR2);
                    continue;
                }
                n2 = 0;
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    amR amR3 = (amR)iterator.next();
                    if ((amR2.aOy() >= 0 || amR3.aOy() >= 0) && (amR2.aOy() <= 0 || amR3.aOy() <= 0)) continue;
                    amR3.add(amR2.aOy());
                    n2 = 1;
                }
                if (n2 != 0) continue;
                this.bna.put((Object)amR2.getDisplayName(), (Object)amR2);
            }
        }
        this.bnc = list;
    }

    @aiG
    private void c(fo fo2) {
        if (fo2.lb()) {
            this.aFT();
        }
    }

    @aiG(aDQ=aiG.a.LOW)
    private void e(fq fq2) {
        this.bna.entries().removeIf(entry -> ((amR)entry.getValue()).aOz() > 5000L);
    }

    @aiK(aDT=5)
    private void aFP() {
        UP uP2 = db.minecraft.UP();
        if (uP2 != null && aiP.getSkyblockAddons().slayerIndicator.isTrue()) {
            for (int i2 = 3; i2 >= 0; --i2) {
                Vg vg2 = uP2.YF().cS(i2);
                String string = asp.ad(vg2);
                if (string != null && (string.startsWith("REVENANT") || string.startsWith("TARANTULA") || string.startsWith("FINAL_DESTINATION"))) {
                    String string2 = null;
                    List<String> list = vg2.dB(false);
                    for (String string3 : list) {
                        Matcher matcher = bmX.matcher(WY.getTextWithoutFormattingCodes(string3));
                        if (!matcher.matches()) continue;
                        try {
                            float f2 = Float.parseFloat(matcher.group(2).replace(",", "")) / (float)Integer.parseInt(matcher.group(3).replace(",", "")) * 100.0f;
                            BigDecimal bigDecimal = new BigDecimal(f2).setScale(0, RoundingMode.HALF_UP);
                            string2 = (Object)((Object)WY.AQUA) + bigDecimal.toString() + "% (" + (Object)((Object)WY.GREEN) + matcher.group(1) + (Object)((Object)WY.AQUA) + ")";
                            break;
                        }
                        catch (NumberFormatException numberFormatException) {
                        }
                    }
                    if (string2 == null) continue;
                    if (this.bne[i2] == null) {
                        this.bne[i2] = new amS(vg2, string2);
                    }
                    this.bne[i2].hS(string2);
                    continue;
                }
                this.bne[i2] = null;
            }
        }
    }

    @aiG
    private void a(fq fq2) {
        String string = ais.bhA.getProfileName();
        UP uP2 = db.minecraft.UP();
        if (string != null && uP2 != null) {
            Set<ajY> set = aiP.getSkyblockAddons().profileEnabledChallenges.get(string);
            Va va2 = uP2.Zb();
            if (set != null && va2 instanceof UZ && ((UZ)va2).ZQ() != null) {
                Xl xl2;
                String string2 = WY.getTextWithoutFormattingCodes(((UZ)va2).ZQ());
                if ((set.contains((Object)ajY.IRONMAN) || set.contains((Object)ajY.IRONMAN_PLUS) || set.contains((Object)ajY.ULTIMATE_IRONMAN) || set.contains((Object)ajY.ULTIMATE_IRONMAN_PLUS)) && (string2.startsWith("You ") || string2.contains("Auction House"))) {
                    Xl xl3 = ab.a(LC.b("You cannot trade or use the auction house because of your currently enabled SkyblockAddons challenges!", new Object[0]), WY.RED);
                    db.minecraft.UP().f(xl3);
                    uP2.Zi();
                    return;
                }
                if ((set.contains((Object)ajY.IRONMAN_PLUS) || set.contains((Object)ajY.ULTIMATE_IRONMAN_PLUS)) && string2.startsWith("Bazaar")) {
                    Xl xl4 = ab.a(LC.b("You cannot use the bazaar because of your currently enabled SkyblockAddons challenges!", new Object[0]), WY.RED);
                    db.minecraft.UP().f(xl4);
                    uP2.Zi();
                    return;
                }
                if ((set.contains((Object)ajY.ULTIMATE_IRONMAN) || set.contains((Object)ajY.ULTIMATE_IRONMAN_PLUS)) && (string2.startsWith("Ender Chest") || string2.startsWith("Wardrobe") || string2.contains("Backpack") || string2.equals("Large Chest") || string2.equals("Chest") || string2.startsWith("Fishing Bag") || string2.startsWith("Quiver") || string2.startsWith("Sack of Sacks") || string2.startsWith("Potion Bag") || string2.startsWith("Accessory Bag"))) {
                    Xl xl5 = ab.a(LC.b("You cannot use this container because of your currently enabled SkyblockAddons challenges!", new Object[0]), WY.RED);
                    db.minecraft.UP().f(xl5);
                    uP2.Zi();
                    return;
                }
                if (set.contains((Object)ajY.NO_BANK) && string2.startsWith("Bank")) {
                    xl2 = ab.mp(LC.b("You cannot use the bank because of your currently enabled SkyblockAddons challenges!", new Object[0]));
                    xl2.c(xl2.ajw().f(WY.RED));
                    db.minecraft.UP().f(xl2);
                    uP2.Zi();
                }
                if (set.contains((Object)ajY.DEVILISH) && string2.equals("Fairy")) {
                    xl2 = ab.mp(LC.b("You cannot redeem your fairy souls because of your currently enabled SkyblockAddons challenges!", new Object[0]));
                    xl2.c(xl2.ajw().f(WY.RED));
                    db.minecraft.UP().f(xl2);
                    uP2.Zi();
                }
            }
        }
    }

    @aiK(aDT=5)
    private void aFQ() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            this.bnh = false;
            return;
        }
        if (aiP.getSkyblockAddons().turnBowGreenToxicArrowPoison.isTrue()) {
            for (Vg vg2 : uP2.YF().getContents()) {
                if (vg2.isEmpty() || !bmY.equals(asp.ad(vg2))) continue;
                this.bnh = true;
                return;
            }
            this.bnh = false;
        }
    }

    boolean aFR() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        Vi vi2 = uP2.YF();
        for (Vg vg2 : vi2.getContents()) {
            if (!vg2.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public boolean aFS() {
        return this.bnd;
    }

    private <T> T a(Map<String, T> map, String string, T t2) {
        T t3 = map.get(string);
        return t3 == null ? t2 : t3;
    }

    public void aFT() {
        this.bnc = null;
    }

    public Collection<amR> aFU() {
        return this.bna.values();
    }

    private List<Vg> b(Vg[] vgArray) {
        ArrayList<Vg> arrayList = new ArrayList<Vg>(vgArray.length);
        for (Vg vg2 : vgArray) {
            if (vg2 != null) {
                arrayList.add(vg2.aaL());
                continue;
            }
            arrayList.add(null);
        }
        return arrayList;
    }

    private void T(List<Vg> list) {
        for (Vg vg2 : list) {
            if (vg2.isEmpty()) continue;
            ais.bhx.J(vg2);
        }
    }

    private void U(List<Vg> list) {
        for (Vg vg2 : list) {
            asF asF2;
            Matcher matcher;
            if (vg2.isEmpty() || !(matcher = Ct.matcher(vg2.getDisplayName())).matches()) continue;
            char c2 = matcher.group("colorCode").toCharArray()[0];
            String string = matcher.group("name");
            WY wY2 = WY.fromFormattingCode(c2);
            if (wY2 == null || (asF2 = asF.fromColorCode(wY2)) == null) continue;
            for (Map.Entry<String, aoH> entry : ais.bhx.aFK().entrySet()) {
                aoH aoH2 = entry.getValue();
                if (!aoH2.aSe().contains((Object)aoJ.PET) || asF2 != aoH2.getItemRarity() || !aoH2.BB().aaG() || !aoH2.BB().getDisplayName().contains(string)) continue;
                ais.bhx.ha(entry.getKey());
            }
        }
    }

    public amS[] aFV() {
        return this.bne;
    }

    public boolean aFW() {
        return this.bnh;
    }

    public void e(aoH aoH2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        boolean bl2 = false;
        for (Vg vg2 : uP2.YF().getContents()) {
            String string;
            if (vg2.isEmpty() || (string = ais.bhx.K(vg2)) == null || !aoH2.getInternalName().startsWith(string)) continue;
            this.bnf.add(new a(aoH2, System.currentTimeMillis()));
            bl2 = true;
        }
        if (!bl2) {
            this.a((Map<amQ, aIR.t> map) -> {
                Pair pair = null;
                block0: for (Map.Entry entry : map.entrySet()) {
                    int n2 = 0;
                    for (Map.Entry<Integer, aIR.l> entry2 : ((aIR.t)entry.getValue()).inventories.entrySet()) {
                        ++n2;
                        aIR.l l2 = entry2.getValue();
                        if (l2.bzC() == null || !l2.bzC().ej("i")) continue;
                        VO vO2 = l2.bzC().n("i", 10);
                        int n3 = vO2.adA();
                        for (int i2 = 0; i2 < n3; ++i2) {
                            String string;
                            VN vN2 = vO2.cY(i2);
                            Vg vg2 = oG.a(vN2);
                            if (vg2.isEmpty() || (string = asp.ad(vg2)) == null || !string.startsWith(aoH2.getInternalName())) continue;
                            pair = Pair.of(entry.getKey(), n2);
                            break block0;
                        }
                    }
                }
                if (pair == null) {
                    db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Skyblock", new Object[0])).lN(LC.b("This item is not in your inventory.", new Object[0])).hw(true).aC(3000L).byS());
                } else {
                    String string = (Integer)pair.getB() > 1 ? LC.b("The item was found in your {0}, on page {1}.", ((amQ)((Object)((Object)pair.getA()))).getName(), pair.getB()) : LC.b("The item was found in your {0}.", ((amQ)((Object)((Object)pair.getA()))).getName());
                    db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Skyblock", new Object[0])).lN(string).hw(true).aC(3000L).byS());
                }
            }, amQ.ENDERCHEST, amQ.BACKPACK);
        }
    }

    public void b(List<aoH> list, boolean bl2) {
        if (this.bng) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        this.bng = true;
        boolean bl3 = false;
        for (aoH aoH2 : list) {
            for (Vg vg2 : uP2.YF().getContents()) {
                if (vg2.isEmpty() || aoH2.getInternalName() == null || !aoH2.getInternalName().startsWith(ais.bhx.K(vg2))) continue;
                this.bnf.add(new a(aoH2, System.currentTimeMillis()));
                bl3 = true;
            }
        }
        if (!bl2 && !bl3) {
            db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Skyblock", new Object[0])).lN(LC.b("None of the current filtered items are in your inventory.", new Object[0])).hw(true).aC(3000L).byS());
            this.bng = false;
            return;
        }
        if (bl2) {
            HashSet hashSet = new HashSet();
            boolean bl4 = bl3;
            this.a((Map<amQ, aIR.t> map) -> {
                block0: for (Object object : list) {
                    for (Map.Entry entry : map.entrySet()) {
                        for (Map.Entry<Integer, aIR.l> entry2 : ((aIR.t)entry.getValue()).inventories.entrySet()) {
                            aIR.l l2 = entry2.getValue();
                            if (l2.bzC() == null || !l2.bzC().ej("i")) continue;
                            VO vO2 = l2.bzC().n("i", 10);
                            int n2 = vO2.adA();
                            for (int i2 = 0; i2 < n2; ++i2) {
                                VN vN2 = vO2.cY(i2);
                                Vg vg2 = oG.a(vN2);
                                if (vg2.isEmpty() || !((aoH)object).getInternalName().startsWith(ais.bhx.K(vg2))) continue;
                                hashSet.add(entry.getKey());
                                continue block0;
                            }
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Skyblock", new Object[0])).lN(LC.b("None of the current filtered items are in your inventory, Enderchest or Backpack!", new Object[0])).hw(true).aC(3000L).byS());
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object object : hashSet) {
                        arrayList.add(((amQ)((Object)((Object)object))).getName());
                    }
                    if (bl4) {
                        arrayList.add(LC.b("Player Inventory", new Object[0]));
                    }
                    db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Skyblock", new Object[0])).lN(LC.b("Found some of the filtered items in: {0}", StringUtils.join((Iterable)arrayList, (String)", "))).hw(true).aC(3000L).byS());
                }
                this.bng = false;
            }, amQ.BACKPACK, amQ.ENDERCHEST);
        }
    }

    public List<a> aFX() {
        return this.bnf;
    }

    public static class a {
        private final aoH Hw;
        private final long time;

        public a(aoH aoH2, long l2) {
            this.Hw = aoH2;
            this.time = l2;
        }

        public aoH sW() {
            return this.Hw;
        }

        public long getTime() {
            return this.time;
        }
    }
}

