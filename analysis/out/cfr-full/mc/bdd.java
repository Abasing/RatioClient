/*
 * Decompiled with CFR 0.152.
 */
import java.net.IDN;
import java.util.Hashtable;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;

public class bdd {
    private final String a;
    private final int b;

    private bdd(String string, int n2) {
        this.a = string;
        this.b = n2;
    }

    public String a() {
        return IDN.toASCII(this.a);
    }

    public int b() {
        return this.b;
    }

    public static bdd a(String string) {
        String string2;
        Object cfr_renamed_0;
        if (string == null) {
            return null;
        }
        String[] cfr_renamed_2 = string.split(":");
        if (string.startsWith("[") && (cfr_renamed_1 = string.indexOf("]")) > 0) {
            String string3 = string.substring(1, cfr_renamed_1);
            cfr_renamed_0 = string.substring(cfr_renamed_1 + 1).trim();
            if (cfr_renamed_0.startsWith(":") && cfr_renamed_0.length() > 0) {
                cfr_renamed_0 = cfr_renamed_0.substring(1);
                cfr_renamed_2 = new String[]{string3, cfr_renamed_0};
            } else {
                cfr_renamed_2 = new String[]{string3};
            }
        }
        if (cfr_renamed_2.length > 2) {
            cfr_renamed_2 = new String[]{string};
        }
        string2 = cfr_renamed_2[0];
        int n2 = n3 = cfr_renamed_2.length > 1 ? bdd.a(cfr_renamed_2[1], 25565) : 25565;
        if (n3 == 25565) {
            cfr_renamed_0 = bdd.b(string2);
            string2 = cfr_renamed_0[0];
            int n3 = bdd.a(cfr_renamed_0[1], 25565);
        }
        return new bdd(string2, n3);
    }

    private static String[] b(String string) {
        try {
            cfr_renamed_1 = "com.sun.jndi.dns.DnsContextFactory";
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            Hashtable<String, String> hashtable = new Hashtable<String, String>();
            hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
            hashtable.put("java.naming.provider.url", "dns:");
            hashtable.put("com.sun.jndi.dns.timeout.retries", "1");
            InitialDirContext cfr_renamed_0 = new InitialDirContext(hashtable);
            Attributes cfr_renamed_2 = cfr_renamed_0.getAttributes("_minecraft._tcp." + string, new String[]{"SRV"});
            String[] cfr_renamed_4 = cfr_renamed_2.get("srv").get().toString().split(" ", 4);
            return new String[]{cfr_renamed_4[3], cfr_renamed_4[2]};
        }
        catch (Throwable throwable) {
            return new String[]{string, Integer.toString(25565)};
        }
    }

    private static int a(String string, int n2) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n2;
        }
    }
}

