/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bor
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  jy
 *  ni
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.badlion.a.aH;
import net.badlion.a.aI;

public class bgm {
    static final Gson a = new GsonBuilder().registerTypeAdapter(bgm.class, (Object)new aH()).registerTypeAdapter(c.class, (Object)new aI()).create();
    private final Map<String, d> b = Maps.newHashMap();

    public static bgm a(Reader reader) {
        return (bgm)a.fromJson(reader, bgm.class);
    }

    public bgm(Collection<d> collection) {
        for (d d2 : collection) {
            this.b.put(d2.a, d2);
        }
    }

    public bgm(List<bgm> list) {
        for (bgm bgm2 : list) {
            this.b.putAll(bgm2.b);
        }
    }

    public d b(String string) {
        d d2 = this.b.get(string);
        if (d2 == null) {
            throw new b();
        }
        return d2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof bgm) {
            bgm bgm2 = (bgm)object;
            return this.b.equals(bgm2.b);
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public static class d {
        public final String a;
        private final List<c> b;

        public d(String string, List<c> list) {
            this.a = string;
            this.b = list;
        }

        public List<c> b() {
            return this.b;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof d)) {
                return false;
            }
            d d2 = (d)object;
            return !this.a.equals(d2.a) ? false : this.b.equals(d2.b);
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = 31 * n2 + this.b.hashCode();
            return n2;
        }
    }

    public static class c {
        private final jy a;
        private final bor b;
        private final boolean c;
        private final int d;

        public c(jy jy2, bor bor2, boolean bl2, int n2) {
            this.a = jy2;
            this.b = bor2;
            this.c = bl2;
            this.d = n2;
        }

        public jy a() {
            return this.a;
        }

        public bor b() {
            return this.b;
        }

        public boolean c() {
            return this.c;
        }

        public int d() {
            return this.d;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof c)) {
                return false;
            }
            c c2 = (c)object;
            return this.a.equals((Object)c2.a) && this.b == c2.b && this.c == c2.c;
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = 31 * n2 + (this.b != null ? this.b.hashCode() : 0);
            n2 = 31 * n2 + (this.c ? 1 : 0);
            return n2;
        }

        public static class a
        implements JsonDeserializer<c> {
            public c a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                String string = this.b(jsonObject);
                bor bor2 = this.a(jsonObject);
                boolean bl2 = this.d(jsonObject);
                int n2 = this.c(jsonObject);
                return new c(this.a(string), bor2, bl2, n2);
            }

            private jy a(String string) {
                jy jy2 = new jy(string);
                jy2 = new jy(jy2.b(), "block/" + jy2.a());
                return jy2;
            }

            private boolean d(JsonObject jsonObject) {
                return ni.a((JsonObject)jsonObject, (String)"uvlock", (boolean)false);
            }

            protected bor a(JsonObject jsonObject) {
                int n2;
                int n3 = ni.a((JsonObject)jsonObject, (String)"x", (int)0);
                bor bor2 = bor.a((int)n3, (int)(n2 = ni.a((JsonObject)jsonObject, (String)"y", (int)0)));
                if (bor2 == null) {
                    throw new JsonParseException("Invalid BlockModelRotation x: " + n3 + ", y: " + n2);
                }
                return bor2;
            }

            protected String b(JsonObject jsonObject) {
                return ni.h((JsonObject)jsonObject, (String)"model");
            }

            protected int c(JsonObject jsonObject) {
                return ni.a((JsonObject)jsonObject, (String)"weight", (int)1);
            }

            public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                return this.a(jsonElement, type, jsonDeserializationContext);
            }
        }
    }

    public class b
    extends RuntimeException {
    }

    public static class a
    implements JsonDeserializer<bgm> {
        public bgm a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            List<d> list = this.a(jsonDeserializationContext, jsonObject);
            return new bgm((Collection<d>)list);
        }

        protected List<d> a(JsonDeserializationContext jsonDeserializationContext, JsonObject jsonObject) {
            JsonObject jsonObject2 = ni.s((JsonObject)jsonObject, (String)"variants");
            ArrayList arrayList = Lists.newArrayList();
            for (Map.Entry entry : jsonObject2.entrySet()) {
                arrayList.add(this.a(jsonDeserializationContext, entry));
            }
            return arrayList;
        }

        protected d a(JsonDeserializationContext jsonDeserializationContext, Map.Entry<String, JsonElement> entry) {
            String string = entry.getKey();
            ArrayList arrayList = Lists.newArrayList();
            JsonElement jsonElement = entry.getValue();
            if (jsonElement.isJsonArray()) {
                for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
                    arrayList.add((c)jsonDeserializationContext.deserialize(jsonElement2, c.class));
                }
            } else {
                arrayList.add((c)jsonDeserializationContext.deserialize(jsonElement, c.class));
            }
            return new d(string, arrayList);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

