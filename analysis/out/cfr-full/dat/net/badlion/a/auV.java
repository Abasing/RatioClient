/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.io.File;
import net.badlion.a.YQ;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auD;
import net.badlion.a.auq;

public abstract class auv<T extends Enum<?>> {
    private final transient String apiName;
    protected transient String[] chR;
    protected transient String[] chS;
    protected transient auq chT;
    protected transient int acc;
    protected transient JsonObject chU;
    protected transient File chV;
    @aBP
    protected T lastGameMode;
    @aBP
    protected boolean autoGameMode = false;

    public auv(String string) {
        this.apiName = string;
        this.chR = this.biq();
        this.chS = this.bir();
    }

    public abstract String[] biq();

    public abstract String[] bir();

    public abstract void a(auD var1, boolean var2, aCN var3);

    public abstract void ahU();

    public abstract void b(YQ var1);

    public abstract void c(YQ var1);

    public abstract void kQ(String var1);

    public abstract String getPrefix();

    public String getSuffix() {
        return "";
    }

    public abstract String a(T var1);

    public abstract boolean hh(int var1);

    public String getApiName() {
        return this.apiName;
    }

    public String[] biB() {
        return this.chR;
    }

    public String[] biC() {
        return this.chS;
    }

    public JsonObject biD() {
        return this.chU;
    }

    public void o(JsonObject jsonObject) {
        this.chU = jsonObject;
    }

    public T biE() {
        return this.lastGameMode;
    }

    public void b(T t2) {
        this.lastGameMode = t2;
    }

    public void gE(boolean bl2) {
        this.autoGameMode = bl2;
    }

    public boolean biF() {
        return this.autoGameMode;
    }
}

