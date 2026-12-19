/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.UA;
import org.joml.Vector3f;

public class aBm {
    public Vector3f crw;
    public Vector3f crx;
    public List<a> cry;

    public aBm(Vector3f vector3f, Vector3f vector3f2, List<a> list) {
        this.crw = vector3f;
        this.crx = vector3f2;
        this.cry = list;
    }

    public static class a {
        public UA aYh;
        public int crz;
        public float[] crA;

        public a(UA uA2, int n2, float[] fArray) {
            this.aYh = uA2;
            this.crz = n2;
            this.crA = fArray;
        }
    }
}

