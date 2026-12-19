/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;

public class nx {
    private static final Pattern a = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");

    public static String a(int n2) {
        cfr_renamed_1 = n2 / 20;
        cfr_renamed_1 = cfr_renamed_1 / 60;
        if ((cfr_renamed_1 %= 60) < 10) {
            return cfr_renamed_1 + ":0" + cfr_renamed_1;
        }
        return cfr_renamed_1 + ":" + cfr_renamed_1;
    }

    public static String a(String string) {
        return a.matcher(string).replaceAll("");
    }

    public static boolean b(String string) {
        return StringUtils.isEmpty((CharSequence)string);
    }
}

