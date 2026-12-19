/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.afR;
import net.badlion.a.agA;
import net.badlion.a.agC;
import net.badlion.a.agD;
import net.badlion.a.agS;
import net.badlion.a.agV;
import net.badlion.a.agf;
import net.badlion.a.agu;
import net.badlion.a.agy;
import net.badlion.a.agz;
import net.badlion.a.ahD;
import net.badlion.a.ahU;
import net.badlion.a.aic;
import net.badlion.a.aid;
import net.badlion.a.db;
import net.badlion.a.dh;
import net.badlion.a.sv;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class agB
implements agA,
agy,
agz {
    private static final Logger LOGGER = LogManager.getLogger(agB.class);
    public aid bdL;
    public boolean running = false;
    public boolean cx = false;
    public boolean bdM = true;
    public long time;
    public long bdN;
    public long startTime;
    public long mC;
    public long bdO;
    public boolean bdP;
    public boolean bdQ;
    public boolean bdR;
    public int frames;
    public int bdS;
    private long bdT;
    public int error = 0;

    public agB(aid aid2) {
        this.bdL = aid2;
    }

    public aid azo() {
        return this.bdL;
    }

    @Override
    public void a(agu agu2) {
        if (!this.running) {
            return;
        }
        ahU ahU2 = this.aAh();
        if (ahU2 != null) {
            ahU2.aBH().d(agu2.aAd(), agu2.aAc());
            ahU.cS(agu2.aAe());
            ahU.cT(db.minecraft.getGameSettings().ahm());
        }
    }

    @Override
    public void c(Vector3d vector3d) {
        if (!this.running) {
            return;
        }
        ahU ahU2 = this.aAh();
        if (ahU2 != null) {
            UP uP2 = db.minecraft.UP();
            double d2 = uP2.bU(1.0f).y() - uP2.lP();
            ahU2.aBH().n(vector3d.x, vector3d.y - d2, vector3d.z);
            this.eV(-1);
        }
    }

    @Override
    public void eV(int n2) {
        if (!this.running) {
            return;
        }
        afR afR2 = db.getInstance().fC();
        if (n2 == -1) {
            afR2.wr().aBN();
        } else {
            afR2.wr().eX(n2);
        }
    }

    @Override
    public void setTime(long l2) {
        if (this.running) {
            afR afR2 = db.getInstance().fC();
            if (afR2.ayt().ayU()) {
                if (this.mC == 0L) {
                    this.mC = l2;
                }
                long l3 = this.z(l2);
                long l4 = this.z(this.mC);
                int n2 = 0;
                while ((long)n2 < (l3 - l4) / 50L) {
                    db.minecraft.tick();
                    ++n2;
                }
                afR2.ayt().w(l2 - this.mC);
                this.mC = l2;
                try {
                    afR2.ayt().ayM();
                }
                catch (Exception exception) {
                    LOGGER.error("Error Manually polling packets", (Throwable)exception);
                }
            }
        } else {
            this.mC = l2;
        }
    }

    public void y(long l2) {
        if (this.running) {
            this.running = false;
            return;
        }
        agC agC2 = db.getInstance().fC().ayj().azl();
        this.time = agC2.aAp();
        this.bdN = agC2.getEndTime();
        if ((l2 = this.z(l2 + 50L)) < this.bdN - 100L && l2 > this.time) {
            this.time = l2;
        }
        if (this.time != this.bdN) {
            this.v(this.time);
            this.running = true;
            this.cx = false;
            this.bdM = true;
            this.bdR = true;
            this.mC = 0L;
            this.bdT = -1L;
        }
    }

    public void a(aic aic2) {
        if (this.running) {
            this.running = false;
            return;
        }
        agC agC2 = db.getInstance().fC().ayj().azl();
        this.bdS = aic2.bdS;
        this.time = this.z(agC2.aAp());
        this.bdN = this.z(agC2.getEndTime() + 50L);
        this.frames = 0;
        if (this.time != this.bdN) {
            this.bdL.b(aic2);
            this.v(this.time);
            this.running = true;
            this.cx = false;
            this.bdM = false;
            this.bdR = true;
            this.bdP = true;
            this.bdQ = false;
            this.mC = 0L;
            this.bdT = -1L;
            this.error = 0;
        }
    }

    private void v(long l2) {
        afR afR2 = db.getInstance().fC();
        agC agC2 = afR2.ayj().azl();
        this.mC = -1L;
        agC2.a(l2, this);
        if (this.mC == -1L) {
            ahD ahD2 = agC2.a(agC2.aAn(), 0);
            this.mC = ahD2 != null ? (long)ahD2.d(agD.bdX).get().intValue() : l2;
        }
        afR2.ayt().v(this.mC);
    }

    public void aAf() {
        boolean bl2 = this.cx = !this.cx;
        if (this.cx) {
            this.bdO = System.currentTimeMillis();
        } else {
            this.startTime += System.currentTimeMillis() - this.bdO;
        }
    }

    public void cT(boolean bl2) {
        this.cx = bl2;
        if (this.cx) {
            this.bdO = System.currentTimeMillis();
        } else {
            this.startTime += System.currentTimeMillis() - this.bdO;
        }
    }

    public void bl(int n2, int n3) {
        if (!this.running || this.frames <= 0) {
            return;
        }
        int n4 = this.bdL.aBW();
        int n5 = this.bdL.aBX();
        if (n4 != n2 || n5 != n3) {
            this.error = 1;
            this.stop();
        }
    }

    public void stop() {
        if (!this.running) {
            return;
        }
        this.bdT = -1L;
        this.running = false;
        this.bdM = false;
        db.getInstance().fC().ayt().ayL();
        ahU.aBD();
        ahU.aBF();
        if (!this.bdM) {
            this.bdL.stopRecording();
            dh dh2 = db.getInstance().getWrapper();
            if (dh2.getActiveModProfile().getReplay().azw().isTrue()) {
                db.getInstance().fI().o(sv.class);
            }
        }
    }

    public void aAg() {
        this.bdP = true;
        this.bdQ = false;
        ++this.frames;
    }

    public void render() {
        if (!this.running || this.running && !this.bdM && this.cx) {
            return;
        }
        afR afR2 = db.getInstance().fC();
        if (afR2.ayt().isPaused()) {
            if (db.minecraft.US() != null && db.minecraft.US().afJ() == Wk.REPLAY_LOADING) {
                db.minecraft.k((Wr)null);
                return;
            }
            afR2.ayt().ayK();
            this.startTime = System.currentTimeMillis();
            if (!this.bdM) {
                db.getInstance().fI().a(sv.class, true);
            }
            this.bdR = false;
        } else if (this.bdR) {
            return;
        }
        this.d(afR2);
    }

    private void d(afR afR2) {
        Object object;
        if (afR2.ayj() == null || afR2.ayj().azl() == null) {
            LOGGER.warn("Could not apply timeline because the replay data did not initialize it!");
            return;
        }
        long l2 = this.getTime();
        if (this.bdT != -1L && (object = afR2.ayj().azl().b(this.bdT, l2)) != null) {
            object.c(afR2.ayj());
            this.bdN = afR2.ayj().azl().getEndTime();
        }
        this.bdT = l2;
        if (l2 >= this.bdN) {
            this.stop();
            return;
        }
        if (this.bdM) {
            afR2.ayj().azl().a(l2, this);
        } else if (this.bdP) {
            afR2.ayj().azl().a(l2, this);
            this.bdP = false;
        }
        for (agS agS2 : agV.aAC()) {
            agS2.applyEffect(l2);
        }
        if (agf.aAa() && !db.minecraft.VR()) {
            return;
        }
        if (this.bdL.isRecording() && this.aAm() && this.bdL.aCb()) {
            this.aAg();
        }
    }

    private ahU aAh() {
        return db.getInstance().fC().wr().aBO();
    }

    public long getTime() {
        if (this.bdM) {
            if (this.bdR) {
                return this.time;
            }
            return this.time + (System.currentTimeMillis() - this.startTime);
        }
        int n2 = this.frames;
        if (n2 < 0) {
            return this.time;
        }
        return this.time + (long)((double)n2 * (1000.0 / (double)this.bdS));
    }

    public int aAi() {
        if (!this.running) {
            return -1;
        }
        return (int)((float)this.mC * 20.0f / 1000.0f);
    }

    public float lY() {
        if (!this.running) {
            return 0.0f;
        }
        return (float)(this.mC * 20L) / 1000.0f % 1.0f;
    }

    private long z(long l2) {
        return l2 / 50L * 50L;
    }

    public int aAj() {
        return (int)((float)(this.bdN - this.time) / 1000.0f * (float)this.bdS);
    }

    public long aAk() {
        long l2 = System.currentTimeMillis() - this.startTime;
        if (this.cx) {
            l2 -= System.currentTimeMillis() - this.bdO;
        }
        return l2;
    }

    public long aAl() {
        long l2 = this.aAk();
        return (long)((double)l2 / (double)this.frames * (double)this.aAj()) - l2;
    }

    public boolean aAm() {
        return this.bdQ && !this.cx;
    }
}

