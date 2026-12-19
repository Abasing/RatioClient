/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.primitives.Longs
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.primitives.Longs;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPOutputStream;
import net.badlion.a.UW;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.aBN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eP;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.p;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.q;
import net.badlion.clientcommon.util.ab;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class o
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(o.class);
    private final Cache<Long, c.a.a> blb = Caffeine.newBuilder().expireAfterAccess(15L, TimeUnit.MINUTES).build();
    private final Cache<Integer, Long> blc = Caffeine.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
    private final Cache<Long, Boolean> bld = Caffeine.newBuilder().expireAfterWrite(2L, TimeUnit.MINUTES).build();
    private final Set<Long> ble = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<Object> blf = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Xl.b blg;
    private final Runnable blh;
    private volatile boolean bli = false;
    private final AtomicBoolean blj = new AtomicBoolean(false);

    public o() {
        this.blg = a2 -> {
            List<d> list = this.gJ(a2.text);
            if (list.isEmpty()) {
                return Collections.singletonList(a2);
            }
            ArrayList<Xl.a> arrayList = new ArrayList<Xl.a>();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                int n2;
                d d2 = list.get(i2);
                d d3 = i2 == 0 ? null : list.get(i2 - 1);
                d d4 = i2 == list.size() - 1 ? null : list.get(i2 + 1);
                c.a.a a3 = (c.a.a)this.blb.getIfPresent((Object)d2.itemId);
                arrayList.add(new Xl.a(a2.text.substring(d3 == null ? 0 : d3.endIndex + 1, d2.startIndex), a2.aNY));
                if (a3 != null) {
                    for (Xl.a a4 : a3.itemComponent) {
                        arrayList.add(a4);
                    }
                } else {
                    arrayList.add(new Xl.a(a2.text.substring(d2.startIndex, d2.endIndex + 1), a2.aNY));
                }
                int n3 = n2 = d4 == null ? a2.text.length() : d4.startIndex;
                if (d4 != null) continue;
                arrayList.add(new Xl.a(a2.text.substring(d2.endIndex + 1, n2), a2.aNY));
            }
            return arrayList;
        };
        this.blh = new p(this);
    }

    private void a(Vg vg2, e e2) {
        b b2;
        long l2 = System.currentTimeMillis();
        try {
            b2 = new b(vg2);
        }
        catch (IOException iOException) {
            LOGGER.throwing((Throwable)iOException);
            e2.aEY();
            return;
        }
        int n2 = Arrays.hashCode(b2.data);
        Long l3 = (Long)this.blc.getIfPresent((Object)n2);
        if (l3 != null) {
            e2.c(-1L, l3);
            return;
        }
        Object object = vg2.aaV();
        if (!this.blf.add(object)) {
            return;
        }
        db.jp.l(() -> {
            try {
                String string = db.iR.toJson((Object)b2);
                c c2 = null;
                if (c2 == null) {
                    c2 = (c)db.iR.fromJson(db.getInstance().getWrapper().getHypixelData(string), c.class);
                }
                if (!c2.success || c2.data == null || c2.data.itemId == -1L) {
                    LOGGER.warn("Item share failed {}", (Object)string);
                    e2.aEY();
                    return;
                }
                c.a.a a2 = new c.a.a();
                a2.itemComponent = this.I(vg2);
                long l3 = c2.data.itemId;
                this.blb.put((Object)l3, (Object)a2);
                this.blc.put((Object)n2, (Object)l3);
                e2.c(System.currentTimeMillis() - l2, l3);
            }
            finally {
                this.blf.remove(object);
            }
        });
    }

    private void E(long l2) {
        if (this.bld.getIfPresent((Object)l2) != null) {
            return;
        }
        if (!this.ble.add(l2)) {
            return;
        }
        db.jp.l(() -> {
            try {
                a a2 = new a(l2);
                String string = db.getInstance().getWrapper().getHypixelData(db.iR.toJson((Object)a2));
                c c2 = (c)db.iR.fromJson(string, c.class);
                if (!c2.success || c2.data == null || c2.data.itemInfo == null) {
                    LOGGER.info("Item lookup for id {} failed", (Object)l2);
                    this.bld.put((Object)l2, (Object)Boolean.TRUE);
                    return;
                }
                try {
                    VN vN2 = db.minecraft.Vp().f(new ByteArrayInputStream(c2.data.itemInfo.data));
                    Vg vg2 = db.minecraft.UW().a(vN2);
                    vg2.e(vN2);
                    c2.data.itemInfo.itemComponent = this.I(vg2);
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                this.blb.put((Object)l2, (Object)c2.data.itemInfo);
                this.aEX();
            }
            finally {
                this.ble.remove(l2);
            }
        });
    }

    @aiG
    private void a(eP eP2) {
        if (aiP.getSkyblockAddons().shareItemInfo.isFalse()) {
            return;
        }
        Vg vg2 = db.minecraft.UP().YD();
        if (vg2.isEmpty()) {
            return;
        }
        String string = eP2.kH();
        if (!string.contains("[item]")) {
            return;
        }
        db.minecraft.UT().aft().ep(string);
        eP2.setCancelled(true);
        String string2 = vg2.aaQ().ajp();
        this.a(vg2, new q(this, string2, string));
    }

    @aiG
    private void e(eO eO2) {
        String string = eO2.kE().ajp();
        List<d> list = this.gJ(string);
        if (list.isEmpty()) {
            return;
        }
        boolean bl2 = true;
        for (d d2 : list) {
            if (this.blb.getIfPresent((Object)d2.itemId) != null) continue;
            this.E(d2.itemId);
            bl2 = false;
        }
        if (bl2) {
            this.aEX();
        }
    }

    private void aEX() {
        this.blj.set(true);
        if (!this.bli) {
            this.bli = true;
            this.blh.run();
        }
    }

    private List<d> gJ(String string) {
        ArrayList<d> arrayList = new ArrayList<d>();
        int n2 = 0;
        int n3;
        while ((n3 = string.indexOf("[blcitem-")) != -1) {
            int n4 = string.indexOf("]", n3);
            if (n4 == -1) {
                int n5 = string.length();
                string = string.substring(n3 + "[blcitem-".length());
                n2 += n5 - string.length();
                continue;
            }
            String string2 = string.substring(n3 + 1, n4);
            string2 = string2.substring("blcitem-".length());
            long l2 = -1L;
            try {
                l2 = Long.parseLong(string2);
            }
            catch (Exception exception) {
                // empty catch block
            }
            if (l2 != -1L) {
                arrayList.add(new d(n2 + n3, n2 + n4, l2));
            }
            int n6 = string.length();
            string = string.substring(n4 + 1);
            n2 += n6 - string.length();
        }
        return arrayList;
    }

    private Xl I(Vg vg2) {
        Xl xl2 = ab.a((Object)((Object)WY.WHITE) + "[", WY.WHITE);
        Xl xl3 = ab.mp(vg2.getDisplayName());
        xl2.s(xl3);
        xl3.s(ab.a((Object)((Object)WY.WHITE) + "]", WY.WHITE));
        List<Xl> list = vg2.abb();
        if (!list.isEmpty()) {
            Xl xl4 = db.jd.dU("");
            for (int i2 = 0; i2 < list.size(); ++i2) {
                Xl xl5 = list.get(i2);
                if (i2 != list.size() - 1) {
                    xl5.s(ab.l('\n'));
                }
                xl4.s(xl5);
            }
            Xu xu2 = xl3.ajw();
            xu2.c(UW.a.SHOW_TEXT, xl4);
            xl3.c(xu2);
        }
        return xl2;
    }

    static /* synthetic */ AtomicBoolean a(o o2) {
        return o2.blj;
    }

    static /* synthetic */ Runnable b(o o2) {
        return o2.blh;
    }

    static /* synthetic */ Xl.b c(o o2) {
        return o2.blg;
    }

    @aBN
    public static class c {
        private boolean success;
        private a data = new a();

        @aBN
        public static class net.badlion.clientcommon.mods.misc.skyblockaddons.manager.o$c$a {
            private long itemId = -1L;
            private a itemInfo = new a();

            @aBN
            public static class a {
                private byte[] data;
                private transient Xl itemComponent;
            }
        }
    }

    @aBN
    public static class a {
        private final String type = "ITEM_CACHE_LOOKUP";
        private final byte[] data;

        public a(long l2) {
            this.data = Longs.toByteArray((long)l2);
        }
    }

    @aBN
    public static class b {
        private final String type = "ITEM_CACHE";
        private final byte[] data;

        public b(Vg vg2) {
            VN vN2 = vg2.aaN();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(new GZIPOutputStream(byteArrayOutputStream));
            vN2.a("stack", dataOutputStream);
            dataOutputStream.close();
            byteArrayOutputStream.close();
            this.data = byteArrayOutputStream.toByteArray();
        }
    }

    private static interface e {
        public void c(long var1, long var3);

        public void aEY();
    }

    private static class d {
        public final int startIndex;
        public final int endIndex;
        public final long itemId;

        public d(int n2, int n3, long l2) {
            this.startIndex = n2;
            this.endIndex = n3;
            this.itemId = l2;
        }
    }
}

