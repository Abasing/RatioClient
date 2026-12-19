/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonSyntaxException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import net.badlion.a.aI;

public class aH
extends TypeAdapter<bgm> {
    public void a(JsonWriter jsonWriter, bgm bgm2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bgm o(JsonReader jsonReader) {
        ArrayList<bgm.d> arrayList = null;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string = jsonReader.nextName();
            if ("variants".equals(string)) {
                arrayList = new ArrayList<bgm.d>();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    ArrayList<bgm.c> arrayList2;
                    String string2 = jsonReader.nextName();
                    if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                        arrayList2 = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            arrayList2.add(aI.q(jsonReader));
                        }
                        jsonReader.endArray();
                    } else {
                        arrayList2 = Collections.singletonList(aI.q(jsonReader));
                    }
                    arrayList.add(new bgm.d(string2, arrayList2));
                }
                jsonReader.endObject();
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (arrayList == null) {
            throw new JsonSyntaxException("Missing variants");
        }
        return new bgm((Collection<bgm.d>)arrayList);
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.o(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bgm)object);
    }
}

