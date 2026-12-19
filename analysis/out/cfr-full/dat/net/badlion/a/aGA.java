/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.AtomicDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 */
package net.badlion.a;

import com.google.common.util.concurrent.AtomicDouble;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Inflater;
import net.badlion.a.UI;
import net.badlion.a.Wr;
import net.badlion.a.Yc;
import net.badlion.a.afR;
import net.badlion.a.afW;
import net.badlion.a.afZ;
import net.badlion.a.agb;
import net.badlion.a.ahV;
import net.badlion.a.ahX;
import net.badlion.a.aie;
import net.badlion.a.aig;
import net.badlion.a.aih;
import net.badlion.a.aii;
import net.badlion.a.ain;
import net.badlion.a.db;
import net.badlion.a.sA;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class aga {
    private static final Logger LOGGER = LogManager.getLogger(aga.class);
    public final ReentrantLock bcJ = new ReentrantLock(true);
    protected final Object bcK = new Object();
    private final afR jC;
    private final ConcurrentLinkedQueue<aih> bcL = new ConcurrentLinkedQueue();
    private afW bcM = afW.LOGIN;
    private final Inflater bcN = new Inflater();
    private boolean reading = false;
    private boolean bcO = false;
    private UI bcP;
    private Vector3d bcQ;
    private float bcR;
    private float bcS;
    private final AtomicLong bcT = new AtomicLong();
    private final AtomicLong bcU = new AtomicLong();
    private final AtomicLong bcV = new AtomicLong();
    private final AtomicDouble bcW = new AtomicDouble(1.0);
    private long bcX;
    private long bcY;
    private final AtomicReference<aig> bcZ = new AtomicReference<aig>(aig.END);
    private boolean bda = false;
    private final ConcurrentLinkedQueue<aii> bdb = new ConcurrentLinkedQueue();
    private final AtomicBoolean bdc = new AtomicBoolean(false);
    private final AtomicBoolean bdd = new AtomicBoolean(false);
    private String bde = "";
    private float bdf;
    private long bdg = -1L;
    private boolean bdh;

    public aga(afR afR2) {
        this.jC = afR2;
    }

    public long ayG() {
        if (this.ayU()) {
            return this.bcY + this.bcX;
        }
        return this.bcT.get();
    }

    public float ayH() {
        return this.bcW.floatValue();
    }

    public void ayI() {
        this.bcO = false;
        this.jC.compressionThreshold = 0;
        this.bcM = afW.LOGIN;
        this.bcL.clear();
        this.bdb.clear();
        this.bdc.set(false);
        this.bdd.set(false);
        this.a(aig.END);
        LOGGER.debug("fullReset() complete.");
    }

    public void ayJ() {
        this.bcO = false;
        this.jC.compressionThreshold = 0;
        this.bcM = afW.LOGIN;
        this.bcL.clear();
        this.bdb.clear();
        this.bdc.set(false);
        this.bdd.set(false);
        this.bcU.set(0L);
        this.bcT.set(0L);
        if (this.jC.bcp != null) {
            this.jC.bcp.aAE().ayJ();
        }
        this.jC.wr().dS();
        LOGGER.debug("resetPacketReader() complete.");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void v(long l2) {
        LOGGER.info("GoToTimestamp called, waiting for lock. timestamp: {}", (Object)l2);
        if (this.bcZ.get() == aig.REWIND || this.bcZ.get() == aig.FAST_FORWARD) {
            return;
        }
        if (this.ayU()) {
            return;
        }
        try {
            if (db.minecraft.kA() == null || db.minecraft.UP() == null) {
                return;
            }
            this.bcJ.lock();
            this.bda = this.bcZ.get() == aig.PAUSE;
            db.getInstance().fC().fZ(null);
            if (l2 < this.bcT.get()) {
                LOGGER.info("GoToTimestamp rewind to: {}", (Object)l2);
                ahX ahX2 = this.jC.wr().aBO().aBH();
                if (ahX2.dP()) {
                    this.bcP = db.minecraft.Vj();
                } else {
                    this.bcQ = ahX2.dM();
                    this.bcR = ahX2.getPitch();
                    this.bcS = ahX2.getYaw();
                }
                this.jC.wr().aBN();
                this.ayJ();
                this.bdh = true;
            }
            LOGGER.info("GoToTimestamp fast-forward to: {}", (Object)l2);
            this.bdf = this.ayH();
            this.bcV.set(l2);
            this.a(aig.FAST_FORWARD);
            this.cP(20.0f);
        }
        finally {
            this.bcJ.unlock();
        }
    }

    public void ayK() {
        this.bcX = 0L;
        this.bcY = this.bcT.get();
        this.a(aig.MANUAL_ADVANCE);
    }

    public void ayL() {
        this.a(aig.PAUSE);
    }

    public void w(long l2) {
        this.bcX += l2;
    }

    public void ayM() {
        for (aih object : this.ayN()) {
            this.jC.wr().b(object.aCj());
        }
        for (aii aii2 : this.ayO()) {
            db.getInstance().fH().LR().b(aii2.aCk());
        }
    }

    private List<aih> ayN() {
        aih aih2;
        if (!this.ayU()) {
            return Collections.emptyList();
        }
        this.l(this.bcL.isEmpty(), true);
        ArrayList<aih> arrayList = new ArrayList<aih>();
        while (this.ayU() && (aih2 = this.bcL.peek()) != null && aih2.getTimestamp() <= this.bcY + this.bcX) {
            this.bcT.set(aih2.getTimestamp());
            this.bdd.set(true);
            arrayList.add(this.bcL.poll());
        }
        return arrayList;
    }

    private List<aii> ayO() {
        aii aii2;
        if (!this.ayU()) {
            return Collections.emptyList();
        }
        this.ayS();
        ArrayList<aii> arrayList = new ArrayList<aii>();
        while (this.ayU() && (aii2 = this.bdb.peek()) != null && aii2.getTimestamp() <= this.bcY + this.bcX) {
            arrayList.add(this.bdb.poll());
        }
        return arrayList;
    }

    public aih ayP() {
        this.l(this.bcL.isEmpty(), this.bcZ.get() != aig.FAST_FORWARD);
        aih aih2 = this.bcL.poll();
        boolean bl2 = false;
        if (aih2 != null) {
            long l2;
            long l3;
            long l4;
            boolean bl3;
            if (aih2.aCj().dA() && this.bdh) {
                LOGGER.info("Skipping pos look");
                bl2 = true;
                this.bdh = false;
            }
            long l5 = aih2.getTimestamp();
            aig aig2 = this.bcZ.get();
            boolean bl4 = bl3 = aig2 == aig.PLAY || aig2 == aig.FAST_FORWARD;
            if (bl3 && (l4 = (l3 = Math.round((double)(l5 - this.bcT.get()) / this.bcW.get())) - (l2 = System.currentTimeMillis() - this.bcU.get())) > 0L) {
                l4 = Math.min(1000L, l4);
                Thread.sleep(l4);
            }
            if (!(aig2 != aig.FAST_FORWARD || l5 < this.bcV.get() || this.bda && this.bdh)) {
                LOGGER.info("FF finished, timestamp for packet is after the target!");
                if (this.bda) {
                    this.a(aig.PAUSE);
                } else {
                    this.a(aig.PLAY);
                }
                this.cP(this.bdf);
                db.jp.b(() -> {
                    sA sA2 = db.getInstance().fI().r(sA.class);
                    if (sA2 != null) {
                        sA2.f(null);
                    }
                }, 100L);
            }
            this.bcU.set(System.currentTimeMillis());
            this.bcT.set(l5);
            if (aig2 != aig.PAUSE) {
                this.bdd.set(true);
            }
            if (aih2.aCj().dB() || aih2.aCj().dC()) {
                ahV ahV2 = db.getInstance().fC().wr();
                UI uI2 = ahV2.aBR();
                if (uI2 != null) {
                    this.bde = uI2.WI().toString();
                    ahV2.aBN();
                } else {
                    Yc yc2;
                    this.bde = "";
                    if (aih2.aCj().dB() && (yc2 = db.minecraft.kA()) != null) {
                        ahV2.fa(false);
                    }
                }
            }
        }
        if (bl2) {
            if (db.getInstance().fr().is1_19AndUp()) {
                db.minecraft.q(() -> db.minecraft.k((Wr)null));
            }
            return this.ayP();
        }
        return aih2;
    }

    public aii ayQ() {
        this.ayS();
        aii aii2 = this.bdb.peek();
        if (aii2 == null) {
            return null;
        }
        long l2 = aii2.getTimestamp();
        if (this.bcZ.get() == aig.FAST_FORWARD) {
            if (l2 >= this.bcV.get()) {
                return null;
            }
            if (l2 >= this.bcT.get()) {
                return null;
            }
        } else {
            long l3;
            long l4 = Math.round((double)(l2 - this.bcT.get()) / this.bcW.get());
            long l5 = l4 - (l3 = System.currentTimeMillis() - this.bcU.get());
            if (l5 > 0L) {
                return null;
            }
        }
        this.bdb.remove();
        return aii2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void l(boolean bl2, boolean bl3) {
        if (this.bcL.size() > 500 || this.reading || this.jC.bcp.aAE().aAQ() && !bl2) {
            return;
        }
        this.reading = true;
        if (bl2 || !bl3) {
            Object object = this.bcK;
            synchronized (object) {
                this.ayR();
            }
        } else {
            afR.bcf.submit(new agb(this));
        }
    }

    private void ayR() {
        if (!this.bcO && this.bcM == afW.LOGIN) {
            this.bcO = true;
            this.jC.a(this.bcL);
            this.bcM = db.getInstance().fr().is1_20_2AndUp() ? afW.CONFIGURATION : afW.PLAY;
            LOGGER.info("Added Login Success packet.");
        }
        for (int i2 = 0; i2 < 1000; ++i2) {
            try {
                Object object;
                int n2;
                ain ain2 = this.jC.bcp.aAE().aAI();
                if (ain2 == null || ain2.getPacketData().length == 0) break;
                if (this.jC.compressionThreshold != 0 && (n2 = (object = ain2.getPacketData())[0] << 24 | object[1] << 16 | object[2] << 8 | object[3]) > this.jC.compressionThreshold) {
                    this.bcN.setInput((byte[])object);
                    byte[] byArray = new byte[n2];
                    this.bcN.inflate(byArray);
                    this.bcN.reset();
                    ain2.d(byArray);
                }
                if ((object = (Object)this.jC.a(ain2, this.bcM)).dw()) continue;
                if (object.dv() || object.ayF()) {
                    this.bcM = afW.PLAY;
                }
                if (object.ayE()) {
                    this.bcM = afW.CONFIGURATION;
                }
                if (object.dt()) {
                    this.jC.compressionThreshold = object.getCompressionThreshold();
                }
                this.bcL.add(new aih(ain2.getTime(), (afZ)object));
                continue;
            }
            catch (Exception exception) {
                LOGGER.error("Error reading packet!", (Throwable)exception);
                this.bcL.add(new aih(-1L, null));
            }
        }
        this.reading = false;
    }

    private void ayS() {
        if (this.bdc.get()) {
            return;
        }
        if (!this.jC.ayk().aCh().isEmpty()) {
            this.bdc.set(true);
            this.bdb.addAll(this.jC.ayk().aCh());
        }
    }

    public boolean isPaused() {
        return this.bcZ.get() == aig.PAUSE || this.bcZ.get() == aig.END;
    }

    public boolean ayT() {
        return this.bcZ.get() == aig.END && db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().azo().isRecording();
    }

    public boolean ayU() {
        return this.bcZ.get() == aig.MANUAL_ADVANCE;
    }

    public void cP(float f2) {
        f2 = Math.max(0.1f, f2);
        LOGGER.info("Changing playback speed to: " + f2);
        this.bcW.set((double)f2);
        this.jC.cP(f2);
    }

    public aig ayV() {
        return this.bcZ.get();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(aig aig2) {
        boolean bl2;
        aig aig3 = this.bcZ.getAndSet(aig2);
        if (aig2 == aig.FAST_FORWARD) {
            this.bdg = -1L;
        }
        boolean bl3 = aig3 == aig.PAUSE || aig3 == aig.END;
        boolean bl4 = bl2 = aig2 == aig.PAUSE || aig2 == aig.END;
        if (this.jC.ayA() != null && (bl3 || aig3 == aig.MANUAL_ADVANCE) && !bl2 && aig2 != aig.MANUAL_ADVANCE) {
            aie aie2 = this.jC.ayA();
            synchronized (aie2) {
                this.jC.ayA().notify();
            }
        }
        if (bl2) {
            this.bdd.set(false);
        }
        LOGGER.info("Setting playback state from {} to {}", (Object)aig3, (Object)aig2);
    }

    public boolean ayW() {
        boolean bl2;
        if (this.bcZ.get() != aig.FAST_FORWARD) {
            return false;
        }
        long l2 = this.bcT.get();
        if (this.bdg == -1L) {
            this.bdg = l2;
            return false;
        }
        boolean bl3 = bl2 = l2 - this.bdg > 50L;
        if (bl2) {
            this.bdg += 50L;
        }
        return bl2;
    }

    public UI ayX() {
        return this.bcP;
    }

    public Vector3d ayY() {
        return this.bcQ;
    }

    public void ayZ() {
        this.bcP = null;
        this.bcQ = null;
    }

    public float aza() {
        return this.bcR;
    }

    public float azb() {
        return this.bcS;
    }

    public boolean azc() {
        return this.bdd.get();
    }

    public String azd() {
        return this.bde;
    }

    public void ga(String string) {
        this.bde = string;
    }

    public ConcurrentLinkedQueue<aih> aze() {
        return this.bcL;
    }

    static /* synthetic */ void b(aga aga2) {
        aga2.ayR();
    }
}

