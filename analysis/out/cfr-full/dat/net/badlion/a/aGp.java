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
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.agO;

public class agP {
    public static List<agO> gf(String string) {
        ArrayList<agO> arrayList = new ArrayList<agO>();
        JsonReader jsonReader = new JsonReader((Reader)new StringReader(string));
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(agP.A(jsonReader));
        }
        jsonReader.endArray();
        return arrayList;
    }

    private static agO A(JsonReader jsonReader) {
        agO agO2 = new agO();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String string = jsonReader.nextName();
            if (string.equals("realTimestamp")) {
                agO2.eW(jsonReader.nextInt());
                continue;
            }
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String string2 = jsonReader.nextName();
                if (string2.equals("name")) {
                    agO2.setName(jsonReader.nextString());
                    continue;
                }
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String string3 = jsonReader.nextName();
                    if (string3.equals("x")) {
                        agO2.B(jsonReader.nextDouble());
                    } else if (string3.equals("y")) {
                        agO2.C(jsonReader.nextDouble());
                    } else if (string3.equals("z")) {
                        agO2.D(jsonReader.nextDouble());
                    } else if (string3.equals("yaw")) {
                        agO2.cQ((float)jsonReader.nextDouble());
                    } else if (string3.equals("pitch")) {
                        agO2.setPitch((float)jsonReader.nextDouble());
                    } else if (string3.equals("roll")) {
                        agO2.cR((float)jsonReader.nextDouble());
                    }
                    if (jsonReader.peek() != JsonToken.NUMBER) continue;
                    jsonReader.skipValue();
                }
                jsonReader.endObject();
            }
            jsonReader.endObject();
        }
        jsonReader.endObject();
        return agO2;
    }

    public static String N(List<agO> list) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter((Writer)stringWriter);
        jsonWriter.beginArray();
        for (agO agO2 : list) {
            agP.a(agO2, jsonWriter);
        }
        jsonWriter.endArray();
        return stringWriter.toString();
    }

    private static void a(agO agO2, JsonWriter jsonWriter) {
        jsonWriter.beginObject();
        jsonWriter.name("realTimestamp").value((long)agO2.getTime());
        jsonWriter.name("value");
        jsonWriter.beginObject();
        jsonWriter.name("name").value(agO2.getName());
        jsonWriter.name("position");
        jsonWriter.beginObject();
        jsonWriter.name("x").value(agO2.getX());
        jsonWriter.name("y").value(agO2.getY());
        jsonWriter.name("z").value(agO2.lg());
        jsonWriter.name("yaw").value((double)agO2.getYaw());
        jsonWriter.name("pitch").value((double)agO2.getPitch());
        jsonWriter.name("roll").value((double)agO2.aAz());
        jsonWriter.endObject();
        jsonWriter.endObject();
        jsonWriter.endObject();
    }
}

