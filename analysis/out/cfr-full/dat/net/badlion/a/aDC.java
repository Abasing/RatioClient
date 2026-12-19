/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import net.badlion.a.acY;
import net.badlion.a.acf;

public class adc
extends acY<acf> {
    public acf h(JsonElement jsonElement) {
        return new acf(jsonElement.getAsString());
    }

    public JsonElement d(acf acf2) {
        return new JsonPrimitive(acf2.getKey());
    }

    @Override
    public /* synthetic */ JsonElement serialize(Object object) {
        return this.d((acf)object);
    }

    @Override
    public /* synthetic */ Object d(JsonElement jsonElement) {
        return this.h(jsonElement);
    }
}

