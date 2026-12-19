/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UX;
import net.badlion.a.WY;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ajZ;
import net.badlion.a.asA;
import net.badlion.a.asC;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class art
extends aiP {
    private static final boolean DEBUG = false;
    private static final Vector3ic bTa = new Vector3i(-112, 72, -11);
    public static final int SIZE = 7;
    private static final aCN bDf = new aCN(-65536);
    private static final aCN bTb = new aCN(-1426128896);
    private static final aCN bTc = new aCN(-1442775296);
    private transient boolean bTd = false;
    private transient d bTe;
    private transient d[] bTf;
    private transient b[] bTg;
    private final transient asC<UI> bTh = new asC(1);
    private transient List<a> bTi;
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    @aiG
    private final transient ajZ.a bTj = new ajZ.a().aHW().hq("[NPC] Carnival Pirateman: Good luck, matey!").a((aka2, matcher) -> {
        this.bTd = true;
        this.bTf = new d[49];
        this.bTi = new ArrayList<a>();
        this.aQZ();
    });
    @aiG
    private final transient ajZ.a bTk = new ajZ.a().aHW().hq("                               Fruit Digging").a((aka2, matcher) -> this.e((fX)null));
    @aiG
    private final transient ajZ.a bTl = new ajZ.a().aHW().b(Pattern.compile("MINES! There are (?<bombCount>\\d+) bombs hidden nearby.")).a((aka2, matcher) -> {
        if (this.bTe == null) {
            return;
        }
        try {
            int n2 = Integer.parseInt(matcher.group("bombCount"));
            this.bTe.gI(n2);
            this.aQZ();
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    });
    @aiG
    private final transient ajZ.a bTm = new ajZ.a().aHW().b(Pattern.compile("TREASURE! There are no fruits nearby!")).a((aka2, matcher) -> {
        if (this.bTe == null) {
            return;
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            for (int i3 = 0; i3 < 3; ++i3) {
                d d2 = this.bA(i2 + this.bTe.x - 1, i3 + this.bTe.z - 1);
                if (d2 == null) continue;
                d2.bTu = a.NOTHING;
            }
        }
    });
    @aiG
    private final transient ajZ.a bTn = new ajZ.a().aHW().b(Pattern.compile("TREASURE! There is an? (?<fruitName>\\w+) nearby.")).a((aka2, matcher) -> {
        if (this.bTe == null) {
            return;
        }
        try {
            a a2 = a.valueOf(matcher.group("fruitName").toUpperCase());
            this.bTe.a(a2);
            this.aQZ();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
    });

    public art() {
        super(aiO.EVENTS_OTHER);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Carnival Fruit Digging (Minesweeper) Helpers", new Object[0]), this.enabled);
    }

    @aiG
    private void e(fX fX2) {
        if (!this.bTd) {
            return;
        }
        this.bTd = false;
        this.bTe = null;
        this.bTf = null;
        this.bTg = null;
        this.bTh.clear();
        this.bTi = null;
    }

    @aiG
    private void d(eV eV2) {
        if (!this.bTd) {
            return;
        }
        if (eV2.kw().WW()) {
            this.bTh.add(eV2.kw());
        }
    }

    /*
     * WARNING - void declaration
     */
    @aiG
    private void e(fT fT2) {
        Object object;
        Object object2;
        Object object3;
        UX object42;
        if (!this.bTd) {
            return;
        }
        if (this.bTe != null && ((object42 = (UX)(object3 = db.minecraft.kA().k(db.minecraft.Vr().T(bTa.x() + this.bTe.x, bTa.y(), bTa.z() + this.bTe.z))).alW().alU().orElse(null)) == UX.SANDSTONE || object42 == UX.SANDSTONE_STAIRS)) {
            this.bTe.aZm();
            this.aQZ();
        }
        for (Pair<Xk, Integer> pair : db.minecraft.getRenderManager().acA()) {
            object2 = db.minecraft.kA().k(pair.getA());
            object = object2.alW().alU().orElse(null);
            if (pair.getB() < 3 || object != UX.SAND) continue;
            this.F(pair.getA()).ifPresent(d2 -> {
                this.bTe = d2;
            });
        }
        for (int i2 = 0; i2 < 7; ++i2) {
            void var3_9;
            boolean bl2 = false;
            while (var3_9 < 7) {
                UX uX2;
                object2 = this.bA(i2, (int)var3_9);
                if (!(((d)object2).isBroken() || (uX2 = (UX)(object = db.minecraft.kA().k(db.minecraft.Vr().T(bTa.x() + ((d)object2).x, bTa.y(), bTa.z() + ((d)object2).z))).alW().alU().orElse(null)) != UX.SANDSTONE && uX2 != UX.SANDSTONE_STAIRS)) {
                    ((d)object2).aZm();
                    this.aQZ();
                }
                ++var3_9;
            }
        }
        for (UI uI2 : this.bTh.bbf()) {
            if (uI2.WY().isEmpty()) continue;
            asA.ah(uI2.WY()).ifPresent(string -> {
                a a2 = a.fromSkinUrl(string);
                if (a2 != null) {
                    this.a(a2, uI2);
                }
            });
        }
    }

    private void a(a a2, UI uI2) {
        if (a2 == a.BOMB) {
            for (int i2 = 0; i2 < 3; ++i2) {
                for (int i3 = 0; i3 < 3; ++i3) {
                    this.F(db.minecraft.Vr().T((int)uI2.lO() + i2 - 2, (int)uI2.lP() - 1, (int)uI2.lQ() + i3 - 2)).ifPresent(d2 -> {
                        if (((d)d2).bTr == c.BOMBS) {
                            ((d)d2).bTs--;
                        }
                    });
                }
            }
            this.aQZ();
            return;
        }
        Xk xk2 = db.minecraft.Vr().T((int)uI2.lO() - 1, (int)uI2.lP() - 1, (int)uI2.lQ() - 1);
        XX xX2 = db.minecraft.kA().k(xk2);
        UX uX2 = xX2.alW().alU().orElse(null);
        if (uX2 == UX.SANDSTONE || uX2 == UX.SANDSTONE_STAIRS) {
            this.bTi.add(a2);
            this.F(xk2).ifPresent(d2 -> {
                for (int i2 = 0; i2 < 3; ++i2) {
                    for (int i3 = 0; i3 < 3; ++i3) {
                        d d3 = this.bA(i2 + ((d)d2).x - 1, i3 + ((d)d2).z - 1);
                        if (d3 == null || d3.bTt != a2) continue;
                        d3.bTt = null;
                        d3.bTr = null;
                    }
                }
            });
        } else if (this.bTe != null) {
            this.F(xk2).ifPresent(d2 -> d2.c(a2, this.bTe));
        }
        this.aQZ();
    }

    private void aQZ() {
        this.bTg = art.a(this.bTf);
    }

    @aiG
    private void d(fY fY2) {
        d d2;
        int n2;
        int n3;
        if (!this.bTd) {
            return;
        }
        for (n3 = 0; n3 < 7; ++n3) {
            for (n2 = 0; n2 < 7; ++n2) {
                d2 = this.bA(n3, n2);
                if (d2.isBroken()) continue;
                int n4 = art.ap(n3, n2);
                aCN aCN2 = null;
                switch (this.bTg[n4]) {
                    case BOMB: {
                        aCN2 = bTb;
                        break;
                    }
                    case SAFE: {
                        aCN2 = bTc;
                    }
                }
                if (d2.bTu == a.NOTHING) {
                    aCN2 = bTb;
                }
                if (aCN2 != null) {
                    ci.a((double)(n3 + bTa.x()) + 0.01, (double)(bTa.y() + 1), (double)(n2 + bTa.z()) + 0.01, 0.98, 0.0, 0.98, aCN2, true, true, fY2.lY());
                }
                if (d2.bTu == null || d2.bTu == a.NOTHING) continue;
                for (d d3 : d2.bTp) {
                    Vector3d vector3d = new Vector3d((double)(d3.x + bTa.x()) + 0.5, (double)bTa.y() + 1.05, (double)(d3.z + bTa.z()) + 0.5);
                    Vector3d vector3d2 = new Vector3d((double)(n3 + bTa.x()) + 0.5, (double)bTa.y() + 1.05, (double)(n2 + bTa.z()) + 0.5);
                    Vector3d vector3d3 = vector3d2.sub((Vector3dc)vector3d, new Vector3d()).normalize(0.3);
                    vector3d2.sub((Vector3dc)vector3d3);
                    ci.a((Vector3dc)vector3d, (Vector3dc)vector3d2, bDf, 2.0f, false, true, fY2.lY());
                }
                ci.a((double)(n3 + bTa.x()) + 0.5, (double)bTa.y() + 1.25, (double)(n2 + bTa.z()) + 0.5, (Object)((Object)WY.GREEN) + d2.bTu.getName() + (Object)((Object)WY.GRAY) + " (" + (Object)((Object)WY.AQUA) + d2.bTu.getPoints(this.bTi) + (Object)((Object)WY.GRAY) + ")", false, true, false, false, 0.75f, fY2.lY());
            }
        }
        for (n3 = 0; n3 < 7; ++n3) {
            for (n2 = 0; n2 < 7; ++n2) {
                d2 = this.bA(n3, n2);
                if (!d2.isBroken() || d2.bTr != c.BEST || d2.bTt == null) continue;
                ci.a((double)(n3 + bTa.x()) + 0.5, (double)bTa.y() + 1.35, (double)(n2 + bTa.z()) + 0.5, (Object)((Object)WY.GRAY) + "Near:", false, true, false, false, 0.6f, fY2.lY());
                ci.a((double)(n3 + bTa.x()) + 0.5, (double)bTa.y() + 1.15, (double)(n2 + bTa.z()) + 0.5, (Object)((Object)WY.GREEN) + d2.bTt.getName() + (Object)((Object)WY.GRAY) + " (" + (Object)((Object)WY.AQUA) + d2.bTt.getPoints(this.bTi) + (Object)((Object)WY.GRAY) + ")", false, true, false, false, 0.75f, fY2.lY());
            }
        }
    }

    @Override
    public boolean isEnabled() {
        return this.enabled.isTrue() && super.isEnabled();
    }

    private Optional<d> F(Xk xk2) {
        if (xk2.getY() != bTa.y()) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.bA(xk2.getX() - bTa.x(), xk2.getZ() - bTa.z()));
    }

    private static d a(int n2, int n3, d[] dArray) {
        int n4 = art.ap(n2, n3);
        if (n4 == -1) {
            return null;
        }
        d d2 = dArray[n4];
        if (d2 == null) {
            dArray[n4] = d2 = new d(n2, n3);
        }
        return d2;
    }

    private d bA(int n2, int n3) {
        return art.a(n2, n3, this.bTf);
    }

    public static b[] a(d[] dArray) {
        boolean bl2;
        b[] bArray = art.b(dArray);
        b[] bArray2 = Arrays.copyOf(bArray, bArray.length);
        art.a(bArray, dArray, "START");
        art.a(bArray, dArray);
        do {
            bl2 = false;
            art.c(bArray, dArray);
            art.a(bArray, dArray, "After smart solve");
            for (int i2 = 0; i2 < bArray.length; ++i2) {
                if (bArray2[i2] != bArray[i2]) {
                    bl2 = true;
                }
                bArray2[i2] = bArray[i2];
            }
        } while (bl2);
        return bArray;
    }

    private static b[] b(d[] dArray) {
        b[] bArray = new b[49];
        for (int i2 = 0; i2 < 7; ++i2) {
            block1: for (int i3 = 0; i3 < 7; ++i3) {
                d d2 = art.a(i2, i3, dArray);
                int n2 = art.ap(i2, i3);
                if (d2.isBroken()) {
                    bArray[n2] = b.SAFE;
                    continue;
                }
                boolean bl2 = false;
                for (int i4 = 0; i4 < 3; ++i4) {
                    for (int i5 = 0; i5 < 3; ++i5) {
                        d d3 = art.a(i2 + i4 - 1, i3 + i5 - 1, dArray);
                        if (d3 == null || !d3.isBroken() || d3.bTr != c.BOMBS) continue;
                        bl2 = true;
                        if (d3.bTs != 0) continue;
                        bArray[n2] = b.SAFE;
                        continue block1;
                    }
                }
                bArray[n2] = bl2 ? b.RANDOM : b.NO_INFO;
            }
        }
        return bArray;
    }

    private static void a(b[] bArray, d[] dArray) {
        boolean bl2;
        b[] bArray2 = Arrays.copyOf(bArray, bArray.length);
        do {
            art.b(bArray, dArray);
            art.a(bArray, dArray, "AFTER BASIC SOLVE");
            bl2 = false;
            for (int i2 = 0; i2 < bArray.length; ++i2) {
                if (bArray2[i2] != bArray[i2]) {
                    bl2 = true;
                }
                bArray2[i2] = bArray[i2];
            }
        } while (bl2);
    }

    private static void a(b[] bArray, d[] dArray, String string) {
    }

    private static void b(b[] bArray, d[] dArray) {
        for (int i2 = 0; i2 < 7; ++i2) {
            for (int i3 = 0; i3 < 7; ++i3) {
                int n2;
                int n3;
                d d2 = art.a(i2, i3, dArray);
                int n4 = art.ap(i2, i3);
                if (!d2.isBroken() || d2.bTr != c.BOMBS) continue;
                int n5 = 0;
                int n6 = 0;
                int n7 = 0;
                for (int i4 = 0; i4 < 3; ++i4) {
                    for (n3 = 0; n3 < 3; ++n3) {
                        n2 = art.ap(i2 + i4 - 1, i3 + n3 - 1);
                        if (n2 == -1 || n2 == n4) continue;
                        ++n5;
                        if (bArray[n2] == b.BOMB) {
                            ++n6;
                            continue;
                        }
                        if (bArray[n2] != b.SAFE) continue;
                        ++n7;
                    }
                }
                b b2 = null;
                if (d2.bTs == n6) {
                    b2 = b.SAFE;
                } else if (d2.bTs == n5 - n7) {
                    b2 = b.BOMB;
                }
                if (b2 == null) continue;
                for (n3 = 0; n3 < 3; ++n3) {
                    for (n2 = 0; n2 < 3; ++n2) {
                        int n8 = art.ap(i2 + n3 - 1, i3 + n2 - 1);
                        if (n8 == -1 || bArray[n8] != b.RANDOM) continue;
                        bArray[n8] = b2;
                    }
                }
            }
        }
    }

    private static void c(b[] bArray, d[] dArray) {
        for (int i2 = 0; i2 < 7; ++i2) {
            for (int i3 = 0; i3 < 7; ++i3) {
                int n2;
                b b2;
                d d2 = art.a(i2, i3, dArray);
                if (d2.isBroken() || (b2 = bArray[n2 = art.ap(i2, i3)]) != b.RANDOM) continue;
                b[] bArray2 = Arrays.copyOf(bArray, bArray.length);
                bArray2[n2] = b.BOMB;
                art.a(bArray2, dArray, "Trying smart solve on following board");
                art.a(bArray2, dArray);
                if (!art.d(bArray2, dArray)) continue;
                bArray[n2] = b.SAFE;
                art.a(bArray, dArray);
                return;
            }
        }
    }

    private static boolean d(b[] bArray, d[] dArray) {
        for (int i2 = 0; i2 < 7; ++i2) {
            for (int i3 = 0; i3 < 7; ++i3) {
                d d2 = art.a(i2, i3, dArray);
                if (!d2.isBroken() || d2.bTr != c.BOMBS) continue;
                int n2 = 0;
                int n3 = 0;
                for (int i4 = 0; i4 < 3; ++i4) {
                    for (int i5 = 0; i5 < 3; ++i5) {
                        int n4 = art.ap(i2 + i4 - 1, i3 + i5 - 1);
                        if (n4 == -1) continue;
                        if (bArray[n4] == b.BOMB) {
                            ++n2;
                            ++n3;
                            continue;
                        }
                        if (bArray[n4] != b.RANDOM) continue;
                        ++n3;
                    }
                }
                if (d2.bTs <= n3 && d2.bTs >= n2) continue;
                return true;
            }
        }
        return false;
    }

    public static int ap(int n2, int n3) {
        if (n2 >= 7 || n3 >= 7 || n2 < 0 || n3 < 0) {
            return -1;
        }
        return n2 + n3 * 7;
    }

    public static enum a {
        MANGO("Mango", 300, "f363a62126a35537f8189343a22660de75e810c6ac004a7d3da65f1c040a839"),
        APPLE("Apple", 100, "17ea278d6225c447c5943d652798d0bbbd1418434ce8c54c54fdac79994ddd6c"),
        WATERMELON("Watermelon", 100, "efe4ef83baf105e8dee6cf03dfe7407f1911b3b9952c891ae34139560f2931d6"),
        POMEGRANATE("Pomegranate", 200, "40824d18079042d5769f264f44394b95b9b99ce689688cc10c9eec3f882ccc08"),
        COCONUT("Coconut", 200, "10ceb1455b471d016a9f06d25f6e468df9fcf223e2c1e4795b16e84fcca264ee"),
        CHERRY("Cherry", 200, "c92b099a62cd2fbf8ada09dec145c75d7fda4dc57b968bea3a8fa11e37aa48b2"),
        DURIAN("Durian", 800, "ac268d36c2c6047ffeec00124096376b56dbb4d756a55329363a1b27fcd659cd"),
        DRAGONFRUIT("Dragonfruit", 1200, "3cc761bcb0579763d9b8ab6b7b96fa77eb6d9605a804d838fec39e7b25f95591"),
        BOMB("Bomb", 0, "a76a2811d1e176a07b6d0a657b910f134896ce30850f6e80c7c83732d85381ea"),
        RUM("Rum", 0, "407b275d28b927b1bf7f6dd9f45fbdad2af8571c54c8f027d1bff6956fbf3c16"),
        NOTHING("", 0, null);

        private final String name;
        private final int basePoints;
        private final String skinId;

        private a(String string2, int n3, String string3) {
            this.name = string2;
            this.basePoints = n3;
            this.skinId = string3;
        }

        public static a fromSkinUrl(String string) {
            for (a a2 : a.values()) {
                if (a2.skinId == null || !string.endsWith("/" + a2.skinId)) continue;
                return a2;
            }
            return null;
        }

        public String getName() {
            return this.name;
        }

        public int getPoints(List<a> list) {
            if (this == APPLE) {
                return (int)((long)this.basePoints + list.stream().filter(a2 -> a2 == APPLE).count() * 100L);
            }
            if (this == CHERRY) {
                return list.contains((Object)CHERRY) ? 500 : this.basePoints;
            }
            return this.basePoints;
        }
    }

    public static enum b {
        NO_INFO,
        BOMB,
        SAFE,
        RANDOM;

    }

    public static enum c {
        BOMBS,
        BEST;

    }

    public static class d {
        private final List<d> bTp = new ArrayList<d>();
        private final int x;
        private final int z;
        private boolean bTq;
        private c bTr;
        private int bTs;
        private a bTt;
        private a bTu;

        public d(int n2, int n3) {
            this.x = n2;
            this.z = n3;
        }

        public void aZm() {
            this.bTq = true;
        }

        public boolean isBroken() {
            return this.bTq;
        }

        public void gI(int n2) {
            this.bTr = c.BOMBS;
            this.bTs = n2;
        }

        public void c(a a2, d d2) {
            this.bTu = a2;
            this.bTp.add(d2);
        }

        public void a(a a2) {
            this.bTr = c.BEST;
            this.bTt = a2;
        }
    }
}

