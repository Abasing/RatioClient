/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.atT;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.h;

public class atY
extends bF {
    private transient WJ cgG = db.jd.dY("textures/entity/skeleton/skeleton.png");
    private transient WJ cgH = db.jd.dY("blc/textures/slideout/mods/showusers/mhf_question.png");
    private transient aCN labelColor = new aCN(-1);
    private transient aCN backgroundColor = new aCN(Integer.MIN_VALUE);
    private transient String cfT = "";
    private transient String cfU = "";
    private transient List<atT.a> aGm = new ArrayList<atT.a>();
    private static int width = 140;
    private static int height = atY.getHeight(7);
    private transient boolean aJn;

    private static int getHeight(int n2) {
        return 28 + 32 * n2 + 10;
    }

    public atY(boolean bl2) {
        super(LC.cW("ShowUsers"), "", false, new Yv[0]);
        this.aJn = bl2;
        if (bl2) {
            this.h(new b(l.MIDDLE_LEFT, 0.0f, 0.5f, width, height, 1920, 1080));
        } else {
            this.h(new b(l.MIDDLE_RIGHT, 1.0f, 0.5f, width, height, 1920, 1080));
        }
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
    }

    @Override
    public void reset() {
        this.labelColor = new aCN(-1);
        this.backgroundColor = new aCN(Integer.MIN_VALUE);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        this.labelColor.init();
        this.backgroundColor.init();
        return super.getSettings(iR2, f2);
    }

    @Override
    public String getName() {
        if (this.aJn) {
            return super.getName() + "-left";
        }
        return super.getName() + "-right";
    }

    @Override
    public void onEvent(Event event) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            return;
        }
        if (event instanceof fC && this.isEnabled() && this.aGm != null) {
            int n2 = atY.getHeight(this.aGm.size());
            this.aDY();
            int n3 = W.c(this.aJn ? new U(49, 82, 246, 178) : new U(189, 43, 43, 178));
            db.iY.f(0, 0, width, n2 / 2, n3);
            db.iY.h(0, n2 / 2, width, n2, n3, W.c(new U(40, 43, 51, 178)));
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iY.f(0, 0, width, 25, W.c(new U(40, 43, 51, 255)));
            if (!this.cfT.isEmpty()) {
                db.badlionFontRenderer.a(20.0f, 5.0f, this.cfT, 14.0f, h.a.HEADER, this.labelColor, true);
                db.badlionFontRenderer.a((float)(20 + this.kN(this.cfT) + 5), 4.0f, "[", 14.0f, h.a.HEADER, this.labelColor, true);
                W.a(new U(249, 100, 2, 255));
                db.badlionFontRenderer.a((float)(20 + this.kN(this.cfT) + 4 + 6), 5.0f, this.cfU, 14.0f, h.a.HEADER, true, false);
                db.badlionFontRenderer.a((float)(20 + this.kN(this.cfT) + 4 + 2 + this.kN(this.cfU) + 4), 4.0f, "]", 14.0f, h.a.HEADER, this.labelColor, true);
            }
            boolean bl2 = this.getX() + this.getWidth() / 2 <= db.minecraft.UH() / 2;
            int n4 = 33;
            for (atT.a a2 : this.aGm) {
                if (a2.isAlive()) {
                    WJ wJ2 = db.getInstance().fo().Q(a2.aLx());
                    if (wJ2 == null) {
                        wJ2 = db.jl.eN();
                    }
                    db.minecraft.UM().q(wJ2);
                } else {
                    db.minecraft.UM().q(this.cgG);
                }
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                double d2 = 3.0;
                db.iW.aes();
                db.iW.y(d2, d2, d2);
                if (a2.isAlive()) {
                    if (bl2) {
                        db.iY.b((int)(10.0 / d2), (int)((double)n4 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                    } else {
                        db.iY.b((int)((double)(width - 10 - 24) / d2), (int)((double)n4 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                    }
                } else if (bl2) {
                    db.iY.b((int)(10.0 / d2), (int)((double)n4 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 32.0f);
                } else {
                    db.iY.b((int)((double)(width - 10 - 24) / d2), (int)((double)n4 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 32.0f);
                }
                db.iW.aet();
                int n5 = a2.bhf() == null ? -1 : a2.bhf().acY();
                String string = "\u00a7" + (n5 < 60 ? "a" : (n5 < 200 ? "e" : "4")) + n5 + "ms";
                if (bl2) {
                    if (n5 > 0) {
                        db.badlionFontRenderer.a(40.0f, (float)(n4 + 11), string, 14.0f, h.a.TITLE, true, false);
                    }
                    db.badlionFontRenderer.a(40.0f, (float)n4, "\u00a7f\u00a7l" + a2.getName(), 16.0f, h.a.TITLE, true, false);
                } else {
                    double d3;
                    if (n5 > 0) {
                        d3 = db.badlionFontRenderer.a(string, 14.0f, h.a.TITLE, true);
                        db.badlionFontRenderer.a((float)((int)((double)(width - 40) - d3)), (float)(n4 + 11), string, 14.0f, h.a.TITLE, true, false);
                    }
                    d3 = db.badlionFontRenderer.a("\u00a7f\u00a7l" + a2.getName(), 16.0f, h.a.TITLE, true);
                    db.badlionFontRenderer.a((float)((int)((double)(width - 40) - d3)), (float)n4, "\u00a7f\u00a7l" + a2.getName(), 16.0f, h.a.TITLE, true, false);
                }
                n4 += 30;
            }
            this.aDZ();
        }
        super.onEvent(event);
    }

    private int kN(String string) {
        return db.badlionFontRenderer.a(string, 14.0f, h.a.HEADER);
    }

    public aCN bhB() {
        return this.labelColor;
    }

    @Override
    public aCN Ic() {
        return this.backgroundColor;
    }

    public List<atT.a> bhE() {
        return this.aGm;
    }

    public void kO(String string) {
        this.cfT = string;
    }

    public void kJ(String string) {
        this.cfU = string;
    }
}

