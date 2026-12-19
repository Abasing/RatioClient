/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgh
 *  bgr
 *  com.google.gson.JsonParseException
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonWriter
 *  jy
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aD;
import net.badlion.a.aF;
import org.apache.commons.lang3.StringUtils;

public class aJ
extends TypeAdapter<bgl> {
    public void a(JsonWriter jsonWriter, bgl bgl2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public bgl r(JsonReader jsonReader) {
        List<bgh> list = Collections.emptyList();
        String string = "";
        Map<String, String> map = Collections.emptyMap();
        boolean bl2 = true;
        bgr bgr2 = bgr.a;
        jsonReader.beginObject();
        block14: while (jsonReader.hasNext()) {
            switch (jsonReader.nextName()) {
                case "elements": {
                    list = new ArrayList();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        list.add(aD.f(jsonReader));
                    }
                    jsonReader.endArray();
                    continue block14;
                }
                case "parent": {
                    string = jsonReader.nextString();
                    continue block14;
                }
                case "textures": {
                    map = new HashMap();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        map.put(jsonReader.nextName(), jsonReader.nextString());
                    }
                    jsonReader.endObject();
                    continue block14;
                }
                case "ambientocclusion": {
                    bl2 = jsonReader.nextBoolean();
                    continue block14;
                }
                case "display": {
                    bgr2 = aF.k(jsonReader);
                    continue block14;
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        boolean bl3 = StringUtils.isEmpty((CharSequence)string);
        int n2 = list.isEmpty() ? 1 : 0;
        if (n2 != 0 && bl3) {
            throw new JsonParseException("BlockModel requires either elements or parent, found neither");
        }
        if (!bl3 && n2 == 0) {
            throw new JsonParseException("BlockModel requires either elements or parent, found both");
        }
        return n2 != 0 ? new bgl(new jy(string), map, bl2, true, bgr2) : new bgl(list, map, bl2, true, bgr2);
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.r(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (bgl)object);
    }
}

