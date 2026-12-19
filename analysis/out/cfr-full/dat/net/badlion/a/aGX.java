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
import net.badlion.a.agw;
import net.badlion.a.agy;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3fc;

public class agx
implements agy {
    public agw bdK = new agw(0.0, 0.0, 0.0, 0.0f, 0.0f, 0.0f);

    @Override
    public void a(agu agu2) {
        this.bdK.bdJ.set((Vector3fc)agu2);
    }

    @Override
    public void c(Vector3d vector3d) {
        this.bdK.bdI.set((Vector3dc)vector3d);
    }
}

