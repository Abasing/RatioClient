/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.lwjgl.util.vector.Vector3f
 */
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.Map;
import org.lwjgl.util.vector.Vector3f;

public class bgh {
    public final Vector3f a;
    public final Vector3f b;
    public final Map<cq, bgi> c;
    public final bgj d;
    public final boolean e;

    public bgh(Vector3f vector3f, Vector3f vector3f2, Map<cq, bgi> map, bgj bgj2, boolean bl2) {
        this.a = vector3f;
        this.b = vector3f2;
        this.c = map;
        this.d = bgj2;
        this.e = bl2;
        this.a();
    }

    private void a() {
        for (Map.Entry<cq, bgi> entry : this.c.entrySet()) {
            float[] fArray = this.a(entry.getKey());
            entry.getValue().e.a(fArray);
        }
    }

    private float[] a(cq cq2) {
        float[] fArray;
        switch (cq2) {
            case a: 
            case b: {
                fArray = new float[]{this.a.x, this.a.z, this.b.x, this.b.z};
                break;
            }
            case c: 
            case d: {
                fArray = new float[]{this.a.x, 16.0f - this.b.y, this.b.x, 16.0f - this.a.y};
                break;
            }
            case e: 
            case f: {
                fArray = new float[]{this.a.z, 16.0f - this.b.y, this.b.z, 16.0f - this.a.y};
                break;
            }
            default: {
                throw new NullPointerException();
            }
        }
        return fArray;
    }

    static class a
    implements JsonDeserializer<bgh> {
        a() {
        }

        public bgh a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            Vector3f cfr_renamed_0 = this.e(jsonObject);
            Vector3f cfr_renamed_2 = this.d(jsonObject);
            bgj cfr_renamed_4 = this.a(jsonObject);
            Map<cq, bgi> cfr_renamed_5 = this.a(jsonDeserializationContext, jsonObject);
            if (jsonObject.has("shade") && !ni.c(jsonObject, "shade")) {
                throw new JsonParseException("Expected shade to be a Boolean");
            }
            boolean cfr_renamed_6 = ni.a(jsonObject, "shade", true);
            return new bgh(cfr_renamed_0, cfr_renamed_2, cfr_renamed_5, cfr_renamed_4, cfr_renamed_6);
        }

        private bgj a(JsonObject jsonObject) {
            bgj cfr_renamed_6 = null;
            if (jsonObject.has("rotation")) {
                JsonObject jsonObject2 = ni.s(jsonObject, "rotation");
                Vector3f cfr_renamed_0 = this.a(jsonObject2, "origin");
                cfr_renamed_0.scale(0.0625f);
                cq.a cfr_renamed_2 = this.c(jsonObject2);
                float cfr_renamed_4 = this.b(jsonObject2);
                boolean cfr_renamed_5 = ni.a(jsonObject2, "rescale", false);
                cfr_renamed_6 = new bgj(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5);
            }
            return cfr_renamed_6;
        }

        private float b(JsonObject jsonObject) {
            float f2 = ni.k(jsonObject, "angle");
            if (f2 != 0.0f && ns.e(f2) != 22.5f && ns.e(f2) != 45.0f) {
                throw new JsonParseException("Invalid rotation " + f2 + " found, only -45/-22.5/0/22.5/45 allowed");
            }
            return f2;
        }

        private cq.a c(JsonObject jsonObject) {
            String string = ni.h(jsonObject, "axis");
            cq.a cfr_renamed_0 = cq.a.a(string.toLowerCase());
            if (cfr_renamed_0 == null) {
                throw new JsonParseException("Invalid rotation axis: " + string);
            }
            return cfr_renamed_0;
        }

        private Map<cq, bgi> a(JsonDeserializationContext jsonDeserializationContext, JsonObject jsonObject) {
            Map<cq, bgi> map = this.b(jsonDeserializationContext, jsonObject);
            if (map.isEmpty()) {
                throw new JsonParseException("Expected between 1 and 6 unique faces, got 0");
            }
            return map;
        }

        private Map<cq, bgi> b(JsonDeserializationContext jsonDeserializationContext, JsonObject jsonObject) {
            EnumMap enumMap = Maps.newEnumMap(cq.class);
            JsonObject cfr_renamed_0 = ni.s(jsonObject, "faces");
            for (Map.Entry entry : cfr_renamed_0.entrySet()) {
                cq cq2 = this.a((String)entry.getKey());
                enumMap.put(cq2, (bgi)jsonDeserializationContext.deserialize((JsonElement)entry.getValue(), bgi.class));
            }
            return enumMap;
        }

        private cq a(String string) {
            cq cq2 = cq.a(string);
            if (cq2 == null) {
                throw new JsonParseException("Unknown facing: " + string);
            }
            return cq2;
        }

        private Vector3f d(JsonObject jsonObject) {
            Vector3f vector3f = this.a(jsonObject, "to");
            if (vector3f.x < -16.0f || vector3f.y < -16.0f || vector3f.z < -16.0f || vector3f.x > 32.0f || vector3f.y > 32.0f || vector3f.z > 32.0f) {
                throw new JsonParseException("'to' specifier exceeds the allowed boundaries: " + vector3f);
            }
            return vector3f;
        }

        private Vector3f e(JsonObject jsonObject) {
            Vector3f vector3f = this.a(jsonObject, "from");
            if (vector3f.x < -16.0f || vector3f.y < -16.0f || vector3f.z < -16.0f || vector3f.x > 32.0f || vector3f.y > 32.0f || vector3f.z > 32.0f) {
                throw new JsonParseException("'from' specifier exceeds the allowed boundaries: " + vector3f);
            }
            return vector3f;
        }

        private Vector3f a(JsonObject jsonObject, String string) {
            JsonArray jsonArray = ni.t(jsonObject, string);
            if (jsonArray.size() != 3) {
                throw new JsonParseException("Expected 3 " + string + " values, found: " + jsonArray.size());
            }
            float[] cfr_renamed_0 = new float[3];
            for (int i2 = 0; i2 < cfr_renamed_0.length; ++i2) {
                cfr_renamed_0[i2] = ni.d(jsonArray.get(i2), string + "[" + i2 + "]");
            }
            return new Vector3f(cfr_renamed_0[0], cfr_renamed_0[1], cfr_renamed_0[2]);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

