/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import net.badlion.a.anA;
import net.badlion.a.any;

public class anx {
    public static <Point extends anA<Point>> any<Point> a(Point Point2, Point Point3, double d2) {
        if (Point2.a(Point3) > d2) {
            return any.aPU();
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        PriorityQueue<anA> priorityQueue = new PriorityQueue<anA>(Comparator.comparingDouble(anA3 -> Point3.a(anA3) + (Double)hashMap2.get(anA3)));
        hashMap2.put(Point2, 0.0);
        hashMap.put(Point2, null);
        priorityQueue.add(Point2);
        while (!priorityQueue.isEmpty()) {
            anA anA2 = priorityQueue.poll();
            if (anA2.equals(Point3)) {
                return anx.a(anA2, hashMap);
            }
            double d3 = (Double)hashMap2.get(anA2);
            if (d3 + anA2.a(Point3) > d2) {
                return any.aPU();
            }
            anA2.aPY().forEach(anA3 -> {
                if (hashMap.containsKey(anA3)) {
                    return;
                }
                hashMap.put((anA)anA3, anA2);
                hashMap2.put((anA)anA3, d3 + anA2.a(anA3));
                priorityQueue.add((anA)anA3);
            });
        }
        return any.aPU();
    }

    private static <Point extends anA<Point>> any<Point> a(Point object, Map<Point, Point> map) {
        ArrayList<Point> arrayList = new ArrayList<Point>();
        while (object != null) {
            arrayList.add((Point)object);
            object = (anA)map.get(object);
        }
        return any.am(Lists.reverse(arrayList));
    }
}

