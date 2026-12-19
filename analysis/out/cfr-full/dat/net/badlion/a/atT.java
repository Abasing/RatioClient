/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.badlion.a.VH;
import net.badlion.a.atV;
import net.badlion.a.db;

public abstract class atT {
    protected List<b> cfH = Arrays.asList(new b(atT.kF("c")), new b(atT.kF("9")));
    protected String state = "NONE";
    protected String cfI = "UNKNOWN";
    protected atV.b cfJ = null;
    protected boolean cfK = false;
    protected long cfL = -1L;
    protected String cfM;
    protected long cfN = -1L;
    protected long cfO;
    protected static final String cfP = "GoMod";
    public static String c = "\u00a7";

    public abstract void c(String var1, boolean var2);

    public abstract void b(String var1, Object var2);

    public static String kF(String string) {
        return c + string;
    }

    public static String j(String string, String string2, String string3) {
        if (string2 == null) {
            return "";
        }
        if (string3 == null) {
            return string + string2;
        }
        return string + string2 + " " + atT.kF("7") + "[" + atT.kF("e") + string3 + atT.kF("7") + "]";
    }

    public static String k(String string, String string2, String string3) {
        if (string2 == null) {
            return "";
        }
        if (string3 == null) {
            return string + string2;
        }
        return atT.kF("7") + "[" + atT.kF("e") + string3 + atT.kF("7") + "] " + string + string2;
    }

    public b kG(String string) {
        if (string.equals("RED")) {
            return this.cfH.get(0);
        }
        return this.cfH.get(1);
    }

    public a D(UUID uUID) {
        for (b b2 : this.cfH) {
            if (b2.ang() == null) continue;
            for (a a2 : b2.ang()) {
                if (a2 == null || a2.aLx() == null || !a2.aLx().equals(uUID)) continue;
                return a2;
            }
        }
        return null;
    }

    public void kH(String string) {
        this.cfM = string;
    }

    public void bha() {
        this.cfL = System.currentTimeMillis();
    }

    public void hc(int n2) {
        this.cfO = -((long)(n2 * 1000) - System.currentTimeMillis());
    }

    public static String kI(String string) {
        return string.replaceAll(c + "[a-z0-9]", "");
    }

