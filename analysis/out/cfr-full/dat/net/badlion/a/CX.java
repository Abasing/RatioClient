/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cj
 *  cj$a
 *  com.google.common.collect.Lists
 *  df
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import net.badlion.a.cY;
import net.badlion.a.cZ;
import net.badlion.a.da;

public class cX {
    public static cj J(cj cj2) {
        if (cj2 instanceof cj.a) {
            return new cj((df)cj2);
        }
        return cj2;
    }

    public static cj.a a(cj.a a2, int n2, int n3, int n4) {
        return a2.c(a2.n() + n2, a2.o() + n3, a2.p() + n4);
    }

    public static cj.a a(cj.a a2) {
        return a2.c(a2.n(), a2.o() + 1, a2.p());
    }

    public static cj.a b(cj.a a2) {
        return a2.c(a2.n(), a2.o() - 1, a2.p());
    }

    public static cj.a c(cj.a a2) {
        return a2.c(a2.n(), a2.o(), a2.p() - 1);
    }

    public static cj.a d(cj.a a2) {
        return a2.c(a2.n(), a2.o(), a2.p() + 1);
    }

    public static cj.a e(cj.a a2) {
        return a2.c(a2.n() - 1, a2.o(), a2.p());
    }

    public static cj.a f(cj.a a2) {
        return a2.c(a2.n() + 1, a2.o(), a2.p());
    }

    public static Iterator<cj.a> e(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = Math.min(n2, n5);
        int n9 = Math.min(n3, n6);
        int n10 = Math.min(n4, n7);
        int n11 = Math.max(n2, n5);
        int n12 = Math.max(n3, n6);
        int n13 = Math.max(n4, n7);
        return new cY(n8, n9, n10, n11, n12, n13);
    }

    public static Iterator<cj.a> c(cj cj2, cj cj3) {
        return cX.e(cj2.n(), cj2.o(), cj2.p(), cj3.n(), cj3.o(), cj3.p());
    }

    public static void a(List<akw> list, List<akw> list2, List<akw> list3) {
        int n2;
        int n3;
        LinkedHashMap<cj, Integer> linkedHashMap = new LinkedHashMap<cj, Integer>(list.size());
        LinkedHashMap<cj, Integer> linkedHashMap2 = new LinkedHashMap<cj, Integer>(list2.size());
        LinkedHashMap<cj, Integer> linkedHashMap3 = new LinkedHashMap<cj, Integer>(list3.size());
        ArrayList arrayList = Lists.newArrayList();
        ArrayList arrayList2 = Lists.newArrayList();
        for (n3 = 0; n3 < list.size(); ++n3) {
            linkedHashMap.put(list.get(n3).v(), n3);
        }
        for (n3 = 0; n3 < list2.size(); ++n3) {
            linkedHashMap2.put(list2.get(n3).v(), n3);
        }
        for (n3 = 0; n3 < list3.size(); ++n3) {
            linkedHashMap3.put(list3.get(n3).v(), n3);
        }
        for (cj cj2 : linkedHashMap.keySet()) {
            Integer n4;
            Integer n5 = (Integer)linkedHashMap2.remove(cj2);
            if (n5 != null) {
                arrayList.add(n5);
            }
            if ((n4 = (Integer)linkedHashMap3.remove(cj2)) == null) continue;
            arrayList2.add(n4);
        }
        Collections.sort(arrayList, new cZ());
        Collections.sort(arrayList2, new da());
        for (n2 = arrayList.size() - 1; n2 > -1; --n2) {
            list2.remove((Integer)arrayList.get(n2));
        }
        for (n2 = arrayList2.size() - 1; n2 > -1; --n2) {
            list3.remove((Integer)arrayList2.get(n2));
        }
        list.clear();
    }
}

