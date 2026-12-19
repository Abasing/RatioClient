/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.RateLimiter
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.SystemUtils
 */
package net.badlion.clientcommon.util;

import com.google.common.util.concurrent.RateLimiter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import org.apache.commons.lang3.SystemUtils;

public class ae {
    private RateLimiter cEz = null;
    private RateLimiter cEA = null;
    private int cEB;
    private int cEC;
    private List<Long> cED = new ArrayList<Long>(5);
    private List<Long> cEE = new ArrayList<Long>(5);
    private boolean disabled = false;

    public ae() {
        if (SystemUtils.IS_OS_MAC_OSX || SystemUtils.IS_OS_LINUX) {
            this.disabled = true;
        }
    }

    public void reset() {
        this.cEz = null;
        this.cEA = null;
        this.cED.clear();
        this.cEE.clear();
    }

    public boolean hz(boolean bl2) {
        RateLimiter rateLimiter;
        if (this.disabled) {
            return true;
        }
        RateLimiter rateLimiter2 = rateLimiter = bl2 ? this.cEz : this.cEA;
        if (rateLimiter == null) {
            return true;
        }
        if (!rateLimiter.tryAcquire()) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        List<Long> list = bl2 ? this.cED : this.cEE;
        long l3 = l2 - 1000L;
        Iterator<Long> iterator = list.iterator();
        while (iterator.hasNext()) {
            long l4 = iterator.next();
            if (l4 >= l3) continue;
            iterator.remove();
        }
        if (list.size() >= (bl2 ? this.cEB : this.cEC)) {
            return false;
        }
        list.add(l2);
        return true;
    }

    public void kE(String string) {
        if (this.disabled) {
            return;
        }
        try {
            Field field;
            JsonObject jsonObject = (JsonObject)db.iR.fromJson(string, JsonObject.class);
            int n2 = jsonObject.get("clicksPerSecondLimit").getAsInt();
            JsonElement jsonElement = jsonObject.get("clicksPerSecondLimitRight");
            int n3 = jsonElement != null ? jsonElement.getAsInt() : n2;
            this.cEz = n2 > 0 ? RateLimiter.create((double)n2) : null;
            RateLimiter rateLimiter = this.cEA = n3 > 0 ? RateLimiter.create((double)n3) : null;
            if (this.cEz != null) {
                field = this.cEz.getClass().getDeclaredField("maxBurstSeconds");
                field.setAccessible(true);
                field.set(this.cEz, 0.05);
                this.cEz.setRate((double)n2);
            }
            if (this.cEA != null) {
                field = this.cEA.getClass().getDeclaredField("maxBurstSeconds");
                field.setAccessible(true);
                field.set(this.cEA, 0.05);
                this.cEA.setRate((double)n3);
            }
            this.cEB = n2;
            this.cEC = n3;
            if (this.cEz != null || this.cEA != null) {
                db.getInstance().fJ().a(new aHI().lM(LC.b("CPS Limiter", new Object[0])).lN(LC.b("This server has limited your CPS to {0} (left) and {1} (right) per second.", this.toString(this.cEB), this.toString(this.cEC))).a(aHH.a.INFO).byS());
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.cEz = null;
            this.cEA = null;
            this.cEB = -1;
            this.cEC = -1;
        }
    }

    private String toString(int n2) {
        return n2 <= 0 ? "Unlimited" : String.valueOf(n2);
    }
}

