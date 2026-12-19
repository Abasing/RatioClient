/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.UP;
import net.badlion.a.aBN;
import net.badlion.a.aBz;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBy
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(aBy.class);
    private volatile long crG = -1L;
    private int crH = 0;

    public aBy() {
        super("HypixelLookupThread");
    }

    public void biu() {
        this.crG = System.currentTimeMillis() + 1000L;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (true) {
            if (!db.iS.atA() || db.iS.bEa() || this.crG == -1L || System.currentTimeMillis() < this.crG) {
                try {
                    Thread.sleep(500L);
                }
                catch (InterruptedException interruptedException) {}
                continue;
            }
            this.crG = -1L;
            boolean bl2 = false;
            try {
                UP uP2 = db.minecraft.UP();
                UUID uUID = uP2.WI();
                String string = uP2.getName();
                a a2 = new a(null);
                a2.uuid = uUID;
                String string2 = db.getInstance().getWrapper().getHypixelData(db.iR.toJson((Object)a2));
                b b2 = (b)db.iR.fromJson(string2, b.class);
                bl2 = true;
                if (b2.success) {
                    LOGGER.info("Guild Lookup Success: {} members", (Object)b2.data.guildMembers.size());
                    db.jp.m(new aBz(this, b2, uUID, string));
                } else {
                    LOGGER.info("Guild Lookup Failed (not in a guild?)");
                }
            }
            catch (Exception exception) {
                LOGGER.info("Lookup Error: " + exception.getMessage());
            }
            finally {
                if (!bl2) {
                    LOGGER.info("Lookup attempt {} failed", (Object)(this.crH + 1));
                    if (++this.crH == 3) {
                        this.crH = 0;
                    } else {
                        this.crG = System.currentTimeMillis();
                    }
                } else {
                    this.crH = 0;
                }
            }
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                return;
            }
        }
    }

    @aBN
    private static class b {
        public boolean success;
        public a data = new a();

        private b() {
        }

        @aBN
        public static class a {
            public List<UUID> guildMembers = new ArrayList<UUID>();
        }
    }

    @aBN
    private static class a {
        public UUID uuid;
        public String type = "GUILD_DATA";

        private a() {
        }

        /* synthetic */ a(aBz aBz2) {
            this();
        }
    }
}

