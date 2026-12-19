/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
import org.apache.commons.lang3.StringUtils;

public class bov
extends jy {
    private final String c;

    protected bov(int n2, String ... stringArray) {
        super(0, stringArray[0], stringArray[1]);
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
        int cfr_renamed_0 = string.indexOf(35);
        String cfr_renamed_2 = string;
        if (cfr_renamed_0 >= 0) {
            stringArray[2] = string.substring(cfr_renamed_0 + 1, string.length());
            if (cfr_renamed_0 > 1) {
                cfr_renamed_2 = string.substring(0, cfr_renamed_0);
            }
        }
        System.arraycopy(jy.a(cfr_renamed_2), 0, stringArray, 0, 2);
        return stringArray;
    }

    public String c() {
        return this.c;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof bov && super.equals(object)) {
            bov bov2 = (bov)object;
            return this.c.equals(bov2.c);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + this.c.hashCode();
    }

    @Override
    public String toString() {
        return super.toString() + '#' + this.c;
    }
}

