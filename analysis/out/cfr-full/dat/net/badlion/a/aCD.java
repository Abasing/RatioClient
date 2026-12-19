/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonParseException
 *  org.apache.commons.io.IOUtils
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;
import net.badlion.a.aaN;
import net.badlion.a.acZ;
import net.badlion.a.acf;
import net.badlion.a.acg;
import net.badlion.a.aco;
import net.badlion.a.adQ;
import net.badlion.a.ada;
import net.badlion.a.adb;
import net.badlion.a.adc;
import net.badlion.a.add;
import org.apache.commons.io.IOUtils;

public class acd {
    private static final Gson aTv = new GsonBuilder().registerTypeAdapter(Locale.class, (Object)new ada()).registerTypeAdapter(Pattern.class, (Object)new adb()).registerTypeAdapter(acf.class, (Object)new adc()).registerTypeAdapter(adQ.class, (Object)new add()).registerTypeAdapter(Date.class, (Object)new acZ()).create();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static acg a(aco<?> aco2, URI uRI, int n2) {
        String string = null;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnection = (HttpURLConnection)uRI.toURL().openConnection();
            if (n2 >= 0) {
                httpURLConnection.setConnectTimeout(n2);
                httpURLConnection.setReadTimeout(n2);
            }
            httpURLConnection.setRequestProperty("User-Agent", "AutoTip v" + aaN.aTx);
            InputStream inputStream = httpURLConnection.getResponseCode() < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
            try {
                string = IOUtils.toString((InputStream)inputStream, (Charset)StandardCharsets.UTF_8);
            }
            finally {
                IOUtils.closeQuietly((InputStream)inputStream);
            }
            aaN.LOGGER.debug((Object)((Object)aco2.asP()) + " JSON: " + string);
            acg acg2 = (acg)aTv.fromJson(string, aco2.asP().getReplyClass());
            return acg2;
        }
        catch (JsonParseException | IOException throwable) {
            aaN.LOGGER.info((Object)((Object)aco2.asP()) + " JSON: " + string);
            acg acg3 = null;
            return acg3;
        }
        finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    public static acg a(aco<?> aco2, URI uRI) {
        return acd.a(aco2, uRI, -1);
    }
}

