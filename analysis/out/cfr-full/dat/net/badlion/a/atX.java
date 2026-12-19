/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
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

public class atX
extends bF {
    private transient String cgz = "";
    private transient boolean cgA = true;
    private transient boolean cgB = true;
    private transient WJ cgC = db.jd.dY("blc/textures/slideout/mods/showtimeicon/left_icon_active.png");
    private transient WJ cgD = db.jd.dY("blc/textures/slideout/mods/showtimeicon/left_icon_inactive.png");
    private transient WJ cgE = db.jd.dY("blc/textures/slideout/mods/showtimeicon/right_icon_active.png");
    private transient WJ cgF = db.jd.dY("blc/textures/slideout/mods/showtimeicon/right_icon_inactive.png");
    private transient aCN labelColor = new aCN(-1);
    private transient aCN backgroundColor = new aCN(Integer.MIN_VALUE);
    private static int width = 140;
    private static int height = 34;

    public atX() {
        super(LC.cW("ShowTimeIcon"), "", false, new Yv[0]);
        this.h(new b(l.TOP_CENTER, 0.5f, 0.0f, width, height, 1920, 1080));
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
    public void onEvent(Event event) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            return;
        }
        if (event instanceof fC && this.isEnabled() && this.bhD()) {
            this.kM(this.he(db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhx().bhb()));
            this.aDY();
            int n2 = W.c(new U(40, 43, 51, 229));
            int n3 = this.cgA ? W.c(new U(50, 82, 246, 229)) : W.c(new U(97, 97, 97, 229));
            int n4 = this.cgB ? W.c(new U(223, 47, 48, 229)) : W.c(new U(97, 97, 97, 229));
            db.iY.f(0, 0, width, height - 4, n2);
            db.iY.f(0, height - 4, width / 4, height, n3);
            db.iY.f(width / 4 * 3, height - 4, width, height, n4);
            db.iY.i(width / 4, height - 4, width / 4 * 3, height, n3, n4);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.aea();
            int n5 = 30;
            if (this.cgA && this.cgC != null) {
                db.jl.a(this.cgC);
                db.iY.b(5, 5, 0.0f, 0.0f, n5, 19, n5, 19, n5, 19.0f);
            } else if (!this.cgA && this.cgD != null) {
                db.jl.a(this.cgD);
                db.iY.b(5, 5, 0.0f, 0.0f, n5, 19, n5, 19, n5, 19.0f);
            }
            if (this.cgB && this.cgE != null) {
                db.jl.a(this.cgE);
                db.iY.b(105, 5, 0.0f, 0.0f, n5, 19, n5, 19, n5, 19.0f);
            } else if (!this.cgB && this.cgF != null) {
                db.jl.a(this.cgF);
                db.iY.b(105, 5, 0.0f, 0.0f, n5, 19, n5, 19, n5, 19.0f);
            }
            int n6 = 40 + (60 - db.badlionFontRenderer.a(this.cgz, 24.0f, h.a.HEADER)) / 2;
            db.badlionFontRenderer.a((float)n6, 2.0f, this.cgz, 24.0f, h.a.HEADER, this.labelColor, true);
            this.aDZ();
        }
        super.onEvent(event);
    }

    private String he(int n2) {
        return String.format(Locale.ROOT, "%02d:%02d", n2 / 60, n2 % 60);
    }

    public void gy(boolean bl2) {
        this.cgA = bl2;
    }

    public void gz(boolean bl2) {
        this.cgB = bl2;
    }

    public void kM(String string) {
        this.cgz = string;
    }

    public aCN bhB() {
        return this.labelColor;
    }

    @Override
    public aCN Ic() {
        return this.backgroundColor;
    }

    public void bhC() {
        this.cgA = true;
        this.cgB = true;
        this.cgz = "";
    }

    private boolean bhD() {
        return db.getInstance().getWrapper().getActiveModProfile().getChooseMap() != null && db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhx() != null;
    }
}

