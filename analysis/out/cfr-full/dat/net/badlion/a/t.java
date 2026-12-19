/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.aFZ;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.ej;
import net.badlion.a.ek;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.response.g;

public class t
implements aFZ {
    @Override
    public void r(String string) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return;
        }
        ave ave2 = ave.A();
        bew bew2 = ave2.h;
        ek ek2 = db.getInstance().fk();
        if (bew2 == null) {
            return;
        }
        if (string == null || string.isEmpty()) {
            bew2.controller.cn = null;
        } else if (ek2.oT.contains(string)) {
            int n2 = db.getInstance().fk().ac(string);
            Emote emote = db.getInstance().fk().Z(n2);
            if (emote != null) {
                boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().W(emote.id);
                if (bl2) {
                    emote.setInfinite();
                } else {
                    emote.resetLoops();
                }
                bew2.controller.a(bew2, emote, null);
                ej.d(n2, bl2);
                if (db.getInstance().fC().isRecording()) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("infinite", Boolean.valueOf(bl2));
                    db.getInstance().fC().ayk().a(new g(bew2.aK(), aNH.EMOTE, n2).r(jsonObject));
                }
            }
        }
    }
}

