/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.db;

@aBN
public class dp {
    private Integer fps1Minute = db.getInstance().fq().bBr();
    private Integer fps5Minutes = db.getInstance().fq().bBs();
    private Integer fps15Minutes = db.getInstance().fq().bBt();
    private boolean focused;

    public dp() {
    }

    public dp(boolean bl2) {
        this();
        this.focused = bl2;
    }
}

