/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import net.badlion.a.ey;

public class ev
extends TypeAdapter<ey> {
    public void a(JsonWriter jsonWriter, ey ey2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public ey u(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
            jsonReader.skipValue();
            return null;
        }
        jsonReader.beginObject();
        ey ey2 = new ey("");
        block22: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "x": {
                    ey2.x = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "y": {
                    ey2.y = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "z": {
                    ey2.z = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "sx": {
                    ey2.dK = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "sy": {
                    ey2.dL = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "sz": {
                    ey2.dM = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "rx": {
                    ey2.pA = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "ry": {
                    ey2.pB = (float)jsonReader.nextDouble();
                    continue block22;
                }
                case "rz": {
                    ey2.pC = (float)jsonReader.nextDouble();
                    continue block22;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return ey2;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.u(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (ey)object);
    }
}

