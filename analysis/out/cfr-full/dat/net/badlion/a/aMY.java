/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.aBN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.amz;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.fT;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amy
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(amy.class);
    private final AtomicBoolean bxD = new AtomicBoolean(false);
    private long bxE = 0L;
    private String bxF = null;
    private String bxG = null;
    private Set<String> bxH = new HashSet<String>();
    private long bxI = asA.baZ();

    public String aNg() {
        return this.bxF;
    }

    public boolean a(c c2) {
        return this.bxH.contains(c2.getName());
    }

    @Deprecated
    public String aNh() {
        return this.bxG;
    }

    @aiG
    private void e(fT fT2) {
        if (this.bxD.get()) {
            return;
        }
        long l2 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis();
        if (l2 - this.bxE < 30000L) {
            return;
        }
        if (this.bxF == null) {
            this.bxD.set(true);
            this.bxE = l2;
            db.jp.l(new b(false, null));
            return;
        }
        if (l2 > this.bxI) {
            this.bxE = l2;
            db.jp.l(new b(true, null));
        }
    }

    @aBN
    private static class net.badlion.a.amy$a {
        public boolean success;
        public a mayor = new a(null);

        private cfr_renamed_3() {
        }

        @aBN
        private static class b {
            public String name = "";
            public boolean minister;

            private b() {
            }

            /* synthetic */ b(amz amz2) {
                this();
            }
        }

        @aBN
        private static class c {
            public b perk = new b(null);

            private c() {
            }

            /* synthetic */ c(amz amz2) {
                this();
            }
        }

        @aBN
        private static class a {
            public String key = "";
            public String name = "";
            public List<b> perks = new ArrayList<b>();
            public c minister = new c(null);

            private a() {
            }

            /* synthetic */ a(amz amz2) {
                this();
            }
        }
    }

    private class b
    implements Runnable {
        private final boolean bxJ;

        private b(boolean bl2) {
            this.bxJ = bl2;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public void run() {
            HttpURLConnection httpURLConnection = null;
            try {
                a a2;
                httpURLConnection = (HttpURLConnection)new URL("https://api.hypixel.net/resources/skyblock/election").openConnection();
                httpURLConnection.setDoOutput(true);
                try (InputStream inputStream = httpURLConnection.getInputStream();){
                    a2 = (a)db.iR.fromJson((Reader)new InputStreamReader(inputStream), a.class);
                }
                if (!a2.success) {
                    throw new IllegalStateException("Success is false");
                }
                LOGGER.debug("Found skyblock mayor: " + a2.mayor.name + " (" + a2.mayor.key + ")");
                if (this.bxJ) {
                    if (a2.mayor.key.equals(amy.this.bxF)) {
                        return;
                    }
                    amy.this.bxI = asA.baZ();
                }
                amy.this.bxF = a2.mayor.key;
                amy.this.bxG = a2.mayor.name;
                amy.this.bxH = Stream.concat(a2.mayor.perks.stream(), Stream.of(a2.mayor.minister.perk)).map(b2 -> b2.name).collect(Collectors.toSet());
            }
            catch (Exception exception) {
                LOGGER.warn("Failed to fetch skyblock mayor: " + exception.getMessage(), (Throwable)exception);
            }
            finally {
                amy.this.bxD.set(false);
                try {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
                catch (Exception exception) {}
            }
        }

        /* synthetic */ b(boolean bl2, amz amz2) {
            this(bl2);
        }
    }

    public static enum c {
        SLAYER_EXP_BUFF("Slayer XP Buff"),
        FISHING_FESTIVAL("Fishing Festival"),
        EXTRA_EVENT("Extra Event"),
        MYTHOLOGICAL_RITUAL("Mythological Ritual"),
        PET_EXP_BUFF("Pet XP Buff"),
        EZPZ("EZPZ");

        private final String name;

        private c(String string2) {
            this.name = string2;
        }

        public String getName() {
            return this.name;
        }
    }
}

