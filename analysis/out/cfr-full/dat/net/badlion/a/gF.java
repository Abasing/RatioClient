/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.db;
import net.badlion.a.gG;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class gF
implements gG {
    private static final Logger LOGGER = LogManager.getLogger(gF.class);
    private gG.a dh = gG.a.NORMAL;

    @Override
    public void a(gG.a a2) {
    }

    @Override
    public boolean b(gG.a a2) {
        if (this.dh == a2) {
            return true;
        }
        return this.c(a2);
    }

    @Override
    public void cL() {
        if (this.dh == gG.a.NORMAL) {
            return;
        }
        this.c(gG.a.NORMAL);
    }

    private boolean c(gG.a a2) {
        try {
            String string = db.getInstance().getWrapper().setCursor("{\"cursorType\": " + a2.ordinal() + "}");
            JsonObject jsonObject = (JsonObject)db.iR.fromJson(string, JsonObject.class);
            if (jsonObject.has("error")) {
                LOGGER.error("Failed to enable cursor : " + jsonObject.get("error").getAsString());
                return false;
            }
            if (jsonObject.has("success")) {
                boolean bl2 = jsonObject.get("success").getAsBoolean();
                if (bl2) {
                    this.dh = a2;
                } else {
                    LOGGER.error("Failed to enable cursor : Success = false");
                }
                return bl2;
            }
            LOGGER.error("Failed to enable cursor : Invalid json");
            return false;
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return false;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to enable cursor : " + exception.getMessage(), (Throwable)exception);
            return false;
        }
    }
}

