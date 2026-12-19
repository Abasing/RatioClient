/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.b;
import net.badlion.a.f;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;

public final class g {
    public static h a(f ... fArray) {
        return g.e(Arrays.asList(fArray));
    }

    public static h e(Collection<f> collection) {
        float f2;
        if (collection.isEmpty()) {
            return null;
        }
        ArrayList<f> arrayList = new ArrayList<f>();
        for (f f3 : collection) {
            if (f3 instanceof h) {
                arrayList.addAll(g.a((h)f3));
                continue;
            }
            if (f3 == null) continue;
            arrayList.add(f3);
        }
        float f4 = 2.1474836E9f;
        float f5 = -2.1474836E9f;
        float f6 = 2.1474836E9f;
        float f7 = -2.1474836E9f;
        for (f object2 : arrayList) {
            f4 = Math.min(f4, object2.getX());
            f5 = Math.max(f5, object2.getX() + object2.getWidth());
            f6 = Math.min(f6, object2.getY());
            f7 = Math.max(f7, object2.getY() + object2.getHeight());
        }
        ArrayList arrayList2 = new ArrayList();
        for (f f3 : arrayList) {
            f2 = (f3.getX() - f4) / (f5 - f4);
            float f8 = (f3.getY() - f6) / (f7 - f6);
            float f9 = f3.getWidth() / (f5 - f4);
            float f10 = f3.getHeight() / (f7 - f6);
            i i2 = new i(f2, f8, f9, f10);
            i2.setIdentifier(f3.getIdentifier());
            arrayList2.add(i2);
        }
        l l2 = l.fromDisplay((double)f4 + (double)(f5 - f4) / 2.0, (double)f6 + (double)(f7 - f6) / 2.0);
        float f11 = l2.getRelativeX(f4, f5 - f4);
        f2 = l2.getRelativeY(f6, f7 - f6);
        int n2 = l2.getWidth() * l.DIMENSIONS;
        int n3 = l2.getHeight() * l.DIMENSIONS;
        return new h(arrayList2, l2, f11, f2, f5 - f4, f7 - f6, n2, n3);
    }

    public static List<b> a(h h2) {
        ArrayList<b> arrayList = new ArrayList<b>();
        for (i i2 : h2.getBoxes()) {
            float f2 = i2.getX();
            float f3 = i2.getY();
            float f4 = i2.getWidth();
            float f5 = i2.getHeight();
            l l2 = l.fromDisplay((double)f2 + (double)f4 / 2.0, (double)f3 + (double)f5 / 2.0);
            float f6 = l2.getRelativeX(f2, f4);
            float f7 = l2.getRelativeY(f3, f5);
            int n2 = l2.getWidth() * l.DIMENSIONS;
            int n3 = l2.getHeight() * l.DIMENSIONS;
            b b2 = new b(l2, f6, f7, f4, f5, n2, n3);
            b2.setIdentifier(i2.getIdentifier());
            arrayList.add(b2);
        }
        return arrayList;
    }
}

