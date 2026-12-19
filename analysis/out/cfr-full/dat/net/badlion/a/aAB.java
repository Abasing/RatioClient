/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.badlion.a.ZR;
import net.badlion.a.aCN;
import net.badlion.clientcommon.util.U;

public class aab
implements ZR {
    private final Gson ce = new Gson();

    @Override
    public JsonObject j(JsonObject jsonObject) {
        JsonObject jsonObject2;
        JsonElement jsonElement;
        if (jsonObject.has("tntTime") && (jsonElement = (jsonObject2 = jsonObject.get("tntTime").getAsJsonObject()).remove("textColor")) != null) {
            jsonObject2.add("tagTextColor", this.c(jsonElement));
        }
        if (jsonObject.has("levelHead")) {
            JsonElement jsonElement2;
            jsonObject2 = jsonObject.get("levelHead").getAsJsonObject();
            jsonElement = jsonObject2.remove("prefixColor");
            if (jsonElement != null) {
                jsonObject2.add("prefixModColor", this.c(jsonElement));
            }
            if ((jsonElement2 = jsonObject2.remove("suffixColor")) != null) {
                jsonObject2.add("suffixModColor", this.c(jsonElement2));
            }
        }
        return jsonObject;
    }

    private JsonElement c(JsonElement jsonElement) {
        int n2;
        switch (jsonElement.getAsString()) {
            case "BLACK": {
                n2 = 0;
                break;
            }
            case "DARK_BLUE": {
                n2 = 170;
                break;
            }
            case "DARK_GREEN": {
                n2 = 43520;
                break;
            }
            case "DARK_AQUA": {
                n2 = 43690;
                break;
            }
            case "DARK_RED": {
                n2 = 0xAA0000;
                break;
            }
            case "DARK_PURPLE": {
                n2 = 0xAA00AA;
                break;
            }
            case "GOLD": {
                n2 = 0xFFAA00;
                break;
            }
            case "GRAY": {
                n2 = 0xAAAAAA;
                break;
            }
            case "DARK_GRAY": {
                n2 = 0x555555;
                break;
            }
            case "BLUE": {
                n2 = 0x5555FF;
                break;
            }
            case "GREEN": {
                n2 = 0x55FF55;
                break;
            }
            case "AQUA": {
                n2 = 0x55FFFF;
                break;
            }
            case "RED": {
                n2 = 0xFF5555;
                break;
            }
            case "LIGHT_PURPLE": {
                n2 = 0xFF55FF;
                break;
            }
            case "YELLOW": {
                n2 = 0xFFFF55;
                break;
            }
            default: {
                n2 = -1;
            }
        }
        Object object = new U(0xFF000000 | n2);
        return this.ce.toJsonTree((Object)new aCN((U)object));
    }
}

