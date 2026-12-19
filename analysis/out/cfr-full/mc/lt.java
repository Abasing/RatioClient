/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.io.Files
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.mojang.authlib.Agent
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.ProfileLookupCallback
 *  org.apache.commons.io.IOUtils
 */
import com.google.common.base.Charsets;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;

public class lt {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
    private final Map<String, a> c = Maps.newHashMap();
    private final Map<UUID, a> d = Maps.newHashMap();
    private final LinkedList<GameProfile> e = Lists.newLinkedList();
    private final MinecraftServer f;
    protected final Gson b;
    private final File g;
    private static final ParameterizedType h = new ParameterizedType(){

        @Override
        public Type[] getActualTypeArguments() {
            return new Type[]{a.class};
        }

        @Override
        public Type getRawType() {
            return List.class;
        }

        @Override
        public Type getOwnerType() {
            return null;
        }
    };

    public lt(MinecraftServer minecraftServer, File file) {
        this.f = minecraftServer;
        this.g = file;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeHierarchyAdapter(a.class, (Object)new b());
        this.b = gsonBuilder.create();
        this.b();
    }

    private static GameProfile a(MinecraftServer minecraftServer, String string) {
        final GameProfile[] gameProfileArray = new GameProfile[1];
        ProfileLookupCallback cfr_renamed_0 = new ProfileLookupCallback(){

            public void onProfileLookupSucceeded(GameProfile gameProfile) {
                gameProfileArray[0] = gameProfile;
            }

            public void onProfileLookupFailed(GameProfile gameProfile, Exception exception) {
                gameProfileArray[0] = null;
            }
        };
        minecraftServer.aE().findProfilesByNames(new String[]{string}, Agent.MINECRAFT, cfr_renamed_0);
        if (!minecraftServer.af() && gameProfileArray[0] == null) {
            UUID uUID = wn.a(new GameProfile(null, string));
            GameProfile cfr_renamed_2 = new GameProfile(uUID, string);
            cfr_renamed_0.onProfileLookupSucceeded(cfr_renamed_2);
        }
        return gameProfileArray[0];
    }

    public void a(GameProfile gameProfile) {
        this.a(gameProfile, null);
    }

    private void a(GameProfile gameProfile, Date cfr_renamed_17) {
        Date cfr_renamed_17;
        UUID uUID = gameProfile.getId();
        if (cfr_renamed_17 == null) {
            Object object = Calendar.getInstance();
            ((Calendar)object).setTime(new Date());
            ((Calendar)object).add(2, 1);
            cfr_renamed_17 = ((Calendar)object).getTime();
        }
        object = gameProfile.getName().toLowerCase(Locale.ROOT);
        a a2 = new a(gameProfile, cfr_renamed_17);
        if (this.d.containsKey(uUID)) {
            cfr_renamed_1 = this.d.get(uUID);
            this.c.remove(cfr_renamed_1.a().getName().toLowerCase(Locale.ROOT));
            this.e.remove(gameProfile);
        }
        this.c.put(gameProfile.getName().toLowerCase(Locale.ROOT), a2);
        this.d.put(uUID, a2);
        this.e.addFirst(gameProfile);
        this.c();
    }

    public GameProfile a(String string) {
        string2 = string.toLowerCase(Locale.ROOT);
        a a2 = this.c.get(string2);
        if (a2 != null && new Date().getTime() >= a2.c.getTime()) {
            this.d.remove(a2.a().getId());
            this.c.remove(a2.a().getName().toLowerCase(Locale.ROOT));
            this.e.remove(a2.a());
            a2 = null;
        }
        if (a2 != null) {
            GameProfile gameProfile = a2.a();
            this.e.remove(gameProfile);
            this.e.addFirst(gameProfile);
        } else {
            String string2;
            GameProfile cfr_renamed_0 = lt.a(this.f, string2);
            if (cfr_renamed_0 != null) {
                this.a(cfr_renamed_0);
                a2 = this.c.get(string2);
            }
        }
        this.c();
        return a2 == null ? null : a2.a();
    }

