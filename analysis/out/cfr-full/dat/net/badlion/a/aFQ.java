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
import java.util.Map;
import net.badlion.a.aFK;
import net.badlion.a.aNH;
import net.badlion.a.afR;
import net.badlion.a.afZ;
import net.badlion.a.db;
import net.badlion.clientcommon.type.cosmetics.response.g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class afQ {
    protected static final Logger LOGGER = LogManager.getLogger(afQ.class);
    protected final afR jC;
    protected afZ bcd;

    public afQ(afR afR2) {
        this.jC = afR2;
    }

    public abstract void dE();

    public abstract void tick();

    protected void ayh() {
        for (Map.Entry<Integer, aFK> entry : db.getInstance().eY().bsE().bwK().entrySet()) {
            JsonObject jsonObject = db.iR.toJsonTree((Object)entry.getValue()).getAsJsonObject();
            db.getInstance().fC().ayk().a(new g(db.minecraft.UP().WI(), aNH.SPRAY, entry.getValue().bwx()).r(jsonObject).f(Float.valueOf(200L - entry.getValue().bwy())));
        }
    }

    public void c(afZ afZ2) {
        if (!db.getInstance().fC().ayv()) {
            this.bcd = afZ2;
        }
    }

    protected void ayi() {
        if (this.bcd != null) {
            db.getInstance().fC().d(this.bcd);
        }
    }
}

