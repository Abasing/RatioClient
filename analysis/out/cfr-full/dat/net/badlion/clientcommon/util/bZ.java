/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class bZ {
    public static final Pattern cJb = Pattern.compile("(?<=[^\\w\\.\u00a7]|^)(?<color>(?:\u00a7[0-9a-fmnor])*)(?<numeral>[IVXLCDM]+)(?<secondColor>(?:\u00a7[0-9a-fmnor])*)(?=[^\\w\\.\u00a7]|$)");
    private static final Map<a, a> cJc = new EnumMap<a, a>(a.class);
    private static final Map<Character, Integer> cJd = new LinkedHashMap<Character, Integer>();

    public static int mE(String string) {
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (i2 + 1 == string.length() || cJd.get(Character.valueOf(string.charAt(i2))) >= cJd.get(Character.valueOf(string.charAt(i2 + 1)))) {
                n2 += cJd.get(Character.valueOf(string.charAt(i2))).intValue();
                continue;
            }
            n2 -= cJd.get(Character.valueOf(string.charAt(i2))).intValue();
        }
        return n2;
    }

    public static String parseString(String string) {
        Matcher matcher = cJb.matcher(string);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String[] stringArray = new String[]{"", ""};
            int n2 = matcher.groupCount();
            if (n2 >= 2) {
                stringArray[0] = matcher.group("color");
                if (n2 == 3) {
                    stringArray[1] = matcher.group("secondColor");
                }
            }
            String string2 = matcher.group("numeral");
            int n3 = bZ.mF(string2);
            matcher.appendReplacement(stringBuffer, stringArray[0] + (n3 == -1 ? string2 : String.valueOf(n3)) + stringArray[1]);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static int mF(String string) {
        if (string.isEmpty()) {
            return -1;
        }
        String[] stringArray = string.split("");
        a a2 = null;
        int n2 = 0;
        int n3 = 0;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string2 = stringArray[i2];
            a a3 = a.forNumeral(string2);
            if (a3 == null) {
                return -1;
            }
            if (a3 == a2) {
                if (++n3 >= 3) {
                    return -1;
                }
            } else {
                n3 = 0;
            }
            if (i2 < stringArray.length - 1) {
                a a4 = a.forNumeral(stringArray[i2 + 1]);
                if (a4 == null) {
                    return -1;
                }
                if (a4.value > a3.value) {
                    if (a3 == a.V || a3 == a.L || a3 == a.D) {
                        return -1;
                    }
                    if (a4.value / a3.value > 10) {
                        return -1;
                    }
                    n2 -= a3.value;
                    a2 = a3;
                    continue;
                }
            }
            n2 += a3.value;
            a2 = a3;
        }
        return n2;
    }

    public static String iD(int n2) {
        if (n2 == 0) {
            return "0";
        }
        a[] aArray = a.values();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = aArray.length - 1; i2 > -1; --i2) {
            int n3;
            a a2 = aArray[i2];
            int n4 = n2 / a2.value;
            for (int i3 = 0; i3 < n4; ++i3) {
                stringBuilder.append(a2.literal);
                n2 -= a2.value;
            }
            a a3 = cJc.get((Object)a2);
            if (a3 == null || n2 < (n3 = a2.value - a3.value)) continue;
            stringBuilder.append(a3.literal).append(a2.literal);
            n2 -= n3;
        }
        return stringBuilder.toString();
    }

    static {
        cJd.put(Character.valueOf('I'), 1);
        cJd.put(Character.valueOf('V'), 5);
        cJd.put(Character.valueOf('X'), 10);
        cJd.put(Character.valueOf('L'), 50);
        cJd.put(Character.valueOf('C'), 100);
        cJd.put(Character.valueOf('D'), 500);
        cJd.put(Character.valueOf('M'), 1000);
        cJc.put(a.M, a.C);
        cJc.put(a.D, a.C);
        cJc.put(a.C, a.X);
        cJc.put(a.L, a.X);
        cJc.put(a.X, a.I);
        cJc.put(a.V, a.I);
    }

    public static enum a {
        I("I", 1),
        V("V", 5),
        X("X", 10),
        L("L", 50),
        C("C", 100),
        D("D", 500),
        M("M", 1000);

        public final String literal;
        public final int value;

        public static a forNumeral(String string) {
            return Arrays.stream(a.values()).filter(a2 -> a2.literal.equals(string)).findFirst().orElse(null);
        }

        public static Optional<Integer> getValueForNumeral(String string) {
            a a2 = a.forNumeral(string);
            return a2 == null ? Optional.empty() : Optional.of(a2.value);
        }

        private a(String string2, int n3) {
            this.literal = string2;
            this.value = n3;
        }
    }
}

