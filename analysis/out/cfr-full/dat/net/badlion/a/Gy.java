/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.g;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.clientcommon.mods.render.bF;

public final class gy {
    public static void g(Collection<f> collection) {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        h h2 = g.e(collection);
        if (h2 != null) {
            yl2.registerBox(h2);
            for (f f2 : collection) {
                yl2.unregisterBox(f2);
                yl2.removeBox(f2);
            }
            for (i i2 : h2.getBoxes()) {
                Yq yq2 = yl2.getModFromBox(i2);
                if (!(yq2 instanceof bF)) continue;
                ((bF)yq2).updateBox();
            }
        }
    }

    public static void a(i i2) {
        gy.a(i2, db.getInstance().getWrapper().getActiveModProfile());
    }

    public static void a(i i2, Yl yl2) {
        Object object;
        f f2;
        List<b> list = g.a(i2.getParent());
        yl2.unregisterBox(i2.getParent());
        yl2.removeBox(i2.getParent());
        ArrayList<f> arrayList = new ArrayList<f>();
        Iterator<b> iterator = list.iterator();
        while (iterator.hasNext()) {
            f2 = iterator.next();
            if (((b)f2).getIdentifier().equalsIgnoreCase(i2.getIdentifier())) {
                yl2.registerBox(f2);
                object = yl2.getModFromBox(f2);
                if (object instanceof bF) {
                    ((bF)object).updateBox();
                }
                iterator.remove();
                continue;
            }
            arrayList.add(f2);
        }
        if (arrayList.size() == 1) {
            f2 = (f)arrayList.get(0);
            yl2.registerBox(f2);
            object = yl2.getModFromBox(f2);
            if (object instanceof bF) {
                ((bF)object).updateBox();
            }
            return;
        }
        f2 = g.e(arrayList);
        if (f2 != null) {
            yl2.registerBox(f2);
            for (i i3 : ((h)f2).getBoxes()) {
                Yq yq2 = yl2.getModFromBox(i3);
                if (!(yq2 instanceof bF)) continue;
                ((bF)yq2).updateBox();
            }
        }
    }

    public static void b(h h2) {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        List<b> list = g.a(h2);
        yl2.unregisterBox(h2);
        yl2.removeBox(h2);
        for (b b2 : list) {
            yl2.registerBox(b2);
            Yq yq2 = yl2.getModFromBox(b2);
            if (!(yq2 instanceof bF)) continue;
            ((bF)yq2).updateBox();
        }
    }
}

