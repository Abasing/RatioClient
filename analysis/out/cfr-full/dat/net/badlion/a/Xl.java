/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Iterators
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import net.badlion.a.UV;
import net.badlion.a.UW;
import net.badlion.a.WV;
import net.badlion.a.WW;
import net.badlion.a.WY;
import net.badlion.a.Xg;
import net.badlion.a.Xm;
import net.badlion.a.Xn;
import net.badlion.a.Xo;
import net.badlion.a.Xp;
import net.badlion.a.Xq;
import net.badlion.a.Xr;
import net.badlion.a.Xs;
import net.badlion.a.Xu;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class Xl
implements Iterable<a> {
    static final boolean aNG = db.getInstance().fr().is1_16AndUp();
    private final WV aNH = new WV();
    private Boolean aNI = null;

    public abstract boolean ajn();

    public abstract String getString();

    public abstract String ajo();

    public String ajp() {
        String string = this.ajo();
        if (string == null) {
            return null;
        }
        return string.replaceAll("(?i)\u00a7[0-9A-FK-OR]", "");
    }

    public abstract String ajq();

    public abstract List<Xl> ajr();

    public abstract void ajs();

    public abstract Date getDate();

    public abstract Object ajt();

    public Xl eG(String string) {
        this.s(ab.mp(string));
        return this;
    }

    public abstract Xl aju();

    public abstract Xl ajv();

    public abstract Xu ajw();

    public abstract void c(Xu var1);

    public abstract boolean ajx();

    public abstract boolean ajy();

    public abstract String ajz();

    public abstract Xl s(Xl var1);

    public abstract void setDate(Date var1);

    public abstract String ajA();

    public abstract Xl a(String var1, Xu var2);

    public abstract <T> void a(Xg<T> var1, T var2);

    public abstract void a(WW var1);

    public void b(WW wW2) {
        this.a(wW2);
        for (Xl xl2 : this.ajr()) {
            WW wW3 = wW2.ajb();
            if (wW3 == null) continue;
            xl2.b(wW3);
        }
        wW2.visitEnd();
    }

    public List<Xl> ajB() {
        ArrayList<Xl> arrayList = new ArrayList<Xl>();
        Xl xl2 = this.aju();
        xl2.ajs();
        arrayList.add(xl2);
        List<Xl> list = this.ajr();
        for (Xl xl3 : list) {
            arrayList.addAll(xl3.ajB());
        }
        return arrayList;
    }

    public Iterable<? extends Xl> er(boolean bl2) {
        return new Xm(this, bl2);
    }

    public Xl bd(int n2, int n3) {
        MutableInt mutableInt = new MutableInt(n2);
        MutableInt mutableInt2 = new MutableInt(n3);
        MutableBoolean mutableBoolean = new MutableBoolean(false);
        return this.b(new Xn(this, mutableBoolean, mutableInt, mutableInt2));
    }

    public Xl a(char c2, char c3) {
        return this.a(new Xo(this, c2, c3));
    }

    public Xl r(String string, String string2) {
        return this.b(new Xp(this, string, string2));
    }

    public List<Xl> q(String string, int n2) {
        ArrayList<Xl> arrayList = new ArrayList<Xl>();
        AtomicReference<Object> atomicReference = new AtomicReference<Object>(null);
        if (n2 < 0) {
            n2 = Integer.MAX_VALUE;
        }
        for (a a2 : this) {
            Xu xu2 = ab.bBb();
            if (a2.aNY != null) {
                xu2 = a2.aNY;
            }
            String[] stringArray = a2.text.split(string, n2 + 1);
            Xl xl2 = ab.mp(stringArray[0]);
            xl2.c(xu2);
            if (atomicReference.get() == null) {
                atomicReference.set(xl2);
            } else {
                ((Xl)atomicReference.get()).s(xl2);
            }
            if (stringArray.length <= 1) continue;
            n2 -= stringArray.length - 1;
            for (int i2 = 1; i2 < stringArray.length; ++i2) {
                arrayList.add(atomicReference.get());
                Xl xl3 = ab.mp(stringArray[i2]);
                xl3.c(xu2);
                atomicReference.set(xl3);
            }
        }
        if (atomicReference.get() != null) {
            arrayList.add(atomicReference.get());
        }
        return arrayList;
    }

    public Xl ajC() {
        Pattern pattern = Pattern.compile("\\s");
        String string = this.ajo();
        int n2 = -1;
        int n3 = -1;
        boolean bl2 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            if (pattern.matcher(Character.toString(c2)).find()) continue;
            if (bl2 && c2 == 'r') {
                bl2 = false;
                continue;
            }
            if (Character.toString(c2).equals("\u00a7") && !bl2) {
                bl2 = true;
                continue;
            }
            bl2 = false;
            if (n2 == -1) {
                n2 = i2;
            }
            n3 = i2;
        }
        if (n2 == -1) {
            return ab.bBa();
        }
        if (n2 > 0 || n3 < string.length() - 1) {
            return this.bd(n2, n3);
        }
        return this;
    }

    public Xl a(Xu xu2, int n2, int n3) {
        MutableInt mutableInt = new MutableInt(0);
        return this.a(new Xq(this, mutableInt, n2, n3, xu2));
    }

    public Xl a(b b2) {
        return this.a(b2, true);
    }

    public Xl b(b b2) {
        return this.a(b2, false);
    }

    public Xl a(b b2, boolean bl2) {
        AtomicReference<Object> atomicReference = new AtomicReference<Object>(null);
        AtomicReference<a> atomicReference2 = new AtomicReference<a>(new a("", this.ajw()));
        block0: for (a a2 : this) {
            List<a> list;
            if (bl2) {
                list = a2.text;
                int n2 = ((String)((Object)list)).length();
                for (int i2 = 0; i2 < n2; ++i2) {
                    char c2 = ((String)((Object)list)).charAt(i2);
                    List<a> list2 = b2.apply(new a(Character.toString(c2), a2.aNY));
                    if (this.a(list2, atomicReference, atomicReference2)) break block0;
                }
                continue;
            }
            list = b2.apply(a2);
            if (!this.a(list, atomicReference, atomicReference2)) continue;
            break;
        }
        if (atomicReference2.get().text != null) {
            Xl xl2 = this.a(atomicReference2.get().text, atomicReference2.get().aNY);
            if (atomicReference.get() == null) {
                atomicReference.set(xl2);
            } else {
                ((Xl)atomicReference.get()).s(xl2);
            }
        }
        return atomicReference.get();
    }

    private boolean a(List<a> list, AtomicReference<Xl> atomicReference, AtomicReference<a> atomicReference2) {
        if (list == null) {
            return true;
        }
        for (a a2 : list) {
            if (a2.text == null) continue;
            if (!Objects.equals(atomicReference2.get().aNY, a2.aNY)) {
                Xl xl2 = this.a(atomicReference2.get().text, atomicReference2.get().aNY);
                if (atomicReference.get() == null) {
                    atomicReference.set(xl2);
                } else {
                    atomicReference.get().s(xl2);
                }
                atomicReference2.set(new a("", a2.aNY));
            }
            atomicReference2.get().text = atomicReference2.get().text + a2.text;
        }
        return false;
    }

    public boolean a(c c2, boolean bl2) {
        return this.a(c2, bl2, false);
    }

    public boolean a(c c2, boolean bl2, boolean bl3) {
        for (a a2 : this) {
            Object object;
            if (bl3) {
                object = a2.text;
                int n2 = ((String)object).length();
                for (int i2 = 0; i2 < n2; ++i2) {
                    char c3 = ((String)object).charAt(i2);
                    d d2 = c2.a(new a(Character.toString(c3), a2.aNY));
                    if (d2.aOd) {
                        return d2.state;
                    }
                    bl2 &= d2.state;
                }
                continue;
            }
            object = c2.a(a2);
            if (((d)object).aOd) {
                return ((d)object).state;
            }
            bl2 &= ((d)object).state;
        }
        return bl2;
    }

    public abstract Iterator<Xl> ajD();

    @Override
    public Iterator<a> iterator() {
        Iterator<Xl> iterator;
        Iterator<Xl> iterator2 = iterator = this.ajy() || db.getInstance().fr().is1_19AndUp() ? this.ajD() : null;
        Iterator<Xl> iterator3 = iterator != null ? iterator : Xl.a(null, this, !this.ajn() && aNG);
        return new Xr(this, iterator3);
    }

    public Xl e(WY wY2) {
        this.c(this.ajw().f(wY2));
        return this;
    }

    public Xl dI(int n2) {
        this.c(this.ajw().dK(n2));
        return this;
    }

    public Xl b(UW.a a2, Xl xl2) {
        this.c(this.ajw().c(a2, xl2));
        return this;
    }

    public Xl b(UV.a a2, String string) {
        this.c(this.ajw().c(a2, string));
        return this;
    }

    public Xl a(WY wY2, int n2) {
        return ab.a(this, wY2, n2);
    }

    public Xl dJ(int n2) {
        return ab.d(this, n2);
    }

    public List<Xl> H(List<String> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<Xl> arrayList = new ArrayList<Xl>();
        Xl xl2 = this.r("\n", "");
        List<Xl> list2 = xl2.ajB();
        String string = WY.getTextWithoutFormattingCodes(xl2.ajq());
        Xl xl3 = null;
        int n2 = 0;
        int n3 = 0;
        block0: for (String string2 : list) {
            String string3 = WY.getTextWithoutFormattingCodes(string2);
            if (!string.contains(string3)) continue;
            while (n2 < list2.size()) {
                Xl xl4 = list2.get(n2);
                ++n2;
                String string4 = xl4.ajq();
                String string5 = WY.getTextWithoutFormattingCodes(string4);
                if (n3 + string5.length() > string3.length()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    int n4 = string5.length();
                    for (int i2 = 0; i2 < n4; ++i2) {
                        char c2 = string5.charAt(i2);
                        if (n3 + i2 < string3.length()) {
                            stringBuilder.append(c2);
                            continue;
                        }
                        stringBuilder2.append(c2);
                    }
                    Xl xl5 = ab.mp(stringBuilder.toString());
                    Xl xl6 = ab.mp(stringBuilder2.toString());
                    xl5.c(xl4.ajw());
                    xl6.c(xl4.ajw());
                    if (xl3 == null) {
                        xl3 = xl5;
                    } else {
                        xl3.s(xl5);
                    }
                    arrayList.add(xl3);
                    xl3 = null;
                    n3 = 0;
                    ArrayList<Xl> arrayList2 = new ArrayList<Xl>();
                    for (int i3 = n2; i3 < list2.size(); ++i3) {
                        if (i3 == n2) {
                            arrayList2.add(xl6);
                        }
                        arrayList2.add(list2.get(i3));
                    }
                    n2 = 0;
                    list2 = arrayList2;
                    continue block0;
                }
                if (xl3 == null) {
                    xl3 = xl4;
                } else {
                    xl3.s(xl4);
                }
                if ((n3 += string5.length()) != string3.length()) continue;
                arrayList.add(xl3);
                xl3 = null;
                n3 = 0;
                continue block0;
            }
        }
        return arrayList;
    }

    public boolean ajE() {
        if (this.aNH.aNv.isSet()) {
            return this.aNH.aNv.get();
        }
        if (db.getInstance().fr().is1_16AndUp()) {
            for (a a2 : this) {
                if (a2.aNY == null || !a2.aNY.ajE()) continue;
                return this.aNH.aNv.A(true);
            }
        }
        return this.aNH.aNv.A(false);
    }

    public WV ajF() {
        return this.aNH;
    }

    public boolean ajG() {
        if (!db.getInstance().fr().is1_16AndUp()) {
            return false;
        }
        if (this.aNI != null) {
            return this.aNI;
        }
        for (a a2 : this) {
            String string = a2.text;
            for (int i2 = 0; i2 < string.length(); ++i2) {
                int n2 = string.codePointAt(i2);
                if (n2 <= 255 || Character.isLetterOrDigit(n2) || !h.ic(n2)) continue;
                this.aNI = Boolean.TRUE;
                return true;
            }
        }
        this.aNI = Boolean.FALSE;
        return false;
    }

    private static Iterator<Xl> a(Xl xl2, Xl xl3, boolean bl2) {
        Xl xl4;
        Xu xu2;
        if (bl2 && xl2 != null && (xu2 = xl2.ajw()).isPresent()) {
            xl4 = xl3.ajv();
            xl4.c(xl4.ajw().d(xu2));
        } else {
            xl4 = xl3;
        }
        return Iterators.concat((Iterator)Iterators.singletonIterator((Object)xl4), Xl.a(xl4, xl3.ajr(), bl2));
    }

    private static Iterator<Xl> a(Xl xl2, Iterable<Xl> iterable, boolean bl2) {
        return Iterators.concat((Iterator)Iterators.transform(iterable.iterator(), (Function)new Xs(xl2, bl2)));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof Xl) {
            Xl xl2 = (Xl)object;
            Iterator<a> iterator = this.iterator();
            Iterator<a> iterator2 = xl2.iterator();
            if (iterator.hasNext() && iterator2.hasNext()) {
                a a2;
                a a3 = iterator.next();
                return a3.equals(a2 = iterator2.next());
            }
            return false;
        }
        return false;
    }

    static /* synthetic */ Iterator b(Xl xl2, Xl xl3, boolean bl2) {
        return Xl.a(xl2, xl3, bl2);
    }

    public static final class d {
        public static final d aNZ = new d(true, true);
        public static final d aOa = new d(false, true);
        public static final d aOb = new d(true, false);
        public static final d aOc = new d(false, false);
        public final boolean state;
        public final boolean aOd;

        private d(boolean bl2, boolean bl3) {
            this.state = bl2;
            this.aOd = bl3;
        }
    }

    public static interface c {
        public d a(a var1);
    }

    public static interface b {
        public List<a> apply(a var1);
    }

    public static class a {
        public Xu aNY;
        public String text;

        public a(String string, Xu xu2) {
            this.aNY = xu2;
            this.text = string;
        }

        public int hashCode() {
            int n2 = this.text == null ? 0 : this.text.hashCode();
            int n3 = this.aNY == null ? 0 : this.aNY.hashCode();
            return n2 ^ n3;
        }

        public boolean equals(Object object) {
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            return Objects.equals(a2.text, this.text) && Objects.equals(a2.aNY, this.aNY);
        }
    }
}

