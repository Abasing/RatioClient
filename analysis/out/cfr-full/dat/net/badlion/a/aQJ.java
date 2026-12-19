/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;

public enum aqj {
    DEFAULT_LIGHT(-3750202),
    DEFAULT_DARK(-12566464),
    DARK_BLUE(-13617840);

    public final int mainColor;
    public final int searchNoMatchOverlay;
    public final int panelBackground;
    public final int panelBorderRight;
    public final int panelBorderLeft;
    public final int panelBorderOut;
    public final int insetBackground;
    public final int insetBorderRight;
    public final int insetBorderLeft;

    private aqj(int n3) {
        U u2 = new U(n3);
        this.mainColor = n3;
        this.searchNoMatchOverlay = -1728053248;
        this.panelBorderOut = -16777216;
        this.panelBackground = W.c(u2);
        this.panelBorderLeft = W.c(u2.bAU());
        this.panelBorderRight = W.c(u2.bAV().bAV().bAV());
        this.insetBackground = W.c(u2.bAV());
        this.insetBorderLeft = W.c(u2.bAV().bAV().bAV());
        this.insetBorderRight = W.c(u2.bAU());
    }
}

