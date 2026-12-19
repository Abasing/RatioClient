/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.render;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aKv;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fJ;
import net.badlion.a.fM;
import net.badlion.a.fo;
import net.badlion.a.fq;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.dk;
import net.badlion.clientcommon.mods.render.dl;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dj
extends bF {
    private static final Logger LOGGER = LogManager.getLogger(dj.class);
    private final transient Map<Long, b> bIO;
    private final transient Map<Long, b> cfg;
    private final transient Cache<String, Map<Long, b>> cfh;
    private transient long cfi;
    private transient boolean cfj;
    @aBP
    private final aCN textColor = new aCN(-1);
    @aBP
    private final MutableBoolean shortFormat = new MutableBoolean(false);
    @aBP
    private final MutableBoolean reversedOrder = new MutableBoolean(false);
    @aBP
    private final MutableBoolean reversedText = new MutableBoolean(false);

    public dj() {
        super(LC.cW("Timers"), LC.cW("Mod for displaying timers."), false, Yv.HYPIXEL);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013896500-Timers-Mod");
        this.bIO = Collections.synchronizedSortedMap(new TreeMap());
        this.cfg = new TreeMap<Long, b>();
        this.cfh = Caffeine.newBuilder().expireAfterWrite(15L, TimeUnit.MINUTES).build();
        this.cfi = 0L;
        this.iconDimension = new aU(76, 84);
        this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 1.0f, 0.5f, 200.0f, 200.0f, 1920, 1080));
        this.cfg.put(1L, new b(LC.cW("Iron Timer"), db.minecraft.UW().b(Vl.IRON_INGOT), true, 10L, -1L, null));
        this.cfg.put(2L, new b(LC.cW("Gold Timer"), db.minecraft.UW().b(Vl.GOLD_INGOT), true, 20L, -1L, null));
        this.cfg.put(3L, new b(LC.cW("Diamond Timer"), db.minecraft.UW().b(Vl.DIAMOND), true, 30L, -1L, null));
        this.cfg.put(4L, new b(LC.cW("Emerald Timer"), db.minecraft.UW().b(Vl.EMERALD), true, 40L, -1L, null));
        this.cfg.put(5L, new b(LC.cW("Obsidian Timer"), db.minecraft.UW().b(UX.OBSIDIAN), true, 1300L, -1L, null));
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cos);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
        this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
        super.init();
    }

    @Override
    public void reset() {
        this.getGraphicModeSettings().iG().setValue(false);
        this.textColor.setColor(-1);
        this.textColor.setEnabled(true);
        this.textColor.d(aCN.a.STATIC);
        this.shortFormat.setValue(false);
        this.reversedOrder.setValue(false);
        this.reversedText.setValue(false);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YQ yQ3 = yO2.a(YJ.COLOR);
        yQ2.a(new Zh(LC.b("Short Format", new Object[0]), this.shortFormat), new Zh(LC.b("Reversed Order", new Object[0]), this.reversedOrder), new Zh(LC.b("Reversed Text", new Object[0]), this.reversedText), db.eX() ? null : new Zh(LC.b("Text Shadow", new Object[0]), this.graphicModeSettings.jp(), new dk(this)), db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.graphicModeSettings.iG()), db.eX() ? null : new Zh(LC.b("Vanilla Font", new Object[0]), this.graphicModeSettings.jq(), new dl(this)));
        yQ3.a(new YN[]{new Zj(LC.b("Text", new Object[0]), this.textColor)});
        return yO2.r(this);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        Map<Long, b> map;
        if (event instanceof fI || event instanceof fM || event instanceof fJ) {
            map = this.bIO;
            synchronized (map) {
                this.bIO.clear();
            }
            this.cfj = false;
            this.cfi = 0L;
        }
        if (event instanceof fo && ((fo)event).kw().lb() && System.currentTimeMillis() - this.cfi > 1000L) {
            map = this.bIO;
            synchronized (map) {
                String string = this.bgz();
                if (string != null && !this.bIO.isEmpty()) {
                    this.cfh.put((Object)string, new TreeMap<Long, b>(this.bIO));
                }
                this.bIO.clear();
            }
            db.getInstance().eY().bsL();
        }
        if (event instanceof fC && this.isEnabled()) {
            boolean bl2;
            this.textColor.awq();
            boolean bl3 = ((fC)event).lw() || db.getInstance().fD().isOpen();
            Map<Long, b> map2 = this.bIO;
            synchronized (map2) {
                bl2 = this.bIO.isEmpty();
            }
            if (!bl2 || bl3) {
                this.aDY();
                aF.glPushMatrix();
                aF.glScaled(2.0, 2.0, 1.0);
                float f2 = 2.0f * (float)this.getScaleY();
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                db.iW.adZ();
                boolean bl4 = this.reversedText.isTrue();
                int n2 = this.reversedOrder.isTrue() ? -20 : 20;
                Map.Entry<Long, b> entry = this.bIO;
                synchronized (entry) {
                    int n3 = this.reversedOrder.isTrue() ? ((bl3 ? this.cfg : this.bIO).size() - 1) * 20 : 0;
                    for (b b2 : (bl3 ? this.cfg : this.bIO).values()) {
                        String string;
                        long l2;
                        this.a(b2.item, bl4 ? 83 : 1, n3);
                        aF.glPushMatrix();
                        aF.glScalef(0.5f, 0.5f, 1.0f);
                        aF.glTranslatef(0.0f, 0.0f, 30.0f);
                        if (b2.getName() != null && this.shortFormat.isFalse()) {
                            int n4 = this.graphicModeSettings.iG().isTrue() ? (bl4 ? (int)(75.0f - db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, b2.getName()) / f2) : 21) : (bl4 ? 75 - db.minecraft.UO().cq(b2.getName()) : 20);
                            this.a(b2.renderStringId, (float)n4, (float)(n3 + 3), b2.getName(), this.textColor);
                        }
                        long l3 = l2 = b2.time != -1L ? (b2.currentTime + 19L) / 20L : (b2.currentTime + 999L) / 1000L;
                        if (b2.time >= 1200L || b2.time == 1L && b2.millis > 60000L) {
                            long l4 = l2 / 60L;
                            long l5 = l2 % 60L;
                            string = (l4 < 10L ? "0" : "") + l4 + ":" + (l5 < 10L ? "0" : "") + l5;
                        } else {
                            string = String.valueOf(l2);
                        }
                        float f3 = this.graphicModeSettings.iG().isTrue() ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / 2.0f / f2 : (float)db.minecraft.UO().cq(string) / 2.0f;
                        aF.glPushMatrix();
                        aF.glScalef(0.7f, 0.7f, 1.0f);
                        float f4 = (float)(bl4 ? 131 : 14) - f3;
                        float f5 = (int)((float)n3 / 0.7f) + 15;
                        this.a(b2.renderTimeStringId, f4, f5, string, this.textColor);
                        aF.glPopMatrix();
                        aF.glPopMatrix();
                        n3 += n2;
                    }
                }
                aF.glPopMatrix();
                this.aDZ();
            }
        }
        if (event instanceof fq) {
            LinkedList<Long> linkedList = new LinkedList<Long>();
            long l6 = System.currentTimeMillis();
            Map<Long, b> map3 = this.bIO;
            synchronized (map3) {
                for (Map.Entry<Long, b> entry : this.bIO.entrySet()) {
                    b b3 = entry.getValue();
                    if (b3.time != -1L) {
                        if (--b3.currentTime <= 0L) {
                            if (!b3.repeating) {
                                linkedList.add(entry.getKey());
                            } else {
                                b3.currentTime = b3.time;
                            }
                        }
                    } else {
                        long l7 = l6 - b3.lastTick;
                        b b4 = b3;
                        if ((b4.currentTime = b4.currentTime - l7) <= 0L) {
                            if (!b3.repeating) {
                                linkedList.add(entry.getKey());
                            } else {
                                b4 = b3;
                                b4.currentTime = b4.currentTime + b3.millis;
                            }
                        }
                    }
                    b3.lastTick = l6;
                }
                Iterator<Map.Entry<Long, b>> iterator = linkedList.iterator();
                while (iterator.hasNext()) {
                    long l8 = (Long)((Object)iterator.next());
                    this.bIO.remove(l8);
                }
            }
        }
        super.onEvent(event);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void kE(String string) {
        c c2;
        int n2 = string.indexOf("|");
        if (n2 == -1) {
            return;
        }
        String string2 = string.substring(0, n2);
        string = string.substring(n2 + 1);
        try {
            c2 = (c)db.iR.fromJson(string, c.class);
        }
        catch (Exception exception) {
            LOGGER.warn("Failed to parse Timer request : " + exception.getMessage());
            return;
        }
        Map<Long, b> map = this.bIO;
        synchronized (map) {
            switch (string2) {
                case "REGISTER": {
                    this.bIO.clear();
                    if (this.bgz() != null) {
                        this.cfh.invalidateAll();
                    }
                    if (this.isEnabled() || this.cfj) break;
                    db.getInstance().fJ().a(new aHI().lM(LC.b("Timers", new Object[0])).lN(LC.b("This server supports timers. Turn on the Timers mod to see them.", new Object[0])).a(aHH.a.INFO).byS());
                    this.cfj = true;
                    break;
                }
                case "CHANGE_WORLD": {
                    this.cfi = System.currentTimeMillis();
                    break;
                }
                case "ADD_TIMER": {
                    this.bgx();
                    try {
                        this.bIO.put(c2.id, new b(c2.name, db.minecraft.UW().h(c2.item), c2.repeating, c2.time, c2.millis, null));
                    }
                    catch (Exception exception) {
                        LOGGER.warn("Failed to parse Timer item : " + exception.getMessage());
                    }
                    break;
                }
                case "REMOVE_TIMER": {
                    this.bgx();
                    this.bIO.remove(c2.id);
                    break;
                }
                case "REMOVE_ALL_TIMERS": {
                    this.bgx();
                    this.bIO.clear();
                    break;
                }
                case "UPDATE_TIMER": {
                    this.bgy();
                    try {
                        b b2 = this.bIO.get(c2.id);
                        if (b2 == null) break;
                        b2.name = c2.name;
                        b2.nameTranslateable = false;
                        b2.item = db.minecraft.UW().h(c2.item);
                        b2.repeating = c2.repeating;
                        b2.time = c2.time;
                        b2.currentTime = c2.currentTime;
                        b2.millis = c2.millis;
                    }
                    catch (Exception exception) {
                        LOGGER.warn("Failed to parse Timer item : " + exception.getMessage());
                    }
                    break;
                }
                case "SYNC_TIMERS": {
                    this.bgy();
                    b b3 = this.bIO.get(c2.id);
                    if (b3 == null) break;
                    b3.currentTime = c2.time;
                }
            }
        }
    }

    private void bgx() {
        String string = this.bgz();
        if (string != null) {
            this.cfh.invalidate((Object)string);
        }
    }

    private void bgy() {
        Map map;
        String string = this.bgz();
        if (string != null && (map = (Map)this.cfh.getIfPresent((Object)string)) != null) {
            this.cfh.invalidate((Object)string);
            this.bIO.putAll(map);
        }
    }

    private String bgz() {
        boolean bl2;
        aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        aKv.b b2 = aKv2.atA() ? aKv2.bEb() : null;
        boolean bl3 = bl2 = b2 != null && b2.getServer() != null && b2.beL() != null && b2.bEk() != null && b2.bEk().equalsIgnoreCase("bedwars");
        if (bl2) {
            return b2.getServer();
        }
        return null;
    }

    public static class b {
        @aBP
        public boolean nameTranslateable;
        @aBP
        private String name;
        @aBP
        private Vg item;
        @aBP
        private boolean repeating;
        @aBP
        private long time;
        @aBP
        private long millis;
        @aBP
        private long currentTime;
        @aBP
        private long lastTick;
        @aBP
        private final MutableInt renderStringId = new MutableInt(-1);
        @aBP
        private final MutableInt renderTimeStringId = new MutableInt(-1);

        private b(String string, Vg vg2, boolean bl2, long l2, long l3) {
            this.name = string;
            this.nameTranslateable = true;
            this.item = vg2;
            this.repeating = bl2;
            this.time = l2;
            this.millis = l3;
            this.currentTime = l2 != -1L ? l2 : l3;
            this.lastTick = System.currentTimeMillis();
        }

        public String getName() {
            if (this.nameTranslateable && this.name != null) {
                return LC.translate(this.name, new Object[0]);
            }
            return this.name;
        }

        /* synthetic */ b(String string, Vg vg2, boolean bl2, long l2, long l3, dk dk2) {
            this(string, vg2, bl2, l2, l3);
        }
    }

    public static class a {
        @aBP
        long id;
        @aBP
        long time;
    }

    public static class c {
        @aBP
        long id;
        @aBP
        String name;
        @aBP
        Map<String, Object> item;
        @aBP
        boolean repeating;
        @aBP
        long time;
        @aBP
        long millis;
        @aBP
        long currentTime;
    }
}

