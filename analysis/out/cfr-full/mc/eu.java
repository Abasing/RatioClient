/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.google.gson.TypeAdapterFactory
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapterFactory;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public interface eu
extends Iterable<eu> {
    public eu a(ez var1);

    public ez b();

    public eu a(String var1);

    public eu a(eu var1);

    public String e();

    public String c();

    public String d();

    public List<eu> a();

    public eu f();

    public static class a
    implements JsonDeserializer<eu>,
    JsonSerializer<eu> {
        private static final Gson a;

        /*
         * WARNING - void declaration
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public eu a(JsonElement jsonElement2, Type type, JsonDeserializationContext jsonDeserializationContext2) throws JsonParseException {
            void var5_14;
            JsonElement jsonElement2;
            if (jsonElement2.isJsonPrimitive()) {
                return new fa(jsonElement2.getAsString());
            }
            if (jsonElement2.isJsonObject()) {
                JsonDeserializationContext jsonDeserializationContext2;
                void var5_12;
                String string;
                JsonObject jsonObject = jsonElement2.getAsJsonObject();
                if (jsonObject.has("text")) {
                    fa fa2 = new fa(jsonObject.get("text").getAsString());
                } else if (jsonObject.has("translate")) {
                    string = jsonObject.get("translate").getAsString();
                    if (jsonObject.has("with")) {
                        JsonArray jsonArray = jsonObject.getAsJsonArray("with");
                        Object[] cfr_renamed_0 = new Object[jsonArray.size()];
                        for (int i2 = 0; i2 < cfr_renamed_0.length; ++i2) {
                            cfr_renamed_0[i2] = this.a(jsonArray.get(i2), type, jsonDeserializationContext2);
                            if (!(cfr_renamed_0[i2] instanceof fa) || !(cfr_renamed_1 = (fa)cfr_renamed_0[i2]).b().g() || !cfr_renamed_1.a().isEmpty()) continue;
                            cfr_renamed_0[i2] = cfr_renamed_1.g();
                        }
                        fb fb2 = new fb(string, cfr_renamed_0);
                    } else {
                        fb fb3 = new fb(string, new Object[0]);
                    }
                } else if (jsonObject.has("score")) {
                    string = jsonObject.getAsJsonObject("score");
                    if (!string.has("name") || !string.has("objective")) throw new JsonParseException("A score component needs a least a name and an objective");
                    ex ex2 = new ex(ni.h((JsonObject)string, "name"), ni.h((JsonObject)string, "objective"));
                    if (string.has("value")) {
                        ex2.b(ni.h((JsonObject)string, "value"));
                    }
                } else {
                    if (!jsonObject.has("selector")) throw new JsonParseException("Don't know how to turn " + jsonElement2.toString() + " into a Component");
                    ey ey2 = new ey(ni.h(jsonObject, "selector"));
                }
                if (jsonObject.has("extra")) {
                    string = jsonObject.getAsJsonArray("extra");
                    if (string.size() <= 0) throw new JsonParseException("Unexpected empty array of components");
                    for (int i3 = 0; i3 < string.size(); ++i3) {
                        var5_12.a(this.a(string.get(i3), type, jsonDeserializationContext2));
                    }
                }
                var5_12.a((ez)jsonDeserializationContext2.deserialize(jsonElement2, ez.class));
                return var5_12;
            }
            if (!jsonElement2.isJsonArray()) throw new JsonParseException("Don't know how to turn " + jsonElement2.toString() + " into a Component");
            JsonArray cfr_renamed_2 = jsonElement2.getAsJsonArray();
            Object var5_13 = null;
            for (JsonElement jsonElement3 : cfr_renamed_2) {
                eu eu2 = this.a(jsonElement3, jsonElement3.getClass(), jsonDeserializationContext2);
                if (var5_14 == null) {
                    eu eu3 = eu2;
                    continue;
                }
                var5_14.a(eu2);
            }
            return var5_14;
        }

        private void a(ez ez2, JsonObject jsonObject, JsonSerializationContext jsonSerializationContext) {
            JsonElement jsonElement = jsonSerializationContext.serialize((Object)ez2);
            if (jsonElement.isJsonObject()) {
                JsonObject jsonObject2 = (JsonObject)jsonElement;
                for (Map.Entry entry : jsonObject2.entrySet()) {
                    jsonObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
                }
            }
        }

        public JsonElement a(eu eu22, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject cfr_renamed_2;
            es es2;
            if (eu22 instanceof fa && eu22.b().g() && eu22.a().isEmpty()) {
                return new JsonPrimitive(((fa)eu22).g());
            }
            JsonObject jsonObject = new JsonObject();
            if (!eu22.b().g()) {
                this.a(eu22.b(), jsonObject, jsonSerializationContext);
            }
            if (!eu22.a().isEmpty()) {
                JsonArray object = new JsonArray();
                for (eu eu2 : eu22.a()) {
                    object.add(this.a(eu2, eu2.getClass(), jsonSerializationContext));
                }
                jsonObject.add("extra", (JsonElement)object);
            }
            if (eu22 instanceof fa) {
                jsonObject.addProperty("text", ((fa)eu22).g());
            } else if (eu22 instanceof fb) {
                es2 = (fb)eu22;
                jsonObject.addProperty("translate", ((fb)es2).i());
                if (((fb)es2).j() != null && ((fb)es2).j().length > 0) {
                    cfr_renamed_2 = new JsonArray();
                    for (Object object2 : ((fb)es2).j()) {
                        if (object2 instanceof eu) {
                            cfr_renamed_2.add(this.a((eu)object2, object2.getClass(), jsonSerializationContext));
                            continue;
                        }
                        cfr_renamed_2.add((JsonElement)new JsonPrimitive(String.valueOf(object2)));
                    }
                    jsonObject.add("with", (JsonElement)cfr_renamed_2);
                }
            } else if (eu22 instanceof ex) {
                es2 = (ex)eu22;
                cfr_renamed_2 = new JsonObject();
                cfr_renamed_2.addProperty("name", ((ex)es2).g());
                cfr_renamed_2.addProperty("objective", ((ex)es2).h());
                cfr_renamed_2.addProperty("value", ((ex)es2).e());
                jsonObject.add("score", (JsonElement)cfr_renamed_2);
            } else if (eu22 instanceof ey) {
                es2 = (ey)eu22;
                jsonObject.addProperty("selector", ((ey)es2).g());
            } else {
                throw new IllegalArgumentException("Don't know how to serialize " + eu22 + " as a Component");
            }
            return jsonObject;
        }

        public static String a(eu eu2) {
            return a.toJson((Object)eu2);
        }

        public static eu a(String string) {
            return (eu)a.fromJson(string, eu.class);
        }

        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.a((eu)object, type, jsonSerializationContext);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }

        static {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeHierarchyAdapter(eu.class, (Object)new a());
            gsonBuilder.registerTypeHierarchyAdapter(ez.class, (Object)new ez.a());
            gsonBuilder.registerTypeAdapterFactory((TypeAdapterFactory)new nr());
            a = gsonBuilder.create();
        }
    }
}

