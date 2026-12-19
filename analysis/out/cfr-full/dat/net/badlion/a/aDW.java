/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import java.util.function.Supplier;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import net.badlion.a.Yc;
import net.badlion.a.adT;
import net.badlion.a.adU;
import net.badlion.a.adV;
import net.badlion.a.adZ;
import net.badlion.a.aeG;
import net.badlion.a.aen;
import net.badlion.a.aeq;
import net.badlion.a.aex;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class adW {
    private static final Logger LOGGER = LogManager.getLogger(adW.class);
    private final adV aXz;
    private final Yc qA;

    public adW(adV adV2) {
        this.aXz = adV2;
        this.qA = db.minecraft.kA();
    }

    public adV auV() {
        return this.aXz;
    }

    public double c(Vector3dc vector3dc) {
        return this.aXz.c(vector3dc);
    }

    public int auW() {
        int n2 = db.minecraft.getGameSettings().agq();
        adU adU2 = db.getInstance().getActiveModProfile().getDistantHorizons();
        int n3 = Math.max(0, ((int)Math.sqrt(this.aXz.auS()) - 64 - (n2 << 4)) / (adU2.auI() >> 1));
        if (n3 == 0) {
            return 1;
        }
        int n4 = 32 - Integer.numberOfLeadingZeros(n3 - 1);
        int n5 = 33 - Integer.numberOfLeadingZeros(n4 - 1);
        int n6 = 1 << n5;
        return Math.min(n6, 64);
    }

    public void a(adZ adZ2, aeG aeG2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream((OutputStream)byteArrayOutputStream, new Deflater(1));
             BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(deflaterOutputStream, 4096);
             DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream);){
            adZ2.a(dataOutputStream);
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        aeG2.a(this.qA.ani().getId(), this.aXz.auT(), this.aXz.auU(), adZ2.getScale(), byteArrayOutputStream.toByteArray());
    }

    public aex a(int n2, boolean bl2, aeG aeG2, Supplier<Boolean> supplier, adV adV2) {
        adZ adZ2 = this.a(n2, aeG2);
        if (adZ2 == null || supplier.get().booleanValue()) {
            return null;
        }
        return adZ2.a(bl2, adV2);
    }

    public aex a(int n2, boolean bl2, boolean bl3, aen aen2, aeG aeG2, int n3, Supplier<Boolean> supplier, adV adV2) {
        adZ adZ3;
        adZ adZ4 = adZ3 = bl2 ? null : this.a(n2, aeG2);
        if (adZ3 == null || supplier.get().booleanValue()) {
            if (aen2.ani() != this.qA.ani()) {
                throw new IllegalStateException();
            }
            List<adZ> list = new aeq(supplier).a(this, runnable -> adT.aXs.execute(() -> {
                try {
                    runnable.run();
                }
                catch (Exception exception) {
                    LOGGER.error("Error generating distant chunk mesh", (Throwable)exception);
                }
            }), aen2, Math.max(1, n2 - 5), n3);
            if (list != null) {
                for (adZ adZ5 : list) {
                    this.a(adZ5, aeG2);
                }
                adZ3 = list.stream().filter(adZ2 -> adZ2.getScale() == n2).findFirst().orElse(null);
            }
        }
        if (adZ3 == null || supplier.get().booleanValue()) {
            return null;
        }
        return adZ3.a(bl3, adV2);
    }

    private adZ a(int n2, aeG aeG2) {
        try {
            byte[] byArray = aeG2.s(this.qA.ani().getId(), this.aXz.auT(), this.aXz.auU(), n2);
            if (byArray == null) {
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(byArray)), 4096));
            return adZ.c(dataInputStream);
        }
        catch (IOException iOException) {
            return null;
        }
    }

    public int a(aeG aeG2) {
        return aeG2.t(this.qA.ani().getId(), this.aXz.auT(), this.aXz.auU(), this.auW());
    }

    public Yc kA() {
        return this.qA;
    }
}

