/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 */
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

public class bgi {
    public static final cq a = null;
    public final cq b;
    public final int c;
    public final String d;
    public final bgk e;

    public bgi(cq cq2, int n2, String string, bgk bgk2) {
        this.b = cq2;
        this.c = n2;
        this.d = string;
        this.e = bgk2;
    }

    static class a
    implements JsonDeserializer<bgi> {
        a() {
        }

        public bgi a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            cq cfr_renamed_0 = this.c(jsonObject);
            int cfr_renamed_2 = this.a(jsonObject);
            String cfr_renamed_4 = this.b(jsonObject);
            bgk cfr_renamed_5 = (bgk)jsonDeserializationContext.deserialize((JsonElement)jsonObject, bgk.class);
            return new bgi(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, cfr_renamed_5);
        }

        protected int a(JsonObject jsonObject) {
            return ni.a(jsonObject, "tintindex", -1);
        }

        private String b(JsonObject jsonObject) {
            return ni.h(jsonObject, "texture");
        }

        private cq c(JsonObject jsonObject) {
            String string = ni.a(jsonObject, "cullface", "");
            return cq.a(string);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

