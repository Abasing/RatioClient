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
 *  es
 *  ez
 *  ez$a
 *  ni
 *  nr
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
import java.util.Date;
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

    public Date getDate();

    public void setDate(Date var1);

    public eu createShallowCopy();

    public static class a
    implements JsonDeserializer<eu>,
    JsonSerializer<eu> {
        private static final Gson a;

        public eu a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            String string;
            es es2;
            if (jsonElement.isJsonPrimitive()) {
                return new fa(jsonElement.getAsString());
            }
            if (!jsonElement.isJsonObject()) {
                if (jsonElement.isJsonArray()) {
                    JsonArray jsonArray = jsonElement.getAsJsonArray();
                    eu eu2 = null;
                    for (JsonElement jsonElement2 : jsonArray) {
                        eu eu3 = this.a(jsonElement2, jsonElement2.getClass(), jsonDeserializationContext);
                        if (eu2 == null) {
                            eu2 = eu3;
                            continue;
                        }
                        eu2.a(eu3);
                    }
                    return eu2;
                }
                throw new JsonParseException("Don't know how to turn " + jsonElement.toString() + " into a Component");
            }
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (jsonObject.has("text")) {
                es2 = new fa(jsonObject.get("text").getAsString());
            } else if (jsonObject.has("translate")) {
                string = jsonObject.get("translate").getAsString();
                if (jsonObject.has("with")) {
                    JsonArray jsonArray = jsonObject.getAsJsonArray("with");
                    Object[] objectArray = new Object[jsonArray.size()];
                    for (int i2 = 0; i2 < objectArray.length; ++i2) {
                        fa fa2;
                        objectArray[i2] = this.a(jsonArray.get(i2), type, jsonDeserializationContext);
                        if (!(objectArray[i2] instanceof fa) || !(fa2 = (fa)((Object)objectArray[i2])).b().g() || !fa2.a().isEmpty()) continue;
                        objectArray[i2] = fa2.g();
                    }
                    es2 = new fb(string, objectArray);
                } else {
                    es2 = new fb(string, new Object[0]);
                }
            } else if (jsonObject.has("score")) {
                string = jsonObject.getAsJsonObject("score");
                if (!string.has("name") || !string.has("objective")) {
                    throw new JsonParseException("A score component needs a least a name and an objective");
                }
                es2 = new ex(ni.h((JsonObject)string, (String)"name"), ni.h((JsonObject)string, (String)"objective"));
                if (string.has("value")) {
                    ((ex)es2).b(ni.h((JsonObject)string, (String)"value"));
                }
            } else {
                if (!jsonObject.has("selector")) {
                    throw new JsonParseException("Don't know how to turn " + jsonElement.toString() + " into a Component");
                }
                es2 = new ey(ni.h((JsonObject)jsonObject, (String)"selector"));
            }
            if (jsonObject.has("extra")) {
                string = jsonObject.getAsJsonArray("extra");
                if (string.size() <= 0) {
                    throw new JsonParseException("Unexpected empty array of components");
                }
                for (int i3 = 0; i3 < string.size(); ++i3) {
                    es2.a(this.a(string.get(i3), type, jsonDeserializationContext));
                }
            }
            es2.a((ez)jsonDeserializationContext.deserialize(jsonElement, ez.class));
            return es2;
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

        public JsonElement a(eu eu2, Type type, JsonSerializationContext jsonSerializationContext) {
            JsonObject jsonObject;
            Object object;
            if (eu2 instanceof fa && eu2.b().g() && eu2.a().isEmpty()) {
                return new JsonPrimitive(((fa)((Object)eu2)).g());
            }
            JsonObject jsonObject2 = new JsonObject();
            if (!eu2.b().g()) {
                this.a(eu2.b(), jsonObject2, jsonSerializationContext);
            }
            if (!eu2.a().isEmpty()) {
                object = new JsonArray();
                for (eu objectArray : eu2.a()) {
                    object.add(this.a(objectArray, objectArray.getClass(), jsonSerializationContext));
                }
                jsonObject2.add("extra", (JsonElement)object);
            }
            if (eu2 instanceof fa) {
                jsonObject2.addProperty("text", ((fa)((Object)eu2)).g());
            } else if (eu2 instanceof fb) {
                object = (fb)((Object)eu2);
                jsonObject2.addProperty("translate", ((fb)((Object)object)).i());
                if (((fb)((Object)object)).j() != null && ((fb)((Object)object)).j().length > 0) {
                    jsonObject = new JsonArray();
                    for (Object object2 : ((fb)((Object)object)).j()) {
                        if (object2 instanceof eu) {
                            jsonObject.add(this.a((eu)object2, object2.getClass(), jsonSerializationContext));
                            continue;
                        }
                        jsonObject.add((JsonElement)new JsonPrimitive(String.valueOf(object2)));
                    }
                    jsonObject2.add("with", (JsonElement)jsonObject);
                }
            } else if (eu2 instanceof ex) {
                object = (ex)((Object)eu2);
                jsonObject = new JsonObject();
                jsonObject.addProperty("name", ((ex)((Object)object)).g());
                jsonObject.addProperty("objective", ((ex)((Object)object)).h());
                jsonObject.addProperty("value", ((ex)((Object)object)).e());
                jsonObject2.add("score", (JsonElement)jsonObject);
            } else {
                if (!(eu2 instanceof ey)) {
                    throw new IllegalArgumentException("Don't know how to serialize " + eu2 + " as a Component");
                }
                object = (ey)((Object)eu2);
                jsonObject2.addProperty("selector", ((ey)((Object)object)).g());
            }
            return jsonObject2;
        }

        public static String a(eu eu2) {
            return a.toJson((Object)eu2);
        }

        public static eu a(String string) {
            return (eu)a.fromJson(string, eu.class);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }

        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.a((eu)object, type, jsonSerializationContext);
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

