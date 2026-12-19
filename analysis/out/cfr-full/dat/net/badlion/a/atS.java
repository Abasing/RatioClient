/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UU;
import net.badlion.a.VH;
import net.badlion.a.VZ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.atQ;
import net.badlion.a.atR;
import net.badlion.a.auh;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fo;
import net.badlion.a.gP;
import net.badlion.a.gb;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.dq;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.bU;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

@aBX(bpW="4.3.2")
public class atS
extends bF {
    private static List<atR> cfB;
    @aBP
    private a alignment = a.RIGHT;
    @aBP
    private b mode = b.NORMAL;
    private final transient auh aUF = new auh(this);
    private final transient List<atR> cfC = new ArrayList<atR>();
    private transient String map = null;
    private final transient bU cfD = new bU(4);
    private final transient Vector3f cfE = new Vector3f();
    private final transient aCN color = new aCN();
    private transient float cfF;
    private transient int cfG = 20;

    public atS() {
        super(LC.cW("Teams Display"), LC.cW("Show your Bedwars team members' health on screen"), "Bedwars Teams", false, Yv.HYPIXEL);
        this.iconDimension = new aU(128, 128);
        this.setSection(ayT.cos);
        this.a(gb.GRAPHICS);
        this.h(new net.badlion.a.b(l.TOP_RIGHT, 0.5f, 0.5f, 234.0f, 40.0f, 1920, 1080));
        this.ccY = false;
        this.ccW = false;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Ze<b>(LC.b("Mode", new Object[0]), this.mode, b.values(), b2 -> {
            this.mode = b2;
            this.refreshSettingsPage();
        }), this.mode == b.MINIMALISTIC ? null : new Ze<a>(LC.b("Alignment", new Object[0]), this.alignment, a.values(), a2 -> {
            this.alignment = a2;
        }));
        return yO2.r(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
        if (cfB == null) {
            cfB = Collections.singletonList(new atQ(db.minecraft.lT().getUsername(), db.minecraft.lT().getPlayerUUID()));
        }
    }

    @Override
    public void reset() {
        this.clear();
        this.alignment = a.RIGHT;
        this.mode = b.NORMAL;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        Wx wx2;
        aKv.b b2;
        if (event instanceof fo && ((fo)event).lb()) {
            this.cfG = 20;
        }
        if (!this.apH()) {
            return;
        }
        super.onEvent(event);
        if (!(event instanceof fT)) {
            return;
        }
        if (!db.iS.atA()) {
            this.clear();
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            this.cfG = Math.max((int)uP2.YB(), this.cfG);
        }
        if ((b2 = db.iS.bEb()) == null || !"bedwars".equalsIgnoreCase(b2.bEk()) || b2.beL() == null || b2.getMode() == null || b2.getMode().contains("_ONE")) {
            this.clear();
            return;
        }
        if (!Objects.equals(this.map, b2.beL())) {
            this.clear();
            this.map = b2.beL();
        }
        Wy wy2 = db.minecraft.UP().YV();
        List<VH> list = db.minecraft.UY().acT();
        if (wy2 != null && list != null && (wx2 = wy2.dr(0)) != null) {
            for (String string : wy2.agj()) {
                if (!string.endsWith("YOU")) continue;
                char c2 = string.charAt(0);
                this.cfC.clear();
                for (VH vH2 : list) {
                    UUID uUID = vH2.getId();
                    if (uUID.equals(db.minecraft.UP().WI())) continue;
                    String string2 = vH2.getName();
                    Ww ww2 = wy2.a(string2, wx2);
                    String string3 = WY.getTextWithoutFormattingCodes(vH2.ada());
                    if (vH2.ada() == null || ww2 == null || string3.charAt(0) != c2) continue;
                    this.cfC.add(new atR(string2, uUID));
                }
            }
        }
    }

    @Override
    protected void eF(boolean bl2) {
        aKv.b b2;
        if (!(bl2 || (b2 = db.iS.bEb()) != null && "BEDWARS".equals(b2.bEk()))) {
            return;
        }
        boolean bl3 = this.graphicModeSettings.iG().getValue();
        boolean bl4 = bl3 || !db.jn.Mm();
        List<atR> list = this.gv(bl2);
        this.verticalAlignment = dq.TOP;
        this.fd(bl4);
        float f2 = 0.0f;
        if (list.isEmpty()) {
            f2 = this.ayf();
        } else if (this.mode == b.NORMAL) {
            f2 = this.cfF;
        }
        if (!list.isEmpty()) {
            this.aUF.c(0.0f, 0.0f, this.ayg(), f2, this.graphicModeSettings.jg());
        }
        this.fe(bl4);
        int n2 = 0;
        int n3 = 0;
        for (atR atR2 : list) {
            Optional<Integer> optional = atR2.bgY();
            if (atR2.ls() == null || !optional.isPresent()) continue;
            if (this.mode == b.MINIMALISTIC) {
                if (this.mz().getQuadrant().isRightSide()) {
                    aF.glPushMatrix();
                    aF.glTranslated(this.mz().getWidth() / 4.0f, 0.0, 0.0);
                }
                n3 += this.b(atR2, n3, bl4, n2++);
                if (!this.mz().getQuadrant().isRightSide()) continue;
                aF.glPopMatrix();
                continue;
            }
            n3 += this.a(atR2, n3, bl4, n2++);
        }
        this.cfF = n3 - 7;
    }

    private int a(atR atR2, int n2, boolean bl2, int n3) {
        int n4;
        int n5 = atR2.bgY().get();
        double d2 = Math.max(0.0, (double)(n5 - this.cfG)) / 2.0;
        this.fd(true);
        db.minecraft.UM().q(atR2.bgZ());
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        boolean bl3 = this.alignment == a.LEFT;
        float f2 = bl3 ? (float)(this.ayg() - 40) : 0.0f;
        float f3 = d2 > 0.0 ? (float)(n2 + 10) : (float)n2;
        db.iY.drawScaledCustomSizeModalRect(f2, f3, 8.0f, 8.0f, 8.0, 8.0, 40.0, 40.0, 64.0f, 64.0f);
        if (atR2.ls().a(UU.HAT)) {
            db.iY.drawScaledCustomSizeModalRect(f2, f3, 40.0f, 8.0f, 8.0, 8.0, 40.0, 40.0, 64.0f, 64.0f);
        }
        int n6 = bl3 ? 1 : 43;
        int n7 = d2 > 0.0 ? n2 + 38 : n2 + 20;
        int n8 = 190 / (Math.max(this.cfG, 20) / 2);
        db.jl.c(gP.zW);
        for (int i2 = 0; i2 < this.cfG / 2; ++i2) {
            db.iY.c(n6 + i2 * n8, n7, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
        }
        double d3 = (double)Math.min(n5, this.cfG) / 2.0;
        double d4 = Math.floor(d3);
        db.jl.c(gP.zY);
        int n9 = 0;
        while ((double)n9 < d4) {
            db.iY.c(n6 + n9 * n8, n7, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
            ++n9;
        }
        if (d4 != d3) {
            db.jl.c(gP.zX);
            db.iY.a((double)n6 + d4 * (double)n8, (double)n7, 0.0f, 0.0f, 18.0f, 18.0f, 18.0f, 18.0f);
        }
        if (d2 > 0.0) {
            n8 = 190 / (Math.max((int)d2, 20) / 2);
            db.jl.c(gP.zW);
            n9 = 0;
            while ((double)n9 < d2) {
                db.iY.c(n6 + n9 * n8, n7 - 18, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
                ++n9;
            }
            double d5 = Math.floor(d2);
            db.jl.c(gP.Aa);
            n4 = 0;
            while ((double)n4 < d5) {
                db.iY.c(n6 + n4 * n8, n7 - 18, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
                ++n4;
            }
            if (d5 != d2) {
                db.jl.c(gP.zZ);
                db.iY.a((double)n6 + d5 * (double)n8, (double)(n7 - 18), 0.0f, 0.0f, 18.0f, 18.0f, 18.0f, 18.0f);
            }
        }
        this.fe(true);
        this.fd(bl2);
        n9 = this.getGraphicModeSettings().iG().isTrue() ? 1 : 0;
        if (n9 != 0) {
            aF.glPushMatrix();
            aF.glTranslatef(0.0f, -4.0f, 0.0f);
        }
        this.a(this.cfD.iC(n3), bl3 ? 1.0f : 22.5f, (float)(1 + n2 / 2), atR2.getName(), n9 != 0, true, aCN.afV);
        if (n9 != 0) {
            aF.glPopMatrix();
        }
        this.fe(bl2);
        int n10 = 48;
        n4 = d2 > 0.0 ? 15 : 0;
        return n10 + n4;
    }

    private int b(atR atR2, int n2, boolean bl2, int n3) {
        int n4;
        this.fd(true);
        float f2 = 22.0f;
        db.iW.aen();
        db.iW.dM(true);
        db.iW.adY();
        db.ja.a(6, Wf.a.POSITION);
        for (n4 = 0; n4 <= 360; n4 += 10) {
            float f3 = 22.0f + (float)XG.dU(n4) * 22.0f;
            float f4 = (float)n2 + 22.0f + (float)XG.dV(n4) * 22.0f;
            db.ja.A(f3, f4, 0.0).endVertex();
        }
        db.ja.RH();
        db.iW.dd(514);
        db.iW.adY();
        db.iW.dM(false);
        db.iW.aem();
        db.minecraft.UM().q(atR2.bgZ());
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iY.b(0, n2, 8.0f, 8.0f, 8, 8, 46, 46, 64.0f, 64.0f);
        if (atR2.ls().a(UU.HAT)) {
            db.iY.b(0, n2, 40.0f, 8.0f, 8, 8, 46, 46, 64.0f, 64.0f);
        }
        db.iW.aen();
        db.iW.dM(true);
        n4 = atR2.bgY().get();
        int n5 = Math.max(this.cfG, n4);
        this.cfE.x = (1.0f - Math.max(0.0f, ((float)this.cfG - (float)n4) / (float)this.cfG)) / 3.0f;
        this.cfE.y = 1.0f;
        this.cfE.z = 1.0f;
        W.g(this.cfE);
        this.color.set(this.cfE.x, this.cfE.y, this.cfE.z, 1.0f);
        this.a(0.1, 22.0f, (float)n2, 0.5f, 0.5f, 0.5f);
        double d2 = 0.1 + (1.0 - (double)n4 / (double)n5) * 360.0;
        this.a(d2, 22.0f, (float)n2, this.cfE.x, this.cfE.y, this.cfE.z);
        this.fe(true);
        this.fd(bl2);
        String string = n4 + "/" + this.cfG;
        boolean bl3 = this.getGraphicModeSettings().iG().isTrue();
        this.a(this.cfD.iC(n3), 11.0f - (float)db.minecraft.UO().cq(string) / 2.0f, (float)(n2 / 2) + 22.0f - (float)(bl3 ? 1 : 0), string, bl3, true, this.color);
        this.fe(bl2);
        db.iW.dM(true);
        return bl3 ? 70 : 66;
    }

    private void a(double d2, float f2, float f3, float f4, float f5, float f6) {
        db.iW.dd(515);
        GL11.glEnable((int)2848);
        if (db.getInstance().fr().is1_15AndUp() && !db.getInstance().fr().is1_17AndUp()) {
            aF.glPushMatrix(false);
            aF.identity(false);
        }
        float f7 = 360.0 >= d2 ? 1.0f : -1.0f;
        double d3 = Math.abs(360.0 - d2);
        d3 %= 360.0;
        d2 -= (double)XG.w(d2 / 360.0);
        d2 = Math.toRadians(d2);
        d3 = Math.toRadians(d3);
        VZ vZ2 = db.jb;
        vZ2.p(4.0);
        vZ2.m(3, false);
        double d4 = 0.0;
        boolean bl2 = false;
        while (d4 <= Math.PI * 2 && !bl2) {
            double d5 = Math.min(d4, d3);
            float f8 = f2 + (float)((double)f2 * XG.sin(d2 + (double)f7 * d5));
            float f9 = f3 + f2 + (float)((double)(-f2) * XG.cos(d2 + (double)f7 * d5));
            bl2 = d4 >= d3;
            d5 = Math.min(d4 += Math.toRadians(10.0), d3);
            float f10 = f2 + (float)((double)f2 * XG.sin(d2 + (double)f7 * d5));
            float f11 = f3 + f2 + (float)((double)(-f2) * XG.cos(d2 + (double)f7 * d5));
            vZ2.a(f8, f9, 0.0f, f10, f11, 0.0f, f4, f5, f6, 1.0f);
        }
        vZ2.RH();
        vZ2.p(1.0);
        if (db.getInstance().fr().is1_15AndUp() && !db.getInstance().fr().is1_17AndUp()) {
            aF.glPopMatrix(false);
        }
        GL11.glDisable((int)2848);
    }

    private void clear() {
        this.cfC.clear();
        this.map = null;
    }

    private List<atR> gv(boolean bl2) {
        return this.cfC.isEmpty() && bl2 ? cfB : this.cfC;
    }

    private static enum b {
        NORMAL(LC.cW("Normal")),
        MINIMALISTIC(LC.cW("Minimalistic"));

        private final String name;

        private b(String string2) {
            this.name = string2;
        }

        public String toString() {
            return LC.translate(this.name, new Object[0]);
        }
    }

    private static enum a {
        LEFT(LC.cW("Left")),
        RIGHT(LC.cW("Right"));

        private final String name;

        private a(String string2) {
            this.name = string2;
        }

        public String toString() {
            return LC.translate(this.name, new Object[0]);
        }
    }
}

