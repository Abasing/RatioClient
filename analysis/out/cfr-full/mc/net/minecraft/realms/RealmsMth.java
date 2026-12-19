/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.realms;

import java.util.Random;
import org.apache.commons.lang3.StringUtils;

public class RealmsMth {
    public static float sin(float f2) {
        return ns.a(f2);
    }

    public static double nextDouble(Random random, double d2, double d3) {
        return ns.a(random, d2, d3);
    }

    public static int ceil(float f2) {
        return ns.f(f2);
    }

    public static int floor(double d2) {
        return ns.c(d2);
    }

    public static int intFloorDiv(int n2, int n3) {
        return ns.a(n2, n3);
    }

    public static float abs(float f2) {
        return ns.e(f2);
    }

    public static int clamp(int n2, int n3, int n4) {
        return ns.a(n2, n3, n4);
    }

    public static double clampedLerp(double d2, double d3, double d4) {
        return ns.b(d2, d3, d4);
    }

    public static int ceil(double d2) {
        return ns.f(d2);
    }

    public static boolean isEmpty(String string) {
        return StringUtils.isEmpty((CharSequence)string);
    }

    public static long lfloor(double d2) {
        return ns.d(d2);
    }

    public static float sqrt(double d2) {
        return ns.a(d2);
    }

    public static double clamp(double d2, double d3, double d4) {
        return ns.a(d2, d3, d4);
    }

    public static int getInt(String string, int n2) {
        return ns.a(string, n2);
    }

    public static double getDouble(String string, double d2) {
        return ns.a(string, d2);
    }

    public static int log2(int n2) {
        return ns.c(n2);
    }

    public static int absFloor(double d2) {
        return ns.e(d2);
    }

    public static int smallestEncompassingPowerOfTwo(int n2) {
        return ns.b(n2);
    }

    public static float sqrt(float f2) {
        return ns.c(f2);
    }

    public static float cos(float f2) {
        return ns.b(f2);
    }

    public static int getInt(String string, int n2, int n3) {
        return ns.a(string, n2, n3);
    }

    public static int fastFloor(double d2) {
        return ns.b(d2);
    }

    public static double absMax(double d2, double d3) {
        return ns.a(d2, d3);
    }

    public static float nextFloat(Random random, float f2, float f3) {
        return ns.a(random, f2, f3);
    }

    public static double wrapDegrees(double d2) {
        return ns.g(d2);
    }

    public static float wrapDegrees(float f2) {
        return ns.g(f2);
    }

    public static float clamp(float f2, float f3, float f4) {
        return ns.a(f2, f3, f4);
    }

    public static double getDouble(String string, double d2, double d3) {
        return ns.a(string, d2, d3);
    }

    public static int roundUp(int n2, int n3) {
        return ns.c(n2, n3);
    }

    public static double average(long[] lArray) {
        return ns.a(lArray);
    }

    public static int floor(float f2) {
        return ns.d(f2);
    }

    public static int abs(int n2) {
        return ns.a(n2);
    }

    public static int nextInt(Random random, int n2, int n3) {
        return ns.a(random, n2, n3);
    }
}

