/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.joml.Vector3d
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import net.badlion.a.agC;
import net.badlion.a.agE;
import net.badlion.a.agF;
import net.badlion.a.agJ;
import net.badlion.a.agK;
import net.badlion.a.agu;
import net.badlion.a.ahH;
import net.badlion.a.ahL;
import net.badlion.a.ahM;
import net.badlion.a.ahb;
import net.badlion.a.ahv;
import net.badlion.a.ahw;
import net.badlion.a.ahy;
import net.badlion.a.ahz;
import org.joml.Vector3d;

public class agD
implements ahb {
    public static final ahM bdU = new agJ("camera", "");
    public static final ahL<Vector3d> bdV = new agF("position", "", bdU, new Vector3d(0.0, 0.0, 0.0));
    public static final ahL<agu> bdW = new agK("rotation", "", bdU, new agu(0.0f, 0.0f, 0.0f));
    public static final ahL<Integer> bdX = new agE.c("timestamp", "", null, 0);
    public static final ahL<Integer> bdY = new agE.b("spectate", "", null, 0);
    public static final ahL<Integer> bdZ = new agE.a("dimension", "", null, 0);

    public ahy aAr() {
        ahv ahv2 = new ahv(0.5);
        ahv2.f(bdV);
        ahv2.f(bdW);
        return ahv2;
    }

    public ahy aAs() {
        ahz ahz2 = new ahz();
        ahz2.f(bdY);
        return ahz2;
    }

    public ahy aAt() {
        ahz ahz2 = new ahz();
        ahz2.f(bdX);
        return ahz2;
    }

    public agC aAu() {
        agC agC2 = this.aAv();
        agC2.aBe();
        agC2.aBe();
        return agC2;
    }

    public agC aAv() {
        agC agC2 = new agC();
        agC2.f(bdV);
        agC2.f(bdW);
        agC2.f(bdY);
        agC2.f(bdX);
        agC2.f(bdZ);
        return agC2;
    }

    @Override
    public void a(JsonWriter jsonWriter, ahy ahy2) {
        if (ahy2 instanceof ahz) {
            jsonWriter.value("linear");
        } else if (ahy2 instanceof ahw) {
            jsonWriter.value("cubic-spline");
        } else if (ahy2 instanceof ahv) {
            jsonWriter.beginObject();
            jsonWriter.name("type").value("catmull-rom-spline");
            jsonWriter.name("alpha").value(((ahv)ahy2).aBo());
            jsonWriter.endObject();
        } else {
            throw new IOException("Unknown interpolator type: " + ahy2);
        }
    }

    @Override
    public ahy v(JsonReader jsonReader) {
        JsonToken jsonToken = jsonReader.peek();
        if (jsonToken == JsonToken.STRING) {
            String string = jsonReader.nextString();
            if (string.equals("cubic-spline")) {
                return new ahw();
            }
            return new ahz();
        }
        if (jsonToken == JsonToken.BEGIN_OBJECT) {
            jsonReader.beginObject();
            jsonReader.nextName();
            jsonReader.nextString();
            jsonReader.nextName();
            ahv ahv2 = new ahv(jsonReader.nextDouble());
            jsonReader.endObject();
            return ahv2;
        }
        return null;
    }

    @Override
    public /* synthetic */ ahH aAw() {
        return this.aAv();
    }
}

