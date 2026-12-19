/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.apache.commons.lang3.Validate
 */
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import org.apache.commons.lang3.Validate;

public class boe
extends bnv<bod> {
    public bod a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        float[] cfr_renamed_0 = new float[256];
        float[] cfr_renamed_2 = new float[256];
        float[] cfr_renamed_4 = new float[256];
        float cfr_renamed_5 = 1.0f;
        float cfr_renamed_6 = 0.0f;
        float cfr_renamed_7 = 0.0f;
        if (jsonObject.has("characters")) {
            if (!jsonObject.get("characters").isJsonObject()) {
                throw new JsonParseException("Invalid font->characters: expected object, was " + jsonObject.get("characters"));
            }
            cfr_renamed_1 = jsonObject.getAsJsonObject("characters");
            if (cfr_renamed_1.has("default")) {
                if (!cfr_renamed_1.get("default").isJsonObject()) {
                    throw new JsonParseException("Invalid font->characters->default: expected object, was " + cfr_renamed_1.get("default"));
                }
                cfr_renamed_1 = cfr_renamed_1.getAsJsonObject("default");
                cfr_renamed_5 = ni.a(cfr_renamed_1, "width", cfr_renamed_5);
                Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)cfr_renamed_5, (String)"Invalid default width");
                cfr_renamed_6 = ni.a(cfr_renamed_1, "spacing", cfr_renamed_6);
                Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)cfr_renamed_6, (String)"Invalid default spacing");
                cfr_renamed_7 = ni.a(cfr_renamed_1, "left", cfr_renamed_6);
                Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)cfr_renamed_7, (String)"Invalid default left");
            }
            for (int i2 = 0; i2 < 256; ++i2) {
                JsonElement jsonElement2 = cfr_renamed_1.get(Integer.toString(i2));
                float cfr_renamed_8 = cfr_renamed_5;
                float cfr_renamed_9 = cfr_renamed_6;
                float cfr_renamed_10 = cfr_renamed_7;
                if (jsonElement2 != null) {
                    JsonObject jsonObject2 = ni.l(jsonElement2, "characters[" + i2 + "]");
                    cfr_renamed_8 = ni.a(jsonObject2, "width", cfr_renamed_5);
                    Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)cfr_renamed_8, (String)"Invalid width");
                    cfr_renamed_9 = ni.a(jsonObject2, "spacing", cfr_renamed_6);
                    Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)cfr_renamed_9, (String)"Invalid spacing");
                    cfr_renamed_10 = ni.a(jsonObject2, "left", cfr_renamed_7);
                    Validate.inclusiveBetween((double)0.0, (double)3.4028234663852886E38, (double)cfr_renamed_10, (String)"Invalid left");
                }
                cfr_renamed_0[i2] = cfr_renamed_8;
                cfr_renamed_2[i2] = cfr_renamed_9;
                cfr_renamed_4[i2] = cfr_renamed_10;
            }
        }
        return new bod(cfr_renamed_0, cfr_renamed_4, cfr_renamed_2);
    }

    @Override
    public String a() {
        return "font";
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return this.a(jsonElement, type, jsonDeserializationContext);
    }
}

