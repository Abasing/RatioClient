/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

public interface f {
    public float bjs();

    public float bjt();

    public void bju();

    public void bjv();

    default public boolean isDone() {
        return this.bjt() == 2.0f;
    }
}

