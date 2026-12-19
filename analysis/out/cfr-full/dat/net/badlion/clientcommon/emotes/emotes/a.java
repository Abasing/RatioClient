/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes;

import net.badlion.a.WJ;
import net.badlion.a.db;

public class a {
    public static final a qr = new a(db.jd.dY("blc/textures/slideout/emotes/emote-icon.png"), 53, 85);
    public static Integer qs = 1;
    private final WJ qt;
    private final int width;
    private final int height;
    private String iconKey;
    private boolean loaded = false;

    public a(WJ wJ2, int n2, int n3) {
        this.qt = wJ2;
        this.width = n2;
        this.height = n3;
    }

    public String kr() {
        if (this.iconKey == null) {
            Integer n2 = qs;
            Integer n3 = qs = Integer.valueOf(qs + 1);
            this.iconKey = "emote_icon_" + n2;
        }
        if (!this.loaded) {
            db.jl.ad(this.iconKey, this.qt.ais());
            this.loaded = true;
        }
        return this.iconKey;
    }

    public String ks() {
        if (this.iconKey == null) {
            Integer n2 = qs;
            Integer n3 = qs = Integer.valueOf(qs + 1);
            this.iconKey = "emote_icon_" + n2;
        }
        return this.iconKey;
    }

    public void render(int n2, int n3) {
        if (!this.jH()) {
            return;
        }
        if (this.jI()) {
            db.iW.adZ();
            db.iY.c(n2, n3, 0.0f, 0.0f, this.width, this.height, this.width, this.height);
        }
    }

    public void render(int n2, int n3, float f2) {
        if (!this.jH()) {
            return;
        }
        int n4 = (int)((float)this.width * f2);
        int n5 = (int)((float)this.height * f2);
        if (this.jI()) {
            db.iW.adZ();
            db.iY.c(n2 - n4 / 2, n3, 0.0f, 0.0f, n4, n5, n4, n5);
        }
    }

    protected boolean jH() {
        return this.qt != null;
    }

    public boolean jI() {
        return db.jl.lZ(this.kr());
    }
}

