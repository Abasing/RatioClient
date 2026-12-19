/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.aBN;
import net.badlion.a.aaN;
import net.badlion.a.acc;
import net.badlion.a.acd;
import net.badlion.a.ace;
import net.badlion.a.acg;
import net.badlion.a.aci;
import net.badlion.a.aco;
import org.apache.http.client.methods.HttpUriRequest;

@aBN
public class acq
implements aco<aci> {
    private final Locale locale;

    private acq(aaN aaN2) {
        this.locale = aaN2.apB().getLocale();
    }

    public static acq a(aaN aaN2) {
        return new acq(aaN2);
    }

    public aci asR() {
        HttpUriRequest httpUriRequest = acc.a(this).f("lang", this.locale.toLanguageTag()).f("v", aaN.aTx.get()).build();
        acg acg2 = acd.a(this, httpUriRequest.getURI());
        return acg2 == null ? new aci(false) : (aci)acg2;
    }

    @Override
    public ace asP() {
        return ace.LOCALE;
    }

    @Override
    public /* synthetic */ acg asO() {
        return this.asR();
    }
}

