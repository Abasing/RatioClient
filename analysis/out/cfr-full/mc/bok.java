/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 */
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public class bok
extends bnv<boj>
implements JsonSerializer<boj> {
    public boj a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        eu cfr_renamed_0 = (eu)jsonDeserializationContext.deserialize(jsonObject.get("description"), eu.class);
        if (cfr_renamed_0 == null) {
            throw new JsonParseException("Invalid/missing description!");
        }
        int cfr_renamed_2 = ni.m(jsonObject, "pack_format");
        return new boj(cfr_renamed_0, cfr_renamed_2);
    }

    public JsonElement a(boj boj2, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("pack_format", (Number)boj2.b());
        jsonObject.add("description", jsonSerializationContext.serialize((Object)boj2.a()));
        return jsonObject;
    }

    @Override
    public String a() {
        return "pack";
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return this.a(jsonElement, type, jsonDeserializationContext);
    }

    public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
        return this.a((boj)object, type, jsonSerializationContext);
    }
}

