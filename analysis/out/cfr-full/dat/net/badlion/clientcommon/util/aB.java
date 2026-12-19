/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import net.badlion.a.WX;
import net.badlion.a.WY;
import net.badlion.a.XE;
import net.badlion.a.Xg;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.db;

public class ab {
    public static final byte cEs = 1;
    public static final byte cEt = 2;
    public static final byte cEu = 4;
    public static final byte cEv = 8;
    public static final byte cEw = 16;
    public static final byte cEx = 32;
    public static final byte cEy = 63;

    public static Xl a(Xl xl2, WY wY2, int n2) {
        Xu xu2 = xl2.ajw();
        xu2 = xu2.f(wY2);
        xu2 = ab.a(xu2, n2);
        xl2.c(xu2);
        return xl2;
    }

    public static Xl d(Xl xl2, int n2) {
        Xu xu2 = xl2.ajw();
        xl2.c(ab.a(xu2, n2));
        return xl2;
    }

    public static Xl a(String string, WY wY2, int n2) {
        return ab.a(ab.mp(string), wY2, n2);
    }

    public static Xl F(String string, int n2) {
        return ab.d(ab.mp(string), n2);
    }

    public static Xl a(Xl xl2, Xl xl3) {
        Xl xl4 = ab.bBa();
        xl4.s(xl2);
        xl4.s(xl3);
        return xl4;
    }

    public static Xl a(Xl xl2, Xl xl3, Xl xl4) {
        Xl xl5 = ab.bBa();
        xl5.s(xl2);
        xl5.s(xl3);
        xl5.s(xl4);
        return xl5;
    }

    public static Xl a(Xl xl2, Xl xl3, Xl xl4, Xl xl5) {
        Xl xl6 = ab.bBa();
        xl6.s(xl2);
        xl6.s(xl3);
        xl6.s(xl4);
        xl6.s(xl5);
        return xl6;
    }

    public static Xl a(Xl xl2, Xl xl3, Xl xl4, Xl xl5, Xl xl6) {
        Xl xl7 = ab.bBa();
        xl7.s(xl2);
        xl7.s(xl3);
        xl7.s(xl4);
        xl7.s(xl5);
        xl7.s(xl6);
        return xl7;
    }

    public static Xl b(Xl ... xlArray) {
        Xl xl2 = ab.bBa();
        for (Xl xl3 : xlArray) {
            xl2.s(xl3);
        }
        return xl2;
    }

    public static Xl b(Xl xl2, Xl xl3, Xl xl4) {
        return ab.a(xl3, xl2, xl4);
    }

    public static Xl b(Xl xl2, Xl xl3, Xl xl4, Xl xl5) {
        return ab.a(xl3, xl2, xl4, xl2, xl5);
    }

    public static Xl a(Xl xl2, Xl xl3, Xl ... xlArray) {
        Xl xl4 = ab.bBa();
        xl4.s(xl3);
        if (xlArray.length == 0) {
            return xl4;
        }
        xl4.s(xl2.aju());
        return ab.b(xl2, xl4, xlArray);
    }

    public static Xl a(Xl xl2, Xl ... xlArray) {
        Xl xl3 = ab.bBa();
        if (xlArray.length == 0) {
            return xl3;
        }
        return ab.b(xl2, xl3, xlArray);
    }

    public static Xl a(Xl xl2, Xl xl3, Iterable<Xl> iterable) {
        Xl xl4 = ab.bBa();
        Iterator<Xl> iterator = iterable.iterator();
        xl4.s(xl3);
        if (!iterator.hasNext()) {
            return xl4;
        }
        xl4.s(xl2.aju());
        ab.a(xl2, xl4, iterator);
        return xl4;
    }

    public static Xl a(Xl xl2, Iterable<Xl> iterable) {
        Xl xl3 = ab.bBa();
        Iterator<Xl> iterator = iterable.iterator();
        if (iterator.hasNext()) {
            ab.a(xl2, xl3, iterator);
        }
        return xl3;
    }

    public static Xl a(Xl xl2, Xl xl3, List<Xl> list) {
        Xl xl4 = ab.bBa();
        xl4.s(xl3);
        return ab.a(xl2, list, xl4, true);
    }

    public static Xl a(Xl xl2, List<Xl> list) {
        Xl xl3 = ab.bBa();
        return ab.a(xl2, list, xl3, false);
    }

    public static Xl b(String string, WY wY2, int n2) {
        return ab.a(ab.mp(string), wY2, n2);
    }

    public static Xl G(String string, int n2) {
        return ab.d(ab.mp(string), n2);
    }

    public static Xl a(String string, WY wY2) {
        return ab.mp(string).e(wY2);
    }

    public static Xl mp(String string) {
        return db.jd.dU(Objects.requireNonNull(string, "text"));
    }

