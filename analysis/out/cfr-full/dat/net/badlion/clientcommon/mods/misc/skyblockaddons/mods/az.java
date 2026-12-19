/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aA;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.aB;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.t;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class az
extends Ys {
    private static final String bLA = "https://assets.badlion.net/mods/skyblock-trivia.json";
    private static final String bLB = "blc/skyblock/trivia.json";
    private static final Logger LOGGER = LogManager.getLogger(az.class);
    private transient Map<String, List<String>> bLC = new HashMap<String, List<String>>();
    private transient boolean bLD = false;
    private transient boolean bLE = false;
    private transient List<String> bLF = new ArrayList<String>();
    private transient String bLG;

    public az() {
        super("Trivia Asker Solver", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.aVa();
        super.init();
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableTriviaAskerSolver.isTrue() && asw.isInDungeon();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableTriviaAskerSolver.setValue(false);
        super.setDisabled();
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    public void A(Xl xl2) {
        if (this.bLC == null) {
            return;
        }
        String string = WY.getTextWithoutFormattingCodes(xl2.ajo());
        if (this.bLD && (string.endsWith("answered the final question correctly!") || string.endsWith("chose the wrong answer! I shall never forget this moment of misrememberance."))) {
            this.cleanup();
            return;
        }
        if (!this.bLD) {
            if (string.toLowerCase(Locale.ROOT).contains("[STATUE] Oruo the Omniscient".toLowerCase(Locale.ROOT))) {
                this.bLD = true;
            }
        } else {
            Pair<Boolean, String> pair;
            if (string.trim().contains("Question #")) {
                this.bLE = true;
                this.bLG = null;
                return;
            }
            if (this.bLG == null && this.bLE && (pair = this.iV(string)).getA().booleanValue()) {
                this.bLG = pair.getB();
                this.bLF = this.bLG.equalsIgnoreCase("What SkyBlock year is it?") ? Collections.singletonList("Year " + asA.baT()) : this.iW(this.bLG);
            }
        }
    }

    public Pair<Boolean, String> iV(String string) {
        string = string.trim();
        for (Map.Entry<String, List<String>> entry : this.bLC.entrySet()) {
            if (!string.contains(entry.getKey())) continue;
            return Pair.of(true, string);
        }
        return Pair.of(false, null);
    }

    public List<String> aUY() {
        if (this.bLF != null) {
            return this.bLF;
        }
        return this.iW(this.bLG);
    }

    public List<String> iW(String string) {
        if (string == null) {
            return null;
        }
        string = string.trim();
        Map.Entry<String, List<String>> entry = null;
        for (Map.Entry<String, List<String>> entry2 : this.bLC.entrySet()) {
            if (!entry2.getKey().equalsIgnoreCase(string)) continue;
            entry = entry2;
            break;
        }
        if (entry == null) {
            return null;
        }
        return (List)entry.getValue();
    }

    public boolean aUZ() {
        return this.bLD && this.bLE && this.isEnabled();
    }

    public String o(String string, boolean bl2) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        char c2 = bl2 ? ais2.triviaChatHighlightColor.getCode() : ais2.triviaHoloHighlightColor.getCode();
        String string2 = string;
        for (String string3 : this.bLF) {
            int n2;
            if (!string.contains(string3) || (n2 = string.indexOf(string3)) == -1) continue;
            String string4 = string.substring(0, n2);
            String string5 = WY.getLastColors(string4);
            string2 = string4 + "\u00a7r\u00a7" + c2 + string2.substring(n2, n2 + string3.length()) + "\u00a7r" + string5 + string2.substring(n2 + string3.length());
        }
        return string2;
    }

    public Xl a(Xl xl2, boolean bl2) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        WY wY2 = bl2 ? ais2.triviaChatHighlightColor : ais2.triviaHoloHighlightColor;
        xl2 = xl2.aju();
        xl2 = this.a(null, xl2, wY2);
        return xl2;
    }

    private Xl a(Xl xl2, Xl xl3, WY wY2) {
        List<Xl> list;
        ArrayList<Xl> arrayList = new ArrayList<Xl>(xl3.ajr());
        ListIterator<Xl> listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            list = this.b(xl3, (Xl)listIterator.next(), wY2);
            listIterator.remove();
            for (Xl xl4 : list) {
                listIterator.add(xl4);
            }
        }
        xl3.ajs();
        for (Xl xl5 : arrayList) {
            xl3.s(xl5);
        }
        list = this.c(xl2, xl3, wY2);
        if (list != null) {
            Xl xl6 = ab.bBa();
            for (Xl xl7 : list) {
                xl6.s(xl7);
            }
            return xl6;
        }
        return xl3;
    }

    private List<Xl> b(Xl xl2, Xl xl3, WY wY2) {
        List<Xl> list = this.c(xl2, xl3, wY2);
        if (list != null) {
            return list;
        }
        return Collections.singletonList(this.a(xl2, xl3, wY2));
    }

    private List<Xl> c(Xl xl2, Xl xl3, WY wY2) {
        String string = xl3.getString();
        for (String string2 : this.bLF) {
            int n2 = string.indexOf(string2);
            if (n2 == -1) continue;
            Xu xu2 = xl2 == null ? null : xl2.ajw();
            Xu xu3 = xl3.ajw();
            Xl xl4 = ab.mp(string.substring(0, n2));
            xl4.c(xu3.ajK().d(xu2));
            Xl xl5 = ab.mp(string2);
            xl5.c(xl5.ajw().f(wY2));
            Xl xl6 = ab.mp(string.substring(n2 + string2.length()));
            xl6.c(xu3.ajK().d(xu2));
            return Arrays.asList(xl4, xl5, xl6);
        }
        return null;
    }

    private void aVa() {
        t.c(bLA, a2 -> {
            if (!a2.isSuccess()) {
                this.aVb();
                LOGGER.error("An error occurred while trying to load the trivia answers file!");
                return;
            }
            try {
                this.bLC = (Map)db.iQ.fromJson(a2.getContent(), new aA(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("Failed to parse trivia answers", (Throwable)exception);
            }
        });
    }

    private void aVb() {
        try (InputStream inputStream = x.getResourceAsStream(bLB);){
            if (inputStream == null) {
                LOGGER.error("Failed to load fallback trivia answers file!");
                return;
            }
            try (BufferedReader bufferedReader = x.j(inputStream);){
                this.bLC = (Map)db.iQ.fromJson((Reader)bufferedReader, new aB(this).getType());
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to parse trivia answers", (Throwable)exception);
        }
    }

    private void cleanup() {
        this.bLG = null;
        this.bLE = false;
        this.bLD = false;
    }
}