    public String[] a() {
        ArrayList arrayList = Lists.newArrayList(this.c.keySet());
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public GameProfile a(UUID uUID) {
        a a2 = this.d.get(uUID);
        return a2 == null ? null : a2.a();
    }

    private a b(UUID uUID) {
        a a2 = this.d.get(uUID);
        if (a2 != null) {
            GameProfile gameProfile = a2.a();
            this.e.remove(gameProfile);
            this.e.addFirst(gameProfile);
        }
        return a2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public void b() {
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = Files.newReader((File)this.g, (Charset)Charsets.UTF_8);
            List list = (List)this.b.fromJson((Reader)bufferedReader, (Type)h);
            this.c.clear();
            this.d.clear();
            this.e.clear();
            for (a a2 : Lists.reverse((List)list)) {
                if (a2 == null) continue;
                this.a(a2.a(), a2.b());
            }
        }
        catch (FileNotFoundException fileNotFoundException) {
            IOUtils.closeQuietly((Reader)bufferedReader);
        }
        catch (JsonParseException jsonParseException) {
            IOUtils.closeQuietly((Reader)bufferedReader);
            {
                catch (Throwable throwable) {
                    IOUtils.closeQuietly(bufferedReader);
                    throw throwable;
                }
            }
        }
        IOUtils.closeQuietly((Reader)bufferedReader);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public void c() {
        String string = this.b.toJson(this.a(1000));
        BufferedWriter cfr_renamed_0 = null;
        try {
            cfr_renamed_0 = Files.newWriter((File)this.g, (Charset)Charsets.UTF_8);
            cfr_renamed_0.write(string);
        }
        catch (FileNotFoundException cfr_renamed_2) {
            IOUtils.closeQuietly((Writer)cfr_renamed_0);
            return;
        }
        catch (IOException cfr_renamed_4) {
            IOUtils.closeQuietly((Writer)cfr_renamed_0);
            return;
            {
                catch (Throwable throwable) {
                    IOUtils.closeQuietly(cfr_renamed_0);
                    throw throwable;
                }
            }
        }
        IOUtils.closeQuietly((Writer)cfr_renamed_0);
    }

    private List<a> a(int n2) {
        ArrayList arrayList = Lists.newArrayList();
        cfr_renamed_1 = Lists.newArrayList((Iterator)Iterators.limit(this.e.iterator(), (int)n2));
        for (GameProfile gameProfile : cfr_renamed_1) {
            a a2 = this.b(gameProfile.getId());
            if (a2 == null) continue;
            arrayList.add(a2);
        }
        return arrayList;
    }

    class a {
        private final GameProfile b;
        private final Date c;

        private a(GameProfile gameProfile, Date date) {
            this.b = gameProfile;
            this.c = date;
        }

        public GameProfile a() {
            return this.b;
        }

        public Date b() {
            return this.c;
        }
    }

    class b
    implements JsonDeserializer<a>,
    JsonSerializer<a> {
        private b() {
        }

        public JsonElement a(a a2, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", a2.a().getName());
            UUID cfr_renamed_0 = a2.a().getId();
            jsonObject.addProperty("uuid", cfr_renamed_0 == null ? "" : cfr_renamed_0.toString());
            jsonObject.addProperty("expiresOn", a.format(a2.b()));
            return jsonObject;
        }

        public a a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            if (jsonElement.isJsonObject()) {
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                JsonElement cfr_renamed_0 = jsonObject.get("name");
                JsonElement cfr_renamed_2 = jsonObject.get("uuid");
                JsonElement cfr_renamed_4 = jsonObject.get("expiresOn");
                if (cfr_renamed_0 == null || cfr_renamed_2 == null) {
                    return null;
                }
                String cfr_renamed_5 = cfr_renamed_2.getAsString();
                String cfr_renamed_6 = cfr_renamed_0.getAsString();
                Date cfr_renamed_7 = null;
                if (cfr_renamed_4 != null) {
                    try {
                        cfr_renamed_7 = a.parse(cfr_renamed_4.getAsString());
                    }
                    catch (ParseException parseException) {
                        cfr_renamed_7 = null;
                    }
                }
                if (cfr_renamed_6 == null || cfr_renamed_5 == null) {
                    return null;
                }
                try {
                    UUID uUID = UUID.fromString(cfr_renamed_5);
                }
                catch (Throwable throwable) {
                    return null;
                }
                a a2 = new a(new GameProfile(uUID, cfr_renamed_6), cfr_renamed_7);
                return a2;
            }
            return null;
        }

        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.a((a)object, type, jsonSerializationContext);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

