/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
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
 *  net.minecraft.server.MinecraftServer
 *  org.apache.commons.io.IOUtils
 */
import com.google.common.base.Charsets;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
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
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;

public class lt {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
    private final Map<String, a> c = new ConcurrentHashMap<String, a>();
    private final Map<UUID, a> d = new ConcurrentHashMap<UUID, a>();
    private final Deque<GameProfile> gameProfiles = new ConcurrentLinkedDeque<GameProfile>();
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
        ProfileLookupCallback profileLookupCallback = new ProfileLookupCallback(){

            public void onProfileLookupSucceeded(GameProfile gameProfile) {
                gameProfileArray[0] = gameProfile;
            }

            public void onProfileLookupFailed(GameProfile gameProfile, Exception exception) {
                gameProfileArray[0] = null;
            }
        };
        minecraftServer.aE().findProfilesByNames(new String[]{string}, Agent.MINECRAFT, profileLookupCallback);
        if (!minecraftServer.af() && gameProfileArray[0] == null) {
            UUID uUID = wn.a(new GameProfile((UUID)null, string));
            GameProfile gameProfile = new GameProfile(uUID, string);
            profileLookupCallback.onProfileLookupSucceeded(gameProfile);
        }
        return gameProfileArray[0];
    }

    public void a(GameProfile gameProfile) {
        this.a(gameProfile, null);
    }

    private void a(GameProfile gameProfile, Date date) {
        Object object;
        UUID uUID = gameProfile.getId();
        if (date == null) {
            object = Calendar.getInstance();
            ((Calendar)object).setTime(new Date());
            ((Calendar)object).add(2, 1);
            date = ((Calendar)object).getTime();
        }
        object = gameProfile.getName().toLowerCase(Locale.ROOT);
        a a2 = new a(gameProfile, date);
        if (this.d.containsKey(uUID)) {
            a a3 = this.d.get(uUID);
            this.c.remove(a3.a().getName().toLowerCase(Locale.ROOT));
            this.gameProfiles.remove(gameProfile);
        }
        this.c.put(gameProfile.getName().toLowerCase(Locale.ROOT), a2);
        this.d.put(uUID, a2);
        this.gameProfiles.addFirst(gameProfile);
        this.c();
    }

    public GameProfile a(String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        a a2 = this.c.get(string2);
        if (a2 != null && new Date().getTime() >= a2.c.getTime()) {
            this.d.remove(a2.a().getId());
            this.c.remove(a2.a().getName().toLowerCase(Locale.ROOT));
            this.gameProfiles.remove(a2.a());
            a2 = null;
        }
        if (a2 != null) {
            GameProfile gameProfile = a2.a();
            this.gameProfiles.remove(gameProfile);
            this.gameProfiles.addFirst(gameProfile);
        } else {
            GameProfile gameProfile = lt.a(this.f, string2);
            if (gameProfile != null) {
                this.a(gameProfile);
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
            this.gameProfiles.remove(gameProfile);
            this.gameProfiles.addFirst(gameProfile);
        }
        return a2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized void b() {
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = Files.newReader((File)this.g, (Charset)Charsets.UTF_8);
            List list = (List)this.b.fromJson((Reader)bufferedReader, (Type)h);
            this.c.clear();
            this.d.clear();
            this.gameProfiles.clear();
            for (a a2 : Lists.reverse((List)list)) {
                if (a2 == null) continue;
                this.a(a2.a(), a2.b());
            }
        }
        catch (FileNotFoundException fileNotFoundException) {
            IOUtils.closeQuietly(bufferedReader);
        }
        catch (JsonParseException jsonParseException) {
            IOUtils.closeQuietly(bufferedReader);
        }
        catch (Throwable throwable) {
            IOUtils.closeQuietly(bufferedReader);
            throw throwable;
        }
        IOUtils.closeQuietly((Reader)bufferedReader);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public synchronized void c() {
        String string = this.b.toJson(this.a(1000));
        BufferedWriter bufferedWriter = null;
        try {
            bufferedWriter = Files.newWriter((File)this.g, (Charset)Charsets.UTF_8);
            bufferedWriter.write(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            IOUtils.closeQuietly(bufferedWriter);
        }
        catch (IOException iOException) {
            IOUtils.closeQuietly(bufferedWriter);
            return;
        }
        catch (Throwable throwable) {
            IOUtils.closeQuietly(bufferedWriter);
            throw throwable;
        }
        IOUtils.closeQuietly((Writer)bufferedWriter);
        return;
    }

    private List<a> a(int n2) {
        ArrayList arrayList = Lists.newArrayList();
        for (GameProfile gameProfile : Lists.newArrayList((Iterator)Iterators.limit(this.gameProfiles.iterator(), (int)n2))) {
            a a2 = this.b(gameProfile.getId());
            if (a2 == null) continue;
            arrayList.add(a2);
        }
        return arrayList;
    }

    class b
    implements JsonDeserializer<a>,
    JsonSerializer<a> {
        private b() {
        }

        public JsonElement a(a a2, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", a2.a().getName());
            UUID uUID = a2.a().getId();
            jsonObject.addProperty("uuid", uUID == null ? "" : uUID.toString());
            jsonObject.addProperty("expiresOn", a.format(a2.b()));
            return jsonObject;
        }

        public a a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            if (jsonElement.isJsonObject()) {
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                JsonElement jsonElement2 = jsonObject.get("name");
                JsonElement jsonElement3 = jsonObject.get("uuid");
                JsonElement jsonElement4 = jsonObject.get("expiresOn");
                if (jsonElement2 != null && jsonElement3 != null) {
                    String string = jsonElement3.getAsString();
                    String string2 = jsonElement2.getAsString();
                    Date date = null;
                    if (jsonElement4 != null) {
                        try {
                            date = a.parse(jsonElement4.getAsString());
                        }
                        catch (ParseException parseException) {
                            date = null;
                        }
                    }
                    if (string2 != null && string != null) {
                        UUID uUID;
                        try {
                            uUID = UUID.fromString(string);
                        }
                        catch (Throwable throwable) {
                            return null;
                        }
                        lt lt2 = lt.this;
                        lt2.getClass();
                        a a2 = lt2.new a(new GameProfile(uUID, string2), date);
                        return a2;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }

        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.a((a)object, type, jsonSerializationContext);
        }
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
}

