/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.regex.Pattern;

public class br {
    private static final int MAX_NAME_LENGTH = 255;
    private static final char[] cHg = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '\"', ':'};
    private static final Pattern cHh = Pattern.compile(".*\\.|(?:COM|CLOCK\\$|CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(?:\\..*)?", 2);

    public static String mA(String string) {
        for (char c2 : cHg) {
            string = string.replace(c2, '_');
        }
        if (cHh.matcher(string = string.replaceAll("[./\"]", "_")).matches()) {
            string = "_" + string + "_";
        }
        if (string.length() > 255) {
            string = string.substring(0, 255);
        }
        return string;
    }
}

