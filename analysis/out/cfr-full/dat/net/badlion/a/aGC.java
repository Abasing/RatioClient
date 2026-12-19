/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.zip.Deflater;
import net.badlion.a.UP;
import net.badlion.a.afR;
import net.badlion.a.afZ;
import net.badlion.a.agW;
import net.badlion.a.agd;
import net.badlion.a.ain;
import net.badlion.a.aip;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class agc {
    private static final Logger LOGGER = LogManager.getLogger(agc.class);
    private final afR jC;
    private final BlockingQueue<ain> bdj = new ArrayBlockingQueue<ain>(1000);
    protected Set<String> bdk = new HashSet<String>();
    private final Deflater bdl = new Deflater();
    protected final Object bdm = new Object();

    public agc(afR afR2) {
        this.jC = afR2;
    }

    public void a(afZ afZ2, byte[] byArray) {
        if (byArray == null) {
            LOGGER.warn("Null packet bytes found for packet {}", (Object)afZ2);
            return;
        }
        try {
            Object object;
            if (afZ2.dv()) {
                return;
            }
            if (afZ2.du()) {
                return;
            }
            if (afZ2.dz()) {
                return;
            }
            if (afZ2.dx() && !((String)(object = afZ2.dy())).isEmpty()) {
                this.bdk.add((String)object);
            }
            if (this.jC.compressionThreshold != 0) {
                object = new ByteArrayOutputStream();
                aip.a((OutputStream)object, byArray.length);
                if (byArray.length > this.jC.compressionThreshold) {
                    byte[] byArray2 = new byte[1024];
                    this.bdl.setInput(byArray);
                    this.bdl.finish();
                    while (!this.bdl.finished()) {
                        int n2 = this.bdl.deflate(byArray2);
                        ((ByteArrayOutputStream)object).write(byArray2, 0, n2);
                    }
                    this.bdl.reset();
                } else {
                    ((OutputStream)object).write(byArray);
                }
                byArray = ((ByteArrayOutputStream)object).toByteArray();
            }
            if (afZ2.dt()) {
                this.jC.compressionThreshold = afZ2.getCompressionThreshold();
            }
            this.c(byArray);
        }
        catch (IOException iOException) {
            LOGGER.catching((Throwable)iOException);
        }
    }

    private void c(byte[] byArray) {
        if (this.jC.isRecording()) {
            ain ain2 = new ain(System.currentTimeMillis() - this.jC.ayz(), byArray);
            if (this.bdj.remainingCapacity() == 0) {
                this.m(true, false);
            }
            this.bdj.add(ain2);
            this.m(false, false);
        }
    }

    protected void m(boolean bl2, boolean bl3) {
        UP uP2;
        if (this.bdj.remainingCapacity() > 0 && !bl2) {
            return;
        }
        ArrayList arrayList = new ArrayList(1000);
        this.bdj.drainTo(arrayList);
        long l2 = System.currentTimeMillis();
        agW agW2 = this.jC.bcp;
        if (agW2 != null && agW2.beI == null && (uP2 = db.minecraft.UP()) != null) {
            agW2.beI = uP2.WI();
            agW2.selfName = uP2.getName();
        }
        afR.bcf.submit(new agd(this, arrayList, bl3, l2));
    }

    public void azh() {
        this.bdk.clear();
    }

    static /* synthetic */ afR a(agc agc2) {
        return agc2.jC;
    }
}

