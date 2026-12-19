/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import net.badlion.a.aBN;
import net.badlion.a.ahC;
import net.badlion.a.aho;

@aBN
public class ail {
    private final long time;
    private final String target;

    public ail(long l2, String string) {
        this.time = l2;
        this.target = string;
    }

    public aho aCl() {
        return new aho(this.time, this.target);
    }

    @Deprecated
    public static ahC C(JsonReader jsonReader) {
        jsonReader.beginObject();
        jsonReader.nextName();
        long l2 = jsonReader.nextLong();
        jsonReader.nextName();
        String string = jsonReader.nextString();
        jsonReader.endObject();
        return new aho(l2, string);
    }
}

