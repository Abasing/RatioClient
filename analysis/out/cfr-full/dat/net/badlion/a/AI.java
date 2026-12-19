/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bor
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  jy
 */
package net.badlion.a;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

public class aI
extends TypeAdapter<bgm.c> {
    public void a(JsonWriter jsonWriter, bgm.c c2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bgm.c p(JsonReader jsonReader) {
        return aI.q(jsonReader);
    }

    public static bgm.c q(JsonReader jsonReader) {
        String string = null;
        int n2 = 0;
        int n3 = 0;
        boolean bl2 = false;
        int n4 = 1;
        jsonReader.beginObject();
        block14: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "uvlock": {
                    if (jsonReader.peek() == JsonToken.BOOLEAN) {
                        bl2 = jsonReader.nextBoolean();
                        continue block14;
                    }
                    bl2 = Boolean.parseBoolean(jsonReader.nextString());
                    continue block14;
                }
                case "weight": {
                    n4 = jsonReader.nextInt();
                    continue block14;
                }
                case "model": {
                    string = jsonReader.nextString();
                    continue block14;
                }
                case "x": {
                    n2 = jsonReader.nextInt();
                    continue block14;
                }
                case "y": {
                    n3 = jsonReader.nextInt();
                    continue block14;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (string == null) {
            throw new JsonParseException("No block location");
        }
        String string2 = bor.a((int)n2, (int)n3);
        if (string2 == null) {
            throw new JsonParseException("Invalid BlockModelRotation x: " + n2 + ", y: " + n3);
        }
        return new bgm.c(aI.s(string), (bor)string2, bl2, n4);
    }

    private static jy s(String string) {
        jy jy2 = new jy(string);
        jy2 = new jy(jy2.b(), "block/" + jy2.a());
        return jy2;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.p(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bgm.c)object);
    }
}

