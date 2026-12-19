/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.c;
import net.badlion.clientcommon.util.x;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class b
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(b.class);
    private static final String bFS = "blc/skyblock/skyblockadblock.json";
    private transient List<String[]> bFT = Collections.emptyList();

    public b() {
        super("Ad Blocker", "", false, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        db.jp.l(new c(this));
    }

    public boolean iI(String string) {
        if (!this.isEnabled()) {
            return false;
        }
        String[] stringArray = string.split(" ");
        block0: for (String[] stringArray2 : this.bFT) {
            int n2 = 0;
            for (String string2 : stringArray) {
                int n3 = n2 + 1;
                if (n3 > stringArray.length - 1) continue block0;
                if (string2.equalsIgnoreCase(stringArray2[0]) || string2.equalsIgnoreCase(stringArray2[0] + ".")) {
                    if (stringArray[n3].equalsIgnoreCase(stringArray2[1])) {
                        return true;
                    }
                    if (stringArray[n3].equalsIgnoreCase("." + stringArray2[1])) {
                        return true;
                    }
                }
                ++n2;
            }
        }
        return false;
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableAdBlock.isTrue() && asw.isOnSkyblock();
    }

    private void aSY() {
        Object object;
        InputStream inputStream;
        JsonObject jsonObject = this.axT();
        if (jsonObject == null) {
            inputStream = x.getResourceAsStream(bFS);
            if (inputStream != null) {
                try {
                    object = x.j(inputStream);
                    Throwable throwable = null;
                    try {
                        jsonObject = new JsonParser().parse((Reader)object).getAsJsonObject();
                    }
                    catch (Throwable throwable2) {
                        throwable = throwable2;
                        throw throwable2;
                    }
                    finally {
                        if (object != null) {
                            if (throwable != null) {
                                try {
                                    ((BufferedReader)object).close();
                                }
                                catch (Throwable throwable3) {
                                    throwable.addSuppressed(throwable3);
                                }
                            } else {
                                ((BufferedReader)object).close();
                            }
                        }
                    }
                }
                catch (Exception exception) {
                    LOGGER.error("An error occured while trying to load the banned skyblock websites! " + exception.getMessage(), (Throwable)exception);
                }
            } else {
                LOGGER.error("Unable to load load the banned skyblock websites file!");
            }
        }
        if (jsonObject == null) {
            return;
        }
        inputStream = jsonObject.get("bannedWebsites").getAsJsonArray();
        object = new ArrayList(inputStream.size());
        for (int i2 = 0; i2 < inputStream.size(); ++i2) {
            String string = inputStream.get(i2).getAsString();
            object.add(string.split("\\."));
        }
        this.bFT = object;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    private JsonObject axT() {
        block30: {
            HttpGet httpGet = new HttpGet("https://assets.badlion.net/mods/skyblockadblock.json");
            try {
                Throwable throwable = null;
                try (CloseableHttpResponse closeableHttpResponse = x.bAs().execute((HttpUriRequest)httpGet);){
                    HttpEntity httpEntity = closeableHttpResponse.getEntity();
                    Header header = httpEntity.getContentType();
                    if (header != null) {
                        try (BufferedReader bufferedReader = x.j(httpEntity.getContent());){
                            JsonObject jsonObject = new JsonParser().parse((Reader)bufferedReader).getAsJsonObject();
                            return jsonObject;
                        }
                    }
                    break block30;
                    {
                        catch (Throwable throwable2) {
                            throwable = throwable2;
                            throw throwable2;
                        }
                        catch (Throwable throwable3) {
                            throw throwable3;
                        }
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return null;
    }

    static /* synthetic */ void a(b b2) {
        b2.aSY();
    }
}

