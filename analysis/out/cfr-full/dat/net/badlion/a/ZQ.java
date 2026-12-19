/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ay;
import net.badlion.a.Kc;
import net.badlion.a.zr;
import net.badlion.a.zt;
import net.badlion.clientcommon.mods.render.aY;
import net.badlion.clientcommon.mods.render.dq;

public class zq
extends zt {
    private final Ay<?>[] VO;
    private aY horizontalAlignment;
    private dq verticalAlignment;
    private a VP;

    public zq(aY aY2, dq dq2) {
        this.horizontalAlignment = aY2;
        this.verticalAlignment = dq2;
        this.bT("editing-align-element");
        this.VO = new Ay[9];
        for (int i2 = 0; i2 < 9; ++i2) {
            int n2 = i2;
            this.VO[i2] = ((Ay)new Ay().bT(this.AN())).f(new zr(this, n2));
            this.y(this.VO[i2]);
        }
        this.a(Kc.MOUSE_CLICK, Kc.CURSOR_TYPE, Kc.MOUSE_HOVER, Kc.RENDER);
    }

    public zq a(a a2) {
        this.VP = a2;
        return this;
    }

    public zq b(aY aY2, dq dq2) {
        this.horizontalAlignment = aY2;
        this.verticalAlignment = dq2;
        int n2 = -1;
        if (aY2 != null && dq2 != null) {
            switch (aY2) {
                case LEFT: {
                    n2 = 0;
                    break;
                }
                case CENTER: {
                    n2 = 1;
                    break;
                }
                case RIGHT: {
                    n2 = 2;
                }
            }
            switch (dq2) {
                case TOP: {
                    n2 += 0;
                    break;
                }
                case MIDDLE: {
                    n2 += 3;
                    break;
                }
                case BOTTOM: {
                    n2 += 6;
                }
            }
        }
        for (int i2 = 0; i2 < 9; ++i2) {
            if (i2 == n2) {
                this.VO[i2].bT("tab-active");
                continue;
            }
            this.VO[i2].bU("tab-active");
        }
        return this;
    }

    private void aG(int n2) {
        dq dq2;
        aY aY2;
        switch (n2 % 3) {
            default: {
                aY2 = aY.LEFT;
                break;
            }
            case 1: {
                aY2 = aY.CENTER;
                break;
            }
            case 2: {
                aY2 = aY.RIGHT;
            }
        }
        switch ((int)Math.floor((float)n2 / 3.0f)) {
            default: {
                dq2 = dq.TOP;
                break;
            }
            case 1: {
                dq2 = dq.MIDDLE;
                break;
            }
            case 2: {
                dq2 = dq.BOTTOM;
            }
        }
        if (aY2 == this.horizontalAlignment && dq2 == this.verticalAlignment) {
            this.VO[n2].bU("tab-active");
            this.horizontalAlignment = null;
            this.verticalAlignment = null;
        } else {
            for (int i2 = 0; i2 < 9; ++i2) {
                this.VO[i2].bU("tab-active");
            }
            this.VO[n2].bT("tab-active");
            this.horizontalAlignment = aY2;
            this.verticalAlignment = dq2;
        }
        if (this.VP != null) {
            this.VP.a(this.horizontalAlignment, this.verticalAlignment);
        }
    }

    protected String AN() {
        return "editing-align-button";
    }

    static /* synthetic */ void a(zq zq2, int n2) {
        zq2.aG(n2);
    }

    public static interface a {
        public void a(aY var1, dq var2);
    }
}

