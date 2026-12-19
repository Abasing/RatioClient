/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ns
 */
package net.badlion.a;

class aY {
    aY() {
    }

    private static float[] a(aui aui2, bew bew2) {
        aui aui3 = aY.a(bew2);
        double d2 = aui2.a - aui3.a;
        double d3 = aui2.b - aui3.b;
        double d4 = aui2.c - aui3.c;
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        float f2 = (float)Math.toDegrees(Math.atan2(d4, d2)) - 90.0f;
        float f3 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        return new float[]{bew2.y + ns.g((float)(f2 - bew2.y)), bew2.z + ns.g((float)(f3 - bew2.z))};
    }

    public static void b(aui aui2, bew bew2) {
    }

    private static aui a(bew bew2) {
        return new aui(bew2.s, bew2.t + (double)bew2.aS(), bew2.u);
    }
}

