/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.TypeAdapter
 *  com.google.gson.TypeAdapterFactory
 *  com.google.gson.reflect.TypeToken
 */
package net.badlion.clientcommon.util;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Locale;
import net.badlion.clientcommon.util.as;

public class ar
implements TypeAdapterFactory {
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class clazz = typeToken.getRawType();
        if (!clazz.isEnum()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (Object t2 : clazz.getEnumConstants()) {
            hashMap.put(this.P(t2), t2);
        }
        return new as(this, hashMap);
    }

    private String P(Object object) {
        return object instanceof Enum ? ((Enum)object).name().toUpperCase(Locale.US) : object.toString().toUpperCase(Locale.US);
    }

    static /* synthetic */ String a(ar ar2, Object object) {
        return ar2.P(object);
    }
}

