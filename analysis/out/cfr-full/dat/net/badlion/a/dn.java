/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.Executor;
import net.badlion.a._do;
import net.badlion.a.aBu;
import net.badlion.a.db;
import net.badlion.a.dl;
import net.badlion.a.dm;
import net.badlion.a.dp;
import net.badlion.a.dq;
import net.badlion.a.dr;
import net.badlion.a.dt;
import net.badlion.a.dw;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dn {
    private static final Logger LOGGER = LogManager.getLogger(dn.class);
    private static final long mj = 15000L;
    private static final Executor mk = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Analytics Manager").build());
    private long ml = 0L;
    private boolean init = true;
    private dm glData;
    private int mm = 0;
    private boolean mn = false;
    private final dw mo = new dw();

    public void tick() {
        try {
            if (this.init) {
                this.init = false;
                this.glData = db.getInstance().getWrapper().getGlData();
                String string = db.iQ.toJson((Object)this.glData);
                LOGGER.info("GL Debug:");
                LOGGER.info(string);
            }
            if (db.getInstance().eY().bsc() == null) {
                return;
            }
            long l2 = System.currentTimeMillis();
            if (l2 >= this.ml + 15000L) {
                this.ml = System.currentTimeMillis();
                this.q(this.mm % 4 == 0 && !dt.mt);
                ++this.mm;
                this.mn = false;
            }
            if (l2 >= this.ml + 15000L - 1000L && this.mm % 4 == 0 && db.minecraft.kA() != null && !this.mn) {
                if (!dt.isEnabled()) {
                    dt.a(true, 1000L, true, false);
                }
                this.mn = true;
            }
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
        }
        catch (Throwable throwable) {
            LOGGER.warn("Failed to send analytics : " + throwable.getMessage(), throwable);
        }
    }

    private void q(boolean bl2) {
        dl dl2 = this.r(bl2);
        if (this.glData != null) {
            dl2.a(this.glData);
        }
        mk.execute(() -> {
            dl2.c(this.mo.gw());
            String string = db.iR.toJson((Object)dl2);
            db.getInstance().getWrapper().sendClientAnalytics(string);
        });
    }

    private dl r(boolean bl2) {
        dp dp2 = new dp(db.minecraft.Vi());
        dr dr2 = new dr(bl2);
        _do do_ = new _do();
        dq dq2 = new dq();
        return new dl(dp2, dr2, do_, dq2);
    }

    public dw gj() {
        return this.mo;
    }
}

