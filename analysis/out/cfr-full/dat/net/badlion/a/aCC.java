/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.client.methods.RequestBuilder
 */
package net.badlion.a;

import net.badlion.a.aco;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;

public class acc {
    private static final String aVV = "https://api.autotip.pro/";
    private final RequestBuilder aVW;

    private acc(aco aco2) {
        this.aVW = RequestBuilder.get().setUri(aVV + aco2.asP().getEndpoint());
    }

    public static acc a(aco aco2) {
        return new acc(aco2);
    }

    public acc f(String string, Object object) {
        this.aVW.addParameter(string, String.valueOf(object));
        return this;
    }

    public HttpUriRequest build() {
        return this.aVW.build();
    }
}

