/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.badlion.a.Xi;
import net.badlion.a.Xk;
import net.badlion.a.adV;
import net.badlion.a.adW;
import net.badlion.a.aeB;
import net.badlion.a.aeD;
import net.badlion.a.aeG;
import net.badlion.a.aen;
import net.badlion.a.aex;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.g;
import org.joml.Vector3dc;

public class aeA {
    private final adW aZG;
    private final List<Runnable> aZH = new ArrayList<Runnable>();
    private final List<Xk> aZI = new ArrayList<Xk>();
    private final adV aZJ;
    private aex aZK;
    private aex aZL;
    private volatile int scale = 0;

    public aeA(adW adW2, adV adV2) {
        this.aZG = adW2;
        this.aZJ = adV2;
        for (int i2 = 0; i2 < 4; ++i2) {
            for (int i3 = 0; i3 < 4; ++i3) {
                this.aZI.add(db.minecraft.Vr().T((i2 * 16 + adW2.auV().auO()) * 4, 0, (i3 * 16 + adW2.auV().auP()) * 4));
            }
        }
    }

    public void a(int n2, boolean bl2, aeG aeG2, Supplier<Boolean> supplier) {
        aex aex2 = this.aZG.a(n2, bl2, aeG2, supplier, this.aZJ);
        if (aex2 == null || supplier.get().booleanValue()) {
            return;
        }
        if (this.aZL != null) {
            aex aex3 = this.aZL;
            db.jp.m(aex3::delete);
        }
        this.aZL = aex2;
        this.aZH.forEach(Runnable::run);
    }

    public void a(int n2, boolean bl2, boolean bl3, aen aen2, aeG aeG2, int n3, Supplier<Boolean> supplier) {
        aex aex2 = this.aZG.a(n2, bl2, bl3, aen2, aeG2, n3, supplier, this.aZJ);
        if (aex2 == null || supplier.get().booleanValue()) {
            return;
        }
        if (this.aZL != null) {
            aex aex3 = this.aZL;
            db.jp.m(aex3::delete);
        }
        this.aZL = aex2;
        this.aZH.forEach(Runnable::run);
    }

    public boolean b(g g2) {
        if (this.aZL != null) {
            if (this.aZL.JV()) {
                if (this.aZK != null) {
                    this.aZK.delete();
                }
                this.aZK = this.aZL;
                this.aZL = null;
                this.aZH.forEach(Runnable::run);
                return true;
            }
            this.aZL.b(g2);
            return false;
        }
        return false;
    }

    public void delete() {
        if (this.aZK != null) {
            this.aZK.delete();
            this.aZK = null;
        }
        if (this.aZL != null) {
            this.aZL.delete();
            this.aZL = null;
        }
        this.scale = 0;
    }

    public boolean a(int n2, Vector3dc vector3dc) {
        if (this.aZK == null) {
            return false;
        }
        return this.aZK.a(n2, vector3dc);
    }

    public void a(int n2, aeD aeD2) {
        if (this.aZK == null) {
            return;
        }
        this.aZK.a(n2, aeD2);
    }

    public void b(int n2, aeD aeD2) {
        if (this.aZK == null) {
            return;
        }
        this.aZK.b(n2, aeD2);
    }

    public void a(int n2, IntBuffer intBuffer, boolean bl2) {
        if (this.aZK == null) {
            return;
        }
        this.aZK.a(n2, intBuffer, bl2);
    }

    public void b(int n2, IntBuffer intBuffer, boolean bl2) {
        if (this.aZK == null) {
            return;
        }
        this.aZK.b(n2, intBuffer, bl2);
    }

    public boolean a(Vector3dc vector3dc, double d2) {
        aex aex2;
        Xi xi2 = this.avn();
        if (xi2 != null && aeB.a(vector3dc, xi2) < d2 && Math.pow(vector3dc.y() - xi2.ajf(), 2.0) < d2 && Math.pow(vector3dc.y() - xi2.aji(), 2.0) < d2 && this.avv()) {
            return false;
        }
        aex aex3 = aex2 = this.aZK == null ? this.aZL : this.aZK;
        if (aex2 == null || !aex2.JV()) {
            return false;
        }
        return aex2.avp();
    }

    private boolean avv() {
        return this.aZI.stream().allMatch(xk2 -> db.minecraft.kA().m((Xk)xk2).isLoaded());
    }

    public aex avw() {
        return this.aZL == null ? this.aZK : this.aZL;
    }

    public int getScale() {
        return this.scale;
    }

    public void setScale(int n2) {
        this.scale = n2;
    }

    public void A(Runnable runnable) {
        this.aZH.add(runnable);
    }

    public adW avx() {
        return this.aZG;
    }

    public int avq() {
        int n2 = 0;
        int n3 = 0;
        if (this.aZK != null) {
            n2 = this.aZK.avq();
        }
        if (this.aZL != null) {
            n3 = this.aZL.avq();
        }
        return Math.max(n2, n3);
    }

    public Xi avn() {
        if (this.aZK == null) {
            return null;
        }
        return this.aZK.avn();
    }
}

