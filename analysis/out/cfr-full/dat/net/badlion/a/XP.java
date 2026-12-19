/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.net.IDN;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.naming.directory.Attributes;
import javax.naming.directory.InitialDirContext;
import net.badlion.a.XQ;
import net.badlion.a.aBK;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class XP {
    private static final Logger LOGGER = LogManager.getLogger(XP.class);

    public static b eP(String string) {
        int n2;
        Object object;
        int n3;
        if (string == null) {
            return null;
        }
        String[] stringArray = string.split(":");
        if (string.startsWith("[") && (n3 = string.indexOf("]")) > 0) {
            String string2 = string.substring(1, n3);
            object = string.substring(n3 + 1).trim();
            if (object.startsWith(":")) {
                object = object.substring(1);
                stringArray = new String[]{string2, object};
            } else {
                stringArray = new String[]{string2};
            }
        }
        if (stringArray.length > 2) {
            stringArray = new String[]{string};
        }
        String string3 = stringArray[0];
        int n4 = n2 = stringArray.length > 1 ? XP.s(stringArray[1], 25565) : 25565;
        if (n2 == 25565) {
            object = XP.eR(string3);
            string3 = object[0];
            n2 = XP.s(object[1], 25565);
        }
        return new b(string3, n2, null);
    }

    public static a eQ(String string) {
        return new a(false, false, null, null);
    }

    public static int b(String string, List<aBK> list) {
        if (string == null) {
            return -1;
        }
        string = string.toUpperCase(Locale.ROOT);
        for (aBK aBK2 : list) {
            if (!Objects.equals(string, aBK2.getServerName())) continue;
            return aBK2.vg();
        }
        return -1;
    }

    private static String[] eR(String string) {
        try {
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            Hashtable<String, String> hashtable = new Hashtable<String, String>();
            hashtable.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
            hashtable.put("java.naming.provider.url", "dns:");
            hashtable.put("com.sun.jndi.dns.timeout.retries", "1");
            InitialDirContext initialDirContext = new InitialDirContext(hashtable);
            Attributes attributes = initialDirContext.getAttributes("_minecraft._tcp." + string, new String[]{"SRV"});
            String[] stringArray = attributes.get("srv").get().toString().split(" ", 4);
            return new String[]{stringArray[3], stringArray[2]};
        }
        catch (Throwable throwable) {
            return new String[]{string, Integer.toString(25565)};
        }
    }

    private static int s(String string, int n2) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n2;
        }
    }

    public static class a {
        private final boolean enabled;
        private final boolean aPN;
        private final String serverName;

        private a(boolean bl2, boolean bl3, String string) {
            this.enabled = bl2;
            this.aPN = bl3;
            this.serverName = string;
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public boolean akj() {
            return this.aPN;
        }

        public String getServerName() {
            return this.serverName;
        }

        /* synthetic */ a(boolean bl2, boolean bl3, String string, XQ xQ2) {
            this(bl2, bl3, string);
        }
    }

    public static class b {
        private final String aPO;
        private final int aPP;

        private b(String string, int n2) {
            this.aPO = string;
            this.aPP = n2;
        }

        public String getIP() {
            try {
                return IDN.toASCII(this.aPO);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return "";
            }
        }

        public int getPort() {
            return this.aPP;
        }

        /* synthetic */ b(String string, int n2, XQ xQ2) {
            this(string, n2);
        }
    }
}

