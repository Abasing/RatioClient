/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.UP;
import net.badlion.a.azN;
import net.badlion.a.aza;
import net.badlion.a.azd;
import net.badlion.a.azf;
import net.badlion.a.azi;
import net.badlion.a.azz;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azg
extends azf {
    private static final Logger LOGGER = LogManager.getLogger(azg.class);
    private final AtomicInteger coR = new AtomicInteger(0);
    private UP coS;
    private boolean coT = false;

    public azg(azi azi2) {
        super(azi2);
    }

    @Override
    protected void update() {
        if (this.bnK()) {
            this.coM = null;
            this.bnP();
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
        } else if (!this.coT) {
            db.minecraft.b("badlion:vp", new byte[]{1});
            this.coT = true;
        }
    }

    @Override
    public boolean bnK() {
        if (azd.atA() || db.minecraft.kA() == null || db.minecraft.Vt()) {
            return true;
        }
        return !aza.bnA().bnw().isTrue();
    }

    @Override
    public void bnP() {
        super.bnP();
        this.coS = null;
        this.coT = false;
    }

    public void c(aza aza2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == this.coS) {
            return;
        }
        this.coS = uP2;
        this.coT = false;
        if (aza2.bnw().isTrue() && !db.iS.atA()) {
            if (this.coI != -1L) {
                this.lj("leaveProximity");
                super.bnP();
            }
            db.minecraft.b("badlion:vp", new byte[]{1});
            this.coT = true;
        }
    }

    public void a(String string, String string2, float f2) {
        this.lj("joinProximityPre");
        int n2 = this.coR.incrementAndGet();
        aza.bnz().a(new azN(string, string2, null), azz.class, (I azz2) -> db.jp.m(() -> {
            if (!azz2.isSuccess()) {
                LOGGER.error("ProximityTokenRequest ERROR: {}", (Object)azz2.getError());
                return;
            }
            if (n2 != this.coR.get()) {
                return;
            }
            if (this.bnK() || !this.coB.boa()) {
                return;
            }
            long l2 = this.coB.bof().JoinRoom(azz2.bow(), 0.0f, 0.0f, 0.0f, true, true);
            this.lj("joinProximityPost -> " + l2);
            if (l2 == -1L) {
                LOGGER.error("Odin JoinRoom returned -1 for public proximity room!");
            }
            this.coI = l2;
            this.dH(f2);
        }));
    }

    public void dI(float f2) {
        if (this.coI != -1L) {
            this.dH(f2);
        }
    }
}

