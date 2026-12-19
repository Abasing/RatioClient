/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgq
 *  bgr
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import net.badlion.a.aG;

public class aF
extends TypeAdapter<bgr> {
    public void a(JsonWriter jsonWriter, bgr bgr2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bgr j(JsonReader jsonReader) {
        return aF.k(jsonReader);
    }

    public static bgr k(JsonReader jsonReader) {
        bgq bgq2 = bgq.a;
        bgq bgq3 = bgq.a;
        bgq bgq4 = bgq.a;
        bgq bgq5 = bgq.a;
        bgq bgq6 = bgq.a;
        bgq bgq7 = bgq.a;
        jsonReader.beginObject();
        block16: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "thirdperson": {
                    bgq2 = aG.m(jsonReader);
                    continue block16;
                }
                case "firstperson": {
                    bgq3 = aG.m(jsonReader);
                    continue block16;
                }
                case "head": {
                    bgq4 = aG.m(jsonReader);
                    continue block16;
                }
                case "gui": {
                    bgq5 = aG.m(jsonReader);
                    continue block16;
                }
                case "ground": {
                    bgq6 = aG.m(jsonReader);
                    continue block16;
                }
                case "fixed": {
                    bgq7 = aG.m(jsonReader);
                    continue block16;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return new bgr(bgq2, bgq3, bgq4, bgq5, bgq6, bgq7);
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.j(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bgr)object);
    }
}

