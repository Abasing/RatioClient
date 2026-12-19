/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.aBR;
import net.badlion.a.aeP;
import net.badlion.a.aeR;
import net.badlion.a.auh;
import net.badlion.a.axJ;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.cA;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableInt;

public class cz
extends bF {
    private static final WJ cdU = db.jd.dY("blc/textures/gui/compass_with_background.png");
    private static final WJ cdV = db.jd.dY("blc/textures/gui/compass_with_background.png");
    private static final WJ cdW = db.jd.dY("blc/textures/gui/compass_triangle.png");
    private static final WJ cdX = db.jd.dY("blc/textures/gui/fancycompass-compass.png");
    private static final WJ cdY = db.jd.dY("blc/textures/gui/mc-compass.png");
    private static final WJ cdZ = db.jd.dY("blc/textures/gui/round-compass.png");
    private static final WJ cea = db.jd.dY("blc/textures/gui/round-compass-pointer.png");
    private transient WJ ceb = db.jd.dY("blc/textures/map/dot.png");
    private transient WJ cec = db.jd.dY("blc/textures/mod/icon/waypoints.png");
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient auh aUF;
    private transient gp bYX = new gp("Direction");
    private transient net.badlion.a.b ced = new net.badlion.a.b(l.MIDDLE_CENTER, 0.0f, 0.0f, 1.0f, 1.0f, 1, 1);
    @aBP
    private b directionType = b.FANCY_COMPASS;
    @aBP
    private boolean drawBackground = false;

    public cz() {
        super(LC.cW("Direction"), LC.cW("Display your direction"), false, Yv.POPULAR);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931720-DirectionHUD-Mod");
        this.iconDimension = new aU(77, 77);
        this.names.addAll(Arrays.asList("Compass", "North", "East", "South", "West"));
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new net.badlion.a.b(l.TOP_CENTER, 0.5f, 0.0f, 415.0f, 56.0f, 1920, 1080));
        this.bC(200, 1);
        this.aUF = new auh(this);
        this.ccW = true;
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.offsetX = 1;
        super.init();
        this.ccY = this.directionType == b.SIMPLE;
    }

    @Override
    public void reset() {
        this.directionType = b.FANCY_COMPASS;
        this.ccY = false;
        super.reset();
    }

    @Override
    public f aDS() {
        if (this.ccT == gb.TEXT) {
            return super.aDS();
        }
        int n2 = 0;
        switch (this.directionType) {
            case COMPASS: {
                n2 = 300;
                break;
            }
            case SIMPLE: {
                n2 = 48;
                break;
            }
            case CLASSIC: {
                n2 = 242;
                break;
            }
            case FANCY_COMPASS: {
                n2 = 326;
                break;
            }
            case REAL_COMPASS: {
                n2 = 150;
            }
        }
        int n3 = 0;
        switch (this.directionType) {
            case COMPASS: {
                n3 = 37;
                break;
            }
            case SIMPLE: {
                n3 = 37;
                break;
            }
            case CLASSIC: {
                n3 = 40;
                break;
            }
            case FANCY_COMPASS: {
                n3 = 44;
                break;
            }
            case REAL_COMPASS: {
                n3 = 150;
            }
        }
        this.ced.setSize(n2, n3);
        return this.ced;
    }

    public b bge() {
        return this.directionType;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        if (this.ccT == gb.GRAPHICS) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Ze<b>(LC.b("Display Mode", new Object[0]), this.directionType, b.values(), new cA(this))});
        }
        super.a(yO2, f2);
        return yO2.r(this);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        switch (this.ccT) {
            case TEXT: {
                a a2 = a.VALUES[XG.w((double)(db.minecraft.UP().WG() * 4.0f / 180.0f) + 0.5) & 7];
                String string = "";
                switch (a2) {
                    case NW: 
                    case N: {
                        string = "Z-";
                        break;
                    }
                    case NE: 
                    case E: {
                        string = "X+";
                        break;
                    }
                    case SE: 
                    case S: {
                        string = "Z+";
                        break;
                    }
                    case SW: 
                    case W: {
                        string = "X-";
                    }
                }
                this.bYX.setValue(a2.name() + " [" + string + "]");
                this.a(bl2, this.bYX);
                break;
            }
            case GRAPHICS: {
                boolean bl3 = false;
                boolean bl4 = false;
                this.aDY();
                if (this.directionType.equals((Object)b.SIMPLE)) {
                    String string = a.VALUES[XG.w((double)(db.minecraft.UP().WG() * 4.0f / 180.0f) + 0.5) & 7].name();
                    this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                    this.a(this.renderStringId, ab.mp(string));
                } else if (!this.directionType.equals((Object)b.REAL_COMPASS)) {
                    aeR aeR2;
                    int n2;
                    db.iW.adZ();
                    int n3 = (int)((double)bl3 / this.getScaleX());
                    int n4 = (int)((double)bl4 / this.getScaleY());
                    int n5 = this.ayg();
                    int n6 = this.ayf();
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    if (this.directionType.equals((Object)b.COMPASS)) {
                        if (this.drawBackground) {
                            db.jl.a(cdV);
                        } else {
                            db.jl.a(cdU);
                        }
                    } else if (this.directionType.equals((Object)b.FANCY_COMPASS)) {
                        db.jl.a(cdX);
                    } else if (this.directionType.equals((Object)b.CLASSIC)) {
                        db.jl.a(cdY);
                    }
                    float f2 = db.minecraft.UP().WG() + 180.0f;
                    db.iY.b(n3, n4, f2 * 2.0f - (float)n5 / 2.0f, n6, n5, n6, 720.0f, n6);
                    if (this.directionType.equals((Object)b.CLASSIC)) {
                        n2 = (n6 / 2 - 2) / 3;
                        int n7 = 0;
                        for (int i2 = 0; i2 < 3; ++i2) {
                            db.iY.f(n3 + n5 / 2, n7 + n2, n3 + n5 / 2 + 1, n7, -52480);
                            n7 += n2 + 1;
                        }
                    } else {
                        n2 = 14;
                        db.jl.a(cdW);
                        db.iY.b(n3 + n5 / 2 - n2 / 2, n4 - 5, n2, 12.0f, n2, 12, 14.0f, 12.0f);
                    }
                    ArrayList<c> arrayList = new ArrayList<c>();
                    double d2 = db.minecraft.UP().lO();
                    double d3 = db.minecraft.UP().lQ();
                    axJ axJ2 = db.getInstance().getWrapper().getActiveModProfile().getWaypoints();
                    if (axJ2.isEnabled() && !axJ2.isForceDisabled()) {
                        axJ2.blE().forEach(axS2 -> {
                            if (!axS2.isEnabled()) {
                                return;
                            }
                            for (axR axR2 : axS2.bmu()) {
                                if (!axR2.h((axS)axS2) || axR2.g((axS)axS2).bme().isFalse()) continue;
                                double d4 = Math.abs(Math.atan2(axR2.getX() - d2, axR2.lg() - d3) / Math.PI * 180.0 - 180.0);
                                d4 = this.at(d4);
                                arrayList.add(new c(d4, axR2.g((axS)axS2).bmf().Ay(), axR2.g((axS)axS2).bmg()));
                            }
                        });
                    }
                    if ((aeR2 = db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers()).isEnabled() && aeR2.awv().isTrue()) {
                        List<aeP> list = aeR.baL;
                        synchronized (list) {
                            for (aeP aeP2 : aeR.baL) {
                                double d4 = Math.abs(Math.atan2(aeP2.getX() - d2, aeP2.lg() - d3) / Math.PI * 180.0 - 180.0);
                                d4 = this.at(d4);
                                arrayList.add(new c(d4, aeP2.Ay(), aeR2.aww()));
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        double d5 = (db.minecraft.UP().WG() + 180.0f) % 360.0f;
                        double d6 = 360.0 * ((double)n5 / 720.0);
                        double d7 = d5 - d6 / 2.0;
                        double d8 = d7 + d6;
                        d7 = this.at(d7);
                        d8 = this.at(d8);
                        for (c c2 : arrayList) {
                            boolean bl5 = false;
                            if (c2.cei > d7 && c2.cei < d8) {
                                bl5 = true;
                            } else if (d7 < 0.0) {
                                if (c2.cei > 360.0 + d7 && c2.cei <= 360.0) {
                                    bl5 = true;
                                }
                            } else if (d8 < d7) {
                                if (c2.cei > d7) {
                                    bl5 = true;
                                } else if (c2.cei < d8) {
                                    bl5 = true;
                                }
                            }
                            if (!bl5) continue;
                            double d9 = c2.cei - d7;
                            if (d9 < 0.0) {
                                d9 += 360.0;
                            } else if (d9 > 360.0) {
                                d9 -= 360.0;
                            }
                            double d10 = (double)n3 + d9 / d6 * (double)n5;
                            W.a(c2.color);
                            switch (c2.cej) {
                                case DOT: {
                                    db.minecraft.UM().q(this.ceb);
                                    db.iY.drawScaledCustomSizeModalRect(d10 - 2.0, n4 + 4, 0.0f, 0.0f, 52.0, 52.0, 4.0, 4.0, 52.0f, 52.0f);
                                    break;
                                }
                                case SMALL_DOT: {
                                    db.minecraft.UM().q(this.ceb);
                                    db.iY.drawScaledCustomSizeModalRect(d10 - 1.0, n4 + 5, 0.0f, 0.0f, 52.0, 52.0, 2.0, 2.0, 52.0f, 52.0f);
                                    break;
                                }
                                case ICON: {
                                    db.minecraft.UM().q(this.cec);
                                    db.iY.drawScaledCustomSizeModalRect(d10 - 3.0, n4 + 3, 0.0f, 0.0f, 100.0, 131.0, 5.0, 7.0, 100.0f, 131.0f);
                                }
                            }
                        }
                    }
                    db.iW.aea();
                } else {
                    int n8 = this.ayg();
                    int n9 = this.ayf();
                    db.iW.adZ();
                    db.jl.a(cdZ);
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    db.iY.c(0, 0, 0.0f, 0.0f, 1255, 1255, n8, n9, 1255.0f, 1255.0f);
                    float f3 = db.minecraft.UP().WG();
                    db.jl.a(cea);
                    db.iW.s((float)n8 / 2.0f, (float)n9 / 2.0f, 0.0f);
                    db.iW.A(f3, 0.0f, 0.0f, 1.0f);
                    db.iW.s((float)(-n8) / 2.0f, (float)(-n9) / 2.0f, 0.0f);
                    db.iY.c(0, 0, 0.0f, 0.0f, 1255, 1255, n8, n9, 1255.0f, 1255.0f);
                    db.iW.aea();
                }
                this.aDZ();
                break;
            }
        }
    }

    private double at(double d2) {
        if (d2 < 0.0) {
            d2 += 360.0;
        } else if (d2 > 360.0) {
            d2 -= 360.0;
        }
        return d2;
    }

    static /* synthetic */ b a(cz cz2, b b2) {
        cz2.directionType = b2;
        return cz2.directionType;
    }

    private static class c {
        private final double cei;
        private final U color;
        private final aBR cej;

        public c(double d2, U u2, aBR aBR2) {
            this.cei = d2;
            this.color = u2;
            this.cej = aBR2;
        }
    }

    public static enum a {
        S("", "++"),
        SW("-", "+"),
        W("--", ""),
        NW("-", "-"),
        N("", "--"),
        NE("+", "-"),
        E("++", ""),
        SE("+", "+");

        static final a[] VALUES;
        public String first;
        public String second;

        private a(String string2, String string3) {
            this.first = string2;
            this.second = string3;
        }

        static {
            VALUES = a.values();
        }
    }

    public static enum b {
        COMPASS(LC.cW("Compass")),
        SIMPLE(LC.cW("Simple")),
        CLASSIC(LC.cW("Classic")),
        FANCY_COMPASS(LC.cW("Fancy Compass")),
        REAL_COMPASS(LC.cW("Real Compass"));

        private String niceString;

        private b(String string2) {
            this.niceString = string2;
        }

        public String toString() {
            return LC.translate(this.niceString, new Object[0]);
        }
    }
}

