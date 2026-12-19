/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import net.badlion.a.AO;
import net.badlion.a.FH;
import net.badlion.a.FZ;
import net.badlion.a.Fo;
import net.badlion.a.zu;

public class zV
extends zu<zV> {
    public static String Xn = "\u2028";
    private final List<zu<?>> elements = new ArrayList();
    private final List<a> Xo = new ArrayList<a>();

    public void aK(String string) {
        if (string == null || string.isEmpty()) {
            this.reset();
            return;
        }
        string = string.toLowerCase(Locale.ROOT);
        ArrayList<a> arrayList = new ArrayList<a>();
        HashSet<String> hashSet = new HashSet<String>();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (a object : this.Xo) {
            Iterator<String> iterator;
            if (object.VI instanceof FZ) {
                iterator = (FZ)object.VI;
                List<zu<?>> list = ((FZ)((Object)iterator)).EN().EJ().elements;
                for (zu<?> zu2 : list) {
                    Object object2;
                    if (zu2 instanceof FH) {
                        AO aO2;
                        object2 = (FH)zu2;
                        if (((FH)object2).ED().toLowerCase(Locale.ROOT).contains(string)) {
                            linkedHashSet.add((zu<?>)object2);
                            continue;
                        }
                        if (!(((FH)object2).EF() instanceof AO) || !(aO2 = (AO)((FH)object2).EF()).Ce().getText().toLowerCase(Locale.ROOT).contains(string)) continue;
                        linkedHashSet.add((zu<?>)object2);
                        continue;
                    }
                    if (!(zu2 instanceof b) || !(object2 = (b)((Object)zu2)).BS().toLowerCase(Locale.ROOT).contains(string)) continue;
                    linkedHashSet.add(zu2);
                }
                continue;
            }
            if (object.VI instanceof Fo && ((Fo)((Object)(iterator = (Fo)object.VI))).co(string)) {
                linkedHashSet.add((zu<?>)((Object)iterator));
            }
            iterator = object.BO();
            Iterator iterator2 = iterator.iterator();
            while (iterator2.hasNext()) {
                String string2 = (String)iterator2.next();
                if (!string2.toLowerCase(Locale.ROOT).contains(string)) continue;
                arrayList.add(object);
                hashSet.addAll(object.BQ());
            }
        }
        block3: for (a a2 : this.Xo) {
            if (arrayList.contains(a2)) {
                linkedHashSet.add(a2.BP());
                continue;
            }
            if (!a2.BR()) continue;
            for (String string3 : a2.BQ()) {
                if (!hashSet.contains(string3)) continue;
                linkedHashSet.add(a2.BP());
                continue block3;
            }
        }
        for (zu zu3 : linkedHashSet) {
            if (!(zu3 instanceof b)) continue;
            ((b)((Object)zu3)).aK(string);
        }
        this.m(linkedHashSet);
    }

    public void reset() {
        for (zu<?> zu2 : this.elements) {
            if (!(zu2 instanceof b)) continue;
            ((b)((Object)zu2)).reset();
        }
        this.m(new ArrayList(this.elements));
    }

    public void m(Collection<zu<?>> collection) {
        this.Br();
        this.rE();
        if (this.VZ != null) {
            this.VZ.children.clear();
            this.VZ.children.addAll(collection);
        } else {
            this.children.clear();
            this.children.addAll(collection);
        }
        for (zu<zV> zu2 : collection) {
            zu2.w(this);
        }
        if (this.Hv != null) {
            this.k(this.Hv);
        }
        this.Bl();
    }

    public zV a(a a2) {
        if (!(a2.BO().isEmpty() && a2.BO().get(0).isEmpty() && a2.BQ().isEmpty())) {
            this.Xo.add(a2);
        }
        return this.B(a2.BP());
    }

    public void BN() {
        for (zu<?> zu2 : this.getChildren()) {
            zu2.rE();
        }
        this.getChildren().clear();
        this.Xo.clear();
        this.elements.clear();
    }

    public zV n(Collection<a> collection) {
        for (a a2 : collection) {
            if (a2 == null) continue;
            this.a(a2);
        }
        return this;
    }

    public zV a(a ... aArray) {
        return this.n((Collection<a>)Arrays.asList(aArray));
    }

    public void n(List<a> list) {
        this.BN();
        this.n((Collection<a>)list);
    }

    public zV B(zu<?> zu2) {
        this.elements.add(zu2);
        return (zV)super.y(zu2);
    }

    public zV b(int n2, zu<?> zu2) {
        this.elements.add(n2, zu2);
        return (zV)super.a(n2, zu2);
    }

    public void vp() {
        this.Xo.clear();
        this.elements.clear();
    }

    public List<zu<?>> getElements() {
        return this.elements;
    }

    public List<a> qh() {
        return this.Xo;
    }

    @Override
    public /* synthetic */ zu a(int n2, zu zu2) {
        return this.b(n2, zu2);
    }

    @Override
    public /* synthetic */ zu y(zu zu2) {
        return this.B(zu2);
    }

    public static interface b {
        public void aK(String var1);

        public String BS();

        public void reset();
    }

    public static class a {
        private final List<String> keys;
        private final zu<?> VI;
        private final List<String> categories = new ArrayList<String>();
        private final boolean Xp;

        public a(zu<?> zu2) {
            this("", zu2);
        }

        public a(String string, zu<?> zu2) {
            this(string, zu2, "");
        }

        public a(String string, zu<?> zu2, String string2) {
            this(string, zu2, string2, false);
        }

        public a(String string, zu<?> zu2, String string2, boolean bl2) {
            this.keys = new ArrayList<String>(Collections.singleton(string.toLowerCase(Locale.ROOT)));
            this.VI = zu2;
            this.Xp = bl2;
            this.bY(string2);
        }

        public a bY(String string) {
            if (!string.isEmpty()) {
                this.categories.add(string);
            }
            return this;
        }

        public a d(String ... stringArray) {
            this.keys.addAll(Arrays.asList(stringArray));
            return this;
        }

        public List<String> BO() {
            return this.keys;
        }

        public zu<?> BP() {
            return this.VI;
        }

        public List<String> BQ() {
            return this.categories;
        }

        public boolean BR() {
            return this.Xp;
        }
    }
}