    public static int I(int n2, int n3, int n4, int n5) {
        return (n5 & 0xFF) << 24 | (n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | n4 & 0xFF;
    }

    public static String hd(int n2) {
        return String.format(Locale.ROOT, "%02d:%02d", n2 / 60, n2 % 60);
    }

    public int bhb() {
        int n2;
        boolean bl2;
        int n3 = (int)(System.currentTimeMillis() - this.cfO) / 1000;
        n3 = n3 < 0 ? 0 : n3;
        boolean bl3 = bl2 = n3 >= 3600;
        if (bl2) {
            this.kG("RED").gx(false);
            this.kG("BLUE").gx(false);
        }
        if ((n2 = 300 + (3600 - n3)) < 0) {
            n2 = n3 - 3900;
        }
        return bl2 ? n2 : n3;
    }

    public String bhc() {
        return "https://static.gommehd.io/clanwar-map-bac_%s.png";
    }

    public long bhd() {
        return this.cfL;
    }

    public String bhe() {
        return this.cfM;
    }

    protected static class f {
        public static long cge = 4000L;
        private static long cgf = 5000L;
        private static long cgg;
        private static c cgh;
        private a cgi;
        private long cgj = -1L;
        private c cgk = net.badlion.a.atT$c.NONE;

        public f(a a2) {
            this.cgi = a2;
        }

        public c bhs() {
            if (this.cgj + cgf < System.currentTimeMillis()) {
                this.cgk = net.badlion.a.atT$c.NONE;
            }
            if (this.cgk != net.badlion.a.atT$c.values()[net.badlion.a.atT$c.values().length - 1]) {
                this.cgk = net.badlion.a.atT$c.values()[this.cgk.ordinal() + 1];
            }
            if (this.cgk != net.badlion.a.atT$c.NONE && this.cgk != net.badlion.a.atT$c.KILL && this.cgi.aLx().equals(db.minecraft.lT().getPlayerUUID())) {
                this.a(this.cgk);
            }
            this.cgj = System.currentTimeMillis();
            return this.cgk;
        }

        private void a(c c2) {
            cgg = System.currentTimeMillis();
            cgh = c2;
        }

        public static boolean bht() {
            return cgh != null && cgg + cge > System.currentTimeMillis();
        }

        public static int bhu() {
            return (int)(cgg + cge - System.currentTimeMillis());
        }

        public static c bhv() {
            return cgh;
        }
    }

    protected static class b {
        private String name;
        private String tag;
        private boolean cfV = true;
        private String cfW;
        private List<a> players = new ArrayList<a>();

        public b(String string) {
            this.cfW = string;
        }

        public void Y(String string, String string2) {
            this.name = string;
            this.tag = string2;
        }

        public String getName() {
            return this.name;
        }

        public String getTag() {
            return this.tag;
        }

        public List<a> ang() {
            return this.players;
        }

        public void aC(List<a> list) {
            this.players = list;
        }

        public void gx(boolean bl2) {
            this.cfV = bl2;
        }

        public boolean bhk() {
            return this.cfV;
        }

        public String bhl() {
            return this.cfW;
        }

        public String getDisplayName() {
            return this.name == null || this.tag == null ? "" : atT.j(this.cfW, this.name, this.tag);
        }
    }

    public static class a {
        private f cfQ = new f(this);
        private VH bvL;
        private String name;
        private UUID uuid;
        private b cfR;
        private boolean cfS = true;
        private String cfT;
        private String cfU;

        public a(b b2, String string, UUID uUID) {
            this.cfR = b2;
            this.name = string;
            this.uuid = uUID;
        }

        public void Y(String string, String string2) {
            this.cfT = string;
            this.cfU = string2;
        }

        public boolean isAlive() {
            return this.cfS;
        }

        public void gw(boolean bl2) {
            this.cfS = bl2;
        }

        public VH bhf() {
            if (this.bvL == null && this.uuid != null) {
                this.bvL = db.minecraft.UY().o(this.uuid);
            }
            return this.bvL;
        }

        public void kJ(String string) {
            this.cfU = string;
        }

        public b bhg() {
            return this.cfR;
        }

        public String bhh() {
            return this.cfT;
        }

        public String bhi() {
            return this.cfU;
        }

        public String getName() {
            return this.name;
        }

        public UUID aLx() {
            return this.uuid;
        }

        public f bhj() {
            return this.cfQ;
        }

        public String e(boolean bl2, boolean bl3, boolean bl4) {
            String string;
            String string2 = string = bl3 ? atT.kF("7") : this.cfR.bhl();
            return bl2 ? (bl4 ? atT.k(string, this.name, this.cfU) : atT.j(string, this.name, this.cfU)) : string + this.name;
        }
    }

    protected static enum d {
        BED_DESTROYED,
        PLAYER_KILLED;

    }

    protected static enum c {
        NONE(255, 255, 255),
        KILL(255, 255, 255),
        DOUBLEKILL(255, 255, 0),
        TRIPLEKILL(255, 85, 85),
        QUADRAKILL(255, 85, 255),
        GOMMEMODE(85, 255, 85);

        private int red;
        private int green;
        private int blue;

        private c(int n3, int n4, int n5) {
            this.red = n3;
            this.green = n4;
            this.blue = n5;
        }

        public int getRed() {
            return this.red;
        }

        public int getGreen() {
            return this.green;
        }

        public int getBlue() {
            return this.blue;
        }
    }

    protected static class e {
        private static final List<e> cfX = new ArrayList<e>();
        private d cfY;
        private a cfZ;
        private String cga;
        private a cgb;
        private b cgc;
        private long cgd;

        public e(d d2, a a2, a a3, String string) {
            this.cfY = d2;
            this.cfZ = a2;
            this.cga = string;
            this.cgd = System.currentTimeMillis();
            this.cgb = a3;
        }

        public e(d d2, a a2, b b2, String string) {
            this.cfY = d2;
            this.cfZ = a2;
            this.cga = string;
            this.cgd = System.currentTimeMillis();
            this.cgc = b2;
        }

        public d bhm() {
            return this.cfY;
        }

        public a bhn() {
            return this.cfZ;
        }

        public a bho() {
            return this.cgb;
        }

        public b bhp() {
            return this.cgc;
        }

        public String bhq() {
            return this.cga;
        }

        public long getCreated() {
            return this.cgd;
        }

        public static List<e> bhr() {
            return cfX;
        }

        public static void a(e e2) {
            if (cfX.size() > 3) {
                cfX.remove(0);
            }
            cfX.add(e2);
        }
    }
}

