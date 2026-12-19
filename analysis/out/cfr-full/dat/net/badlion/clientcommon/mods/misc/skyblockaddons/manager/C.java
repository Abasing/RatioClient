/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.Ly;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aBN;
import net.badlion.a.aKz;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.aix;
import net.badlion.a.aiy;
import net.badlion.a.aoF;
import net.badlion.a.aoH;
import net.badlion.a.aoJ;
import net.badlion.a.aoS;
import net.badlion.a.aoT;
import net.badlion.a.aqa;
import net.badlion.a.asF;
import net.badlion.a.asp;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fq;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.D;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bO;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(C.class);
    public static final List<Character> bnk = new ArrayList<Character>();
    private static final int bnl = 30;
    private static final NavigableMap<Double, String> bnm = new TreeMap<Double, String>();
    private static final String bnn = "blc/skyblock/ExtraItemData.json";
    private static final String bmu = "blc/skyblock/items.json";
    private static final String bno = "blc/skyblock/petnums.json";
    private static final String bnp = "BLClient-Skyblock/favorite-items.json";
    private static final Pattern bnq;
    private static volatile boolean bnr;
    private final Map<String, aoS> bns = new HashMap<String, aoS>();
    private final Map<String, aoH> bmw = new HashMap<String, aoH>();
    private final HashMap<String, String> bnt = new HashMap();
    private final TreeMap<String, aoH> bnu = new TreeMap();
    private Map<String, String> bnv = new HashMap<String, String>();
    private Map<String, Map<asF, JsonObject>> bnw = new HashMap<String, Map<asF, JsonObject>>();
    private volatile boolean bnx = false;
    private volatile boolean bmz = false;
    private Map<String, a> bny = new HashMap<String, a>();
    private Set<String> bnz = new HashSet<String>();
    private File bnA;
    private final transient Cache<String, aoH> bnB = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private long bnC;
    private int bnD = 0;

    public void aFY() {
        this.f((fq)null);
    }

    @aiG
    private void f(fq fq2) {
        if (this.bnx || this.bmz) {
            return;
        }
        this.bnx = true;
        db.jp.l(() -> {
            this.aFZ();
            this.bmz = true;
            this.bnx = false;
        });
    }

    private void aFZ() {
        Object object;
        Object object3;
        Object object4;
        this.aGc();
        this.aGa();
        LOGGER.info("Loading skyblock pet numbers file!");
        InputStream inputStream = x.getResourceAsStream(bno);
        if (inputStream != null) {
            try {
                object4 = x.j(inputStream);
                object3 = null;
                try {
                    this.bnw = (Map)db.iR.fromJson((Reader)object4, (Type)bO.a(HashMap.class, new Type[]{String.class, bO.a(HashMap.class, new Type[]{asF.class, JsonObject.class})}));
                }
                catch (Throwable throwable) {
                    object3 = throwable;
                    throw throwable;
                }
                finally {
                    if (object4 != null) {
                        if (object3 != null) {
                            try {
                                ((Reader)object4).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object3).addSuppressed(throwable);
                            }
                        } else {
                            ((Reader)object4).close();
                        }
                    }
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the skyblock pet numbers file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the skyblock pet numbers file!");
        }
        object4 = new ConcurrentHashMap(1024, 0.75f, Ly.arN);
        LOGGER.info("Loading skyblock items file!");
        inputStream = x.getResourceAsStream(bmu);
        object3 = Executors.newSingleThreadExecutor();
        if (inputStream != null) {
            long l2 = System.currentTimeMillis();
            try {
                Throwable object22 = null;
                try (BufferedReader bufferedReader = x.j(inputStream);){
                    Map<String, aoF> map = ((aoT)db.iR.fromJson((Reader)bufferedReader, aoT.class)).aHD();
                    object = new ArrayList(Lists.partition(new ArrayList<aoF>(map.values()), (int)(map.size() / Ly.arN)));
                    CountDownLatch countDownLatch = new CountDownLatch(object.size());
                    Iterator iterator = object.iterator();
                    while (iterator.hasNext()) {
                        Collection collection = (Collection)iterator.next();
                        object3.execute(() -> this.a(collection, (Map)object4, countDownLatch));
                    }
                    if (!countDownLatch.await(2L, TimeUnit.MINUTES)) {
                        LOGGER.error("Could not load skyblock items within 2 minutes");
                    }
                }
                catch (Throwable throwable) {
                    Throwable throwable2 = throwable;
                    throw throwable;
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the skyblock items file! " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
            LOGGER.error("Loading sb items took: " + (System.currentTimeMillis() - l2) + " ms");
        } else {
            LOGGER.error("Unable to load the skyblock items file!");
        }
        object3.shutdown();
        Map.Entry[] entryArray = object4.entrySet().toArray(new Map.Entry[0]);
        Arrays.sort(entryArray, (entry, entry2) -> {
            String string;
            d d2 = (d)entry.getValue();
            d d3 = (d)entry2.getValue();
            String string2 = d2.getName((String)entry.getKey());
            int n2 = string2.compareTo(string = d3.getName((String)entry2.getKey()));
            if (n2 == 0) {
                return d2.Hw.getItemRarity().compareTo(d3.Hw.getItemRarity());
            }
            return n2;
        });
        this.bmw.clear();
        for (Map.Entry entry3 : entryArray) {
            this.bmw.put((String)entry3.getKey(), ((d)entry3.getValue()).Hw);
        }
        this.bnt.clear();
        for (aoH aoH2 : this.bmw.values()) {
            String string = aoH2.getInternalName();
            if (string != null && (string.endsWith("_MINIBOSS") || string.endsWith("_SC") || string.endsWith("_MONSTER") || string.endsWith("_BOSS") || string.endsWith("_ANIMAL")) || aoH2.BB().isEmpty() || !aoH2.BB().aaG()) continue;
            String string2 = WY.getTextWithoutFormattingCodes(aoH2.BB().getDisplayName());
            if (string2.equals("Enchanted Book")) {
                object = aoH2.BB().dB(false).get(1);
                if (object == null) continue;
                object = WY.getTextWithoutFormattingCodes((String)object);
                this.bnt.put("Enchanted Book;" + (String)object, string);
                continue;
            }
            this.bnt.put(string2, string);
        }
    }

    private void aGa() {
        try {
            URL uRL = new URL("https://api.hypixel.net/resources/skyblock/items");
            URLConnection uRLConnection = uRL.openConnection();
            try (InputStream inputStream = uRLConnection.getInputStream();){
                LOGGER.info("Loading dungeonize items from hypixel api!");
                this.h(inputStream);
            }
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            LOGGER.info("Loading dungeonize items file!");
            try (InputStream inputStream = x.getResourceAsStream(bnn);){
                this.h(inputStream);
            }
            catch (Throwable throwable2) {
                throwable2.printStackTrace();
            }
            return;
        }
    }

    public Map<String, String> aGb() {
        this.aFY();
        return this.bnv;
    }

    private void h(InputStream inputStream) {
        JsonObject jsonObject = new JsonParser().parse((Reader)new InputStreamReader(inputStream)).getAsJsonObject();
        if (jsonObject.has("success") && jsonObject.get("success").getAsBoolean()) {
            JsonArray jsonArray = jsonObject.get("items").getAsJsonArray();
            ais.bgX.c(jsonArray);
            ais.bgY.c(jsonArray);
            ais.bgZ.c(jsonArray);
            HashMap<String, String> hashMap = new HashMap<String, String>();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2 = jsonElement.getAsJsonObject();
                aoS aoS2 = aoS.m(jsonObject2);
                this.bns.put(aoS2.getId(), aoS2);
                if (aoS2.aSn()) continue;
                hashMap.put(aoS2.getName(), aoS2.getId());
            }
            aqa.addSackNames(hashMap);
            this.bnv = hashMap;
        }
    }

    private void aGc() {
        this.bnA = new File(db.minecraft.UE(), bnp);
        db.jp.l(this::aGd);
    }

    private void aGd() {
        if (this.bnA.isFile()) {
            try (BufferedReader bufferedReader = x.w(this.bnA);){
                Set set = (Set)db.iR.fromJson((Reader)bufferedReader, (Type)bO.a(Set.class, new Type[]{String.class}));
                if (set != null) {
                    this.bnz = set;
                }
            }
            catch (IOException iOException) {
                LOGGER.warn("Failed to load the favorite items file!", (Throwable)iOException);
            }
        } else {
            this.aGe();
        }
    }

    public void aGe() {
        File file = this.bnA.getParentFile();
        if (!file.isDirectory() && !file.mkdirs()) {
            LOGGER.warn("Couldn't create the favorite items file at " + this.bnA.getAbsolutePath());
            return;
        }
        try (BufferedWriter bufferedWriter = x.v(this.bnA);){
            db.iR.toJson(this.bnz, (Appendable)bufferedWriter);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to write favorite items file: " + exception.getMessage(), (Throwable)exception);
        }
    }

    public void J(Vg vg2) {
        String string = this.K(vg2);
        if (string != null) {
            this.ha(string);
        }
    }

    public void ha(String string) {
        if (!this.bmw.containsKey(string)) {
            return;
        }
        String string2 = ais.bhA.getProfileName();
        if (string2 != null) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!ais2.profileUnlockedItems.containsKey(string2)) {
                ais2.profileUnlockedItems.put(string2, new HashSet());
            }
            ais2.profileUnlockedItems.get(string2).add(string);
        }
    }

    public JsonObject a(String string, asF asF2) {
        Map<asF, JsonObject> map;
        String string2 = string;
        int n2 = string2.indexOf(59);
        if (n2 != -1) {
            string2 = string2.substring(0, n2);
        }
        if ((map = this.bnw.get(string2)) != null) {
            return map.get((Object)asF2);
        }
        return null;
    }

    public String K(Vg vg2) {
        String string = asp.ad(vg2);
        Optional<VN> optional = vg2.aaO();
        if (optional.isPresent()) {
            VN vN2;
            Set<String> set;
            VN vN3 = optional.get();
            if ("PET".equals(string)) {
                String string2;
                JsonObject jsonObject;
                if (vN3.ej("petInfo") && (jsonObject = (JsonObject)db.iQ.fromJson(string2 = vN3.getString("petInfo"), JsonObject.class)) != null && jsonObject.has("type") && jsonObject.get("type").isJsonPrimitive() && jsonObject.getAsJsonPrimitive("type").isString()) {
                    String string3 = jsonObject.get("type").getAsString();
                    asF asF2 = asF.fromItem(vg2);
                    if (asF2 != null) {
                        return string3 + ";" + asF2.ordinal();
                    }
                }
            } else if ("ENCHANTED_BOOK".equals(string) && vN3.ej("enchantments") && !(set = (vN2 = vN3.en("enchantments")).ady()).isEmpty()) {
                String string4 = set.iterator().next();
                return string4.toUpperCase(Locale.ROOT) + ";" + vN2.ek(string4);
            }
        }
        return string;
    }

    public String hb(String string) {
        return this.bnt.get(string);
    }

    public aoH hc(String string) {
        aoH aoH2 = (aoH)this.bnB.getIfPresent((Object)(string = WY.getTextWithoutFormattingCodes(string)));
        if (aoH2 != null) {
            return aoH2;
        }
        for (aoH aoH3 : this.aFK().values()) {
            Vg vg2;
            String string2 = aoH3.getInternalName();
            if (string2 != null && (string2.endsWith("_MINIBOSS") || string2.endsWith("_SC") || string2.endsWith("_MONSTER") || string2.endsWith("_BOSS") || string2.endsWith("_ANIMAL")) || (vg2 = aoH3.BB()).isEmpty() || !vg2.aaG() || !WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).equalsIgnoreCase(string)) continue;
            this.bnB.put((Object)string, (Object)aoH3);
            return aoH3;
        }
        return null;
    }

    public Map<String, aoH> aFK() {
        if (!this.bmz) {
            return Collections.emptyMap();
        }
        return this.bmw;
    }

    public List<aoH> m(String string, boolean bl2) {
        ArrayList<aoH> arrayList = new ArrayList<aoH>();
        HashSet<String> hashSet = new HashSet<String>();
        int n2 = 0;
        for (aoH aoH2 : this.aFK().values()) {
            List<String> list;
            String string2;
            String string3;
            boolean bl3;
            a a2;
            String string4 = aoH2.getInternalName();
            if (string4 != null && (string4.endsWith("_ARROW") || string4.startsWith("STARRED_") || string4.endsWith("_MINIBOSS") || string4.endsWith("_SC") || string4.endsWith("_MONSTER") || string4.endsWith("_BOSS") || string4.endsWith("_ANIMAL")) || aoH2.BB().isEmpty() || !aoH2.BB().aaG() || (a2 = this.aGk().get(aoH2.getInternalName())) == null || bl2 && a2.bazaar || !bl2 && !a2.bazaar) continue;
            boolean bl4 = bl3 = a2.average <= 0.0;
            if (a2.bazaar) {
                bl3 &= a2.lowestBin <= 0.0;
            }
            if (bl3 || !hashSet.add(string3 = WY.getTextWithoutFormattingCodes(aoH2.ix(string2 = (list = aoH2.BB().dB(false)).size() >= 2 ? list.get(1) : aoH2.getInternalName()))) || !string3.toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
            arrayList.add(aoH2);
            if (++n2 != 10) continue;
            break;
        }
        return arrayList;
    }

    public TreeMap<String, aoH> aGf() {
        if (this.bnu.isEmpty()) {
            this.bnu.putAll(this.bmw);
        }
        return this.bnu;
    }

    public Map<String, Map<asF, JsonObject>> aGg() {
        return this.bnw;
    }

    public boolean aGh() {
        return this.bmz;
    }

    public boolean aGi() {
        return bnr;
    }

    public Map<String, aoS> aGj() {
        return this.bns;
    }

    public Map<String, a> aGk() {
        return this.bny;
    }

    @aiG
    private void f(fT fT2) {
        long l2 = System.currentTimeMillis();
        if (l2 - this.bnC > 120000L) {
            this.bnC = l2;
            if (this.bnD <= 0) {
                this.aGm();
                this.bnD = 15;
            } else {
                this.aGl();
                --this.bnD;
            }
        }
    }

    public boolean f(aoH aoH2) {
        return this.bnz.contains(aoH2.getInternalName());
    }

    public void g(aoH aoH2) {
        this.bnz.add(aoH2.getInternalName());
        this.aGe();
    }

    public void h(aoH aoH2) {
        this.bnz.remove(aoH2.getInternalName());
        this.aGe();
    }

    private static String j(JsonElement jsonElement) {
        String string = jsonElement.getAsString();
        int n2 = string.indexOf(46);
        if (n2 != -1) {
            String string2 = string.substring(0, Math.min(n2 + 2, string.length()));
            if ((n2 = string2.indexOf(".0")) != -1) {
                string2 = string2.substring(0, n2);
            }
            return string2;
        }
        return string;
    }

    public static double e(double d2, int n2) {
        double d3 = Math.pow(10.0, n2);
        int n3 = (int)(d2 * d3);
        return (double)n3 / d3;
    }

    private static String f(double d2, int n2) {
        if (Double.isNaN(d2)) {
            return "0";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(C.e(d2, n2));
        int n3 = stringBuilder.indexOf(".");
        if (n3 == -1) {
            n3 = stringBuilder.indexOf(",");
        }
        if (n3 == -1) {
            return stringBuilder.toString();
        }
        int n4 = stringBuilder.length() - 1 - n3;
        for (int i2 = 0; i2 < n2 - n4; ++i2) {
            stringBuilder.append('0');
        }
        return stringBuilder.toString();
    }

    public static String format(double d2) {
        return C.g(d2, 2);
    }

    public static String g(double d2, int n2) {
        boolean bl2;
        if (d2 == Double.MIN_VALUE) {
            return C.g(-9.223372036854776E18, n2);
        }
        if (d2 < 0.0) {
            return "-" + C.g(-d2, n2);
        }
        if (d2 < 1000.0) {
            return C.f(d2, n2);
        }
        Map.Entry<Double, String> entry = bnm.floorEntry(d2);
        Double d3 = entry.getKey();
        String string = entry.getValue();
        double d4 = d2 / (d3 / 10.0);
        boolean bl3 = bl2 = d4 < 100.0 && d4 / 10.0 != d4 / 10.0;
        d4 = bl2 ? (d4 /= 10.0) : (d4 /= 10.0);
        String string2 = C.f(d4, n2);
        return string2 + string;
    }

    private void aGl() {
        db.jp.l(() -> {
            try {
                String string = db.iR.toJson((Object)new aix());
                LOGGER.debug("Sending skyblock bins request: {}", (Object)string);
                String string2 = db.getInstance().getWrapper().getHypixelData(string);
                LOGGER.debug("Got skyblock bins response: {}", (Object)string2);
                aiy aiy2 = (aiy)db.iR.fromJson(string2, aiy.class);
                if (aiy2.success) {
                    for (Map.Entry<String, Double> entry : aiy2.data.entrySet()) {
                        a a2 = this.bny.get(entry.getKey());
                        if (a2 == null) continue;
                        a2.currentLowestBin = entry.getValue();
                    }
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("An error occurred during a skyblock api request", throwable);
            }
        });
    }

    private void aGm() {
        db.jp.l(() -> {
            try {
                Object object;
                String string = db.iR.toJson((Object)new c(null));
                LOGGER.debug("Checking Item Prices request: '{}'", (Object)string);
                b b2 = null;
                if (b2 == null) {
                    object = db.getInstance().getWrapper().getHypixelData(string);
                    LOGGER.debug("Checking Item Prices response: '{}'", object);
                    b2 = (b)db.iR.fromJson((String)object, b.class);
                }
                if (!b2.success) {
                    LOGGER.warn("Error checking skyblock item prices");
                } else {
                    object = b2.data.entrySet().stream().collect(Collectors.toMap(entry -> ((String)entry.getKey()).toUpperCase(Locale.ROOT), Map.Entry::getValue, (a2, a3) -> a2));
                    b2.data.clear();
                    b2.data.putAll(object);
                    this.bny = b2.data;
                }
                bnr = true;
            }
            catch (Throwable throwable) {
                LOGGER.error("An error occurred during a skyblock api request", throwable);
            }
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private /* synthetic */ void a(Collection var1_1, Map var2_2, CountDownLatch var3_3) {
        try {
            for (aoF var5_6 : var1_1) {
                var6_7 = var5_6.aRX();
                if (var6_7 != null && var6_7.endsWith("_NPC")) continue;
                var7_8 = aKz.k(var5_6.aRV(), var5_6.aRW(), 1);
                if (var7_8.isEmpty()) {
                    C.LOGGER.error("Failed to load item with internal name " + var6_7 + ", 1.8 item ID " + var5_6.aRV() + ", and damage " + var5_6.aRW());
                    continue;
                }
                if (var5_6.aRY() == null) continue;
                var8_9 = 1 << aoJ.ALL.ordinal();
                var9_10 = asF.COMMON;
                try {
                    var10_11 = var5_6.aRY();
                    var11_13 = null;
                    if (var10_11 != null) {
                        if (var5_6.aKl() != null && !var5_6.aKl().isEmpty() && (var12_15 = var10_11.indexOf("display:{}")) != -1) {
                            var13_16 = new StringBuilder("Lore:[");
                            var14_18 = 0;
                            for (String var16_20 : var5_6.aKl()) {
                                if (var14_18 > 0) {
                                    var13_16.append(',');
                                }
                                var13_16.append(var14_18).append(":\"").append(var16_20.replace("\"", "\\\"")).append("\"");
                                ++var14_18;
                            }
                            var13_16.append(']');
                            var10_11 = var10_11.substring(0, var12_15 + 9) + var13_16 + var10_11.substring(var12_15 + 9);
                        }
                        var10_11 = aKz.mO((String)var10_11);
                        var12_14 = null;
                        if (var7_8.aaM() && var7_8.aaN().ej("Potion")) {
                            var12_14 = var7_8.aaN().getString("Potion");
                        }
                        if ((var11_13 = db.jd.dX((String)var10_11)) != null) {
                            if (var12_14 != null) {
                                var11_13.setString("Potion", var12_14);
                            }
                            var7_8.e(var11_13);
                            if (db.getInstance().fr().is1_14AndUp() && "minecraft:skull".equals(var5_6.aRV())) {
                                aKz.ay(var7_8);
                            }
                        } else {
                            C.LOGGER.error("Failed to load item NBT tag for item " + var5_6.aRX());
                        }
                    }
                    var12_14 = null;
                    var13_16 = null;
                    var14_17 = null;
                    if (var5_6.aKl() != null) {
                        var8_9 = aoJ.fromLore(var5_6.aKl());
                        var9_10 = asF.fromLore(var5_6.aKl());
                        if (var9_10 == null) {
                            var9_10 = asF.COMMON;
                        }
                        if (aoJ.has(var8_9, aoJ.PET)) {
                            var9_10 = asF.getRarityColorFromString(var5_6.aSb());
                            var15_19 = this.a(var6_7, var9_10);
                            if (var15_19 != null) {
                                var12_14 = var15_19.has("1") != false ? var15_19.get("1").getAsJsonObject() : null;
                                var13_16 = var15_19.has("100") != false ? var15_19.get("100").getAsJsonObject() : null;
                                v0 = var14_17 = var15_19.has("200") != false ? var15_19.get("200").getAsJsonObject() : null;
                                if (var13_16 == null && var14_17 != null) {
                                    var13_16 = var14_17;
                                }
                            }
                            ** if (var12_14 == null || var13_16 == null) goto lbl84
                            for (var16_21 = 0; var16_21 < var5_6.aKl().size(); ++var16_21) {
                                var17_22 = var5_6.aKl().get(var16_21);
                                var18_23 = C.bnq.matcher(var17_22);
                                while (var18_23.find()) {
                                    var19_24 = var18_23.group("fullVariable");
                                    var20_25 = var18_23.group("variableName");
                                    var21_26 = -1;
                                    try {
                                        var21_26 = Integer.parseInt(var20_25);
                                    }
                                    catch (NumberFormatException var22_28) {
                                        // empty catch block
                                    }
                                    var22_27 = null;
                                    if (var21_26 != -1) {
                                        if (var12_14.has("otherNums") && var12_14.get("otherNums").getAsJsonArray().size() > var21_26) {
                                            var22_27 = C.j(var12_14.get("otherNums").getAsJsonArray().get(var21_26)) + " \u27a1 " + C.j(var13_16.get("otherNums").getAsJsonArray().get(var21_26));
                                        }
                                    } else if (var12_14.has("statNums") && var12_14.get("statNums").getAsJsonObject().has(var20_25)) {
                                        var22_27 = C.j(var12_14.get("statNums").getAsJsonObject().get(var20_25)) + " \u27a1 " + C.j(var13_16.get("statNums").getAsJsonObject().get(var20_25));
                                    }
                                    if (var22_27 == null) continue;
                                    var5_6.aKl().set(var16_21, var17_22.replace((CharSequence)var19_24, var22_27));
                                }
lbl-1000:
                                // 2 sources

                                {
                                    continue;
                                }
                            }
                        }
                    }
lbl84:
                    // 6 sources

                    if (var5_6.aSb() != null && aoJ.has(var8_9, aoJ.PET) && var12_14 != null && var13_16 != null) {
                        var5_6.iu(var5_6.aSb().replace("{LVL}", var14_17 == null ? "1 \u27a1 100" : "101 \u27a1 200"));
                    }
                    if (var11_13 == null) {
                        var11_13 = db.jd.abO();
                        var7_8.e(var11_13);
                    }
                    if (var5_6.aSb() != null) {
                        var7_8.dR(var5_6.aSb());
                    }
                    if (!var11_13.ej("display")) {
                        var15_19 = db.jd.abO();
                        var11_13.a("display", (VN)var15_19);
                    }
                    if (var5_6.aKl() != null) {
                        var15_19 = db.minecraft.Vp().adx();
                        for (var16_21 = 0; var16_21 < var5_6.aKl().size(); ++var16_21) {
                            var17_22 = var5_6.aKl().get(var16_21);
                            if (db.getInstance().fr().is1_14AndUp()) {
                                var18_23 = ab.mr(var17_22);
                                var19_24 = var18_23.ajw();
                                if (!var19_24.isItalic()) {
                                    var18_23.c(var19_24.es(false));
                                }
                                var20_25 = var18_23.ajA();
                                var15_19.f(var16_21, var20_25);
                                continue;
                            }
                            var15_19.f(var16_21, var17_22);
                        }
                        var11_13.en("display").a("Lore", (VO)var15_19);
                    }
                }
                catch (Exception var10_12) {
                    C.LOGGER.info("ERROR: Unable to replace in lore and name for item " + var6_7 + "! " + var10_12.getClass().getSimpleName() + " " + var10_12.getMessage());
                }
                var10_11 = new aoH(var7_8, var9_10, var8_9, var6_7, var5_6.aRU(), var5_6.aSc());
                var2_2.put(var6_7, new d((aoH)var10_11));
                if (!"WIKI_URL".equals(var5_6.aRZ()) || var5_6.aSa().isEmpty()) continue;
                var10_11.iw(var5_6.aSa().get(0));
            }
        }
        catch (Exception var4_5) {
            C.LOGGER.error("An error occurred while trying to parse the skyblock items file!", (Throwable)var4_5);
        }
        finally {
            var3_3.countDown();
        }
    }

    static {
        bnm.put(1000.0, "k");
        bnm.put(1000000.0, "M");
        bnm.put(1.0E9, "B");
        bnm.put(1.0E12, "T");
        bnm.put(1.0E15, "P");
        bnm.put(1.0E18, "E");
        bnk.add(Character.valueOf('k'));
        bnk.add(Character.valueOf('M'));
        bnk.add(Character.valueOf('B'));
        bnk.add(Character.valueOf('T'));
        bnk.add(Character.valueOf('P'));
        bnk.add(Character.valueOf('E'));
        bnq = Pattern.compile("(?<fullVariable>\\{(?<variableName>[A-Z0-9_]*)})");
        bnr = false;
    }

    private static final class d {
        final aoH Hw;
        String name;

        d(aoH aoH2) {
            this.Hw = aoH2;
        }

        String getName(String string) {
            String string2 = this.name;
            if (string2 == null) {
                this.name = WY.getTextWithoutFormattingCodes(this.Hw.ix(string).toLowerCase(Locale.US).trim());
                return this.name;
            }
            return string2;
        }
    }

    @aBN
    public static class a {
        public double average;
        public double lowestBin;
        public double currentLowestBin;
        public double lowestBinAverage;
        public int salesPerDay;
        public double cleanAverage;
        public double cleanLowestBin;
        public int cleanSalesPerDay;
        public boolean bazaar;
        public double estimatedPrice;

        public a(double d2, double d3, double d4, double d5, int n2, double d6, double d7, int n3, boolean bl2, double d8) {
            this.average = d2;
            this.lowestBin = d3;
            this.currentLowestBin = d4;
            this.lowestBinAverage = d5;
            this.salesPerDay = n2;
            this.cleanAverage = d6;
            this.cleanLowestBin = d7;
            this.cleanSalesPerDay = n3;
            this.bazaar = bl2;
            this.estimatedPrice = d8;
        }
    }

    @aBN
    public static class b {
        private final boolean success;
        private final Map<String, a> data;

        public b(boolean bl2, Map<String, a> map) {
            this.success = bl2;
            this.data = map;
        }
    }

    @aBN
    public static class c {
        private final String type = "AUCTIONS_AVERAGE";

        private c() {
        }

        /* synthetic */ c(D d2) {
            this();
        }
    }
}

