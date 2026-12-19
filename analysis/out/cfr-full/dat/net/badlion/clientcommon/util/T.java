/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.io.IOException;
import net.badlion.a.aBN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.u;
import net.badlion.clientcommon.util.x;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class t {
    private static final Logger LOGGER = LogManager.getLogger(t.class);

    public static void c(String string, cx<a> cx2) {
        t.a(string, 5, cx2);
    }

    public static void a(String string, int n2, cx<a> cx2) {
        db.jp.l(new u(n2, cx2, string));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String get(String string) {
        try (CloseableHttpResponse closeableHttpResponse = x.bAs().execute((HttpUriRequest)new HttpGet(string));){
            if (closeableHttpResponse.getStatusLine().getStatusCode() != 200) {
                LOGGER.error("[AssetUtil] Failed to execute web GET request on: " + string + ", encountered " + closeableHttpResponse.getStatusLine().getStatusCode());
                String string2 = null;
                return string2;
            }
            if (closeableHttpResponse.getEntity().getContentType() == null) return null;
            String string3 = EntityUtils.toString((HttpEntity)closeableHttpResponse.getEntity());
            return string3;
        }
        catch (IOException iOException) {
            LOGGER.error("[AssetUtil] Failed to execute web GET request on: " + string, (Throwable)iOException);
            return null;
        }
    }

    private static int ie(int n2) {
        if (n2 <= 1) {
            return n2;
        }
        int n3 = 1;
        int n4 = 1;
        for (int i2 = 2; i2 < n2; ++i2) {
            int n5 = n3;
            n3 += n4;
            n4 = n5;
        }
        return n3;
    }

    static /* synthetic */ String mi(String string) {
        return t.get(string);
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ int cfr_renamed_4(int n2) {
        return t.ie(n2);
    }

    public static enum b {
        MAX_ATTEMPTS,
        INTERRUPTED;

    }

    @aBN
    public static class a {
        private final boolean success;
        private final b error;
        private final String content;

        public a(String string) {
            this.success = true;
            this.error = null;
            this.content = string;
        }

        public a(b b2) {
            this.success = false;
            this.error = b2;
            this.content = null;
        }

        public boolean isSuccess() {
            return this.success;
        }

        public b bAr() {
            return this.error;
        }

        public String getContent() {
            return this.content;
        }
    }
}

