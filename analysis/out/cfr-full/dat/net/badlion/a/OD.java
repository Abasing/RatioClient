/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.afL;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.ck;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class oD
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(oD.class);
    @NotNull
    private final List<afL> HX;
    private final Ab<?> HY;
    private final Ah<?> HZ;

    public oD(@NotNull List<afL> list) {
        this.aM(true);
        this.HX = list;
        zu[] zuArray = new zu[1];
        this.HZ = (Ah)new Ah("").bT("quickplay-game-party-banner-txt");
        zuArray[0] = this.HZ;
        this.HY = (Ab)((Ab)new Ab().bT("quickplay-game-party-banner")).d(zuArray);
        zt zt2 = (zt)((zt)new zt().bT("quickplay-game-party-anchor")).y(this.HY);
        this.p(zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.tu();
    }

    private void tu() {
        long l2 = System.currentTimeMillis();
        db.jp.l(() -> {
            try {
                int n2;
                double d2 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().axV().doubleValue();
                double d3 = 4.0;
                double d4 = 0.5;
                ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
                List<afL> list = this.HX;
                afL afL2 = null;
                if (d2 > 0.0) {
                    while ((double)l2 > (double)System.currentTimeMillis() - d2 * 1000.0) {
                        if (db.getInstance().fI().p(oD.class)) {
                            n2 = threadLocalRandom.nextInt(list.size());
                            afL2 = list.get(n2);
                            this.ba(afL2.ayd() + " - " + afL2.getName());
                            db.minecraft.q(() -> db.minecraft.a(ck.LAVADROP, 1.0f));
                            long l3 = (long)(0.2 * (double)(System.currentTimeMillis() - l2));
                            if (l3 < 30L) {
                                l3 = 30L;
                            }
                            if (l3 > 1000L) {
                                l3 = 1000L;
                            }
                            Thread.sleep(l3);
                            continue;
                        }
                        return;
                    }
                } else {
                    n2 = threadLocalRandom.nextInt(list.size());
                    afL2 = list.get(n2);
                    this.ba(afL2.ayd() + " - " + afL2.getName());
                }
                db.minecraft.q(() -> db.minecraft.a(ck.LVLUP, 1.0f));
                String string = afL2.ayd() + " - " + afL2.getName();
                while ((double)l2 > (double)System.currentTimeMillis() - (d2 + d3) * 1000.0) {
                    if (db.getInstance().fI().p(oD.class)) {
                        if (this.HZ.getText().equals(string)) {
                            this.ba("");
                        } else {
                            this.ba(string);
                        }
                        Thread.sleep((long)(d4 * 1000.0));
                        continue;
                    }
                    return;
                }
                if (db.getInstance().fI().p(oD.class)) {
                    afL afL3 = afL2;
                    db.minecraft.q(() -> {
                        db.minecraft.UP().dP(afL3.ayc());
                        db.getInstance().fI().zW();
                    });
                }
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
            }
            catch (Exception exception) {
                LOGGER.error("Error while spinning party mode spinner", (Throwable)exception);
            }
        });
    }

    private void ba(String string) {
        db.minecraft.q(() -> {
            this.HZ.ca(string);
            this.HY.Bl();
        });
    }
}

