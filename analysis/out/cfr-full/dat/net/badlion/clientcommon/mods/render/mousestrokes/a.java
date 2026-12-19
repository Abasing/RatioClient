/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render.mousestrokes;

import java.util.Iterator;
import java.util.LinkedList;
import net.badlion.a.VZ;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.eS;
import net.badlion.a.gb;
import net.badlion.a.i;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.mousestrokes.MouseStrokes;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class a
extends bF {
    private final transient auh aUF = new auh(this);
    private final transient MutableInt ckF = new MutableInt(-1);
    private transient float dX;
    private transient float dY;
    private transient float ckG;
    private transient float ckH;
    private transient long ckI = 0L;
    private transient long ckJ = System.currentTimeMillis();
    private final transient LinkedList<Pair<Float, Float>> ckK = new LinkedList();
    @aBP
    protected MouseStrokes.Type type;

    public a() {
        this(null);
    }

    public a(MouseStrokes.Type type) {
        super("mousekey-" + (Object)((Object)type), "", false, new Yv[0]);
        this.setShowInModslist(false);
        this.a(gb.GRAPHICS);
        if (type != null) {
            this.type = type;
        }
    }

    @Override
    public void init() {
        this.name = "mousekey-" + (Object)((Object)this.type);
        if (this.type == MouseStrokes.Type.LMB || this.type == MouseStrokes.Type.RMB) {
            this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
        }
        super.init();
        this.graphicModeSettings = this.bkt().getGraphicModeSettings();
    }

    @Override
    public void reset() {
        super.reset();
        this.graphicModeSettings = this.bkt().getGraphicModeSettings();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof eS) {
            eS eS2 = (eS)event;
            if (this.type == MouseStrokes.Type.LMB && eS2.kI() == 0 || this.type == MouseStrokes.Type.RMB && eS2.kI() == 1) {
                this.ckJ = System.currentTimeMillis();
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        if (this.type == MouseStrokes.Type.TRACKER) {
            this.aDY();
            this.aUF.c(0.0f, 0.0f, this.getWidth(), this.getHeight(), this.graphicModeSettings.jg());
            this.bks();
            this.aDZ();
        } else if (this.bkt().bkx()) {
            this.aDY();
            aCN aCN2 = this.graphicModeSettings.jg();
            if (db.minecraft.US() == null) {
                U u2 = this.bkt().bky().Ay();
                aCN2 = new aCN(W.c(W.a(u2, aCN2.Ay(), (double)(1.0f - ((float)System.currentTimeMillis() - 20.0f) / (float)this.ckJ))));
                if (this.type == MouseStrokes.Type.LMB && db.minecraft.isKeyDown(db.minecraft.getGameSettings().agR().getKeyCode()) || this.type == MouseStrokes.Type.RMB && db.minecraft.isKeyDown(db.minecraft.getGameSettings().agP().getKeyCode())) {
                    aCN2.b(u2);
                }
            }
            this.aUF.c(0.0f, 0.0f, this.getWidth(), this.getHeight(), aCN2);
            this.graphicModeSettings.js().setValue(Float.valueOf((float)this.getWidth() / 65.0f));
            this.a(this.ckF, ab.mp(this.type.name()));
            this.aDZ();
        }
    }

    private void bks() {
        if (!db.minecraft.Vi()) {
            this.dX = 0.0f;
            this.dY = 0.0f;
        }
        boolean bl2 = db.getInstance().fD().isOpen();
        int n2 = this.getWidth();
        int n3 = this.getHeight();
        MouseStrokes mouseStrokes = this.bkt();
        aCN aCN2 = mouseStrokes.bkw();
        float f2 = mouseStrokes.getScale() * (float)n2 / 130.0f;
        float f3 = mouseStrokes.bkv().floatValue();
        float f4 = (float)n2 / 2.0f;
        float f5 = (float)n3 / 2.0f;
        float f6 = (float)this.graphicModeSettings.jt() + f2 / 2.0f;
        this.dX += (float)db.minecraft.VI() / f3;
        this.dY += (float)db.minecraft.VJ() / f3;
        this.dX = Math.max(Math.min(this.dX, f4), -f4);
        this.dY = Math.max(Math.min(this.dY, f5), -f5);
        float f7 = XG.v(f4 + this.dX, 0.0f + f6, (float)n2 - f6);
        float f8 = XG.v(f5 - this.dY, 0.0f + f6, (float)n3 - f6);
        db.iW.aen();
        if (mouseStrokes.bkz()) {
            this.a(mouseStrokes.bkA(), f2 / 2.0f, f4, f5);
        }
        switch (mouseStrokes.bku()) {
            case DOT: {
                this.a(aCN2, f2, f7, f8);
                break;
            }
            case SNAKE: {
                if (bl2) break;
                this.ckK.addLast(new Pair<Float, Float>(Float.valueOf(f7), Float.valueOf(f8)));
                if (this.ckK.size() > 150) {
                    this.ckK.removeFirst();
                }
                this.b(aCN2, f2);
            }
        }
        db.iW.aem();
        if (System.currentTimeMillis() - this.ckI > 150L) {
            if (this.ckG == f7 && this.ckH == f8) {
                this.dX = 0.0f;
                this.dY = 0.0f;
                this.ckK.clear();
            } else {
                this.ckG = f7;
                this.ckH = f8;
            }
            this.ckI = System.currentTimeMillis();
        }
    }

    private void a(aCN aCN2, float f2, float f3, float f4) {
        GL11.glPointSize((float)f2);
        Wf wf2 = db.ja;
        wf2.a(0, Wf.a.POSITION_COLOR);
        wf2.A(f3, f4, 0.0).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.RH();
        GL11.glPointSize((float)1.0f);
    }

    private void b(aCN aCN2, float f2) {
        GL11.glEnable((int)2848);
        VZ vZ2 = db.jb;
        vZ2.p(f2 / 2.0f);
        vZ2.m(3, false);
        Iterator<Pair<Float, Float>> iterator = this.ckK.descendingIterator();
        boolean bl2 = true;
        Float f3 = null;
        Float f4 = null;
        Float f5 = null;
        Float f6 = null;
        Float f7 = null;
        Float f8 = null;
        while (iterator.hasNext()) {
            Pair<Float, Float> pair = iterator.next();
            if (bl2) {
                if (f3 == null) {
                    f3 = pair.getA();
                    f4 = pair.getB();
                }
                if (f3.floatValue() != pair.getA().floatValue() || f4.floatValue() != pair.getB().floatValue()) {
                    bl2 = false;
                }
                f3 = pair.getA();
                f4 = pair.getB();
            }
            if (f5 == null) {
                f5 = pair.getA();
                f6 = pair.getB();
            } else {
                f7 = pair.getA();
                f8 = pair.getB();
            }
            if (f5 == null || f6 == null || f7 == null || f8 == null) continue;
            vZ2.a(f5.floatValue(), f6.floatValue(), 0.0f, f7.floatValue(), f8.floatValue(), 0.0f, aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha());
            f5 = f7;
            f7 = null;
            f6 = f8;
            f8 = null;
        }
        vZ2.RH();
        vZ2.p(1.0);
        GL11.glDisable((int)2848);
        if (bl2) {
            int n2 = this.getWidth();
            int n3 = this.getHeight();
            float f9 = (float)n2 / 2.0f;
            float f10 = (float)n3 / 2.0f;
            this.a(aCN2, f2, f9, f10);
        }
    }

    @Override
    public boolean apH() {
        return !(this.box instanceof i);
    }

    private MouseStrokes bkt() {
        return db.getInstance().getWrapper().getActiveModProfile().getMouseStrokes();
    }

    @Override
    public String getName() {
        return "mousekey-" + (Object)((Object)this.type);
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getWrapper().getActiveModProfile().getMouseStrokes();
    }
}

