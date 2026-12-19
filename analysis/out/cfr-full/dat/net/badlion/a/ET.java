/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import net.badlion.a.eu;
import net.badlion.a.ex;
import net.badlion.a.ey;

public class et
implements JsonDeserializer<ex> {
    public ex b(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        ex ex2 = new ex();
        if (jsonObject.has("name")) {
            ex2.name = jsonObject.get("name").getAsString();
        }
        if (jsonObject.has("primaryMesh")) {
            ex2.primaryMesh = jsonObject.get("primaryMesh").getAsString();
        }
        if (jsonObject.has("scale")) {
            ex2.scale = jsonObject.get("scale").getAsFloat();
        }
        if (jsonObject.has("scaleGui")) {
            ex2.scaleGui = jsonObject.get("scaleGui").getAsFloat();
        }
        if (jsonObject.has("scaleItems")) {
            ex2.scaleItems = jsonObject.get("scaleItems").getAsFloat();
        }
        if (jsonObject.has("renderHeldItems")) {
            ex2.renderHeldItems = jsonObject.get("renderHeldItems").getAsBoolean();
        }
        if (jsonObject.has("leftHands")) {
            this.a(ex2.leftHands, jsonObject.get("leftHands"), jsonDeserializationContext);
        }
        if (jsonObject.has("rightHands")) {
            this.a(ex2.rightHands, jsonObject.get("rightHands"), jsonDeserializationContext);
        }
        if (jsonObject.has("head")) {
            ex2.head = jsonObject.get("head").getAsString();
        }
        if (jsonObject.has("meshes")) {
            ex2.meshes = (Map)jsonDeserializationContext.deserialize(jsonObject.get("meshes"), new eu(this).getType());
        }
        return ex2;
    }

    private void a(Map<String, ey> map, JsonElement jsonElement, JsonDeserializationContext jsonDeserializationContext) {
        block3: {
            block2: {
                map.clear();
                if (!jsonElement.isJsonArray()) break block2;
                for (String string : et.a(jsonElement.getAsJsonArray())) {
                    map.put(string, new ey(string));
                }
                break block3;
            }
            if (!jsonElement.isJsonObject()) break block3;
            for (Map.Entry entry : ((JsonObject)jsonElement).entrySet()) {
                ey ey2 = (ey)jsonDeserializationContext.deserialize((JsonElement)entry.getValue(), ey.class);
                ey2.pz = (String)entry.getKey();
                map.put(ey2.pz, ey2);
            }
        }
    }

    public static String[] a(JsonArray jsonArray) {
        ArrayList<String> arrayList = new ArrayList<String>(jsonArray.size());
        int n2 = jsonArray.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            JsonElement jsonElement = jsonArray.get(i2);
            if (!jsonElement.isJsonPrimitive()) continue;
            arrayList.add(jsonElement.getAsString());
        }
        return arrayList.toArray(new String[0]);
    }

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        return this.b(jsonElement, type, jsonDeserializationContext);
    }
}

