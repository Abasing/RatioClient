/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.aBL;
import net.badlion.a.db;
import net.badlion.clientcommon.util.t;

public class aBD {
    private JsonObject crM = null;

    public aBD() {
        String string = db.getInstance().getWrapper().getBuildType() == aBL.PRODUCTION3 ? "https://assets.badlion.net/client/patch-notes/3.0/patch_notes.json" : (db.getInstance().getWrapper().getBuildType() == aBL.INSIDER3 ? "https://assets.badlion.net/client/patch-notes/3.0/insider_patch_notes.json" : (db.getInstance().getWrapper().getBuildType() == aBL.INSIDER ? "https://assets.badlion.net/client/patch-notes/insider_patch_notes.json" : "https://assets.badlion.net/client/patch-notes/patch_notes.json"));
        t.c(string, a2 -> {
            String string = a2.getContent();
            if (a2.isSuccess() && !string.isEmpty() && !string.startsWith("<?xml")) {
                this.crM = (JsonObject)db.iR.fromJson(string, JsonObject.class);
            }
        });
    }

    public JsonObject bpS() {
        return this.crM;
    }
}

