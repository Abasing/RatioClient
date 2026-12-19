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
import net.badlion.a.adQ;

public class add
extends acY<adQ> {
    public adQ i(JsonElement jsonElement) {
        return new adQ(jsonElement.getAsString());
    }

    public JsonElement c(adQ adQ2) {
        return new JsonPrimitive(adQ2.get());
    }

    @Override
    public /* synthetic */ JsonElement serialize(Object object) {
        return this.c((adQ)object);
    }

    @Override
    public /* synthetic */ Object d(JsonElement jsonElement) {
        return this.i(jsonElement);
    }
}

