/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgq
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 *  ns
 *  org.lwjgl.util.vector.Vector3f
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import org.lwjgl.util.vector.Vector3f;

public class aG
extends TypeAdapter<bgq> {
    private static final Vector3f eV = new Vector3f(0.0f, 0.0f, 0.0f);
    private static final Vector3f eW = new Vector3f(0.0f, 0.0f, 0.0f);
    private static final Vector3f eX = new Vector3f(1.0f, 1.0f, 1.0f);

    public void a(JsonWriter jsonWriter, bgq bgq2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bgq l(JsonReader jsonReader) {
        return aG.m(jsonReader);
    }

    public static bgq m(JsonReader jsonReader) {
        Vector3f vector3f = eV;
        Vector3f vector3f2 = eW;
        Vector3f vector3f3 = eX;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string = jsonReader.nextName();
            if ("rotation".equals(string)) {
                vector3f = aG.n(jsonReader);
                continue;
            }
            if ("translation".equals(string)) {
                vector3f2 = aG.n(jsonReader);
                vector3f2.scale(0.0625f);
                vector3f2.x = ns.a((float)vector3f2.x, (float)-1.5f, (float)1.5f);
                vector3f2.y = ns.a((float)vector3f2.y, (float)-1.5f, (float)1.5f);
                vector3f2.z = ns.a((float)vector3f2.z, (float)-1.5f, (float)1.5f);
                continue;
            }
            if ("scale".equals(string)) {
                vector3f3 = aG.n(jsonReader);
                vector3f3.x = ns.a((float)vector3f3.x, (float)-4.0f, (float)4.0f);
                vector3f3.y = ns.a((float)vector3f3.y, (float)-4.0f, (float)4.0f);
                vector3f3.z = ns.a((float)vector3f3.z, (float)-4.0f, (float)4.0f);
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return new bgq(vector3f, vector3f2, vector3f3);
    }

    private static Vector3f n(JsonReader jsonReader) {
        jsonReader.beginArray();
        Vector3f vector3f = new Vector3f(Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()), Float.parseFloat(jsonReader.nextString()));
        jsonReader.endArray();
        return vector3f;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.l(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bgq)object);
    }
}

