/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import com.mlomb.freetypejni.Library;
import net.badlion.a.XH;
import net.badlion.a.db;
import net.badlion.clientcommon.util.I;

public final class df {
    private static final df kW = new df();
    private static final ThreadLocal<df> kX = new ThreadLocal();
    public final I kY = new I();
    public final XH kZ = new XH();
    public Object la;
    public Library lb;
    public boolean lc;

    public static df gf() {
        if (db.minecraft.isMainThread()) {
            return kW;
        }
        return df.gg();
    }

    private static df gg() {
        ThreadLocal<df> threadLocal = kX;
        df df2 = threadLocal.get();
        if (df2 == null) {
            df2 = new df();
            threadLocal.set(df2);
        }
        return df2;
    }
}

