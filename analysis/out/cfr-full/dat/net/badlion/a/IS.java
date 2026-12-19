/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import net.badlion.a.IR;
import net.badlion.a.IT;
import net.badlion.a.IU;
import net.badlion.a.IW;
import net.badlion.a.IX;
import net.badlion.a.IY;
import net.badlion.a.JA;
import net.badlion.a.JB;
import net.badlion.a.Jx;
import net.badlion.a.Jy;
import net.badlion.a.LC;
import net.badlion.a.YC;
import net.badlion.a.aBu;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class IS {
    private static final Logger LOGGER = LogManager.getLogger(IS.class);
    private final Executor alZ = aBu.newSingleThreadExecutor(new IT(this));
    private final File ama;
    private IR amb;
    private final Map<String, IR> amc = new LinkedHashMap<String, IR>();
    private final Map<Integer, a> amd = new LinkedHashMap<Integer, a>();

    public IS() {
        this.ama = new File(db.minecraft.UE(), "BLClient-Menu-Styles/");
        this.HW();
        this.cE("Default");
        this.HZ();
    }

    public void HW() {
        this.amc.clear();
        this.j(new Jy().GI().Hw());
        this.j(new JB().GI().Hw());
        this.j(new JA().GI().Hw());
    }

    public void init() {
        db.getInstance().eY().R(new IU(this));
    }

    public IR cD(String string) {
        return this.amc.get(string);
    }

    public void j(IR iR2) {
        this.amc.put(iR2.getName(), iR2);
    }

    public void k(IR iR2) {
        this.amc.values().remove(iR2);
    }

    public IR HX() {
        return this.amb;
    }

    public void cE(String string) {
        IR iR2 = this.amc.get(string);
        if (iR2 != null) {
            this.amb = iR2;
        }
    }

    public Collection<IR> HY() {
        return this.amc.values();
    }

    public void HZ() {
        File[] fileArray;
        if (!this.ama.isDirectory()) {
            this.ama.mkdir();
        }
        if ((fileArray = this.ama.listFiles(new IW(this))) != null) {
            for (File file : fileArray) {
                if (this.h(file)) {
                    LOGGER.info("Loaded menu style: " + file.getName());
                    continue;
                }
                LOGGER.warn("Failed to load menu style: " + file.getName());
            }
        }
    }

    private void Ia() {
        List<String> list = Arrays.asList("Christmas_Theme.json", "Hanukkah_Theme.json", "Halloween_Theme.json");
        for (String string : list) {
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(YC.class.getResourceAsStream("/assets/minecraft/blc/theme/" + string));
                Throwable throwable = null;
                try {
                    JsonObject jsonObject = (JsonObject)db.iR.fromJson((Reader)inputStreamReader, JsonObject.class);
                    if (!this.a(string, jsonObject)) continue;
                    this.cD(jsonObject.get("name").getAsString()).cJ(false);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStreamReader == null) continue;
                    if (throwable != null) {
                        try {
                            inputStreamReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStreamReader.close();
                }
            }
            catch (Exception exception) {
                LOGGER.error("Failed to load Badlion Theme Preset: " + string);
                LOGGER.catching((Throwable)exception);
            }
        }
    }

    public void l(IR iR2) {
        this.alZ.execute(new IX(this, iR2));
    }

    public void m(IR iR2) {
        String string = iR2.getName();
        this.alZ.execute(new IY(this, string));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(File file) {
        try (BufferedReader bufferedReader = x.w(file);){
            boolean bl2 = this.a(file.getName(), (JsonObject)db.iR.fromJson((Reader)bufferedReader, JsonObject.class));
            return bl2;
        }
        catch (Exception exception) {
            LOGGER.error("Could not load Badlion Client Menu Style from file: " + file.getName());
            LOGGER.catching((Throwable)exception);
            return false;
        }
    }

    private boolean a(String string, JsonObject jsonObject) {
        try {
            int n2;
            String string2;
            IR iR2;
            if (jsonObject.has("name") && (iR2 = this.amc.get(string2 = jsonObject.get("name").getAsString())) != null) {
                LOGGER.error("Badlion Client Menu Style: " + string + " is a duplicate!");
                return false;
            }
            int n3 = n2 = jsonObject.has("version") ? jsonObject.get("version").getAsInt() : 0;
            if (!this.a(string, n2, jsonObject)) {
                return false;
            }
            iR2 = this.cD(jsonObject.get("baseName").getAsString());
            JsonObject jsonObject2 = db.iQ.toJsonTree((Object)iR2).getAsJsonObject();
            this.a(jsonObject2, jsonObject);
            Jx jx2 = (Jx)db.iQ.fromJson((JsonElement)jsonObject, Jx.class);
            iR2.h(jx2);
            jx2.cJ(true);
            if (jx2.version < 2) {
                return false;
            }
            this.j(jx2.GI().Hw());
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load Badlion Client Menu Style: " + string);
            LOGGER.catching((Throwable)exception);
            return false;
        }
        return true;
    }

    private boolean a(String string, int n2, JsonObject jsonObject) {
        if (n2 >= IR.CURRENT_STYLE_VERSION) {
            return n2 == IR.CURRENT_STYLE_VERSION;
        }
        try {
            LOGGER.info("Converting old menu style: " + string);
            for (Map.Entry<Integer, a> entry : this.amd.entrySet()) {
                int n3 = entry.getKey();
                a a2 = entry.getValue();
                if (n3 <= n2) continue;
                a2.f(jsonObject);
            }
        }
        catch (Exception exception) {
            LOGGER.error("Something went wrong converting an old menu style to the current version: " + string, (Throwable)exception);
            return false;
        }
        return true;
    }

    private void a(JsonObject jsonObject, JsonObject jsonObject2) {
        for (Map.Entry entry : jsonObject.entrySet()) {
            if (!jsonObject2.has((String)entry.getKey())) {
                jsonObject2.add((String)entry.getKey(), (JsonElement)entry.getValue());
                continue;
            }
            if (!((JsonElement)entry.getValue()).isJsonObject() || !jsonObject2.get((String)entry.getKey()).isJsonObject()) continue;
            JsonObject jsonObject3 = ((JsonElement)entry.getValue()).getAsJsonObject();
            JsonObject jsonObject4 = jsonObject2.get((String)entry.getKey()).getAsJsonObject();
            this.a(jsonObject3, jsonObject4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(IR iR2, File file) {
        try {
            if (x.x(file) < 1024L) {
                db.getInstance().fJ().a(new aHI().lM(LC.b("Menu Style", new Object[0])).lN(LC.b("You are low on disk space, Badlion Client did not save your settings.", new Object[0])).a(aHH.a.WARNING).byS());
                return false;
            }
            LOGGER.info("Saving menu style to config: " + file.getName());
            try (BufferedWriter bufferedWriter = x.v(file);){
                db.iQ.toJson((Object)iR2, (Appendable)bufferedWriter);
                boolean bl2 = true;
                return bl2;
            }
            catch (Exception exception) {
                LOGGER.error("Failed to save Badlion Client Menu Style: " + file.getName());
                LOGGER.catching((Throwable)exception);
                return false;
            }
        }
        catch (IOException iOException) {
            LOGGER.info("Failed to save menu style: " + file.getName());
            LOGGER.catching((Throwable)iOException);
            return false;
        }
    }

    static /* synthetic */ Map a(IS iS2) {
        return iS2.amc;
    }

    static /* synthetic */ IR b(IS iS2) {
        return iS2.amb;
    }

    static /* synthetic */ File c(IS iS2) {
        return iS2.ama;
    }

    static /* synthetic */ boolean a(IS iS2, IR iR2, File file) {
        return iS2.a(iR2, file);
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    public static interface a {
        public void f(JsonObject var1);
    }
}

