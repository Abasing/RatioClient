/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import net.badlion.a.Jd;
import org.joml.Vector3f;

public class Jc {
    private final Vector3f amg = new Vector3f(1.0f, 0.9f, 0.6f);
    private float amh = 5.0f;
    private float radius = 25.0f;
    private Jd ami = Jd.INFINITE;

    public Vector3f If() {
        return this.amg;
    }

    public Jc h(float f2, float f3, float f4) {
        this.amg.set(f2, f3, f4);
        return this;
    }

    public float Ig() {
        return this.amh;
    }

    public Jc aT(float f2) {
        this.amh = f2;
        return this;
    }

    public float getRadius() {
        return this.radius;
    }

    public Jc aU(float f2) {
        this.radius = f2;
        return this;
    }

    public Jd Ih() {
        return this.ami;
    }

    public Jc a(Jd jd2) {
        this.ami = jd2;
        return this;
    }

    public boolean Ii() {
        return this.ami != Jd.INFINITE;
    }
}

