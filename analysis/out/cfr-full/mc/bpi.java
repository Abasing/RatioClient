/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.apache.commons.lang3.Validate
 */
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import org.apache.commons.lang3.Validate;

public class bpi
implements JsonDeserializer<bph> {
    public bph a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = ni.l(jsonElement, "entry");
        bph cfr_renamed_0 = new bph();
        cfr_renamed_0.a(ni.a(jsonObject, "replace", false));
        bpg cfr_renamed_2 = bpg.a(ni.a(jsonObject, "category", bpg.a.a()));
        cfr_renamed_0.a(cfr_renamed_2);
        Validate.notNull((Object)((Object)cfr_renamed_2), (String)"Invalid category", (Object[])new Object[0]);
        if (jsonObject.has("sounds")) {
            JsonArray jsonArray = ni.t(jsonObject, "sounds");
            for (int i2 = 0; i2 < jsonArray.size(); ++i2) {
                JsonElement jsonElement2 = jsonArray.get(i2);
                bph.a cfr_renamed_4 = new bph.a();
                if (ni.a(jsonElement2)) {
                    cfr_renamed_4.a(ni.a(jsonElement2, "sound"));
                } else {
                    JsonObject jsonObject2 = ni.l(jsonElement2, "sound");
                    cfr_renamed_4.a(ni.h(jsonObject2, "name"));
                    if (jsonObject2.has("type")) {
                        bph.a.a a2 = bph.a.a.a(ni.h(jsonObject2, "type"));
                        Validate.notNull((Object)((Object)a2), (String)"Invalid type", (Object[])new Object[0]);
                        cfr_renamed_4.a(a2);
                    }
                    if (jsonObject2.has("volume")) {
                        float f2 = ni.k(jsonObject2, "volume");
                        Validate.isTrue((f2 > 0.0f ? 1 : 0) != 0, (String)"Invalid volume", (Object[])new Object[0]);
                        cfr_renamed_4.a(f2);
                    }
                    if (jsonObject2.has("pitch")) {
                        float f3 = ni.k(jsonObject2, "pitch");
                        Validate.isTrue((f3 > 0.0f ? 1 : 0) != 0, (String)"Invalid pitch", (Object[])new Object[0]);
                        cfr_renamed_4.b(f3);
                    }
                    if (jsonObject2.has("weight")) {
                        int n2 = ni.m(jsonObject2, "weight");
                        Validate.isTrue((n2 > 0 ? 1 : 0) != 0, (String)"Invalid weight", (Object[])new Object[0]);
                        cfr_renamed_4.a(n2);
                    }
                    if (jsonObject2.has("stream")) {
                        cfr_renamed_4.a(ni.i(jsonObject2, "stream"));
                    }
                }
                cfr_renamed_0.a().add(cfr_renamed_4);
            }
        }
        return cfr_renamed_0;
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return this.a(jsonElement, type, jsonDeserializationContext);
    }
}

