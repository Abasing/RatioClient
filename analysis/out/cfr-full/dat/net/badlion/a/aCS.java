/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.acc;
import net.badlion.a.acd;
import net.badlion.a.ace;
import net.badlion.a.acf;
import net.badlion.a.acg;
import net.badlion.a.ack;
import net.badlion.a.aco;
import org.apache.http.client.methods.HttpUriRequest;

public class acs
implements aco<ack> {
    @aBP
    private final acf sessionKey;
    private final int aVX;

    private acs(acf acf2, int n2) {
        this.sessionKey = acf2;
        this.aVX = n2;
    }

    public static acs a(acf acf2, int n2) {
        return new acs(acf2, n2);
    }

    public static acs b(acf acf2) {
        return new acs(acf2, -1);
    }

    public ack asT() {
        HttpUriRequest httpUriRequest = acc.a(this).f("key", this.sessionKey).build();
        acg acg2 = acd.a(this, httpUriRequest.getURI());
        return acg2 == null ? new ack(false) : (ack)acg2;
    }

    @Override
    public ace asP() {
        return ace.LOGOUT;
    }

    @Override
    public /* synthetic */ acg asO() {
        return this.asT();
    }
}

