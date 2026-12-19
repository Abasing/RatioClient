/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

public class RealmsServerAddress {
    private final String host;
    private final int port;

    protected RealmsServerAddress(String string, int n2) {
        this.host = string;
        this.port = n2;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public static RealmsServerAddress parseString(String string) {
        bdd bdd2 = bdd.a(string);
        return new RealmsServerAddress(bdd2.a(), bdd2.b());
    }
}

