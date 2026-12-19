/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.a.aKC;
import net.badlion.a.aza;
import net.badlion.a.azb;
import net.badlion.a.azc;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class ayZ {
    private static final Logger LOGGER = LogManager.getLogger(ayZ.class);
    private final String source;
    private final String eventName;
    private final List<Pair<String, String>> cow = new ArrayList<Pair<String, String>>();

    public ayZ(String string, String string2) {
        this.source = string;
        this.eventName = string2;
    }

    public static boolean bnf() {
        return aKC.bEz();
    }

    public ayZ j(String string, Object object) {
        this.cow.add(Pair.of(string, String.valueOf(object)));
        return this;
    }

    public void execute() {
        if (!ayZ.bnf()) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("source", this.source);
        jsonObject.addProperty("event", this.eventName);
        jsonObject.addProperty("voiceModEnabled", Boolean.valueOf(aza.bnA().isEnabled()));
        jsonObject.addProperty("publicProximityEnabled", Boolean.valueOf(aza.bnA().bnw().isTrue()));
        aza.bnx().a(this);
        for (Pair<String, String> pair : this.cow) {
            jsonObject.addProperty(pair.getA(), pair.getB());
        }
        LOGGER.info("Voice LOG:\n" + db.iQ.toJson((JsonElement)jsonObject));
    }

    @Nullable
    public <R> R d(Callable<R> callable) {
        try {
            R r2 = callable.call();
            this.j("methodResult", r2);
            this.execute();
            return r2;
        }
        catch (Exception exception) {
            this.j("methodError", exception.getMessage());
            this.execute();
            LOGGER.throwing((Throwable)exception);
            return null;
        }
    }

    public boolean N(Runnable runnable) {
        try {
            runnable.run();
            this.execute();
            return true;
        }
        catch (Exception exception) {
            this.j("methodError", exception.getMessage());
            this.execute();
            LOGGER.throwing((Throwable)exception);
            return false;
        }
    }

    public static String d(azc azc2) {
        if (azc2 == null) {
            return "null";
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("handle", (Number)azc2.getHandle());
        jsonObject.addProperty("activePeerCount", (Number)azc2.bnI().size());
        jsonObject.addProperty("roomData", db.iR.toJson((Object)azc2.bnH()));
        return db.iR.toJson((JsonElement)jsonObject);
    }

    public static String d(azb azb2) {
        if (azb2 == null) {
            return "null";
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("handle/peerId", (Number)azb2.getHandle());
        jsonObject.addProperty("mcUuid", String.valueOf(azb2.bnD()));
        if (azb2.bnE().isPresent()) {
            jsonObject.addProperty("peerData", db.iR.toJson((Object)azb2.bnE().get()));
        } else {
            jsonObject.addProperty("peerData", "Not present");
        }
        return db.iR.toJson((JsonElement)jsonObject);
    }
}

