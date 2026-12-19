/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;
import net.badlion.a.UI;
import net.badlion.a.XH;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Yg;
import net.badlion.a.aBu;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akc;
import net.badlion.a.ake;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fo;

public class m
extends aiP {
    private boolean bkL = false;
    private a bkM = null;
    private int bkN = 0;

    @aiK(aDT=5)
    private void aEM() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        Yc yc2 = db.minecraft.kA();
        if (yc2 != null && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd() && ais2.isEnabled() && ais2.showEndstoneProtectorDisplay.isTrue()) {
            Yg yg2 = yc2.m(new XH(-689, 5, -273));
            if (yg2 == null || !yg2.isLoaded()) {
                this.bkL = false;
                return;
            }
            a a2 = null;
            for (UI uI2 : yc2.getEntities()) {
                if (!uI2.Xp()) continue;
                a2 = a.GOLEM_ALIVE;
                break;
            }
            if (a2 == null) {
                a2 = a.detectStage();
            }
            this.bkL = true;
            if (this.bkM != a2) {
                if (a2 == a.NO_HEAD) {
                    this.bkN = 0;
                }
                this.bkM = a2;
            }
        } else {
            this.bkL = false;
        }
    }

    public void aEN() {
        ++this.bkN;
    }

    @aiG
    private void c(fo fo2) {
        if (!fo2.lb()) {
            return;
        }
        this.aEO();
    }

    private void aEO() {
        this.bkM = null;
        this.bkN = 0;
        this.bkL = false;
    }

    private static void aEP() {
        Supplier<m> supplier = () -> ais.bhu;
        akc.biL.addAll(Arrays.asList(new ajZ.a().aHW().a(ake.EQUALS, "ENDSTONE PROTECTOR DOWN!").aHU().a(() -> !((m)supplier.get()).bkL && ((m)supplier.get()).bkM != null).a((aka2, matcher) -> {
            m m2 = (m)supplier.get();
            m2.aEO();
            m2.bkM = a.NO_HEAD;
        }).aIa(), new ajZ.a().a(ake.EQUALS, "You feel a tremor from beneath the earth!").aHU().a(() -> {
            if (!((m)supplier.get()).bkL && ((m)supplier.get()).bkM != null) {
                return ((m)supplier.get()).bkM != a.STAGE_5 && ((m)supplier.get()).bkM != a.GOLEM_ALIVE;
            }
            return false;
        }).a((aka2, matcher) -> {
            ((m)supplier.get()).bkM = a.values()[((m)supplier.get()).bkM.ordinal() + 1];
        }).aIa(), new ajZ.a().a(ake.EQUALS, "BEWARE - An Endstone Protector has risen!").aHU().a(() -> !((m)supplier.get()).bkL && ((m)supplier.get()).bkM != null).a((aka2, matcher) -> {
            ((m)supplier.get()).bkM = a.GOLEM_ALIVE;
        }).aIa()));
    }

    public boolean aEQ() {
        return this.bkL;
    }

    public a aER() {
        return this.bkM;
    }

    public int aES() {
        return this.bkN;
    }

    static {
        m.aEP();
    }

    public static enum a {
        NO_HEAD(-1),
        STAGE_1(0),
        STAGE_2(1),
        STAGE_3(2),
        STAGE_4(3),
        STAGE_5(4),
        GOLEM_ALIVE(-1);

        private int blocksUp;
        private static a lastStage;
        private static Xk lastPos;
        private static final ExecutorService EXECUTOR;

        private a(int n3) {
            this.blocksUp = n3;
        }

        public static a detectStage() {
            Yc yc2 = db.minecraft.kA();
            if (yc2 == null) {
                return lastStage;
            }
            EXECUTOR.submit(() -> {
                try {
                    if (lastStage != null && lastPos != null && yc2.k(lastPos).alW().aad()) {
                        return;
                    }
                    XH xH2 = new XH();
                    for (a a2 : a.values()) {
                        if (a2.blocksUp == -1) continue;
                        for (int i2 = -749; i2 < -602; ++i2) {
                            for (int i3 = -353; i3 < -202; ++i3) {
                                xH2.Q(i2, 5 + a2.blocksUp, i3);
                                if (!yc2.k(xH2).alW().aad()) continue;
                                lastStage = a2;
                                lastPos = xH2;
                                return;
                            }
                        }
                    }
                    lastStage = NO_HEAD;
                    lastPos = null;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            });
            return lastStage;
        }

        static {
            lastStage = null;
            lastPos = null;
            EXECUTOR = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Stage Detection Thread").build());
        }
    }
}

