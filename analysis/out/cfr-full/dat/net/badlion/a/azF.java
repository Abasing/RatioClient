/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.OdinNative
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.UP;
import net.badlion.a.VF;
import net.badlion.a.VH;
import net.badlion.a.ayZ;
import net.badlion.a.aza;
import net.badlion.a.azi;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aN;
import net.badlion.odin.OdinNative;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public abstract class azf {
    private static final Logger LOGGER = LogManager.getLogger(azf.class);
    protected final azi coB;
    protected volatile long coI = -1L;
    protected boolean coJ = false;
    protected String coK = null;
    private final Map<UUID, Long> coL = new ConcurrentHashMap<UUID, Long>();
    @Nullable
    protected aN coM = null;
    protected float coN = 0.0f;
    protected float coO = 0.0f;
    protected float coP = 0.0f;
    private Float coQ = null;

    protected azf(azi azi2) {
        this.coB = azi2;
    }

    protected void lj(String string) {
        if (!ayZ.bnf()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = this.coL.size();
        stringBuilder.append("(").append(n2).append(")").append(": ");
        stringBuilder.append("[");
        this.coL.keySet().forEach(uUID -> stringBuilder.append(uUID.toString()).append(", "));
        if (n2 != 0) {
            stringBuilder.setLength(stringBuilder.length() - 2);
        }
        stringBuilder.append("]");
        new ayZ("publicProximity", string).j("publicProximityState", aza.bnA().bnw().isTrue()).j("publicProximityRoom", this.coI).j("awaitingProximityJoin", this.coJ).j("proximityLobbyId", this.coK).j("proximityOdinPeers", stringBuilder.toString()).j("hypixelLocation", db.iS.bEb()).execute();
    }

    protected void reset() {
        this.lj("reset");
        this.coP = 0.0f;
        this.coO = 0.0f;
        this.coN = 0.0f;
        this.coM = null;
        this.bnP();
    }

    public void bnP() {
        this.coJ = false;
        if (this.coI != -1L) {
            if (this.coB.boa()) {
                OdinNative.getInstance().LeaveRoom(this.coI);
            }
            this.coI = -1L;
        }
        if (!this.coL.isEmpty()) {
            this.coL.clear();
        }
        this.coK = null;
        this.coQ = null;
        if (this.coM != null) {
            this.coM.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void bnQ() {
        UP uP2 = db.minecraft.UP();
        VF vF2 = db.minecraft.UY();
        if (this.coM == null) {
            this.coM = new aN(128);
        } else {
            this.coM.clear();
        }
        try {
            if (uP2 == null || vF2 == null || uP2.kA() == null) {
                return;
            }
            for (UP uP3 : uP2.kA().ang()) {
                long l2;
                double d2;
                String string;
                VH vH2;
                if (uP3.lb() || !this.coL.containsKey(uP3.WI()) || (vH2 = vF2.o(uP3.WI())) == null || (string = vH2.ada()) != null && string.contains("[NPC] ") || (d2 = this.a(uP2, uP3)) == 0.0 || (l2 = this.coL.getOrDefault(uP3.WI(), -1L).longValue()) == -1L) continue;
                this.coM.aH(l2);
                this.coM.aH(Double.doubleToLongBits(d2));
            }
        }
        finally {
            this.coM.flip();
        }
    }

    protected double a(UP uP2, UP uP3) {
        double d2;
        double d3 = uP2.c(uP3);
        d3 = this.coQ != null ? (d3 /= (double)(this.coQ.floatValue() * this.coQ.floatValue())) : (d3 /= 400.0);
        d3 = Math.min(1.0, d3);
        if (d3 == 1.0) {
            d2 = 0.0;
        } else {
            double d4 = 20.0 * Math.log10(1.0 - d3);
            d2 = Math.pow(10.0, d4 / 20.0);
        }
        return d2;
    }

    protected boolean a(long l2, UUID uUID, long l3) {
        if (l2 != this.coI) {
            return false;
        }
        this.lj("trackPeer -> " + uUID.toString() + " : " + l3);
        this.coL.put(uUID, l3);
        return true;
    }

    protected boolean f(long l2, long l3) {
        if (l2 != this.coI) {
            return false;
        }
        this.lj("untrackPeer -> " + l3);
        this.coL.values().remove(l3);
        return true;
    }

    protected float bnR() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return 0.0f;
        }
        if (this.coQ != null) {
            return (float)(uP2.lO() / (double)this.coQ.floatValue());
        }
        return (float)(uP2.lO() / 20.0);
    }

    protected float bnS() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return 0.0f;
        }
        if (this.coQ != null) {
            return (float)(uP2.lP() / (double)this.coQ.floatValue());
        }
        return (float)(uP2.lP() / 20.0);
    }

    protected float bnT() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return 0.0f;
        }
        if (this.coQ != null) {
            return (float)(uP2.lQ() / (double)this.coQ.floatValue());
        }
        return (float)(uP2.lQ() / 20.0);
    }

    protected void dH(float f2) {
        if (f2 > 0.0f) {
            this.coQ = Float.valueOf(f2);
        } else {
            LOGGER.warn("Received invalid voice proximity distance: {}", (Object)Float.valueOf(f2));
        }
    }

    protected abstract void update();

    protected abstract boolean bnK();
}

