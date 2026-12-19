/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.joml.Vector3dc
 *  org.joml.Vector3f
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fg;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.L;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3dc;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public class K
extends Ys {
    @aBP
    private final Xv.a toggleKey = Xv.a.KEY_UNKNOWN;
    @aBP
    private final gm toggleKeybind = new gm();
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final MutableBoolean showBorders = new MutableBoolean(true);
    @aBP
    private a chunkWalls = new a(-256, 1.0f);
    @aBP
    private a chunkCorners = new a(-16776961, 2.0f);
    @aBP
    private a chunkSections = new a(-16776961, 2.0f);
    @aBP
    private a outsideChunkCorners = new a(-65536, 1.0f);
    @aBP
    private MutableDouble wallSquareSize = new MutableDouble(2.0);
    private transient double maxY = 256.0;
    private transient double minY = 0.0;
    private transient aCN caB;
    private final transient Vector3f bzo = new Vector3f();
    private transient boolean caC = false;
    private transient U caD;
    private final transient U caE = new U();

    public K() {
        super(LC.cW("Chunk Borders"), LC.cW("Shows a border outline of your current chunk"), false, new Yv[0]);
        this.iconDimension = new aU(128, 128);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.HIGHLIGHT_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        if (db.getInstance().fr().is1_18AndUp()) {
            this.maxY = 320.0;
            this.minY = -64.0;
        }
        super.init();
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.toggleKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Chunk Borders", new Object[0]), LC.b("Toggle Chunk Borders", new Object[0]), this.toggleKeybind, new L(this)));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zp(LC.b("Toggle Keybind", new Object[0]), this.toggleKeybind), new Zl(LC.b("Chunk Walls Thickness", new Object[0]), this.chunkWalls.lineThickness, 1.0f, 10.0f, 1.0f), new Zl(LC.b("Chunk Corners Thickness", new Object[0]), this.chunkCorners.lineThickness, 1.0f, 10.0f, 1.0f), new Zl(LC.b("Chunk Sections Thickness", new Object[0]), this.chunkSections.lineThickness, 1.0f, 10.0f, 1.0f), new Zl(LC.b("Outside Chunk Corners Thickness", new Object[0]), this.outsideChunkCorners.lineThickness, 1.0f, 10.0f, 1.0f), new Zl(LC.b("Wall Squares Size", new Object[0]), this.wallSquareSize, 0.5f, 8.0f, 0.5f));
        yO2.a(YJ.COLOR).a(new Zj(LC.b("Chunk Walls", new Object[0]), this.chunkWalls.lineColor).aoK(), new Zj(LC.b("Chunk Corners", new Object[0]), this.chunkCorners.lineColor).aoK(), new Zj(LC.b("Chunk Sections", new Object[0]), this.chunkSections.lineColor).aoK(), new Zj(LC.b("Outside Chunk Corners", new Object[0]), this.outsideChunkCorners.lineColor).aoK());
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.chunkWalls = new a(-256, 1.0f);
        this.chunkCorners = new a(-16776961, 2.0f);
        this.chunkSections = new a(-16776961, 2.0f);
        this.outsideChunkCorners = new a(-65536, 1.0f);
        this.wallSquareSize = new MutableDouble(2.0);
        this.toggleKeybind.reset();
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fg && this.showBorders.booleanValue()) {
            this.bdK();
        } else if (event instanceof fC) {
            this.chunkWalls.lineColor.awq();
            this.chunkCorners.lineColor.awq();
            this.chunkSections.lineColor.awq();
            this.outsideChunkCorners.lineColor.awq();
        }
    }

    public void bdK() {
        int n2;
        UP uP2 = db.minecraft.UP();
        Vector3dc vector3dc = db.ja.afe();
        double d2 = vector3dc.x();
        double d3 = vector3dc.y();
        double d4 = vector3dc.z();
        double d5 = Math.min(this.minY - d3, 0.0);
        double d6 = 0.0;
        double d7 = 0.0;
        double d8 = Math.max(this.maxY - d3, 0.0);
        db.iW.aen();
        db.iW.adZ();
        db.iW.dg(7425);
        GL11.glEnable((int)2848);
        db.iW.dM(false);
        double d9 = (double)(uP2.Ze() << 4) - d2;
        double d10 = (double)(uP2.Zf() << 4) - d4;
        double d11 = this.wallSquareSize.getValue();
        if (this.outsideChunkCorners.aZL().isEnabled()) {
            db.jb.m(1, true);
            this.a(this.outsideChunkCorners);
            if (this.outsideChunkCorners.aZL().isEnabled()) {
                for (n2 = -16; n2 <= 32; n2 += 16) {
                    for (int i2 = -16; i2 <= 32; i2 += 16) {
                        if (i2 >= 0 && i2 <= 16 && n2 >= 0 && n2 <= 16 && this.chunkCorners.lineColor.isEnabled()) continue;
                        this.Y(d9 + (double)n2, d5, d10 + (double)i2);
                        this.Y(d9 + (double)n2, d6, d10 + (double)i2);
                        this.Y(d9 + (double)n2, d7, d10 + (double)i2);
                        this.Y(d9 + (double)n2, d8, d10 + (double)i2);
                    }
                }
            }
            db.jb.RH();
        }
        if (this.chunkWalls.aZL().isEnabled()) {
            double d12;
            n2 = this.chunkSections.lineColor.isEnabled() && this.chunkSections.lineThickness.floatValue() + 1.0f >= this.chunkWalls.lineThickness.floatValue() ? 1 : 0;
            db.jb.m(1, true);
            this.a(this.chunkWalls);
            for (d12 = d11; d12 < 16.0; d12 += d11) {
                this.Y(d9 + d12, d5, d10);
                this.Y(d9 + d12, d6, d10);
                this.Y(d9 + d12, d7, d10);
                this.Y(d9 + d12, d8, d10);
                this.Y(d9 + d12, d5, d10 + 16.0);
                this.Y(d9 + d12, d6, d10 + 16.0);
                this.Y(d9 + d12, d7, d10 + 16.0);
                this.Y(d9 + d12, d8, d10 + 16.0);
            }
            for (d12 = d11; d12 < 16.0; d12 += d11) {
                this.Y(d9, d5, d10 + d12);
                this.Y(d9, d6, d10 + d12);
                this.Y(d9, d7, d10 + d12);
                this.Y(d9, d8, d10 + d12);
                this.Y(d9 + 16.0, d5, d10 + d12);
                this.Y(d9 + 16.0, d6, d10 + d12);
                this.Y(d9 + 16.0, d7, d10 + d12);
                this.Y(d9 + 16.0, d8, d10 + d12);
            }
            for (d12 = this.minY; d12 <= this.maxY; d12 += d11) {
                if (n2 != 0 && d12 % 16.0 == 0.0) continue;
                double d13 = d12 - d3;
                this.Y(d9, d13, d10);
                this.Y(d9, d13, d10 + 16.0);
                this.Y(d9, d13, d10 + 16.0);
                this.Y(d9 + 16.0, d13, d10 + 16.0);
                this.Y(d9 + 16.0, d13, d10 + 16.0);
                this.Y(d9 + 16.0, d13, d10);
                this.Y(d9 + 16.0, d13, d10);
                this.Y(d9, d13, d10);
            }
            db.jb.RH();
        }
        if (this.chunkCorners.aZL().isEnabled()) {
            db.jb.m(1, true);
            this.a(this.chunkCorners);
            for (n2 = 0; n2 <= 16; n2 += 16) {
                double d14 = n2 == 0 ? -1.0 : 1.0;
                for (int i3 = 0; i3 <= 16; i3 += 16) {
                    double d15 = i3 == 0 ? -1.0 : 1.0;
                    double d16 = d14 * 0.001;
                    double d17 = d15 * 0.001;
                    this.Y(d9 + (double)n2 + d16, d5, d10 + (double)i3 + d17);
                    this.Y(d9 + (double)n2 + d16, d6, d10 + (double)i3 + d17);
                    this.Y(d9 + (double)n2 + d16, d7, d10 + (double)i3 + d17);
                    this.Y(d9 + (double)n2 + d16, d8, d10 + (double)i3 + d17);
                }
            }
            db.jb.RH();
        }
        if (this.chunkSections.aZL().isEnabled()) {
            db.jb.m(1, true);
            this.a(this.chunkSections);
            double d18 = 0.0;
            if (this.chunkWalls.lineColor.isEnabled()) {
                d18 = (this.chunkWalls.lineThickness.doubleValue() + this.chunkSections.lineThickness.doubleValue()) / 100.0;
                d18 /= 4.0;
            }
            int n3 = (int)this.minY;
            while ((double)n3 <= this.maxY) {
                double d19 = (double)n3 - d3;
                this.Y(d9 + d18, d19, d10);
                this.Y(d9 + d18, d19, d10 + 16.0);
                this.Y(d9, d19, d10 + 16.0 - d18);
                this.Y(d9 + 16.0, d19, d10 + 16.0 - d18);
                this.Y(d9 + 16.0 - d18, d19, d10 + 16.0);
                this.Y(d9 + 16.0 - d18, d19, d10);
                this.Y(d9 + 16.0, d19, d10 + d18);
                this.Y(d9, d19, d10 + d18);
                n3 += 16;
            }
            db.jb.RH();
        }
        db.jb.p(1.0);
        db.iW.adZ();
        db.iW.aem();
        GL11.glDisable((int)2848);
        db.iW.dM(true);
    }

    public void a(a a2) {
        db.jb.p(a2.lineThickness.floatValue());
        this.caB = a2.lineColor;
    }

    public void Y(double d2, double d3, double d4) {
        U u2 = this.caE;
        if (this.caB.bqU() == aCN.a.CHROMA) {
            int n2 = W.getChromaColor(this.caB.brd(), d2 + 16.0, d3 + this.maxY, d4 + 16.0);
            u2.setRed(W.getRed(n2));
            u2.setGreen(W.getGreen(n2));
            u2.setBlue(W.getBlue(n2));
            u2.setAlpha((int)(this.caB.getAlpha() * 255.0f));
        } else {
            u2.b(this.caB.Ay());
        }
        if (!this.caC) {
            this.bzo.set((float)d2, (float)d3, (float)d4);
            this.caC = true;
            this.caD = u2;
        } else {
            db.jb.a(this.bzo.x, this.bzo.y, this.bzo.z, (float)d2, (float)d3, (float)d4, this.caD, u2);
            this.caC = false;
            this.caD = null;
        }
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        db.minecraft.dx(bl2);
    }

    static /* synthetic */ MutableBoolean a(K k2) {
        return k2.showBorders;
    }

    public static class a {
        @aBP
        private final aCN lineColor;
        @aBP
        private final MutableDouble lineThickness;

        public a(int n2, float f2) {
            this.lineColor = new aCN(n2);
            this.lineThickness = new MutableDouble((double)f2);
        }

        public aCN aZL() {
            return this.lineColor;
        }

        public MutableDouble bdL() {
            return this.lineThickness;
        }
    }
}

