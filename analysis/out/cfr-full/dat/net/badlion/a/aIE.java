/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.afR;
import net.badlion.a.afX;
import net.badlion.a.aga;
import net.badlion.a.ahV;
import net.badlion.a.aig;
import net.badlion.a.aih;
import net.badlion.a.aii;
import net.badlion.a.aij;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aie
implements Runnable {
    private static final Logger LOGGER = LogManager.getLogger(aie.class);
    private final afR jC;
    private final AtomicBoolean bgG = new AtomicBoolean(false);
    private final AtomicBoolean bgH = new AtomicBoolean(false);
    private final AtomicBoolean bgI = new AtomicBoolean(false);
    private final CountDownLatch bgJ = new CountDownLatch(1);

    public aie(afR afR2) {
        this.jC = afR2;
    }

    public void aym() {
        if (this.bgG.get()) {
            this.bgG.set(false);
            this.jC.wr().dQ();
            this.bgJ.countDown();
        }
        if (this.bgJ.getCount() == 0L && this.bgH.get()) {
            this.jC.ayp();
            this.bgH.set(false);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Replay Mod", new Object[0])).lN(LC.b("There was an issue loading your Replay File, It may be corrupt!", new Object[0])).a(aHH.a.ERROR).byS());
        }
    }

    @Override
    public void run() {
        this.bgI.set(false);
        LOGGER.info("Started replay playback thread - loading replay file.");
        try {
            this.jC.ayt().cP(1.0f);
            this.jC.ayl();
        }
        catch (Exception exception) {
            LOGGER.error("Unable to load replay file {}", (Object)this.jC.bcp, (Object)exception);
            this.bgH.set(true);
            return;
        }
        LOGGER.info("Finished loading replay file. Loading replay world.");
        this.bgG.set(true);
        try {
            this.bgJ.await();
        }
        catch (InterruptedException interruptedException) {
            LOGGER.debug("Interrupted while waiting for world to load, terminating.");
            return;
        }
        for (UUID uUID : this.jC.bcp.aAE().aAO()) {
            this.jC.wr().a(uUID, true);
        }
        LOGGER.info("Finished loading replay world. Starting playback.");
        this.jC.ayt().a(aig.PLAY);
        this.jC.cP(1.0f);
        this.aCe();
        LOGGER.info("Replay playback thread ended.");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aCe() {
        this.bgI.set(true);
        aga aga2 = this.jC.ayt();
        while (this.jC.ayu() == aij.PLAYBACK) {
            Object object;
            while (aga2.isPaused() || aga2.ayU()) {
                try {
                    object = this;
                    synchronized (object) {
                        this.wait();
                    }
                }
                catch (InterruptedException interruptedException) {
                    LOGGER.info("Playback thread killed, replay is over: {}", (Object)interruptedException.getMessage());
                    return;
                }
            }
            aga2.bcJ.lock();
            try {
                object = aga2.ayP();
                aii aii2 = aga2.ayQ();
                if (object != null) {
                    ahV ahV2 = this.jC.wr();
                    ahV2.b(((aih)object).aCj());
                    if (aga2.ayW()) {
                        db.minecraft.q(() -> {
                            boolean bl2 = db.minecraft.Vs();
                            db.minecraft.cT(false);
                            db.minecraft.tick();
                            db.minecraft.cT(bl2);
                        });
                    }
                    if (((aih)object).aCj().dB()) {
                        afX.ayB();
                        afX.ayC();
                    }
                    if (aii2 == null) continue;
                    db.minecraft.q(() -> db.getInstance().fH().LR().b(aii2.aCk()));
                    continue;
                }
                LOGGER.info("No packet found for playback, replay is over");
                if (this.jC.ayu() == aij.PLAYBACK) {
                    LOGGER.info("Finished replay playback, pausing replay...");
                    aga2.a(aig.END);
                    continue;
                }
                LOGGER.info("Replay ENDED");
            }
            catch (InterruptedException interruptedException) {
                LOGGER.info("Playback thread killed, replay is over: {}", (Object)interruptedException.getMessage());
            }
            catch (Exception exception) {
                LOGGER.info("Error reading packet for replay, Ending Replay: {}", (Object)exception.getMessage());
                LOGGER.catching((Throwable)exception);
                this.bgH.set(true);
                break;
            }
            finally {
                aga2.bcJ.unlock();
            }
        }
    }

    public AtomicBoolean aCf() {
        return this.bgI;
    }
}

