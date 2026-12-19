/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.XH;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.ath;
import net.badlion.a.ati;
import net.badlion.a.atj;
import net.badlion.a.db;
import net.badlion.a.fI;
import net.badlion.a.fY;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cD;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class atg
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(atg.class);
    @aBP
    private final MutableFloat lineThickness = new MutableFloat(1.0f);
    @aBP
    private final MutableFloat markerOutlineOffset = new MutableFloat(0.02f);
    @aBP
    private final aCN cuboidFirstPos = new aCN(-16711936);
    @aBP
    private final aCN cuboidSecondPos = new aCN(-16776961);
    @aBP
    private final aCN cuboidGrid = new aCN(0x40FF0000);
    @aBP
    private final aCN ellipsoidMarker = new aCN(-5176324);
    @aBP
    private final aCN ellipsoidGrid = new aCN(0x40FF0000);
    @aBP
    private final aCN cylBottom = new aCN(0x400000FF);
    @aBP
    private final aCN cylTop = new aCN(0x4000FF00);
    @aBP
    private final aCN cylMarker = new aCN(-5176324);
    @aBP
    private final aCN cylGrid = new aCN(0x40FF0000);
    @aBP
    private final aCN polyMarker = new aCN(-15614782);
    @aBP
    private final aCN polyGrid = new aCN(0x40FF0000);
    @aBP
    private final aCN polyhedronFirstMarker = new aCN(-16711936);
    @aBP
    private final aCN polyhedronSecondaryMarker = new aCN(-15614782);
    @aBP
    private final aCN polyhedronLine = new aCN(-65536);
    private static final Map<Integer, c> bYy = new HashMap<Integer, c>();
    private static final Set<d> bYz = new HashSet<d>();
    private static final cD bYA = new cD();
    private static f bYB = f.CUBOID;
    private static b bYC;
    private static e bYD;
    private static a bYE;
    private static boolean bYF;
    private transient boolean Cj = true;

    public atg() {
        super(LC.cW("World Edit CUI"), LC.cW("Visualize your world edit selection"), false, new Yv[0]);
        this.iconDimension = new aU(128, 129);
        this.forceNoLiteIcon = true;
    }

    @Override
    public void init() {
        super.init();
        this.cuboidFirstPos.e(aCN.a.STATIC);
        this.cuboidSecondPos.e(aCN.a.STATIC);
        this.cuboidGrid.e(aCN.a.STATIC);
        this.ellipsoidMarker.e(aCN.a.STATIC);
        this.ellipsoidGrid.e(aCN.a.STATIC);
        this.cylBottom.e(aCN.a.STATIC);
        this.cylTop.e(aCN.a.STATIC);
        this.cylMarker.e(aCN.a.STATIC);
        this.cylGrid.e(aCN.a.STATIC);
        this.polyMarker.e(aCN.a.STATIC);
        this.polyGrid.e(aCN.a.STATIC);
        this.polyhedronFirstMarker.e(aCN.a.STATIC);
        this.polyhedronSecondaryMarker.e(aCN.a.STATIC);
        this.polyhedronLine.e(aCN.a.STATIC);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
        this.Cj = true;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fY) {
            this.cuboidFirstPos.awq();
            this.cuboidSecondPos.awq();
            this.cuboidGrid.awq();
            this.ellipsoidMarker.awq();
            this.ellipsoidGrid.awq();
            this.cylBottom.awq();
            this.cylTop.awq();
            this.cylMarker.awq();
            this.cylGrid.awq();
            this.polyMarker.awq();
            this.polyGrid.awq();
            this.polyhedronFirstMarker.awq();
            this.polyhedronSecondaryMarker.awq();
            this.polyhedronLine.awq();
            if (this.Cj) {
                try {
                    bYA.bDl();
                    switch (bYB) {
                        case CUBOID: {
                            this.bcc();
                            break;
                        }
                        case ELLIPSOID: {
                            this.bcd();
                            break;
                        }
                        case CYLINDER: {
                            this.bce();
                            break;
                        }
                        case POLYGON2D: {
                            this.bcf();
                            break;
                        }
                        case POLYHEDRON: {
                            this.bcg();
                        }
                    }
                    bYA.bDm();
                }
                catch (Throwable throwable) {
                    bYA.bDl();
                    LOGGER.catching(throwable);
                    db.getInstance().fJ().a(new aHI().lM(LC.b("World Edit CUI", new Object[0])).lN(LC.b("The area has become too big to be rendered", new Object[0])).a(aHH.a.ERROR).byS());
                }
                this.Cj = false;
            }
            bYA.ee(this.lineThickness.getValue().floatValue());
        }
        if (event instanceof fI) {
            bYB = f.CUBOID;
            bYy.clear();
            bYz.clear();
            bYC = null;
            bYD = null;
            bYE = null;
            bYA.bDl();
            bYF = false;
        }
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (bl2) {
            this.bcb();
        }
    }

    @Override
    public void reset() {
        this.lineThickness.setValue(1.0f);
        this.markerOutlineOffset.setValue(0.02f);
        this.cuboidFirstPos.setColor(-16711936);
        this.cuboidSecondPos.setColor(-16776961);
        this.cuboidGrid.setColor(0x40FF0000);
        this.ellipsoidMarker.setColor(-5176324);
        this.ellipsoidGrid.setColor(0x40FF0000);
        this.cylBottom.setColor(0x400000FF);
        this.cylTop.setColor(0x4000FF00);
        this.cylMarker.setColor(-5176324);
        this.cylGrid.setColor(0x40FF0000);
        this.polyMarker.setColor(-15614782);
        this.polyGrid.setColor(0x40FF0000);
        this.polyhedronFirstMarker.setColor(-16711936);
        this.polyhedronSecondaryMarker.setColor(-15614782);
        this.polyhedronLine.setColor(-65536);
        super.reset();
        this.Cj = true;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        ath ath2 = new ath(this);
        yQ2.a((YN<?, ?>)new Zl(LC.b("Line Thickness", new Object[0]), new ati(this), this.lineThickness.floatValue(), 1.0f, 10.0f, 1.0f));
        yQ2.a((YN<?, ?>)new Zl(LC.b("Marker Outline Offset", new Object[0]), new atj(this), this.markerOutlineOffset.floatValue(), 0.0f, 1.0f, 0.01f));
        YQ yQ3 = yO2.fg(LC.b("Cuboid", new Object[0]));
        yQ3.a(new Zj(LC.b("First Marker", new Object[0]), this.cuboidFirstPos, ath2).aoK(), new Zj(LC.b("Second Marker", new Object[0]), this.cuboidSecondPos, ath2).aoK(), new Zj(LC.b("Grid", new Object[0]), this.cuboidGrid, ath2).aoK());
        YQ yQ4 = yO2.fg(LC.b("Ellipsoid", new Object[0]));
        yQ4.a(new Zj(LC.b("Marker", new Object[0]), this.ellipsoidMarker, ath2).aoK(), new Zj(LC.b("Grid", new Object[0]), this.ellipsoidGrid, ath2).aoK());
        YQ yQ5 = yO2.fg(LC.b("Cylinder", new Object[0]));
        yQ5.a(new Zj(LC.b("Bottom", new Object[0]), this.cylBottom, ath2).aoK(), new Zj(LC.b("Top", new Object[0]), this.cylTop, ath2).aoK(), new Zj(LC.b("Marker", new Object[0]), this.cylMarker, ath2).aoK(), new Zj(LC.b("Grid", new Object[0]), this.cylGrid, ath2).aoK());
        YQ yQ6 = yO2.fg(LC.b("Polygon", new Object[0]));
        yQ6.a(new Zj(LC.b("Marker", new Object[0]), this.polyMarker, ath2).aoK(), new Zj(LC.b("Grid", new Object[0]), this.polyGrid, ath2).aoK());
        YQ yQ7 = yO2.fg(LC.b("Polyhedron", new Object[0]));
        yQ7.a(new Zj(LC.b("First Marker", new Object[0]), this.polyhedronFirstMarker, ath2).aoK(), new Zj(LC.b("Secondary Markers", new Object[0]), this.polyhedronSecondaryMarker, ath2).aoK(), new Zj(LC.b("Lines", new Object[0]), this.polyhedronLine, ath2).aoK());
        return yO2.r(this);
    }

    public void bcb() {
        if (this.isEnabled() && !bYF) {
            String string = "REGISTER";
            String string2 = "WECUI\u0000worldedit:cui";
            if (db.getInstance().fr().is1_14AndUp()) {
                string = "minecraft:register";
                string2 = "worldedit:cui";
            }
            db.minecraft.k(string, string2);
            bYF = true;
        }
    }

    public void kp(String string) {
        try {
            String[] stringArray = string.split("\\|");
            switch (stringArray[0]) {
                case "s": {
                    bYB = f.valueOf(stringArray[1].toUpperCase(Locale.ROOT));
                    bYy.clear();
                    bYz.clear();
                    bYC = null;
                    bYD = null;
                    bYE = null;
                    break;
                }
                case "p": {
                    c c2 = new c(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Integer.parseInt(stringArray[4]), null);
                    bYy.put(c2.id, c2);
                    if (bYB != f.POLYHEDRON) break;
                    bYz.clear();
                    break;
                }
                case "p2": {
                    c c3 = new c(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), 0, Integer.parseInt(stringArray[3]), null);
                    bYy.put(c3.id, c3);
                    break;
                }
                case "poly": {
                    bYz.add(new d(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), null));
                    break;
                }
                case "mm": {
                    bYC = new b(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), null);
                    break;
                }
                case "e": {
                    int n2 = Integer.parseInt(stringArray[1]);
                    if (n2 == 0) {
                        bYy.put(0, new c(0, Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Integer.parseInt(stringArray[4]), null));
                        break;
                    }
                    bYD = new e(Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Integer.parseInt(stringArray[4]));
                    break;
                }
                case "cyl": {
                    bYE = new a(Integer.parseInt(stringArray[1]), Integer.parseInt(stringArray[2]), Integer.parseInt(stringArray[3]), Double.parseDouble(stringArray[4]), Double.parseDouble(stringArray[5]));
                }
            }
            this.Cj = true;
        }
        catch (Exception exception) {
            LOGGER.error("Received invalid world edit data: " + string);
        }
    }

    private void bcc() {
        c c2 = bYy.get(0);
        c c3 = bYy.get(1);
        if (c2 != null && c3 != null) {
            bYA.a(c2.bch(), c3.bch(), this.cuboidGrid);
        }
        if (c2 != null) {
            this.a(c2, this.cuboidFirstPos);
        }
        if (c3 != null) {
            this.a(c3, this.cuboidSecondPos);
        }
    }

    private void bcd() {
        if (bYD != null && bYy.size() >= 1) {
            c c2 = bYy.get(0);
            int n2 = c2.x - bYD.bYO;
            int n3 = c2.x + bYD.bYO;
            int n4 = c2.y - bYD.bYP;
            int n5 = c2.y + bYD.bYP;
            int n6 = c2.z - bYD.bYQ;
            int n7 = c2.z + bYD.bYQ;
            Vector3d vector3d = new Vector3d((double)c2.x, (double)c2.y, (double)c2.z);
            Vector3d vector3d2 = new Vector3d((double)bYD.bYO + 0.5, (double)bYD.bYP + 0.5, (double)bYD.bYQ + 0.5);
            Set<Vector3ic> set = new HashSet<Vector3ic>();
            for (int i2 = n2; i2 <= n3; ++i2) {
                for (int i3 = n4; i3 <= n5; ++i3) {
                    for (int i4 = n6; i4 <= n7; ++i4) {
                        Vector3d vector3d3 = new Vector3d((double)i2, (double)i3, (double)i4);
                        double d2 = vector3d3.sub((Vector3dc)vector3d).div(vector3d2).lengthSquared();
                        if (!(d2 <= 1.0)) continue;
                        set.add((Vector3ic)new Vector3i(i2, i3, i4));
                    }
                }
            }
            set = this.a(set, false);
            for (Vector3ic vector3ic : set) {
                bYA.a(new XH(vector3ic.x(), vector3ic.y(), vector3ic.z()), this.ellipsoidGrid);
            }
            this.a(c2, this.ellipsoidMarker);
            this.a(new c(0, c2.x + bYD.bYO, c2.y, c2.z, null), this.ellipsoidMarker);
            this.a(new c(0, c2.x, c2.y + bYD.bYP, c2.z, null), this.ellipsoidMarker);
            this.a(new c(0, c2.x, c2.y, c2.z + bYD.bYQ, null), this.ellipsoidMarker);
        }
    }

    private void bce() {
        int n2;
        if (bYE == null || bYC == null) {
            return;
        }
        double d2 = bYE.x;
        double d3 = bYE.z;
        double d4 = bYE.bYI + 0.5;
        double d5 = bYE.bYJ;
        int n3 = bYE.x - (int)bYE.bYI;
        int n4 = bYE.x + (int)bYE.bYI;
        int n5 = bYE.z - (int)bYE.bYJ;
        int n6 = bYE.z + (int)bYE.bYJ;
        Set<Vector3ic> set = new HashSet<Vector3ic>();
        for (n2 = n3; n2 <= n4; ++n2) {
            for (int i2 = n5; i2 <= n6; ++i2) {
                double d6 = ((double)n2 - d2) / d4;
                double d7 = ((double)i2 - d3) / d5;
                double d8 = d6 * d6 + d7 * d7;
                if (!(d8 <= 1.0)) continue;
                set.add((Vector3ic)new Vector3i(n2, 0, i2));
            }
        }
        set = this.a(set, true);
        for (n2 = bYC.min; n2 <= bYC.max; ++n2) {
            for (Vector3ic vector3ic : set) {
                aCN aCN2 = n2 == bYC.min ? this.cylBottom : (n2 == bYC.max ? this.cylTop : this.cylGrid);
                bYA.a(new XH(vector3ic.x(), n2, vector3ic.z()), aCN2);
            }
        }
        n2 = (bYC.min + bYC.max) / 2;
        this.a(new c(0, bYE.x, bYC.min, bYE.z, null), this.cylMarker);
        this.a(new c(0, bYE.x, bYC.max, bYE.z, null), this.cylMarker);
        this.a(new c(0, bYE.x, n2, bYE.z, null), this.cylMarker);
        this.a(new c(0, bYE.x + (int)bYE.bYI, n2, bYE.z, null), this.cylMarker);
        this.a(new c(0, bYE.x, n2, bYE.z + (int)bYE.bYI, null), this.cylMarker);
    }

    private void bcf() {
        if (bYC == null) {
            return;
        }
        int n2 = Integer.MAX_VALUE;
        int n3 = Integer.MAX_VALUE;
        int n4 = -2147483647;
        int n5 = -2147483647;
        for (c c2 : bYy.values()) {
            n2 = Math.min(n2, c2.x);
            n4 = Math.max(n4, c2.x);
            n3 = Math.min(n3, c2.z);
            n5 = Math.max(n5, c2.z);
        }
        Set<Vector3ic> set = new HashSet();
        for (int i2 = n2; i2 <= n4; ++i2) {
            for (int i3 = n3; i3 <= n5; ++i3) {
                if (!this.e(i2, i3)) continue;
                set.add((Vector3ic)new Vector3i(i2, bYC.min, i3));
            }
        }
        set = this.a(set, true);
        for (Vector3ic vector3ic : set) {
            bYA.f(vector3ic.x(), bYC.min, vector3ic.z(), vector3ic.x() + 1, bYC.max, vector3ic.z() + 1, this.polyGrid);
        }
        for (c c3 : bYy.values()) {
            bYA.f(c3.x, bYC.min, c3.z, c3.x + 1, bYC.max, c3.z + 1, this.polyMarker);
        }
    }

    private void bcg() {
        for (d object : bYz) {
            c c2 = bYy.get(object.bYL);
            c c3 = bYy.get(object.bYM);
            c c4 = bYy.get(object.bYN);
            bYA.h((float)c2.x + 0.5f, (float)c2.y + 0.5f, (float)c2.z + 0.5f, (float)c3.x + 0.5f, (float)c3.y + 0.5f, (float)c3.z + 0.5f, this.polyhedronLine);
            bYA.h((float)c3.x + 0.5f, (float)c3.y + 0.5f, (float)c3.z + 0.5f, (float)c4.x + 0.5f, (float)c4.y + 0.5f, (float)c4.z + 0.5f, this.polyhedronLine);
            bYA.h((float)c4.x + 0.5f, (float)c4.y + 0.5f, (float)c4.z + 0.5f, (float)c2.x + 0.5f, (float)c2.y + 0.5f, (float)c2.z + 0.5f, this.polyhedronLine);
        }
        for (Map.Entry entry : bYy.entrySet()) {
            this.a((c)entry.getValue(), (Integer)entry.getKey() == 0 ? this.polyhedronFirstMarker : this.polyhedronSecondaryMarker);
        }
    }

    public void a(c c2, aCN aCN2) {
        bYA.f(c2.x, c2.y, c2.z, c2.x + 1, c2.y + 1, c2.z + 1, aCN2);
        bYA.f((float)c2.x - this.markerOutlineOffset.getValue().floatValue(), (float)c2.y - this.markerOutlineOffset.getValue().floatValue(), (float)c2.z - this.markerOutlineOffset.getValue().floatValue(), (float)(c2.x + 1) + this.markerOutlineOffset.getValue().floatValue(), (float)(c2.y + 1) + this.markerOutlineOffset.getValue().floatValue(), (float)(c2.z + 1) + this.markerOutlineOffset.getValue().floatValue(), aCN2);
    }

    private boolean e(long l2, long l3) {
        boolean bl2 = false;
        int n2 = bYy.size();
        int n3 = bYy.get(n2 - 1).x;
        int n4 = bYy.get(n2 - 1).z;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l4;
            long l5;
            long l6;
            long l7;
            int n5 = bYy.get(i2).x;
            int n6 = bYy.get(i2).z;
            if ((long)n5 == l2 && (long)n6 == l3) {
                return false;
            }
            if (n5 > n3) {
                l7 = n3;
                l6 = n5;
                l5 = n4;
                l4 = n6;
            } else {
                l7 = n5;
                l6 = n3;
                l5 = n6;
                l4 = n4;
            }
            if (l7 <= l2 && l2 <= l6) {
                long l8 = (l3 - l5) * (l6 - l7) - (l4 - l5) * (l2 - l7);
                if (l8 == 0L) {
                    if (l5 <= l3 && l3 <= l4) {
                        return true;
                    }
                } else if (l8 < 0L && l7 != l2) {
                    bl2 = !bl2;
                }
            }
            n3 = n5;
            n4 = n6;
        }
        return bl2;
    }

    private Set<Vector3ic> a(Set<Vector3ic> set, boolean bl2) {
        HashSet<Vector3ic> hashSet = new HashSet<Vector3ic>();
        for (Vector3ic vector3ic : set) {
            boolean bl3;
            int n2;
            int n3;
            int n4 = vector3ic.x();
            boolean bl4 = set.contains(new Vector3i(n4 - 1, n3 = vector3ic.y(), n2 = vector3ic.z())) && set.contains(new Vector3i(n4 + 1, n3, n2));
            boolean bl5 = set.contains(new Vector3i(n4, n3 - 1, n2)) && set.contains(new Vector3i(n4, n3 + 1, n2));
            boolean bl6 = bl3 = set.contains(new Vector3i(n4, n3, n2 + 1)) && set.contains(new Vector3i(n4, n3, n2 - 1));
            if (bl4 && (bl2 || bl5) && bl3) continue;
            hashSet.add(vector3ic);
        }
        return hashSet;
    }

    static /* synthetic */ boolean a(atg atg2, boolean bl2) {
        atg2.Cj = bl2;
        return atg2.Cj;
    }

    static /* synthetic */ MutableFloat a(atg atg2) {
        return atg2.lineThickness;
    }

    static /* synthetic */ MutableFloat b(atg atg2) {
        return atg2.markerOutlineOffset;
    }

    static {
        bYF = false;
    }

    private static final class a {
        private final int x;
        private final int y;
        private final int z;
        private final double bYI;
        private final double bYJ;

        public a(int n2, int n3, int n4, double d2, double d3) {
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.bYI = d2;
            this.bYJ = d3;
        }
    }

    private static final class e {
        private final int bYO;
        private final int bYP;
        private final int bYQ;

        public e(int n2, int n3, int n4) {
            this.bYO = n2;
            this.bYP = n3;
            this.bYQ = n4;
        }
    }

    private static final class b {
        private final int min;
        private final int max;

        private b(int n2, int n3) {
            this.min = n2;
            this.max = n3;
        }

        /* synthetic */ b(int n2, int n3, ath ath2) {
            this(n2, n3);
        }
    }

    private static final class d {
        private final int bYL;
        private final int bYM;
        private final int bYN;

        private d(int n2, int n3, int n4) {
            this.bYL = n2;
            this.bYM = n3;
            this.bYN = n4;
        }

        /* synthetic */ d(int n2, int n3, int n4, ath ath2) {
            this(n2, n3, n4);
        }
    }

    private static final class c {
        private final int id;
        private final int x;
        private final int y;
        private final int z;
        private final XH bYK;

        private c(int n2, int n3, int n4, int n5) {
            this.id = n2;
            this.x = n3;
            this.y = n4;
            this.z = n5;
            this.bYK = new XH(this.x, this.y, this.z);
        }

        public XH bch() {
            return this.bYK;
        }

        /* synthetic */ c(int n2, int n3, int n4, int n5, ath ath2) {
            this(n2, n3, n4, n5);
        }
    }

    private static enum f {
        CUBOID,
        ELLIPSOID,
        CYLINDER,
        POLYGON2D,
        POLYHEDRON;

    }
}