    public static Xl a(char c2, WY wY2, int n2) {
        return ab.a(ab.l(c2), wY2, n2);
    }

    public static Xl a(char c2, WY wY2) {
        return ab.l(c2).e(wY2);
    }

    public static Xl l(char c2) {
        return ab.mp(Character.toString(c2));
    }

    public static Xl p(String string, Object ... objectArray) {
        return db.jd.e(Objects.requireNonNull(string, "translation"), objectArray);
    }

    public static Xl mq(String string) {
        return db.jd.dV(Objects.requireNonNull(string, "keybind"));
    }

    public static Xl af(String string, String string2) {
        return db.jd.m(Objects.requireNonNull(string, "name"), Objects.requireNonNull(string2, "objective"));
    }

    public static Xl f(String string, Xl xl2) {
        return db.jd.b(Objects.requireNonNull(string, "selector"), xl2);
    }

    public static Xl mr(String string) {
        return WY.getComponentWithFormattingCodesFromParagraph(Objects.requireNonNull(string, "text"));
    }

    public static List<Xl> aO(List<String> list) {
        return WY.transformToComponents(list);
    }

    public static List<Xl> aP(List<String> list) {
        return WY.convertToComponents(list);
    }

    public static Xl bAZ() {
        return ab.mp("\n");
    }

    public static Xl bBa() {
        return ab.mp("");
    }

    public static <T> Xg<T> b(Xg<T> xg2) {
        return db.jd.a(xg2);
    }

    public static Xu bBb() {
        return db.jd.abN();
    }

    public static Xu bBc() {
        return ab.bBb().ajN();
    }

    public static Object[] m(Object[] objectArray) {
        if (objectArray.getClass().getComponentType() != Object.class) {
            Object[] objectArray2 = new Object[objectArray.length];
            System.arraycopy(objectArray, 0, objectArray2, 0, objectArray.length);
            objectArray = objectArray2;
        }
        int n2 = objectArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object = objectArray[i2];
            if (object instanceof String) {
                object = ab.mp(object.toString());
            }
            objectArray[i2] = db.jd.w(object);
        }
        return objectArray;
    }

    public static Object[] n(Object[] objectArray) {
        int n2 = objectArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object = objectArray[i2];
            if (!(object instanceof Xl)) continue;
            objectArray[i2] = ((Xl)object).ajt();
        }
        return objectArray;
    }

    public static Xl G(Xl xl2) {
        WX wX2 = new WX();
        xl2.b(new XE(wX2));
        return wX2.kE();
    }

    public static Xl H(Xl xl2) {
        if (xl2.ajn()) {
            WX wX2 = new WX();
            xl2.b(wX2);
            return wX2.kE();
        }
        return xl2;
    }

    private static Xu a(Xu xu2, int n2) {
        if ((n2 & 0x20) != 0) {
            xu2 = xu2.ajN();
        }
        if ((n2 & 1) != 0) {
            xu2 = xu2.es(true);
        }
        if ((n2 & 2) != 0) {
            xu2 = xu2.et(true);
        }
        if ((n2 & 4) != 0) {
            xu2 = xu2.eu(true);
        }
        if ((n2 & 8) != 0) {
            xu2 = xu2.ev(true);
        }
        if ((n2 & 0x10) != 0) {
            xu2 = xu2.ew(true);
        }
        return xu2;
    }

    private static Xl b(Xl xl2, Xl xl3, Xl[] xlArray) {
        int n2;
        int n3 = xlArray.length - 1;
        for (n2 = 0; n2 < n3; ++n2) {
            xl3.s(xlArray[n2]);
            xl3.s(xl2.aju());
        }
        xl3.s(xlArray[n2]);
        return xl3;
    }

    private static void a(Xl xl2, Xl xl3, Iterator<Xl> iterator) {
        boolean bl2 = iterator.hasNext();
        while (bl2) {
            Xl xl4 = iterator.next();
            xl3.s(xl4);
            bl2 = iterator.hasNext();
            if (!bl2) continue;
            xl3.s(xl2.aju());
        }
    }

    private static Xl a(Xl xl2, List<Xl> list, Xl xl3, boolean bl2) {
        if (list.size() == 0) {
            return xl3;
        }
        if (bl2) {
            xl3.s(xl2.aju());
        }
        if (list instanceof RandomAccess) {
            ab.a(xl2, list, xl3);
        } else {
            ab.a(xl3, xl2, list.iterator());
        }
        return xl3;
    }

    private static void a(Xl xl2, List<Xl> list, Xl xl3) {
        int n2;
        int n3 = list.size() - 1;
        for (n2 = 0; n2 < n3; ++n2) {
            xl3.s(list.get(n2));
            xl3.s(xl2.aju());
        }
        xl3.s(list.get(n2));
    }
}

