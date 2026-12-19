/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgh
 *  bgi
 *  bgk
 *  bgq
 *  bgr
 *  bgr$b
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
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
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
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aC;
import net.badlion.a.aD;
import net.badlion.a.aE;
import net.badlion.a.aF;
import net.badlion.a.aG;
import net.badlion.a.aJ;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bgl {
    private static final Logger f = LogManager.getLogger();
    static final Gson a = new GsonBuilder().registerTypeAdapter(bgl.class, (Object)new aJ()).registerTypeAdapter(bgh.class, (Object)new aD()).registerTypeAdapter(bgi.class, (Object)new aE()).registerTypeAdapter(bgk.class, (Object)new aC()).registerTypeAdapter(bgq.class, (Object)new aG()).registerTypeAdapter(bgr.class, (Object)new aF()).create();
    public final List<bgh> g;
    private final boolean h;
    public final boolean i;
    public bgr j;
    public String b = "";
    public final Map<String, String> c;
    protected bgl d;
    public jy e;

    public static bgl a(Reader reader) {
        return (bgl)a.fromJson(reader, bgl.class);
    }

    public static bgl a(String string) {
        return bgl.a(new StringReader(string));
    }

    public bgl(List<bgh> list, Map<String, String> map, boolean bl2, boolean bl3, bgr bgr2) {
        this(null, list, map, bl2, bl3, bgr2);
    }

    public bgl(jy jy2, Map<String, String> map, boolean bl2, boolean bl3, bgr bgr2) {
        this(jy2, Collections.emptyList(), map, bl2, bl3, bgr2);
    }

    private bgl(jy jy2, List<bgh> list, Map<String, String> map, boolean bl2, boolean bl3, bgr bgr2) {
        this.g = list;
        this.i = bl2;
        this.h = bl3;
        this.c = map;
        this.e = jy2;
        this.j = bgr2;
    }

    public List<bgh> a() {
        return this.h() ? this.d.a() : this.g;
    }

    private boolean h() {
        return this.d != null;
    }

    public boolean b() {
        return this.h() ? this.d.b() : this.i;
    }

    public boolean c() {
        return this.h;
    }

    public boolean d() {
        return this.e == null || this.d != null && this.d.d();
    }

    public void a(Map<jy, bgl> map) {
        if (this.e != null) {
            this.d = map.get(this.e);
        }
    }

    public boolean b(String string) {
        return !"missingno".equals(this.c(string));
    }

    public String c(String string) {
        if (!this.d(string)) {
            string = '#' + string;
        }
        return this.a(string, new a(this));
    }

    public String a(String string, a a2) {
        if (this.d(string)) {
            if (this == a2.b) {
                f.warn("Unable to resolve texture due to upward reference: " + string + " in " + this.b);
                return "missingno";
            }
            String string2 = this.c.get(string.substring(1));
            if (string2 == null && this.h()) {
                string2 = this.d.a(string, a2);
            }
            a2.b = this;
            if (string2 != null && this.d(string2)) {
                string2 = a2.a.a(string2, a2);
            }
            return string2 != null && !this.d(string2) ? string2 : "missingno";
        }
        return string;
    }

    private boolean d(String string) {
        return string.charAt(0) == '#';
    }

    public jy e() {
        return this.e;
    }

    public bgl f() {
        return this.h() ? this.d.f() : this;
    }

    public bgr g() {
        bgq bgq2 = this.a(bgr.b.b);
        bgq bgq3 = this.a(bgr.b.c);
        bgq bgq4 = this.a(bgr.b.d);
        bgq bgq5 = this.a(bgr.b.e);
        bgq bgq6 = this.a(bgr.b.f);
        bgq bgq7 = this.a(bgr.b.g);
        return new bgr(bgq2, bgq3, bgq4, bgq5, bgq6, bgq7);
    }

    private bgq a(bgr.b b2) {
        return this.d != null && !this.j.c(b2) ? this.d.a(b2) : this.j.b(b2);
    }

    public static void b(Map<jy, bgl> map) {
        for (bgl bgl2 : map.values()) {
            try {
                bgl bgl3 = bgl2.d;
                bgl bgl4 = bgl3.d;
                while (bgl3 != bgl4) {
                    bgl bgl5 = bgl4.d;
                    if (bgl5 == null) {
                        return;
                    }
                    bgl4 = bgl5.d;
                    bgl3 = bgl3.d;
                }
                throw new c();
            }
            catch (NullPointerException nullPointerException) {
            }
        }
    }

    public static class c
    extends RuntimeException {
    }

    public static class b
    implements JsonDeserializer<bgl> {
        public bgl a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            List<bgh> list = this.a(jsonDeserializationContext, jsonObject);
            String string = this.c(jsonObject);
            boolean bl2 = StringUtils.isEmpty((CharSequence)string);
            boolean bl3 = list.isEmpty();
            if (bl3 && bl2) {
                throw new JsonParseException("BlockModel requires either elements or parent, found neither");
            }
            if (!bl2 && !bl3) {
                throw new JsonParseException("BlockModel requires either elements or parent, found both");
            }
            Map<String, String> map = this.b(jsonObject);
            boolean bl4 = this.a(jsonObject);
            bgr bgr2 = bgr.a;
            if (jsonObject.has("display")) {
                JsonObject jsonObject2 = ni.s((JsonObject)jsonObject, (String)"display");
                bgr2 = (bgr)jsonDeserializationContext.deserialize((JsonElement)jsonObject2, bgr.class);
            }
            return bl3 ? new bgl(new jy(string), map, bl4, true, bgr2) : new bgl(list, map, bl4, true, bgr2);
        }

        private Map<String, String> b(JsonObject jsonObject) {
            HashMap hashMap = Maps.newHashMap();
            if (jsonObject.has("textures")) {
                JsonObject jsonObject2 = jsonObject.getAsJsonObject("textures");
                for (Map.Entry entry : jsonObject2.entrySet()) {
                    hashMap.put(entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
                }
            }
            return hashMap;
        }

        private String c(JsonObject jsonObject) {
            return ni.a((JsonObject)jsonObject, (String)"parent", (String)"");
        }

        protected boolean a(JsonObject jsonObject) {
            return ni.a((JsonObject)jsonObject, (String)"ambientocclusion", (boolean)true);
        }

        protected List<bgh> a(JsonDeserializationContext jsonDeserializationContext, JsonObject jsonObject) {
            ArrayList arrayList = Lists.newArrayList();
            if (jsonObject.has("elements")) {
                for (JsonElement jsonElement : ni.t((JsonObject)jsonObject, (String)"elements")) {
                    arrayList.add((bgh)jsonDeserializationContext.deserialize(jsonElement, bgh.class));
                }
            }
            return arrayList;
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }

    protected static final class a {
        public final bgl a;
        public bgl b;

        private a(bgl bgl2) {
            this.a = bgl2;
        }
    }
}

