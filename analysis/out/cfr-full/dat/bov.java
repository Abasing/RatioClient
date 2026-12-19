/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 *  org.apache.commons.lang3.StringUtils
 */
import org.apache.commons.lang3.StringUtils;

public class bov
extends jy {
    private final String c;
    public boolean xrayVulnerable;

    protected bov(int n2, String ... stringArray) {
        super(0, new String[]{stringArray[0], stringArray[1]});
        this.c = StringUtils.isEmpty((CharSequence)stringArray[2]) ? "normal" : stringArray[2].toLowerCase();
    }

    public bov(String string) {
        this(0, bov.b(string));
    }

    public bov(jy jy2, String string) {
        this(jy2.toString(), string);
    }

    public bov(String string, String string2) {
        this(0, bov.b(string + '#' + (string2 == null ? "normal" : string2)));
    }

    protected static String[] b(String string) {
        String[] stringArray = new String[]{null, string, null};
        int n2 = string.indexOf(35);
        String string2 = string;
        if (n2 >= 0) {
            stringArray[2] = string.substring(n2 + 1, string.length());
            if (n2 > 1) {
                string2 = string.substring(0, n2);
            }
        }
        System.arraycopy(jy.a((String)string2), 0, stringArray, 0, 2);
        return stringArray;
    }

    public String c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof bov && super.equals(object)) {
            bov bov2 = (bov)((Object)object);
            return this.c.equals(bov2.c);
        }
        return false;
    }

    public int hashCode() {
        return 31 * super.hashCode() + this.c.hashCode();
    }

    public String toString() {
        return super.toString() + '#' + this.c;
    }
}

