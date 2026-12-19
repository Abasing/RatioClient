/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.Header
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.client.utils.DateUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UZ;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.aoG;
import net.badlion.a.apL;
import net.badlion.a.apM;
import net.badlion.a.apN;
import net.badlion.a.apO;
import net.badlion.a.db;
import net.badlion.a.fq;
import net.badlion.clientcommon.util.bv;
import net.badlion.clientcommon.util.x;
import org.apache.http.Header;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.utils.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class w
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(w.class);
    private static final Pattern bms = Pattern.compile("\\[Bazaar] (Sell Offer|Buy Order) Setup! (?<amount>([0-9.,]*))x (?<item>(.+)) for ([0-9.,]*) coins.");
    public static boolean bmt = false;
    private static final String bmu = "blc/notenoughupdates/bazaaritems.json";
    private static final int bmv = 5;
    private final Map<String, String> bmw = new HashMap<String, String>();
    private final Map<String, String> bmx = new HashMap<String, String>();
    private apL.a bmy;
    private boolean bmz = false;
    private int bmA = 1;
    private Map<String, apM> bmB = new HashMap<String, apM>();
    private apO bmC = null;
    private long bmD;
    @aiG
    private final ajZ.a bmE = new ajZ.a().ab(Arrays.asList("[Bazaar] Buy Order Setup!", "[Bazaar] Sell Offer Setup!")).a(ake.STARTS_WITH).a(() -> aiP.getSkyblockAddons().enableBazaarHelper.getValue() != false && ais.bhE.aFJ() != null).a((aka aka2, Matcher matcher) -> {
        String string;
        String string2 = aka2.bqz;
        Matcher matcher2 = bms.matcher(string2);
        apL.a a2 = ais.bhE.aFJ();
        if (matcher2.matches() && (string = matcher2.group("item")).equals(a2.getProduct()) && matcher2.group("amount").equals(String.valueOf(a2.aVk()))) {
            aiP.getSkyblockAddons().aCz().aVi().add(a2);
            ais.bhE.a((apL.a)null);
        }
    });
    @aiG
    private final ajZ.a bmF = new ajZ.a().aHW().b(Pattern.compile("\\[Bazaar] Your (Buy Order|Sell Offer) for (?<amount>([0-9.,]*))x (?<item>(.+)) was filled!")).a((aka aka2, Matcher matcher) -> {
        String string = aka2.bqz;
        ais ais2 = aiP.getSkyblockAddons();
        if (string.startsWith("[Bazaar] Your") && string.endsWith(" was filled!")) {
            String string2 = matcher.group("item");
            int n2 = bv.mB(matcher.group("amount")).orElse(0);
            if (n2 == 0) {
                return;
            }
            int n3 = 0;
            boolean bl2 = false;
            if (string.startsWith("[Bazaar] Your Buy Order")) {
                double d2 = Double.MIN_VALUE;
                for (int i2 = 0; i2 < ais2.aCz().aVi().size(); ++i2) {
                    apL.a a2 = ais2.aCz().aVi().get(i2);
                    if (!a2.getProduct().equalsIgnoreCase(string2) || a2.aVk() != n2 || !a2.aVo() || !(a2.aVl() > d2)) continue;
                    d2 = a2.aVl();
                    n3 = i2;
                    bl2 = true;
                }
            } else if (string.startsWith("[Bazaar] Your Sell Offer")) {
                double d3 = Double.MAX_VALUE;
                for (int i3 = 0; i3 < ais2.aCz().aVi().size(); ++i3) {
                    apL.a a3 = ais2.aCz().aVi().get(i3);
                    if (!a3.getProduct().equalsIgnoreCase(string2) || a3.aVk() != n2 || a3.aVo() || !(a3.aVl() < d3)) continue;
                    d3 = a3.aVl();
                    n3 = i3;
                    bl2 = true;
                }
            }
            if (bl2) {
                ais2.aCz().aVi().remove(n3);
            }
        }
    });
    @aiG
    private final ajZ.a bmG = new ajZ.a().aHW().a(ake.STARTS_WITH, "[Bazaar] Claimed ").a((aka aka2, Matcher matcher) -> {
        if (db.minecraft.UP().Zb() instanceof UZ) {
            aiP.getSkyblockAddons().aCz().b((UZ)db.minecraft.UP().Zb());
        }
    });

    public void aFF() {
        this.bmz = true;
        LOGGER.info("Loading skyblock bazaar items file!");
        InputStream inputStream = x.getResourceAsStream(bmu);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = x.j(inputStream);){
                for (Map.Entry<String, String> entry : ((aoG)db.iR.fromJson((Reader)bufferedReader, aoG.class)).aHD().entrySet()) {
                    this.bmx.put(entry.getKey(), entry.getValue());
                    this.bmw.put(entry.getValue(), entry.getKey());
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occured while trying to load the skyblock items file! " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the skyblock items file!");
        }
    }

    @aiG
    private void a(fq fq2) {
        ais ais2 = aiP.getSkyblockAddons();
        if ((ais2.enableBazaarHelper.getValue().booleanValue() || ais2.enableBazaarSuggestions.getValue().booleanValue()) && ++this.bmA / 20 > 5) {
            this.b(ais2);
            this.bmA = 1;
        }
    }

    private void b(ais ais2) {
        db.jp.l(() -> {
            LOGGER.debug("[BazaarData] Getting Bazaar data from server...");
            HttpGet httpGet = new HttpGet("https://api.hypixel.net/skyblock/bazaar");
            httpGet.setHeader("User-Agent", "BadlionClient " + db.getInstance().getWrapper().getBlcVersion());
            try (CloseableHttpResponse closeableHttpResponse = x.bAs().execute((HttpUriRequest)httpGet);){
                Header header = closeableHttpResponse.getFirstHeader("Last-Modified");
                boolean bl2 = true;
                if (header != null && this.bmD > 0L) {
                    long l2 = DateUtils.parseDate((String)header.getValue()).getTime();
                    boolean bl3 = bl2 = l2 >= this.bmD;
                }
                if (!bl2) {
                    return;
                }
                this.bmD = System.currentTimeMillis();
                LOGGER.debug("[BazaarData] Got response code " + closeableHttpResponse.getStatusLine().getStatusCode());
                try (BufferedReader bufferedReader = x.j(closeableHttpResponse.getEntity().getContent());){
                    this.bmC = (apO)db.iR.fromJson((Reader)bufferedReader, apO.class);
                    if (ais2.enableBazaarSuggestions.getValue().booleanValue()) {
                        this.aFG();
                    }
                }
            }
            catch (Exception exception) {
                LOGGER.warn("[BazaarData] Failed to get bazaar data from the server: " + exception.getMessage());
            }
        });
    }

    private void aFG() {
        if (this.bmC == null) {
            return;
        }
        HashMap<String, apM> hashMap = new HashMap<String, apM>(this.bmB);
        for (Map.Entry<String, apN> entry : this.bmC.products.entrySet()) {
            apN apN2 = entry.getValue();
            if (!this.bmw.containsKey(apN2.productId)) {
                this.bmw.put(apN2.productId, apN2.productId);
                this.bmx.put(apN2.productId, apN2.productId);
            }
            double d2 = apN2.buySummary.size() > 0 && apN2.sellSummary.size() > 0 ? apN2.buySummary.get((int)0).pricePerUnit : 0.0;
            double d3 = apN2.sellSummary.size() > 0 && apN2.buySummary.size() > 0 ? apN2.sellSummary.get((int)0).pricePerUnit : 0.0;
            apM apM2 = new apM(this.bmw.get(apN2.productId), d2, d3, (long)apN2.quickStatus.buyMovingWeek, (long)apN2.quickStatus.sellMovingWeek);
            apM2.ak(apM2.aVs() * 0.99 - apM2.aVv());
            apM2.aj(apM2.aVq() + apM2.aVr() == 0L ? 0.0 : (double)(apM2.aVq() * apM2.aVr()) / (10080.0 * (double)(apM2.aVq() + apM2.aVr())) * apM2.aVu());
            hashMap.put(apM2.aVp(), apM2);
        }
        this.bmB = this.t(hashMap);
    }

    private Map<String, apM> t(Map<String, apM> map) {
        LinkedList<Map.Entry<String, apM>> linkedList = new LinkedList<Map.Entry<String, apM>>(map.entrySet());
        linkedList.sort(Comparator.comparingDouble(entry -> ((apM)entry.getValue()).aVt()));
        LinkedHashMap<String, apM> linkedHashMap = new LinkedHashMap<String, apM>();
        for (Map.Entry entry2 : linkedList) {
            linkedHashMap.put((String)entry2.getKey(), (apM)entry2.getValue());
        }
        return linkedHashMap;
    }

    public Map<String, apM> aFH() {
        return this.bmB;
    }

    public apO aFI() {
        return this.bmC;
    }

    public void a(apL.a a2) {
        this.bmy = a2;
    }

    public apL.a aFJ() {
        return this.bmy;
    }

    public Map<String, String> aFK() {
        if (!this.bmz) {
            this.aFF();
        }
        return this.bmw;
    }

    public Map<String, String> aFL() {
        if (!this.bmz) {
            this.aFF();
        }
        return this.bmx;
    }
}

