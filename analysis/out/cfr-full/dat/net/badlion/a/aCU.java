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
import net.badlion.a.acm;
import net.badlion.a.aco;
import org.apache.http.client.methods.HttpUriRequest;

public class acu
implements aco<acm> {
    @aBP
    private final acf sessionKey;

    private acu(acf acf2) {
        this.sessionKey = acf2;
    }

    public static acu c(acf acf2) {
        return new acu(acf2);
    }

    public acm asW() {
        HttpUriRequest httpUriRequest = acc.a(this).f("key", this.sessionKey).build();
        acg acg2 = acd.a(this, httpUriRequest.getURI());
        return acg2 == null ? acm.asK() : (acm)acg2;
    }

    @Override
    public ace asP() {
        return ace.TIP;
    }

    @Override
    public /* synthetic */ acg asO() {
        return this.asW();
    }
}

