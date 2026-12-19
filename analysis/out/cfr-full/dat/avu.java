/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public class avu {
    public static String a(String string, boolean bl2) {
        return !bl2 && !ave.A().t.n ? a.a((String)string) : string;
    }

    public static List<eu> a(eu eu2, int n2, avn avn2, boolean bl2, boolean bl3) {
        int n3 = 0;
        fa fa2 = new fa("");
        fa2.setDate(eu2.getDate());
        ArrayList arrayList = Lists.newArrayList();
        ArrayList arrayList2 = Lists.newArrayList((Iterable)eu2);
        for (int i2 = 0; i2 < arrayList2.size(); ++i2) {
            String string;
            String string2;
            eu eu3 = (eu)arrayList2.get(i2);
            String string3 = eu3.e();
            boolean bl4 = false;
            if (string3.contains("\n")) {
                int n4 = string3.indexOf(10);
                string2 = string3.substring(n4 + 1);
                string3 = string3.substring(0, n4 + 1);
                fa fa3 = new fa(string2);
                fa3.a(eu3.b().m());
                fa3.setDate(eu2.getDate());
                arrayList2.add(i2 + 1, fa3);
                bl4 = true;
            }
            string2 = (string = avu.a(eu3.b().k() + string3, bl3)).endsWith("\n") ? string.substring(0, string.length() - 1) : string;
            int n5 = avn2.a(string2);
            fa fa4 = new fa(string2);
            fa4.a(eu3.b().m());
            fa4.setDate(eu2.getDate());
            if (n3 + n5 > n2) {
                String string4;
                String string5 = avn2.a(string, n2 - n3, false);
                String string6 = string4 = string5.length() < string.length() ? string.substring(string5.length()) : null;
                if (string4 != null && string4.length() > 0) {
                    int n6 = string5.lastIndexOf(" ");
                    if (n6 >= 0 && avn2.a(string.substring(0, n6)) > 0) {
                        string5 = string.substring(0, n6);
                        if (bl2) {
                            ++n6;
                        }
                        string4 = string.substring(n6);
                    } else if (n3 > 0 && !string.contains(" ")) {
                        string5 = "";
                        string4 = string;
                    }
                    fa fa5 = new fa(string4);
                    fa5.a(eu3.b().m());
                    fa5.setDate(eu3.getDate());
                    arrayList2.add(i2 + 1, fa5);
                }
                n5 = avn2.a(string5);
                fa4 = new fa(string5);
                fa4.a(eu3.b().m());
                fa4.setDate(eu2.getDate());
                bl4 = true;
            }
            if (n3 + n5 <= n2) {
                n3 += n5;
                fa2.a((eu)((Object)fa4));
            } else {
                bl4 = true;
            }
            if (!bl4) continue;
            arrayList.add(fa2);
            n3 = 0;
            fa2 = new fa("");
            fa2.setDate(eu2.getDate());
        }
        arrayList.add(fa2);
        return arrayList;
    }
}

