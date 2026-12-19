/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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

public class aC
extends TypeAdapter<bgk> {
    public void a(JsonWriter jsonWriter, bgk bgk2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bgk a(JsonReader jsonReader) {
        return aC.b(jsonReader);
    }

    public static bgk b(JsonReader jsonReader) {
        float[] fArray = null;
        int n2 = 0;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string = jsonReader.nextName();
            if ("uv".equals(string)) {
                fArray = aC.c(jsonReader);
                continue;
            }
            if ("rotation".equals(string)) {
                n2 = aC.d(jsonReader);
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return new bgk(fArray, n2);
    }

    static float[] c(JsonReader jsonReader) {
        jsonReader.beginArray();
        float[] fArray = new float[]{Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString())};
        jsonReader.endArray();
        return fArray;
    }

    static int d(JsonReader jsonReader) {
        int n2 = jsonReader.nextInt();
        if (n2 < 0 || n2 % 90 != 0 || n2 / 90 > 3) {
            throw new JsonParseException("Invalid rotation " + n2 + " found, only 0/90/180/270 allowed");
        }
        return n2;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.a(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bgk)object);
    }
}

