/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgi
 *  bgk
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.badlion.a.aC;

public class aE
extends TypeAdapter<bgi> {
    public void a(JsonWriter jsonWriter, bgi bgi2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bgi h(JsonReader jsonReader) {
        return aE.i(jsonReader);
    }

    public static bgi i(JsonReader jsonReader) {
        cq cq2 = null;
        int n2 = -1;
        String string = null;
        float[] fArray = null;
        int n3 = 0;
        jsonReader.beginObject();
        block14: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "cullface": {
                    cq2 = cq.a(jsonReader.nextString());
                    continue block14;
                }
                case "tintindex": {
                    n2 = jsonReader.nextInt();
                    continue block14;
                }
                case "texture": {
                    string = jsonReader.nextString();
                    continue block14;
                }
                case "uv": {
                    fArray = aC.c(jsonReader);
                    continue block14;
                }
                case "rotation": {
                    n3 = aC.d(jsonReader);
                    continue block14;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (string == null) {
            throw new JsonParseException("Missing texture");
        }
        return new bgi(cq2, n2, string, new bgk(fArray, n3));
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.h(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bgi)object);
    }
}

