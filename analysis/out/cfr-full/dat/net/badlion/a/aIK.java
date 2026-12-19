/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.stream.JsonReader
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.stream.JsonReader;
import java.lang.reflect.Constructor;
import net.badlion.a.aBN;
import net.badlion.a.agS;
import org.jetbrains.annotations.Nullable;

@aBN
public class aik {
    private final String name;
    private final long startTime;
    private final long endTime;
    private final String settings;

    public aik(String string, long l2, long l3, String string2) {
        this.name = string;
        this.startTime = l2;
        this.endTime = l3;
        this.settings = string2;
    }

    @Nullable
    public agS aAB() {
        try {
            Constructor<?> constructor = Class.forName(this.name).getConstructor(Long.TYPE, Long.TYPE);
            agS agS2 = (agS)constructor.newInstance(this.startTime, this.endTime);
            if (!this.settings.isEmpty()) {
                agS2.deserialize(this.settings);
            }
            return agS2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Deprecated
    public static agS B(JsonReader jsonReader) {
        jsonReader.beginObject();
        jsonReader.nextName();
        String string = jsonReader.nextString();
        jsonReader.nextName();
        long l2 = jsonReader.nextLong();
        jsonReader.nextName();
        long l3 = jsonReader.nextLong();
        jsonReader.nextName();
        String string2 = jsonReader.nextString();
        jsonReader.endObject();
        try {
            Constructor<?> constructor = Class.forName(string).getConstructor(Long.TYPE, Long.TYPE);
            agS agS2 = (agS)constructor.newInstance(l2, l3);
            if (!string2.isEmpty()) {
                agS2.deserialize(string2);
            }
            return agS2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

