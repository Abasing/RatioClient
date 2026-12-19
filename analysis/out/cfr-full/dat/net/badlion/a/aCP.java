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
import net.badlion.a.ach;
import net.badlion.a.aco;
import org.apache.http.client.methods.HttpUriRequest;

public class acp
implements aco<ach> {
    @aBP
    private final acf sessionKey;

    private acp(acf acf2) {
        this.sessionKey = acf2;
    }

    public static acp a(acf acf2) {
        return new acp(acf2);
    }

    public ach asQ() {
        HttpUriRequest httpUriRequest = acc.a(this).f("key", this.sessionKey).build();
        acg acg2 = acd.a(this, httpUriRequest.getURI());
        return acg2 == null ? new ach(false) : (ach)acg2;
    }

    @Override
    public ace asP() {
        return ace.KEEP_ALIVE;
    }

    @Override
    public /* synthetic */ acg asO() {
        return this.asQ();
    }
}

