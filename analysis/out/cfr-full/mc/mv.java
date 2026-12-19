/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.FileUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mv
extends nb {
    private static final Logger b = LogManager.getLogger();
    private final MinecraftServer c;
    private final File d;
    private final Set<mw> e = Sets.newHashSet();
    private int f = -300;
    private boolean g = false;

    public mv(MinecraftServer minecraftServer, File file) {
        this.c = minecraftServer;
        this.d = file;
    }

    public void a() {
        if (this.d.isFile()) {
            try {
                this.a.clear();
                this.a.putAll(this.a(FileUtils.readFileToString((File)this.d)));
            }
            catch (IOException iOException) {
                b.error("Couldn't read statistics file " + this.d, (Throwable)iOException);
            }
            catch (JsonParseException jsonParseException) {
                b.error("Couldn't parse statistics file " + this.d, (Throwable)jsonParseException);
            }
        }
    }

    public void b() {
        try {
            FileUtils.writeStringToFile((File)this.d, (String)mv.a(this.a));
        }
        catch (IOException iOException) {
            b.error("Couldn't save stats", (Throwable)iOException);
        }
    }

    @Override
    public void a(wn wn2, mw mw2, int n2) {
        cfr_renamed_1 = mw2.d() ? this.a(mw2) : 0;
        super.a(wn2, mw2, n2);
        this.e.add(mw2);
        if (mw2.d() && cfr_renamed_1 == 0 && n2 > 0) {
            this.g = true;
            if (this.c.aB()) {
                this.c.ap().a(new fb("chat.type.achievement", wn2.f_(), mw2.j()));
            }
        }
        if (mw2.d() && cfr_renamed_1 > 0 && n2 == 0) {
            this.g = true;
            if (this.c.aB()) {
                this.c.ap().a(new fb("chat.type.achievement.taken", wn2.f_(), mw2.j()));
            }
        }
    }

    public Set<mw> c() {
        HashSet hashSet = Sets.newHashSet(this.e);
        this.e.clear();
        this.g = false;
        return hashSet;
    }

    public Map<mw, my> a(String string) {
        JsonElement jsonElement = new JsonParser().parse(string);
        if (!jsonElement.isJsonObject()) {
            return Maps.newHashMap();
        }
        JsonObject cfr_renamed_0 = jsonElement.getAsJsonObject();
        HashMap cfr_renamed_2 = Maps.newHashMap();
        for (Map.Entry entry2 : cfr_renamed_0.entrySet()) {
            Map.Entry entry2;
            mw mw2 = na.a((String)entry2.getKey());
            if (mw2 != null) {
                my my2 = new my();
                if (((JsonElement)entry2.getValue()).isJsonPrimitive() && ((JsonElement)entry2.getValue()).getAsJsonPrimitive().isNumber()) {
                    my2.a(((JsonElement)entry2.getValue()).getAsInt());
                } else if (((JsonElement)entry2.getValue()).isJsonObject()) {
                    JsonObject jsonObject = ((JsonElement)entry2.getValue()).getAsJsonObject();
                    if (jsonObject.has("value") && jsonObject.get("value").isJsonPrimitive() && jsonObject.get("value").getAsJsonPrimitive().isNumber()) {
                        my2.a(jsonObject.getAsJsonPrimitive("value").getAsInt());
                    }
                    if (jsonObject.has("progress") && mw2.l() != null) {
                        try {
                            Constructor<? extends mz> constructor = mw2.l().getConstructor(new Class[0]);
                            mz cfr_renamed_4 = constructor.newInstance(new Object[0]);
                            cfr_renamed_4.a(jsonObject.get("progress"));
                            my2.a(cfr_renamed_4);
                        }
                        catch (Throwable throwable) {
                            b.warn("Invalid statistic progress in " + this.d, throwable);
                        }
                    }
                }
                cfr_renamed_2.put(mw2, my2);
                continue;
            }
            b.warn("Invalid statistic in " + this.d + ": Don't know what " + (String)entry2.getKey() + " is");
        }
        return cfr_renamed_2;
    }

    public static String a(Map<mw, my> map) {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry<mw, my> entry : map.entrySet()) {
            if (entry.getValue().b() != null) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("value", (Number)entry.getValue().a());
                try {
                    jsonObject2.add("progress", entry.getValue().b().a());
                }
                catch (Throwable cfr_renamed_0) {
                    b.warn("Couldn't save statistic " + entry.getKey().e() + ": error serializing progress", cfr_renamed_0);
                }
                jsonObject.add(entry.getKey().e, (JsonElement)jsonObject2);
                continue;
            }
            jsonObject.addProperty(entry.getKey().e, (Number)entry.getValue().a());
        }
        return jsonObject.toString();
    }

    public void d() {
        for (mw mw2 : this.a.keySet()) {
            this.e.add(mw2);
        }
    }

    public void a(lf lf22) {
        lf lf22;
        int n2 = this.c.at();
        HashMap cfr_renamed_0 = Maps.newHashMap();
        if (this.g || n2 - this.f > 300) {
            this.f = n2;
            for (mw mw2 : this.c()) {
                cfr_renamed_0.put(mw2, this.a(mw2));
            }
        }
        lf22.a.a(new fr(cfr_renamed_0));
    }

    public void b(lf lf22) {
        lf lf22;
        HashMap hashMap = Maps.newHashMap();
        for (mq mq2 : mr.e) {
            if (!this.a(mq2)) continue;
            hashMap.put(mq2, this.a((mw)mq2));
            this.e.remove(mq2);
        }
        lf22.a.a(new fr(hashMap));
    }

    public boolean e() {
        return this.g;
    }
}

