/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  org.apache.commons.lang3.Validate
 */
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.apache.commons.lang3.Validate;

public class bob
extends bnv<boa>
implements JsonSerializer<boa> {
    public boa a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        ArrayList arrayList = Lists.newArrayList();
        JsonObject cfr_renamed_0 = ni.l(jsonElement, "metadata section");
        int cfr_renamed_2 = ni.a(cfr_renamed_0, "frametime", 1);
        if (cfr_renamed_2 != 1) {
            Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)cfr_renamed_2, (String)"Invalid default frame time");
        }
        if (cfr_renamed_0.has("frames")) {
            try {
                JsonArray jsonArray = ni.t(cfr_renamed_0, "frames");
                for (int i2 = 0; i2 < jsonArray.size(); ++i2) {
                    JsonElement jsonElement2 = jsonArray.get(i2);
                    bnz cfr_renamed_4 = this.a(i2, jsonElement2);
                    if (cfr_renamed_4 == null) continue;
                    arrayList.add(cfr_renamed_4);
                }
            }
            catch (ClassCastException classCastException) {
                throw new JsonParseException("Invalid animation->frames: expected array, was " + cfr_renamed_0.get("frames"), (Throwable)classCastException);
            }
        }
        int n2 = ni.a(cfr_renamed_0, "width", -1);
        i2 = ni.a(cfr_renamed_0, "height", -1);
        if (n2 != -1) {
            Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)n2, (String)"Invalid width");
        }
        if (i2 != -1) {
            Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)i2, (String)"Invalid height");
        }
        boolean cfr_renamed_5 = ni.a(cfr_renamed_0, "interpolate", false);
        return new boa(arrayList, n2, i2, cfr_renamed_2, cfr_renamed_5);
    }

    private bnz a(int n2, JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            return new bnz(ni.f(jsonElement, "frames[" + n2 + "]"));
        }
        if (jsonElement.isJsonObject()) {
            JsonObject jsonObject = ni.l(jsonElement, "frames[" + n2 + "]");
            int cfr_renamed_0 = ni.a(jsonObject, "time", -1);
            if (jsonObject.has("time")) {
                Validate.inclusiveBetween((long)1L, (long)Integer.MAX_VALUE, (long)cfr_renamed_0, (String)"Invalid frame time");
            }
            int cfr_renamed_2 = ni.m(jsonObject, "index");
            Validate.inclusiveBetween((long)0L, (long)Integer.MAX_VALUE, (long)cfr_renamed_2, (String)"Invalid frame index");
            return new bnz(cfr_renamed_2, cfr_renamed_0);
        }
        return null;
    }

    public JsonElement a(boa boa2, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("frametime", (Number)boa2.d());
        if (boa2.b() != -1) {
            jsonObject.addProperty("width", (Number)boa2.b());
        }
        if (boa2.a() != -1) {
            jsonObject.addProperty("height", (Number)boa2.a());
        }
        if (boa2.c() > 0) {
            JsonArray jsonArray = new JsonArray();
            for (int i2 = 0; i2 < boa2.c(); ++i2) {
                if (boa2.b(i2)) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("index", (Number)boa2.c(i2));
                    jsonObject2.addProperty("time", (Number)boa2.a(i2));
                    jsonArray.add((JsonElement)jsonObject2);
                    continue;
                }
                jsonArray.add((JsonElement)new JsonPrimitive((Number)boa2.c(i2)));
            }
            jsonObject.add("frames", (JsonElement)jsonArray);
        }
        return jsonObject;
    }

    @Override
    public String a() {
        return "animation";
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return this.a(jsonElement, type, jsonDeserializationContext);
    }

    public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
        return this.a((boa)object, type, jsonSerializationContext);
    }
}

