/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bpg
 *  bph
 *  bph$a
 *  bph$a$a
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.apache.commons.lang3.Validate
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.List;
import org.apache.commons.lang3.Validate;

public class cp
extends TypeAdapter<bph> {
    public void a(JsonWriter jsonWriter, bph bph2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bph s(JsonReader jsonReader) {
        bph bph2 = new bph();
        List list = bph2.a();
        bph2.a(bpg.a);
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            bpg bpg2;
            String string = jsonReader.nextName();
            if ("replace".equals(string)) {
                bph2.a(jsonReader.nextBoolean());
                continue;
            }
            if ("category".equals(string)) {
                bpg2 = bpg.a((String)jsonReader.nextString());
                Validate.notNull((Object)bpg2, (String)"Invalid category", (Object[])new Object[0]);
                bph2.a(bpg2);
                continue;
            }
            if ("sounds".equals(string)) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    bpg2 = new bph.a();
                    if (jsonReader.peek() == JsonToken.STRING) {
                        bpg2.a(jsonReader.nextString());
                    } else {
                        jsonReader.beginObject();
                        block18: while (jsonReader.hasNext()) {
                            switch (jsonReader.nextName()) {
                                case "name": {
                                    bpg2.a(jsonReader.nextString());
                                    continue block18;
                                }
                                case "type": {
                                    bph.a.a a2 = bph.a.a.a((String)jsonReader.nextString());
                                    Validate.notNull((Object)a2, (String)"Invalid type", (Object[])new Object[0]);
                                    bpg2.a(a2);
                                    continue block18;
                                }
                                case "volume": {
                                    float f2 = (float)jsonReader.nextDouble();
                                    Validate.isTrue((f2 > 0.0f ? 1 : 0) != 0, (String)"Invalid volume", (Object[])new Object[0]);
                                    bpg2.a(f2);
                                    continue block18;
                                }
                                case "pitch": {
                                    float f3 = (float)jsonReader.nextDouble();
                                    Validate.isTrue((f3 > 0.0f ? 1 : 0) != 0, (String)"Invalid pitch", (Object[])new Object[0]);
                                    bpg2.b(f3);
                                    continue block18;
                                }
                                case "weight": {
                                    int n2 = jsonReader.nextInt();
                                    Validate.isTrue((n2 > 0 ? 1 : 0) != 0, (String)"Invalid weight", (Object[])new Object[0]);
                                    bpg2.a(n2);
                                    continue block18;
                                }
                                case "stream": {
                                    bpg2.a(jsonReader.nextBoolean());
                                    continue block18;
                                }
                            }
                            jsonReader.skipValue();
                        }
                        jsonReader.endObject();
                    }
                    list.add(bpg2);
                }
                jsonReader.endArray();
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return bph2;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.s(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bph)object);
    }
}

