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
import net.badlion.a.db;
import net.badlion.a.eq;

public class es
extends TypeAdapter<eq> {
    public void a(JsonWriter jsonWriter, eq eq2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public eq t(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
            jsonReader.skipValue();
            return null;
        }
        jsonReader.beginObject();
        eq eq2 = new eq();
        block12: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "texture": {
                    eq2.texture = db.jd.dY(jsonReader.nextString());
                    continue block12;
                }
                case "normals": {
                    eq2.pp = jsonReader.nextBoolean();
                    continue block12;
                }
                case "visible": {
                    eq2.visible = jsonReader.nextBoolean();
                    continue block12;
                }
                case "smooth": {
                    eq2.smooth = jsonReader.nextBoolean();
                    continue block12;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return eq2;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.t(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (eq)object);
    }
}

