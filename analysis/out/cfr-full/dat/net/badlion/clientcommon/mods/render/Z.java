/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yc;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.eM;
import net.badlion.a.eV;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.A;
import net.badlion.clientcommon.mods.render.B;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(bpW="3.5")
public class z
extends bF {
    public static int bZX = 0;
    public static Map<Integer, Pair<Long, Xe>> bZY = new HashMap<Integer, Pair<Long, Xe>>();
    public static Map<Integer, Pair<Integer, String>> bZZ = new HashMap<Integer, Pair<Integer, String>>();
    private final transient auh aUF;
    private final transient MutableInt bIW = new MutableInt(-1);
    private transient gp bYX = new gp("Blocks");
    @aBP
    private final MutableBoolean reversedText = new MutableBoolean(false);
    @aBP
    private final gm resetCounterKeybind = new gm();

    public z() {
        super(LC.cW("Block Counter"), LC.cW("Counts how many blocks you have placed during your session"), false, new Yv[0]);
        this.a(gb.GRAPHICS, gb.TEXT);
        this.h(new b(l.BOTTOM_RIGHT, 0.5703125f, 0.7777778f, 175.0f, 30.0f, 1920, 1080));
        this.bC(180, 1);
        this.aUF = new auh(this);
        this.ccW = true;
        this.ccY = true;
    }

    @Override
    public void init() {
        this.customModText.b(this);
        super.init();
        auf.registerCallback(this, auf.BLOCK_COUNT, new A(this));
        this.customModText.bhM().a(auf.BLOCK_COUNT, this.graphicModeSettings.ji().bBe()).d(" " + LC.b("Blocks", new Object[0]), this.graphicModeSettings.ji().bBe());
        this.registerEvent(a.BLOCK_CHANGE);
        this.registerEvent(a.BLOCK_PLACE);
        this.registerEvent(a.ENTITY_ADDED);
    }

    @Override
    public void reset() {
        this.bYX = new gp("Blocks");
        this.customModText.bhU();
        this.defaultBox.setSize(175.0f, this.defaultBox.getHeight());
        this.reversedText.setValue(false);
        this.resetCounterKeybind.reset();
        super.reset();
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Block Counter", new Object[0]), LC.b("Reset Counter", new Object[0]), this.resetCounterKeybind, new B(this)));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        super.a(yO2, f2);
        yO2.a(YJ.GENERAL).a(this.selectedRenderMode == gb.GRAPHICS ? new Zh(LC.b("Reversed Text", new Object[0]), this.reversedText) : null, new Zp(LC.b("Reset Counter Keybind", new Object[0]), this.resetCounterKeybind));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            super.onEvent(event);
            return;
        }
        if (event instanceof eM) {
            eM eM2 = (eM)event;
            if (eM2.kC().isBlock()) {
                int n2 = eM2.kB().ajm();
                bZY.put(n2, Pair.of(System.currentTimeMillis(), eM2.kD()));
                bZZ.put(this.c(eM2.kB(), eM2.kD()).ajm(), Pair.of(n2, eM2.kC().getName()));
            }
        } else if (event instanceof eL) {
            eL eL2 = (eL)event;
            int n3 = eL2.kx().ajm();
            Pair<Long, Xe> pair = bZY.get(n3);
            if (pair == null) {
                return;
            }
            Long l2 = pair.getA();
            Xe xe2 = pair.getB();
            Xk xk2 = this.c(eL2.kx(), xe2);
            db.jp.b(() -> {
                XX xX2 = db.minecraft.kA().k(xk2);
                if (xX2.alW().akK() || !xX2.alW().akD().isBlock()) {
                    return;
                }
                if (l2 + 1000L > System.currentTimeMillis()) {
                    z.bdp();
                }
                bZY.remove(n3);
                bZZ.remove(xk2.ajm());
            }, 150L);
        } else if (event instanceof eV && db.minecraft.kA() != null) {
            Runnable runnable = () -> {
                eV eV2 = (eV)event;
                UI uI2 = eV2.kw();
                XX xX2 = uI2.XP();
                Yc yc2 = db.minecraft.kA();
                if (xX2 != null && yc2 != null) {
                    double d2 = uI2.lO();
                    double d3 = uI2.lP();
                    double d4 = uI2.lQ();
                    Xk xk2 = db.minecraft.Vr().T((int)Math.floor(d2), (int)Math.floor(d3), (int)Math.floor(d4));
                    XX xX3 = yc2.k(xk2);
                    int n2 = xk2.ajm();
                    Pair<Integer, String> pair = bZZ.get(n2);
                    if (pair != null && xX3.alW() != null && xX3.alW().akD().isBlock() && pair.getB().equals(xX3.alW().akD().getName())) {
                        z.bdp();
                        bZZ.remove(n2);
                        bZY.remove(pair.getA());
                    }
                }
            };
            if (db.minecraft.isMainThread()) {
                runnable.run();
            } else {
                db.jp.m(runnable);
            }
        }
        super.onEvent(event);
    }

    private Xk c(Xk xk2, Xe xe2) {
        int n2 = xk2.getX();
        int n3 = xk2.getY();
        int n4 = xk2.getZ();
        switch (xe2) {
            case EAST: {
                ++n2;
                break;
            }
            case WEST: {
                --n2;
                break;
            }
            case SOUTH: {
                ++n4;
                break;
            }
            case NORTH: {
                --n4;
                break;
            }
            case UP: {
                ++n3;
                break;
            }
            case DOWN: {
                --n3;
            }
        }
        return db.minecraft.Vr().T(n2, n3, n4);
    }

    @Override
    protected void eF(boolean bl2) {
        if (!this.isEnabled()) {
            return;
        }
        boolean bl3 = bZX == 1;
        boolean bl4 = db.getInstance().fD().isOpen();
        String string = this.reversedText.isFalse() ? (bl4 ? "9999" : Integer.valueOf(bZX)) + " " + (bl3 ? LC.b("Block", new Object[0]) : LC.b("Blocks", new Object[0])) : LC.b("Blocks", new Object[0]) + ": " + (bl4 ? "9999" : Integer.valueOf(bZX));
        boolean bl5 = !this.graphicModeSettings.iG().isFalse() || !db.jn.Mm() || bl2;
        boolean bl6 = this.graphicModeSettings.iG().getValue();
        if (this.ccT == gb.TEXT) {
            this.bYX.setValue(String.valueOf(bZX));
            this.a(this.ccN, this.bYX);
        } else if (this.ccT == gb.GRAPHICS) {
            if (this.customModText.bia()) {
                this.customModText.bhR();
                this.c(this.customModText.bhT(), this.customModText.bhS(), bl5);
                this.customModText.a(this.aUF, bl2);
            } else {
                int n2 = this.ayg();
                int n3 = this.ayf();
                float f2 = this.graphicModeSettings.js().getValue().floatValue();
                if (f2 > 1.0f) {
                    float f3 = (float)Math.pow(f2 * 2.0f, 2.0);
                    n2 = (int)((float)n2 + 5.0f * f3);
                }
                this.c((int)((double)n2 * (this.getScaleY() / this.getScaleX())), n3, bl5);
                this.aUF.c(0.0f, 0.0f, n2, n3, this.graphicModeSettings.jg());
                this.a(0, 0, (int)((double)n2 * this.getScaleX()), (int)((double)n3 * this.getScaleY()), bl6, this.graphicModeSettings.jp().booleanValue(), new cq(this.bIW, string, (aCN)this.graphicModeSettings.ji()));
            }
            this.fe(bl5);
        }
    }

    public static void bdp() {
        ++bZX;
    }
}

