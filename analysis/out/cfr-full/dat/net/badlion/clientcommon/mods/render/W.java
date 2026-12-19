/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.render;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WT;
import net.badlion.a.WY;
import net.badlion.a.Wx;
import net.badlion.a.XU;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aKv;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.fG;
import net.badlion.a.fj;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.x;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.t;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class w
extends Ys {
    private static final XU[] bZD = new XU[]{XU.RED, XU.BLUE, XU.LIME, XU.YELLOW, XU.LIGHT_BLUE, XU.WHITE, XU.PINK, XU.GRAY};
    private static final Logger LOGGER = LogManager.getLogger(w.class);
    private static final Map<String, a> bZE = new HashMap<String, a>();
    private final transient Map<WT, XU> bZF = new ConcurrentHashMap<WT, XU>();
    private transient String bZG;
    private transient boolean bZH;
    @aBX(bpW="4.0")
    @aBP
    private XU practiceColor = XU.CYAN;

    public w() {
        super(LC.cW("Bed Colors"), LC.cW("Changes bed colors depending on teams"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(128, 128);
        this.names.addAll(Arrays.asList("Hypixel", "Colored Beds"));
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cos);
    }

    @Override
    public void init() {
        super.init();
        w.aTL();
        this.registerEvent(net.badlion.clientcommon.event.a.SCORE_BOARD_UPDATE_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.COLOR).a(new YN[]{new Ze<XU>(LC.b("Practice Color", new Object[0]), this.practiceColor, bZD, xU2 -> {
            this.practiceColor = xU2;
        }, xU2 -> xU2.getName().toUpperCase(Locale.ROOT).replace("_", " "))});
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.practiceColor = XU.CYAN;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        Event event2;
        if (event instanceof fG) {
            event2 = (fG)event;
            object2 = ((fG)event2).ly();
            object = object2.dr(1);
            if (object == null) {
                this.bZH = false;
                Wx wx2 = object2.es("BForeboard");
                if (wx2 != null) {
                    String string = WY.getTextWithoutFormattingCodes(wx2.getDisplayName());
                    this.bZH = string.equals("BED WARS PRACTICE");
                }
                return;
            }
            String string = WY.getTextWithoutFormattingCodes(object.getDisplayName());
            this.bZH = string.equals("BED WARS");
        }
        if (event instanceof fj) {
            event2 = (fj)event;
            object2 = ((fj)event2).kQ();
            if (object2 == null || !Objects.equals("BEDWARS", ((aKv.b)object2).bEk())) {
                this.bZG = null;
                return;
            }
            object = ((aKv.b)object2).beL();
            if (object == null) {
                return;
            }
            this.bZG = ((String)object).toLowerCase(Locale.ROOT);
        }
        super.onEvent(event);
    }

    public boolean gi(boolean bl2) {
        return this.bZH && bl2 && this.isEnabled();
    }

    @Nullable
    public XU a(WT wT2) {
        if ("practice".equals(this.bZG)) {
            return this.practiceColor;
        }
        a a2 = bZE.get(this.bZG);
        if (a2 == null) {
            return null;
        }
        XU xU2 = (XU)((Object)a2.bZI.get(wT2));
        if (xU2 == null) {
            return null;
        }
        this.bZF.put(wT2, xU2);
        return xU2;
    }

    @Nullable
    public XU a(boolean bl2, int n2, int n3) {
        if (this.isEnabled() || this.bZG == null || !bl2) {
            return null;
        }
        return this.bZF.get(new WT(n2 >> 4, n3 >> 4));
    }

    private static void aTL() {
        if (!bZE.isEmpty()) {
            return;
        }
        t.c("https://assets.badlion.net/mods/bedwarsbedsv2.json", a2 -> {
            b[] bArray;
            if (!a2.isSuccess()) {
                LOGGER.error("[BedwarsBeds] Loading data response is null: {}", (Object)a2.bAr());
                return;
            }
            for (b b2 : bArray = (b[])db.iQ.fromJson(a2.getContent(), b[].class)) {
                a a3 = new a(null);
                int n2 = 0;
                int n3 = 0;
                w.a(b2, n3, a3, n2);
                for (String string : b2.bZJ) {
                    bZE.put(string.toLowerCase(Locale.ROOT), a3);
                }
            }
            LOGGER.info("[BedwarsBeds] Loaded data {}", (Object)bZE.size());
        });
    }

    private static void a(b b2, int n2, a a2, int n3) {
        while (n2 < b2.bZK.size()) {
            int n4 = 2;
            Object e2 = b2.bZK.get(n2);
            if (e2 instanceof String) {
                n4 = Integer.parseInt((String)e2);
            }
            for (int i2 = ++n2; i2 < n2 + n4; i2 += 2) {
                Object e3 = b2.bZK.get(i2);
                Object e4 = b2.bZK.get(i2 + 1);
                if (!(e3 instanceof Double) || !(e4 instanceof Double)) continue;
                int n5 = ((Double)e3).intValue();
                int n6 = ((Double)e4).intValue();
                a2.bZI.put(new WT(n5, n6), bZD[n3]);
            }
            n2 += n4;
            ++n3;
        }
    }

    private static class a {
        private final Map<WT, XU> bZI = new HashMap<WT, XU>();

        private a() {
        }

        /* synthetic */ a(x x2) {
            this();
        }
    }

    private static class b {
        @SerializedName(value="map")
        private final List<String> bZJ = new ArrayList<String>();
        @SerializedName(value="c")
        private final List<Object> bZK = new ArrayList<Object>();

        private b() {
        }
    }
}

