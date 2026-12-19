/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.aKv;
import net.badlion.a.azG;
import net.badlion.a.aza;
import net.badlion.a.azf;
import net.badlion.a.azi;
import net.badlion.a.azz;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azd
extends azf {
    private static final Logger LOGGER = LogManager.getLogger(azd.class);

    public azd(azi azi2) {
        super(azi2);
    }

    public static boolean atA() {
        return db.iS.atA();
    }

    @Override
    protected void update() {
        if (this.bnK()) {
            this.coM = null;
            this.bnP();
            return;
        }
        aKv.b b2 = db.iS.bEb();
        if (b2 == null || b2.getServer() == null || "limbo".equals(b2.getServer())) {
            this.bnP();
            return;
        }
        String string = b2.getServer();
        if ("SMP".equals(string)) {
            UUID uUID = db.iS.bEg();
            if (uUID == null) {
                this.bnP();
                return;
            }
            string = "smp-" + uUID;
        }
        if (this.coJ) {
            return;
        }
        if (!Objects.equals(this.coK, string)) {
            this.lj("leaveProximity");
            this.bnP();
            this.coK = string;
            this.li(this.coK);
            return;
        }
        if (this.coI != -1L) {
            this.bnQ();
            this.coB.bof().UpdateProximityData(this.coM.slice());
            float f2 = this.bnR();
            float f3 = this.bnS();
            float f4 = this.bnT();
            if (f2 != this.coN || f3 != this.coO || f4 != this.coP) {
                this.coN = f2;
                this.coO = f3;
                this.coP = f4;
                aza.cox.execute(() -> {
                    long l2 = this.coI;
                    if (this.coB.boa() && l2 != -1L) {
                        this.coB.bof().UpdatePosition(l2, f2, f3, f4);
                    }
                });
            }
        }
    }

    private void li(String string) {
        this.lj("joinProximityPre");
        if (this.coJ) {
            LOGGER.warn("Tried to join another public proximity room while awaiting response!");
            return;
        }
        this.coJ = true;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        db.jp.b(() -> {
            if (this.coJ && Objects.equals(string, this.coK) && !atomicBoolean.getAndSet(true)) {
                this.coJ = false;
                this.coK = null;
                LOGGER.warn("ProximityTokenRequest timed out! {}", (Object)string);
            }
        }, TimeUnit.SECONDS.toMillis(10L));
        aza.bnz().a(new azG("proximity:" + string), azz.class, (I azz2) -> db.jp.m(() -> {
            if (atomicBoolean.getAndSet(true)) {
                return;
            }
            if (!this.coJ) {
                return;
            }
            this.coJ = false;
            if (!azz2.isSuccess()) {
                LOGGER.error("ProximityTokenRequest ERROR: {}", (Object)azz2.getError());
                return;
            }
            if (this.bnK() || !this.coB.boa() || !Objects.equals(string, this.coK)) {
                return;
            }
            long l2 = this.coB.bof().JoinRoom(azz2.bow(), 0.0f, 0.0f, 0.0f, true, true);
            this.lj("joinProximityPost -> " + l2);
            if (l2 == -1L) {
                LOGGER.error("Odin JoinRoom returned -1 for public proximity room!");
            }
            this.coI = l2;
        }));
    }

    @Override
    public boolean bnK() {
        if (!azd.atA()) {
            return true;
        }
        return !aza.bnA().bnw().isTrue();
    }
}

