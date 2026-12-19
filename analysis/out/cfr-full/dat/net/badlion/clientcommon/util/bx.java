/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public final class bx {
    private static final boolean cHj = true;

    private bx() {
    }

    public static int parseInt(String string, int n2, int n3) {
        if (n2 > n3) {
            throw new StringIndexOutOfBoundsException();
        }
        int n4 = 0;
        boolean bl2 = false;
        if (n3 != n2) {
            int n5 = n2;
            int n6 = -2147483647;
            char c2 = string.charAt(n2);
            if (c2 < '0') {
                if (c2 == '-') {
                    bl2 = true;
                    n6 = Integer.MIN_VALUE;
                } else if (c2 != '+') {
                    bx.j(string, n2, n3);
                } else if (n3 == 1) {
                    bx.j(string, n2, n3);
                }
                ++n5;
            }
            int n7 = n6 / 10;
            while (n5 < n3) {
                int n8;
                if ((n8 = string.charAt(n5++) - 48) < 0 || n4 < n7 || (n4 *= 10) < n6 + n8) {
                    bx.j(string, n2, n3);
                }
                n4 -= n8;
            }
        } else {
            bx.j(string, n2, n3);
        }
        return bl2 ? n4 : -n4;
    }

    public static float i(String string, int n2, int n3) {
        return Float.parseFloat(string.substring(n2, n3));
    }

    private static float h(float f2, boolean bl2) {
        return bl2 ? -f2 : f2;
    }

    private static double iy(int n2) {
        switch (n2) {
            case 1: {
                return 10.0;
            }
            case 2: {
                return 100.0;
            }
            case 3: {
                return 1000.0;
            }
            case 4: {
                return 10000.0;
            }
            case 5: {
                return 100000.0;
            }
            case 6: {
                return 1.0E7;
            }
            case 7: {
                return 1.0E8;
            }
            case 8: {
                return 1.0E9;
            }
            case 9: {
                return 1.0E10;
            }
            case 10: {
                return 1.0E11;
            }
        }
        return Math.pow(10.0, n2);
    }

    private static void j(String string, int n2, int n3) {
        throw new NumberFormatException(string.substring(n2, n3));
    }
}

