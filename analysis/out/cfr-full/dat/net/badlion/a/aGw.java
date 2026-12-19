/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3fc
 */
package net.badlion.a;

import net.badlion.a.agu;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class agw {
    public static final agw bdH = new agw(0.0, 0.0, 0.0, 0.0f, 0.0f);
    public Vector3d bdI = new Vector3d(0.0, 0.0, 0.0);
    public agu bdJ = new agu(0.0f, 0.0f);

    public agw() {
    }

    public agw(Vector3d vector3d, agu agu2) {
        this.bdI = vector3d;
        this.bdJ = agu2;
    }

    public agw(double d2, double d3, double d4, float f2, float f3) {
        this.bdI.set(d2, d3, d4);
        this.bdJ.set(f2, f3);
    }

    public agw(double d2, double d3, double d4, float f2, float f3, float f4) {
        this.bdI.set(d2, d3, d4);
        this.bdJ.set(f2, f3, f4);
    }

    public void a(agw agw2) {
        this.bdI.set((Vector3dc)agw2.bdI);
        this.bdJ.set((Vector3fc)agw2.bdJ);
    }

    public void b(agw agw2) {
        this.bdI.set(agw2.bdI.x, agw2.bdI.y, agw2.bdI.z);
        this.bdJ.set(agw2.bdJ.aAc(), agw2.bdJ.aAd(), agw2.bdJ.aAe());
    }
}

