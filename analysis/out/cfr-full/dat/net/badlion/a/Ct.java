/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.ml;

public class ct
extends axu {
    private long guiOpenedAt;
    private String message = LC.b("Loading Replay", new Object[0]);

    public ct() {
        this.guiOpenedAt = System.currentTimeMillis();
    }

    @Override
    public void a(int n2, int n3, float f2) {
        if (this.message != null) {
            StringBuilder stringBuilder = new StringBuilder();
            int n4 = (int)((System.currentTimeMillis() - this.guiOpenedAt) / 333L % 4L);
            for (int i2 = 0; i2 < n4; ++i2) {
                stringBuilder.append(".");
            }
            this.j.getLoadingScreenManager().a(this, this.message + stringBuilder.toString(), ml.REPLAY_LOADING);
        }
        super.a(n2, n3, f2);
    }
}

