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
import net.badlion.a.Lu;
import net.badlion.a.Lv;
import net.badlion.a.No;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Lt {
    private static final Logger LOGGER = LogManager.getLogger(Lt.class);

    public void a(No no2, JsonObject jsonObject) {
        db.jp.l(new Lu(this, no2, jsonObject));
    }

    public void b(String string, JsonObject jsonObject) {
        db.jp.l(new Lv(this, string, jsonObject));
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

