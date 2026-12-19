/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.Validate
 */
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;

public class jy {
    protected final String a;
    protected final String b;

    protected jy(int n2, String ... stringArray) {
        this.a = StringUtils.isEmpty((CharSequence)stringArray[0]) ? "minecraft" : stringArray[0].toLowerCase();
        this.b = stringArray[1];
        Validate.notNull((Object)this.b);
    }

    public jy(String string) {
        this(0, jy.a(string));
    }

    public jy(String string, String string2) {
        this(0, string, string2);
    }

    protected static String[] a(String string) {
        String[] stringArray = new String[]{null, string};
        int cfr_renamed_0 = string.indexOf(58);
        if (cfr_renamed_0 >= 0) {
            stringArray[1] = string.substring(cfr_renamed_0 + 1, string.length());
            if (cfr_renamed_0 > 1) {
                stringArray[0] = string.substring(0, cfr_renamed_0);
            }
        }
        return stringArray;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return this.a + ':' + this.b;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof jy) {
            jy jy2 = (jy)object;
            return this.a.equals(jy2.a) && this.b.equals(jy2.b);
        }
        return false;
    }

    public int hashCode() {
        return 31 * this.a.hashCode() + this.b.hashCode();
    }
}

