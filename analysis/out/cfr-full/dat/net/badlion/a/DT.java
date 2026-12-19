/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.badlion.a.LC;
import net.badlion.a.aGC;
import net.badlion.a.aGD;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.a.du;
import net.badlion.a.dv;
import net.badlion.a.qk;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dt {
    private static final Logger LOGGER = LogManager.getLogger(dt.class);
    private static boolean mp = false;
    private static boolean enabled = false;
    private static boolean mq;
    private static boolean mr;
    private static boolean ms;
    public static boolean mt;
    private static long mu;
    private static b mv;
    private static b mw;
    private static long mx;
    private static long my;
    private static int runCount;

    public static boolean isEnabled() {
        return enabled && db.minecraft.isMainThread();
    }

    public static void w(String string) {
        b b2;
        if (!enabled || !db.minecraft.isMainThread()) {
            return;
        }
        if (mw == null) {
            mw = mv;
        }
        if ((b2 = (b)dt.mw.gu().get(string)) == null) {
            b2 = new b(string, mw);
            dt.mw.gu().put(string, b2);
        }
        mw = b2;
        b2.start();
    }

    public static void x(String string) {
        if (!enabled || !db.minecraft.isMainThread()) {
            return;
        }
        mw.end();
        if (mw.gv() != null) {
            mw = mw.gv();
        }
    }

    public static void y(String string) {
        dt.x(null);
        dt.w(string);
    }

    public static void gm() {
        if (mp) {
            mp = false;
            enabled = true;
            mu = System.currentTimeMillis();
        }
        if (!enabled) {
            return;
        }
        mv.start();
    }

    public static void gn() {
        if (!enabled) {
            return;
        }
        mv.end();
        if (System.currentTimeMillis() - mu > mx) {
            if (mq) {
                db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Profiler Test Complete", new Object[0])).a(aHH.a.INFO).byS());
            }
            dt.mw.gt();
            b b2 = mw;
            mw = null;
            mv = new b("base", null);
            enabled = false;
            if (!ms) {
                return;
            }
            String string = db.iR.toJson((Object)b2);
            aGC aGC2 = new aGC(string, aGD.TIMINGS, db.getInstance().getWrapper().getBlcVersion(), db.minecraft.getVersionName(), Launch.OPTIFINE_LOADED, Launch.OPTIFINE_VERSION, "");
            String string2 = db.iR.toJson((Object)aGC2);
            db.getInstance().getWrapper().crashData(string2);
        }
    }

    public static Map<String, String> go() {
        b b2 = (b)dt.mv.gu().get("render");
        if (b2 == null) {
            return null;
        }
        b b3 = (b)b2.gu().get("entityrenderer");
        if (b3 == null) {
            return null;
        }
        b b4 = (b)b3.gu().get("render-world");
        if (b4 == null) {
            return null;
        }
        b b5 = (b)b4.gu().get("ingame-gui");
        if (b5 == null) {
            return null;
        }
        String string = "event-" + net.badlion.clientcommon.event.a.RENDER_GAME.getDescriptor();
        b b6 = (b)b5.gu().get(string);
        if (b6 == null) {
            return null;
        }
        Map map = b6.gu();
        HashMap<String, String> hashMap = new HashMap<String, String>(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String string2 = (String)entry.getKey();
            String string3 = string2.substring(4);
            hashMap.put(string3, ((b)entry.getValue()).mK);
        }
        return hashMap;
    }

    public static void enable() {
        dt.a(false, TimeUnit.SECONDS.toMillis(60L), false, true);
    }

    public static void a(boolean bl3, long l2, boolean bl4, boolean bl5) {
        boolean bl6;
        boolean bl7 = bl6 = mr && enabled;
        if (!mp && !enabled || bl6) {
            Runnable runnable = () -> {
                long l3 = System.currentTimeMillis();
                if (my == -1L || l3 - my >= TimeUnit.HOURS.toMillis(1L)) {
                    my = l3;
                    runCount = 0;
                }
                if (runCount == 5) {
                    if (!bl3) {
                        db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Rate limit reached. Try again in an hour.", new Object[0])).a(aHH.a.ERROR).byS());
                    }
                    return;
                }
                ++runCount;
                if (bl6) {
                    mx = 0L;
                    dt.gn();
                    mt = true;
                } else {
                    mt = false;
                }
                mp = true;
                ms = bl5;
                mx = l2;
                mr = bl4;
                mq = !bl3;
            };
            if (bl3) {
                runnable.run();
                return;
            }
            db.getInstance().fI().d(new qk(LC.b("Badlion Profiler", new Object[0]), LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"), LC.b("Ok", new Object[0]), LC.b("Cancel", new Object[0]), bl2 -> {
                if (bl2.booleanValue()) {
                    runnable.run();
                }
            }));
        } else {
            db.getInstance().fJ().a(new aHI().lM("Badlion Profiler").lN(LC.b("Profiler already running, wait 1 minute and try again.", new Object[0])).a(aHH.a.ERROR).byS());
        }
    }

    static {
        mv = new b("base", null);
        mw = null;
        mx = 30000L;
        my = -1L;
        runCount = 0;
    }

    public static class c {
        private int size;
        private long mO = 0L;
        private int index = 0;

        private c(int n2) {
            this.size = n2;
        }

        public void add(long l2) {
            this.mO += l2;
            if (this.index >= this.size) {
                this.mO -= this.getAverage();
            } else {
                ++this.index;
            }
        }

        public long getAverage() {
            if (this.index == 0) {
                return 0L;
            }
            return this.mO / (long)this.index;
        }

        /* synthetic */ c(int n2, du du2) {
            this(n2);
        }
    }

    public static class b {
        private transient b mA;
        private transient long mu;
        private transient c mB = new c(10000, null);
        private transient long mC;
        private transient long mD;
        private transient long mE = Long.MAX_VALUE;
        private transient long mF;
        private transient Map<String, b> mG;
        private String name;
        private String last;
        private String mH;
        private String mI;
        private String mJ;
        private String mK;
        private long mL;
        private List<b> mz;
        private List<a> mM;

        public b(String string, b b2) {
            this.name = string;
            this.mA = b2;
        }

        public void start() {
            this.mu = System.nanoTime();
            ++this.mL;
        }

        public void end() {
            this.mC = System.nanoTime() - this.mu;
            if (this.mC < this.mE) {
                this.mE = this.mC;
            }
            this.mF += this.mC;
            this.mB.add(this.mC);
            if (this.mC > this.mD) {
                this.mD = this.mC;
                if (this.equals(mv)) {
                    mw.gt();
                    a a2 = new a(mw);
                    if (ms) {
                        LOGGER.info("BLC PROFILER: MAX ROOT TIME: " + this.mH);
                        LOGGER.info(db.iR.toJson((Object)a2));
                    }
                    if (this.mM == null) {
                        this.mM = new ArrayList<a>();
                    }
                    this.mM.add(a2);
                }
            }
        }

        private void gt() {
            this.last = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mC / 1000000.0f));
            this.mH = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mD / 1000000.0f));
            this.mI = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mE / 1000000.0f));
            this.mJ = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mF / 1000000.0f));
            this.mK = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mB.getAverage() / 1000000.0f));
            if (this.mG != null) {
                this.mz = new ArrayList<b>();
                this.mz.addAll(this.gu().values());
                Collections.sort(this.mz, new dv(this));
                for (b b2 : this.mz) {
                    b2.gt();
                }
            }
        }

        private Map<String, b> gu() {
            if (this.mG == null) {
                this.mG = new HashMap<String, b>();
            }
            return this.mG;
        }

        public b gv() {
            return this.mA;
        }

        static /* synthetic */ c g(b b2) {
            return b2.mB;
        }
    }

    public static class a {
        private String name;
        private String last;
        private List<a> mz;

        public a(b b2) {
            this.name = b2.name;
            this.last = b2.last;
            if (b2.mz != null && !b2.mz.isEmpty()) {
                this.mz = new ArrayList<a>();
                for (b b3 : b2.mz) {
                    this.mz.add(new a(b3));
                }
            }
        }
    }
}

