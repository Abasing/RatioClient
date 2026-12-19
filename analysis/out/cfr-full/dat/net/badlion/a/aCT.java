/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.aaN;
import net.badlion.a.acc;
import net.badlion.a.acd;
import net.badlion.a.ace;
import net.badlion.a.acg;
import net.badlion.a.acl;
import net.badlion.a.aco;
import net.badlion.a.adQ;
import org.apache.http.client.methods.HttpUriRequest;

public class act
implements aco<acl> {
    @aBP
    private final adQ version = aaN.aTx;

    private act() {
    }

    public static act asU() {
        return new act();
    }

    public acl asV() {
        HttpUriRequest httpUriRequest = acc.a(this).f("v", this.version.get()).build();
        acg acg2 = acd.a(this, httpUriRequest.getURI());
        return acg2 == null ? new acl(false) : (acl)acg2;
    }

    @Override
    public ace asP() {
        return ace.SETTINGS;
    }

    @Override
    public /* synthetic */ acg asO() {
        return this.asV();
    }
}

