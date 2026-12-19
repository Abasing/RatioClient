/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.badlion.a;

import com.google.common.collect.ImmutableList;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;
import net.badlion.a.agL;
import net.badlion.a.agM;
import net.badlion.a.agN;
import net.badlion.a.agu;
import net.badlion.a.agy;
import net.badlion.a.ahI;
import net.badlion.a.ahM;
import net.badlion.a.ahN;

public class agK
extends ahI<agu> {
    public ahN<agu> bef = new agL(this, this, true, 360.0);
    public ahN<agu> beg = new agM(this, this, true, 360.0);
    public ahN<agu> beh = new agN(this, this, true);

    public agK(String string, String string2, ahM ahM2, agu agu2) {
        super(string, string2, ahM2, agu2);
    }

    @Override
    public Collection<ahN<agu>> aAx() {
        return ImmutableList.of(this.bef, this.beg, this.beh);
    }

    public void a(agu agu2, Object object) {
        if (object instanceof agy) {
            ((agy)object).a(agu2);
        }
    }

    @Override
    public void a(JsonWriter jsonWriter, agu agu2) {
        if (agu2 == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray().value((double)agu2.aAc()).value((double)agu2.aAd()).value((double)agu2.aAe()).endArray();
    }

    public agu z(JsonReader jsonReader) {
        JsonToken jsonToken = jsonReader.peek();
        if (jsonToken == JsonToken.BEGIN_ARRAY) {
            agu agu2 = new agu(0.0f, 0.0f, 0.0f);
            jsonReader.beginArray();
            agu2.cQ((float)jsonReader.nextDouble());
            agu2.setPitch((float)jsonReader.nextDouble());
            agu2.cR((float)jsonReader.nextDouble());
            if (jsonReader.peek() == JsonToken.NUMBER) {
                jsonReader.skipValue();
            }
            jsonReader.endArray();
            return agu2;
        }
        return null;
    }

    @Override
    public /* synthetic */ Object x(JsonReader jsonReader) {
        return this.z(jsonReader);
    }

    @Override
    public /* synthetic */ void b(Object object, Object object2) {
        this.a((agu)((Object)object), object2);
    }
}

