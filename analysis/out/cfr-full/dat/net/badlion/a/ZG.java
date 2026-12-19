/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.zu;

public class zg {
    private boolean enabled = false;
    private boolean Vs = false;
    private boolean Vt = false;
    private int x = -1;
    private int y = -1;
    private int width = -1;
    private int height = -1;
    private float radius = 3.0f;
    private zu<?> Vu = null;
    private boolean Vv;

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isOverlay() {
        return this.Vs;
    }

    public boolean AB() {
        return this.Vt;
    }

    public int getX() {
        if (this.Vu != null) {
            return (int)this.Vu.getX();
        }
        return this.x;
    }

    public int getY() {
        if (this.Vu != null) {
            return (int)this.Vu.getY();
        }
        return this.y;
    }

    public int getWidth() {
        if (this.Vu != null) {
            return (int)this.Vu.getWidth();
        }
        return this.width;
    }

    public int getHeight() {
        if (this.Vu != null) {
            return (int)this.Vu.getHeight();
        }
        return this.height;
    }

    public zg be(boolean bl2) {
        this.enabled = bl2;
        return this;
    }

    public zg bf(boolean bl2) {
        this.Vs = bl2;
        return this;
    }

    public zg h(int n2, int n3, int n4, int n5) {
        this.Vt = true;
        this.x = n2;
        this.y = n3;
        this.width = n4;
        this.height = n5;
        return this;
    }

    public zg v(zu<?> zu2) {
        this.Vt = true;
        this.Vu = zu2;
        return this;
    }

    public zg bg(boolean bl2) {
        this.Vt = bl2;
        return this;
    }

    public zg am(float f2) {
        this.radius = f2;
        return this;
    }

    public float getRadius() {
        return this.radius;
    }

    public boolean AC() {
        return this.Vv;
    }

    public zg bh(boolean bl2) {
        this.Vv = bl2;
        return this;
    }
}

