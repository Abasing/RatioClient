/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 */
package net.badlion.clientcommon.util;

import com.google.common.annotations.VisibleForTesting;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import net.badlion.clientcommon.util.bw;

public class bv {
    private static final NavigableMap<Long, String> cHi = new bw();

    @VisibleForTesting
    public static String aJ(long l2) {
        if (l2 < 0L) {
            return "-" + bv.aJ(-l2);
        }
        if (l2 >= 10000000000000L) {
            return l2 / 1000000000000L + "T";
        }
        if (l2 >= 1000000000000L) {
            if (l2 % 1000000000000L >= 100000000000L) {
                return l2 / 1000000000000L + "." + l2 % 1000000000000L / 100000000000L + "T";
            }
            return l2 / 1000000000000L + "T";
        }
        if (l2 >= 10000000000L) {
            return l2 / 1000000000L + "B";
        }
        if (l2 >= 1000000000L) {
            if (l2 % 1000000000L >= 100000000L) {
                return l2 / 1000000000L + "." + l2 % 1000000000L / 100000000L + "B";
            }
            return l2 / 1000000000L + "B";
        }
        if (l2 >= 10000000L) {
            return l2 / 1000000L + "M";
        }
        if (l2 >= 1000000L) {
            if (l2 % 1000000L >= 100000L) {
                return l2 / 1000000L + "." + l2 % 1000000L / 100000L + "M";
            }
            return l2 / 1000000L + "M";
        }
        if (l2 >= 10000L) {
            return l2 / 1000L + "k";
        }
        if (l2 >= 1000L) {
            if (l2 % 1000L >= 100L) {
                return l2 / 1000L + "." + l2 % 1000L / 100L + "k";
            }
            return l2 / 1000L + "k";
        }
        return Long.toString(l2);
    }

    @VisibleForTesting
    public static String ax(double d2) {
        if (d2 < 0.0) {
            return "-" + bv.ax(-d2);
        }
        if (d2 < 10.0) {
            return bv.af(d2);
        }
        if (d2 < 100.0) {
            long l2 = (int)(d2 * 10.0);
            if (l2 % 10L == 0L) {
                return Long.toString((long)d2);
            }
            return l2 / 10L + "." + l2 % 10L;
        }
        return bv.aJ((long)d2);
    }

    public static String aK(long l2) {
        if (l2 == Long.MIN_VALUE) {
            return bv.aK(-9223372036854775807L);
        }
        if (l2 < 0L) {
            return "-" + bv.aK(-l2);
        }
        if (l2 < 1000L) {
            return String.valueOf(l2);
        }
        Map.Entry<Long, String> entry = cHi.floorEntry(l2);
        long l3 = entry.getKey();
        String string = entry.getValue();
        double d2 = (double)l2 / (double)l3;
        int n2 = 2 - (int)Math.log10(d2);
        return String.format("%." + n2 + "f", d2) + string;
    }

    public static String aL(long l2) {
        boolean bl2;
        if (l2 == Long.MIN_VALUE) {
            return bv.aL(-9223372036854775807L);
        }
        if (l2 < 0L) {
            return "-" + bv.aL(-l2);
        }
        if (l2 < 1000L) {
            return String.valueOf(l2);
        }
        Map.Entry<Long, String> entry = cHi.floorEntry(l2);
        Long l3 = entry.getKey();
        String string = entry.getValue();
        double d2 = (double)l2 / ((double)l3.longValue() / 10.0);
        boolean bl3 = bl2 = d2 < 100.0 && d2 / 10.0 != d2 / 10.0;
        d2 = bl2 ? (d2 /= 10.0) : (d2 /= 10.0);
        String string2 = String.format("%.2f", d2);
        return string2 + string;
    }

    @VisibleForTesting
    public static String af(double d2) {
        if (d2 < 0.0) {
            return "-" + bv.af(-d2);
        }
        long l2 = (int)(d2 * 100.0);
        if (l2 % 100L == 0L) {
            return Long.toString(l2 / 100L);
        }
        if (l2 % 10L == 0L) {
            return l2 / 100L + "." + l2 / 10L % 10L;
        }
        return l2 / 100L + "." + l2 % 100L;
    }

    public static Optional<Integer> mB(String string) {
        string = string.replace(",", "");
        try {
            return Optional.of(Integer.parseInt(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static Optional<Long> mC(String string) {
        string = string.replace(",", "");
        try {
            return Optional.of(Long.parseLong(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static Optional<Double> mD(String string) {
        string = string.replace(",", "");
        try {
            return Optional.of(Double.parseDouble(string));
        }
        catch (NumberFormatException numberFormatException) {
            return Optional.empty();
        }
    }

    public static String aM(long l2) {
        return String.format("%,d", l2);
    }

    public static String ay(double d2) {
        return String.format("%,f", d2);
    }
}

