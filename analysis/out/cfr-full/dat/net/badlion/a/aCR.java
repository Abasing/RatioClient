/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.aBN;
import net.badlion.a.aaN;
import net.badlion.a.acc;
import net.badlion.a.acd;
import net.badlion.a.ace;
import net.badlion.a.acg;
import net.badlion.a.acj;
import net.badlion.a.aco;
import org.apache.http.client.methods.HttpUriRequest;

@aBN
public class acr
implements aco<acj> {
    private final String profileName;
    private final UUID profileId;
    private final String hash;
    private final int tips;

    private acr(String string, UUID uUID, String string2, int n2) {
        this.profileName = string;
        this.profileId = uUID;
        this.hash = string2;
        this.tips = n2;
    }

    public static acr a(String string, UUID uUID, String string2, int n2) {
        return new acr(string, uUID, string2, n2);
    }

    public acj asS() {
        HttpUriRequest httpUriRequest = acc.a(this).f("username", this.profileName).f("uuid", this.profileId.toString().replace("-", "")).f("tips", this.tips).f("v", aaN.aTx).f("mc", aaN.aTy).f("os", "Badlion").f("hash", this.hash).build();
        acg acg2 = acd.a(this, httpUriRequest.getURI());
        return acg2 == null ? new acj(false) : (acj)acg2;
    }

    @Override
    public ace asP() {
        return ace.LOGIN;
    }

    @Override
    public /* synthetic */ acg asO() {
        return this.asS();
    }
}

