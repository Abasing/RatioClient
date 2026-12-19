/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public class avu {
    public static String a(String string, boolean bl2) {
        if (bl2 || ave.A().t.n) {
            return string;
        }
        return a.a(string);
    }

    public static List<eu> a(eu eu2, int n2, avn avn2, boolean bl2, boolean bl3) {
        int n3 = 0;
        fa cfr_renamed_0 = new fa("");
        ArrayList cfr_renamed_2 = Lists.newArrayList();
        ArrayList cfr_renamed_4 = Lists.newArrayList((Iterable)eu2);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_4.size(); ++cfr_renamed_1) {
            String cfr_renamed_7;
            eu eu3 = (eu)cfr_renamed_4.get(cfr_renamed_1);
            String cfr_renamed_5 = eu3.e();
            boolean cfr_renamed_6 = false;
            if (cfr_renamed_5.contains("\n")) {
                int n4 = cfr_renamed_5.indexOf(10);
                cfr_renamed_7 = cfr_renamed_5.substring(n4 + 1);
                cfr_renamed_5 = cfr_renamed_5.substring(0, n4 + 1);
                fa cfr_renamed_8 = new fa(cfr_renamed_7);
                cfr_renamed_8.a(eu3.b().m());
                cfr_renamed_4.add(cfr_renamed_1 + 1, cfr_renamed_8);
                cfr_renamed_6 = true;
            }
            cfr_renamed_7 = (cfr_renamed_1 = avu.a(eu3.b().k() + cfr_renamed_5, bl3)).endsWith("\n") ? cfr_renamed_1.substring(0, cfr_renamed_1.length() - 1) : cfr_renamed_1;
            n6 = avn2.a(cfr_renamed_7);
            fa cfr_renamed_10 = new fa(cfr_renamed_7);
            cfr_renamed_10.a(eu3.b().m());
            if (n3 + n6 > n2) {
                String string = avn2.a(cfr_renamed_1, n2 - n3, false);
                String string2 = string3 = string.length() < cfr_renamed_1.length() ? cfr_renamed_1.substring(string.length()) : null;
                if (string3 != null && string3.length() > 0) {
                    String string3;
                    int n5 = string.lastIndexOf(" ");
                    if (n5 >= 0 && avn2.a(cfr_renamed_1.substring(0, n5)) > 0) {
                        string = cfr_renamed_1.substring(0, n5);
                        if (bl2) {
                            ++n5;
                        }
                        string3 = cfr_renamed_1.substring(n5);
                    } else if (n3 > 0 && !cfr_renamed_1.contains(" ")) {
                        string = "";
                        string3 = cfr_renamed_1;
                    }
                    fa cfr_renamed_9 = new fa(string3);
                    cfr_renamed_9.a(eu3.b().m());
                    cfr_renamed_4.add(cfr_renamed_1 + 1, cfr_renamed_9);
                }
                cfr_renamed_1 = string;
                int n6 = avn2.a(cfr_renamed_1);
                cfr_renamed_10 = new fa(cfr_renamed_1);
                cfr_renamed_10.a(eu3.b().m());
                cfr_renamed_6 = true;
            }
            if (n3 + n6 <= n2) {
                n3 += n6;
                cfr_renamed_0.a(cfr_renamed_10);
            } else {
                cfr_renamed_6 = true;
            }
            if (!cfr_renamed_6) continue;
            cfr_renamed_2.add(cfr_renamed_0);
            n3 = 0;
            cfr_renamed_0 = new fa("");
        }
        cfr_renamed_2.add(cfr_renamed_0);
        return cfr_renamed_2;
    }
}

