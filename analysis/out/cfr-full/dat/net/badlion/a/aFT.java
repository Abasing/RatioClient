/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.RandomStringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.afn;
import net.badlion.a.afu;
import net.badlion.a.afw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.t;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

class aft {
    private static final String bbA = "https://assets.badlion.net/mods/nickhider-words.json";
    private static final Logger LOGGER = LogManager.getLogger(aft.class);
    private final AtomicReference<List<String>> bbB;
    private final String bbC = RandomStringUtils.random((int)6, (boolean)true, (boolean)true);
    private boolean initialized;

    aft() {
        this.bbB = new AtomicReference();
        this.bbB.set(new ArrayList());
        this.initialized = false;
    }

    void init() {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        t.c(bbA, new afu(this));
    }

    private void axu() {
        db.jp.l(new afw(this));
    }

    String a(afn afn2, String string) {
        int n2 = string.hashCode() + this.bbC.hashCode();
        if (n2 < 0) {
            n2 = -n2;
        }
        List<String> list = this.bbB.get();
        String string2 = "error";
        int n3 = list.size();
        if (n3 > 0) {
            string2 = list.get(n2 % n3);
        }
        return afn2.prefix + string2 + afn2.suffix + (afn2.prefix.equalsIgnoreCase("Player-") ? "" : "*");
    }

    static /* synthetic */ AtomicReference a(aft aft2) {
        return aft2.bbB;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ void b(aft aft2) {
        aft2.axu();
    }
}

