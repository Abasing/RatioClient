/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YK;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.nc;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.bf;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class be
extends bF {
    private static a[] cbW = new a[]{a.BOTH, a.BOTH, a.BOTH, a.BOTH, a.BOTH, a.BOTH, a.BOTH, a.BOTH, a.IMPOSSIBLE, a.BOTH, a.BOTH, a.BOTH, a.WALK_OFF, a.JUMP, a.BOTH, a.WALK_OFF, a.JUMP, a.BOTH, a.WALK_OFF, a.JUMP, a.BOTH, a.IMPOSSIBLE, a.BOTH, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.BOTH, a.IMPOSSIBLE, a.BOTH, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.BOTH, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.JUMP, a.IMPOSSIBLE, a.WALK_OFF, a.IMPOSSIBLE, a.IMPOSSIBLE, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP, a.WALK_OFF, a.IMPOSSIBLE, a.JUMP};
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient auh aUF = new auh(this);
    private transient a cbX = a.IMPOSSIBLE;
    private transient long cbY = System.currentTimeMillis();
    private final transient gp bYX = new gp("MLGCobweb");
    @aBP
    private boolean useNewSize = false;

    public static a ar(double d2) {
        Vector3dc vector3dc = db.minecraft.UP().o(160.0);
        if (vector3dc == null) {
            return null;
        }
        return be.as(d2 - vector3dc.y());
    }

    public static a as(double d2) {
        return (d2 -= 4.0) < 0.0 || d2 >= (double)cbW.length ? null : cbW[(int)d2];
    }

    public be() {
        super(LC.cW("MLG Cobweb"), LC.cW("Display MLG cobweb helper"), false, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360014155319-MLG-Cobweb-Mod");
        this.iconDimension = new aU(80, 80);
        this.h(new b(l.BOTTOM_RIGHT, 0.5f, 1.0f, 130.0f, 30.0f, 1920, 1080));
        this.bC(240, 1);
        this.a(gb.GRAPHICS, gb.TEXT);
        this.ccW = true;
        this.ccY = true;
    }

    @Override
    public void init() {
        boolean bl2;
        this.customModText.b(this);
        auf.registerCallback(this, auf.MLG_COBWEB, new bf(this));
        boolean bl3 = bl2 = db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (bl2) {
            this.useNewSize = true;
        }
        if (this.useNewSize) {
            this.defaultBox.setSize(130.0f, this.defaultBox.getHeight());
        } else {
            this.defaultBox.setSize(150.0f, this.defaultBox.getHeight());
        }
        super.init();
        this.customModText.bhM().a(auf.MLG_COBWEB, this.graphicModeSettings.ji().bBe());
    }

    @Override
    public Set<YK> getModTags() {
        HashSet<YK> hashSet = new HashSet<YK>();
        hashSet.add(YK.MINIGAME);
        return hashSet;
    }

    @Override
    public void reset() {
        this.getGraphicModeSettings().ji().bBf();
        this.getGraphicModeSettings().jg().bBf();
        this.getGraphicModeSettings().iG().setValue(false);
        this.customModText.bhU();
        this.defaultBox.setSize(130.0f, 30.0f);
        this.useNewSize = true;
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        super.a(yO2, f2);
        return yO2.r(this);
    }

    public String gn(boolean bl2) {
        a a2 = this.cbX;
        if (db.getInstance().fD().isOpen() || bl2 && (db.getInstance().fI().p(nc.rb()) || this.customModText.isEditing())) {
            a2 = a.IMPOSSIBLE;
        }
        return a2 == null ? "" : LC.translate(a2.label, new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        long l2;
        this.iconDimension = new aU(110, 110);
        if (event instanceof fC) {
            this.getGraphicModeSettings().ji().awq();
            this.getGraphicModeSettings().jg().awq();
            if (!this.gn(true).isEmpty()) {
                this.customModText.bhQ();
            }
        }
        if (event instanceof fq && (l2 = System.currentTimeMillis()) - this.cbY > 500L) {
            this.cbY = l2;
            this.cbX = be.ar(((fq)event).lf());
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        if (!this.gn(bl2).isEmpty()) {
            switch (this.ccT) {
                case TEXT: {
                    this.bYX.setValue(this.gn(bl2));
                    this.a(bl2, this.bYX);
                    break;
                }
                case GRAPHICS: {
                    boolean bl3;
                    boolean bl4 = bl3 = this.getGraphicModeSettings().iG().getValue() != false || !db.jn.Mm() || bl2;
                    if (this.customModText.bia()) {
                        this.customModText.bhR();
                        this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                        this.customModText.a(this.aUF, bl2);
                        this.fe(bl3);
                        break;
                    }
                    String string = this.gn(bl2);
                    boolean bl5 = db.getInstance().fD().isOpen();
                    int n2 = this.ayg();
                    int n3 = this.ayf();
                    if (!bl5) {
                        float f2 = this.graphicModeSettings.js().getValue().floatValue();
                        if (f2 > 1.0f) {
                            float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                            n2 = (int)((float)n2 + 10.0f * f3);
                        }
                    } else {
                        string = "MLG Web";
                    }
                    this.c((int)((double)n2 * (this.getScaleY() / this.getScaleX())), n3, bl3);
                    this.aUF.c(0.0f, 0.0f, n2, n3, this.graphicModeSettings.jg());
                    this.a(0, 0, (int)((double)n2 * this.getScaleX()), this.getHeight(), new cq(this.renderStringId, string));
                    this.fe(bl3);
                }
            }
        }
    }

    public static enum a {
        BOTH(LC.cW("Both")),
        WALK_OFF(LC.cW("Walk off")),
        JUMP(LC.cW("Jumping")),
        IMPOSSIBLE(LC.cW("Impossible"));

        public final String label;

        private a(String string2) {
            this.label = string2;
        }
    }
}

