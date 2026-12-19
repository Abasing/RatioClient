/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 */
import com.google.common.collect.Sets;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.Map;

public class boh
extends bnv<bog> {
    public bog a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        HashSet cfr_renamed_0 = Sets.newHashSet();
        for (Map.Entry entry : jsonObject.entrySet()) {
            String string = (String)entry.getKey();
            JsonObject cfr_renamed_2 = ni.l((JsonElement)entry.getValue(), "language");
            cfr_renamed_1 = ni.h(cfr_renamed_2, "region");
            cfr_renamed_1 = ni.h(cfr_renamed_2, "name");
            boolean cfr_renamed_4 = ni.a(cfr_renamed_2, "bidirectional", false);
            if (cfr_renamed_1.isEmpty()) {
                throw new JsonParseException("Invalid language->'" + string + "'->region: empty value");
            }
            if (cfr_renamed_1.isEmpty()) {
                throw new JsonParseException("Invalid language->'" + string + "'->name: empty value");
            }
            if (cfr_renamed_0.add(new bnr(string, cfr_renamed_1, cfr_renamed_1, cfr_renamed_4))) continue;
            throw new JsonParseException("Duplicate language->'" + string + "' defined");
        }
        return new bog(cfr_renamed_0);
    }

    @Override
    public String a() {
        return "language";
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return this.a(jsonElement, type, jsonDeserializationContext);
    }
}

