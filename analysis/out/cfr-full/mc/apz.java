/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class apz {
    private final List<aqa> a = Lists.newArrayList();
    private final Map<String, Map<String, String>> b = Maps.newHashMap();
    private int c;

    public int a() {
        return this.c;
    }

    public void a(int n2) {
        this.c = n2;
    }

    public Map<String, Map<String, String>> b() {
        return this.b;
    }

    public List<aqa> c() {
        return this.a;
    }

    public void d() {
        int n2 = 0;
        for (aqa aqa2 : this.a) {
            aqa2.b(n2);
            n2 += aqa2.b();
        }
    }

    public String toString() {
        int n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(3);
        stringBuilder.append(";");
        for (n2 = 0; n2 < this.a.size(); ++n2) {
            if (n2 > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(this.a.get(n2).toString());
        }
        stringBuilder.append(";");
        stringBuilder.append(this.c);
        if (!this.b.isEmpty()) {
            stringBuilder.append(";");
            n2 = 0;
            for (Map.Entry<String, Map<String, String>> entry : this.b.entrySet()) {
                if (n2++ > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append(entry.getKey().toLowerCase());
                Map<String, String> map = entry.getValue();
                if (map.isEmpty()) continue;
                stringBuilder.append("(");
                int cfr_renamed_0 = 0;
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    if (cfr_renamed_0++ > 0) {
                        stringBuilder.append(" ");
                    }
                    stringBuilder.append(entry2.getKey());
                    stringBuilder.append("=");
                    stringBuilder.append(entry2.getValue());
                }
                stringBuilder.append(")");
            }
        } else {
            stringBuilder.append(";");
        }
        return stringBuilder.toString();
    }

    private static aqa a(int n2, String string, int n3) {
        Object object;
        String[] cfr_renamed_5 = n2 >= 3 ? string.split("\\*", 2) : string.split("x", 2);
        int cfr_renamed_0 = 1;
        int cfr_renamed_2 = 0;
        if (cfr_renamed_5.length == 2) {
            try {
                cfr_renamed_0 = Integer.parseInt(cfr_renamed_5[0]);
                if (n3 + cfr_renamed_0 >= 256) {
                    cfr_renamed_0 = 256 - n3;
                }
                if (cfr_renamed_0 < 0) {
                    cfr_renamed_0 = 0;
                }
            }
            catch (Throwable throwable) {
                return null;
            }
        }
        afh cfr_renamed_4 = null;
        try {
            object = cfr_renamed_5[cfr_renamed_5.length - 1];
            if (n2 < 3) {
                cfr_renamed_5 = ((String)object).split(":", 2);
                if (cfr_renamed_5.length > 1) {
                    cfr_renamed_2 = Integer.parseInt(cfr_renamed_5[1]);
                }
                cfr_renamed_4 = afh.c(Integer.parseInt(cfr_renamed_5[0]));
            } else {
                cfr_renamed_5 = ((String)object).split(":", 3);
                afh afh2 = cfr_renamed_4 = cfr_renamed_5.length > 1 ? afh.b(cfr_renamed_5[0] + ":" + cfr_renamed_5[1]) : null;
                if (cfr_renamed_4 != null) {
                    cfr_renamed_2 = cfr_renamed_5.length > 2 ? Integer.parseInt(cfr_renamed_5[2]) : 0;
                } else {
                    cfr_renamed_4 = afh.b(cfr_renamed_5[0]);
                    if (cfr_renamed_4 != null) {
                        int n4 = cfr_renamed_2 = cfr_renamed_5.length > 1 ? Integer.parseInt(cfr_renamed_5[1]) : 0;
                    }
                }
                if (cfr_renamed_4 == null) {
                    return null;
                }
            }
            if (cfr_renamed_4 == afi.a) {
                cfr_renamed_2 = 0;
            }
            if (cfr_renamed_2 < 0 || cfr_renamed_2 > 15) {
                cfr_renamed_2 = 0;
            }
        }
        catch (Throwable throwable) {
            return null;
        }
        object = new aqa(n2, cfr_renamed_0, cfr_renamed_4, cfr_renamed_2);
        ((aqa)object).b(n3);
        return object;
    }

    private static List<aqa> a(int n2, String string) {
        if (string == null || string.length() < 1) {
            return null;
        }
        ArrayList arrayList = Lists.newArrayList();
        String[] cfr_renamed_0 = string.split(",");
        int cfr_renamed_2 = 0;
        for (String string2 : cfr_renamed_0) {
            aqa aqa2 = apz.a(n2, string2, cfr_renamed_2);
            if (aqa2 == null) {
                return null;
            }
            arrayList.add(aqa2);
            cfr_renamed_2 += aqa2.b();
        }
        return arrayList;
    }

    public static apz a(String string) {
        if (string == null) {
            return apz.e();
        }
        String[] stringArray = string.split(";", -1);
        int n2 = cfr_renamed_1 = stringArray.length == 1 ? 0 : ns.a(stringArray[0], 0);
        if (cfr_renamed_1 < 0 || cfr_renamed_1 > 3) {
            return apz.e();
        }
        apz cfr_renamed_0 = new apz();
        int cfr_renamed_2 = stringArray.length == 1 ? 0 : 1;
        if ((cfr_renamed_1 = apz.a(cfr_renamed_1, stringArray[cfr_renamed_2++])) == null || cfr_renamed_1.isEmpty()) {
            return apz.e();
        }
        cfr_renamed_0.c().addAll(cfr_renamed_1);
        cfr_renamed_0.d();
        int cfr_renamed_4 = ady.q.az;
        if (cfr_renamed_1 > 0 && stringArray.length > cfr_renamed_2) {
            cfr_renamed_4 = ns.a(stringArray[cfr_renamed_2++], cfr_renamed_4);
        }
        cfr_renamed_0.a(cfr_renamed_4);
        if (cfr_renamed_1 > 0 && stringArray.length > cfr_renamed_2) {
            for (String string2 : cfr_renamed_1 = stringArray[cfr_renamed_2++].toLowerCase().split(",")) {
                String[] stringArray2 = string2.split("\\(", 2);
                HashMap cfr_renamed_5 = Maps.newHashMap();
                if (stringArray2[0].length() <= 0) continue;
                cfr_renamed_0.b().put(stringArray2[0], cfr_renamed_5);
                if (stringArray2.length <= 1 || !stringArray2[1].endsWith(")") || stringArray2[1].length() <= 1) continue;
                cfr_renamed_1 = stringArray2[1].substring(0, stringArray2[1].length() - 1).split(" ");
                for (int i2 = 0; i2 < cfr_renamed_1.length; ++i2) {
                    String[] stringArray3 = cfr_renamed_1[i2].split("=", 2);
                    if (stringArray3.length != 2) continue;
                    cfr_renamed_5.put(stringArray3[0], stringArray3[1]);
                }
            }
        } else {
            cfr_renamed_0.b().put("village", Maps.newHashMap());
        }
        return cfr_renamed_0;
    }

    public static apz e() {
        apz apz2 = new apz();
        apz2.a(ady.q.az);
        apz2.c().add(new aqa(1, afi.h));
        apz2.c().add(new aqa(2, afi.d));
        apz2.c().add(new aqa(1, afi.c));
        apz2.d();
        apz2.b().put("village", Maps.newHashMap());
        return apz2;
    }
}

