/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.badlion.a.agC;
import net.badlion.a.agS;
import net.badlion.a.agV;
import net.badlion.a.ahC;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahG;
import net.badlion.a.ahH;
import net.badlion.a.ahL;
import net.badlion.a.ahb;
import net.badlion.a.ahy;
import net.badlion.a.aik;
import net.badlion.a.ail;

public class ahc {
    private static final String bfd = "timelines.json";
    private final ahb bfe;

    public ahc(ahb ahb2) {
        this.bfe = ahb2;
    }

    public String m(Map<String, ahH> map) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter((Writer)stringWriter);
        jsonWriter.beginObject();
        for (Map.Entry<String, ahH> entry : map.entrySet()) {
            ahH ahH2 = entry.getValue();
            jsonWriter.name(entry.getKey()).beginArray();
            for (ahE ahE2 : ahH2.getPaths()) {
                jsonWriter.beginObject();
                jsonWriter.name("keyframes").beginArray();
                for (ahD ahD2 : ahE2.aAX()) {
                    jsonWriter.beginObject();
                    jsonWriter.name("time").value(ahD2.getTime());
                    jsonWriter.name("properties").beginObject();
                    for (ahL ahL2 : ahD2.aAV()) {
                        jsonWriter.name((ahL2.aBu() == null ? "" : ahL2.aBu().getId() + ":") + ahL2.getId());
                        ahc.a(jsonWriter, ahD2, ahL2);
                    }
                    jsonWriter.endObject();
                    jsonWriter.endObject();
                }
                jsonWriter.endArray();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                jsonWriter.name("segments").beginArray();
                for (ahG ahG2 : ahE2.aAY()) {
                    ahy ahy2 = ahG2.aBd();
                    if (ahy2 == null) {
                        jsonWriter.nullValue();
                        continue;
                    }
                    Object object = (Integer)linkedHashMap.get(ahy2);
                    if (object == null) {
                        object = linkedHashMap.size();
                        linkedHashMap.put(ahy2, object);
                    }
                    jsonWriter.value((Number)object);
                }
                jsonWriter.endArray();
                jsonWriter.name("interpolators").beginArray();
                for (ahy ahy3 : linkedHashMap.keySet()) {
                    jsonWriter.beginObject();
                    jsonWriter.name("type");
                    this.bfe.a(jsonWriter, ahy3);
                    jsonWriter.name("properties").beginArray();
                    for (Object object : ahy3.aBn()) {
                        jsonWriter.value((object.aBu() == null ? "" : object.aBu().getId() + ":") + object.getId());
                    }
                    jsonWriter.endArray();
                    jsonWriter.endObject();
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
            }
            jsonWriter.endArray();
        }
        jsonWriter.endObject();
        jsonWriter.flush();
        return stringWriter.toString();
    }

    private static <T> void a(JsonWriter jsonWriter, ahD ahD2, ahL<T> ahL2) {
        ahL2.a(jsonWriter, ahD2.d(ahL2).get());
    }

    public Map<String, ahH> gk(String string) {
        JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
        LinkedHashMap<String, ahH> linkedHashMap = new LinkedHashMap<String, ahH>();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            ahH ahH2 = this.bfe.aAw();
            linkedHashMap.put(jsonReader.nextName(), ahH2);
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                Serializable serializable;
                Object object = ahH2.aBe();
                jsonReader.beginObject();
                ArrayList arrayList = new ArrayList();
                ArrayList<ahy> object2 = new ArrayList<ahy>();
                while (jsonReader.hasNext()) {
                    switch (jsonReader.nextName()) {
                        case "keyframes": {
                            Iterator iterator;
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                long ahC2 = 0L;
                                iterator = new HashMap();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    switch (jsonReader.nextName()) {
                                        case "time": {
                                            ahC2 = jsonReader.nextLong();
                                            break;
                                        }
                                        case "properties": {
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String string2 = jsonReader.nextName();
                                                ahL ahL2 = ahH2.gl(string2);
                                                if (ahL2 == null) {
                                                    throw new IOException("Unknown property: " + string2);
                                                }
                                                Object t2 = ahL2.x(jsonReader);
                                                iterator.put(ahL2, t2);
                                            }
                                            jsonReader.endObject();
                                        }
                                    }
                                }
                                jsonReader.endObject();
                                Object string2 = object.A(ahC2);
                                for (Map.Entry entry : iterator.entrySet()) {
                                    string2.b((ahL)entry.getKey(), entry.getValue());
                                }
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "segments": {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                if (jsonReader.peek() == JsonToken.NULL) {
                                    jsonReader.nextNull();
                                    arrayList.add(null);
                                    continue;
                                }
                                arrayList.add(jsonReader.nextInt());
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "interpolators": {
                            Iterator iterator;
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jsonReader.beginObject();
                                ahy agS2 = null;
                                serializable = new HashSet();
                                while (jsonReader.hasNext()) {
                                    switch (jsonReader.nextName()) {
                                        case "type": {
                                            agS2 = this.bfe.v(jsonReader);
                                            break;
                                        }
                                        case "properties": {
                                            jsonReader.beginArray();
                                            while (jsonReader.hasNext()) {
                                                serializable.add(jsonReader.nextString());
                                            }
                                            jsonReader.endArray();
                                        }
                                    }
                                }
                                if (agS2 == null) {
                                    throw new IOException("Missing interpolator type");
                                }
                                iterator = serializable.iterator();
                                while (iterator.hasNext()) {
                                    String string3 = (String)iterator.next();
                                    ahL ahL3 = ahH2.gl(string3);
                                    if (ahL3 == null) {
                                        throw new IOException("Timeline does not know property '" + string3 + "'");
                                    }
                                    agS2.f(ahL3);
                                }
                                object2.add(agS2);
                                jsonReader.endObject();
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "jumpframes": {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                ahC ahG2 = ail.C(jsonReader);
                                if (ahG2 == null) continue;
                                ahH2.a(ahG2);
                            }
                            jsonReader.endArray();
                            break;
                        }
                        case "effectframes": {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                agS agS2 = aik.B(jsonReader);
                                if (agS2 == null) continue;
                                agV.a(agS2, ahH2);
                            }
                            jsonReader.endArray();
                        }
                    }
                }
                Object object3 = arrayList.iterator();
                for (ahG ahG2 : object.aAY()) {
                    serializable = (Integer)object3.next();
                    if (serializable == null) continue;
                    ahG2.b((ahy)object2.get((Integer)serializable));
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        }
        jsonReader.endObject();
        for (Object object : linkedHashMap.values()) {
            for (ahE ahE2 : object.getPaths()) {
                ahE2.aBa();
                ((agC)object).a(ahE2);
            }
        }
        return linkedHashMap;
    }
}

