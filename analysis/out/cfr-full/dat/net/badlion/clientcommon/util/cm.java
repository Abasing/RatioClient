/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.WY;

public class cm {
    private static final Pattern cJl = Pattern.compile("(?im)&([0-9A-FK-OR])");
    private static final Pattern cJm = Pattern.compile("\\{}");

    public static String q(String string, Object ... objectArray) {
        return cm.b(string, true, objectArray);
    }

    public static String b(String string, boolean bl2, Object ... objectArray) {
        if (bl2) {
            string = cm.format(string);
        }
        if (objectArray == null) {
            return string;
        }
        for (Object object : objectArray) {
            if (object == null) continue;
            String string2 = Matcher.quoteReplacement(cm.format(object.toString()));
            string = cJm.matcher(string).replaceFirst(string2);
        }
        return string;
    }

    public static String format(String string) {
        return string.contains("&") ? cJl.matcher(string).replaceAll("\u00a7$1") : string;
    }

    public static int a(CharSequence charSequence, List<String> list, boolean bl2) {
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string = list.get(i2);
            if (!bl2) {
                string = WY.getTextWithoutFormattingCodes(string);
            }
            if (!string.startsWith(charSequence.toString())) continue;
            return i2;
        }
        return -1;
    }

    public static String O(double d2) {
        long l2 = Math.round(d2 * 100.0);
        long l3 = l2 % 100L;
        if (l3 == 0L) {
            return l2 / 100L + ".00";
        }
        if (l3 % 10L == 0L) {
            return l2 / 100L + "." + l3 / 10L;
        }
        if (l3 < 10L) {
            return l2 / 100L + ".0" + l3;
        }
        return l2 / 100L + "." + l3;
    }

    public static String format(double d2) {
        boolean bl2 = d2 < 0.0;
        long l2 = Math.round((d2 = Math.abs(d2)) * 100.0);
        long l3 = l2 % 100L;
        if (l3 == 0L) {
            return (bl2 ? "-" : "") + l2 / 100L;
        }
        if (l3 % 10L == 0L) {
            return (bl2 ? "-" : "") + l2 / 100L + "." + l3 / 10L;
        }
        if (l3 < 10L) {
            return (bl2 ? "-" : "") + l2 / 100L + ".0" + l3;
        }
        return (bl2 ? "-" : "") + l2 / 100L + "." + l3;
    }

    public static String a(String string, char c2) {
        while (string.charAt(0) == c2) {
            string = string.substring(1);
        }
        while (string.charAt(string.length() - 1) == c2) {
            string = string.substring(0, string.length() - 1);
        }
        return string;
    }

    public static String mH(String string) {
        int n2;
        if (!(string.startsWith("{") && string.endsWith("}") || string.startsWith("[{") && string.endsWith("}]"))) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "\"text\":\"";
        block0: while ((n2 = string.indexOf(string2)) != -1) {
            string = string.substring(n2 + string2.length());
            for (int i2 = 0; i2 < string.length(); ++i2) {
                char c2 = string.charAt(i2);
                if (c2 == '\\' && i2 != string.length() - 1) {
                    char c3;
                    if ((c3 = string.charAt(++i2)) != '\"' && c3 != '\'' && c3 != '\\') {
                        stringBuilder.append(c2);
                    }
                    stringBuilder.append(c3);
                    continue;
                }
                if (c2 == '\"') continue block0;
                stringBuilder.append(c2);
            }
        }
        return stringBuilder.toString();
    }

    public static String toTitleCase(String string) {
        String[] stringArray = string.split(" ");
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : stringArray) {
            stringBuilder.append(Character.toUpperCase(string2.charAt(0))).append(string2.substring(1)).append(" ");
        }
        return stringBuilder.toString().trim();
    }
}

