/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WD;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.Zo;
import net.badlion.a.Zp;
import net.badlion.a.Zt;
import net.badlion.a.aBP;
import net.badlion.a.abX;
import net.badlion.a.abY;
import net.badlion.a.abZ;
import net.badlion.a.aca;
import net.badlion.a.acb;
import net.badlion.a.db;
import net.badlion.a.fY;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class abW
extends Ys {
    private static boolean aVL = false;
    private transient boolean aVM = false;
    private transient boolean aVN = false;
    private transient float aVO = 0.0f;
    @aBP
    private final MutableDouble defaultZoomFactor = new MutableDouble(4.0);
    @aBP
    private final MutableBoolean adaptiveSensitivity = new MutableBoolean(true);
    @aBP
    private final MutableDouble adaptiveSensitivityRatio = new MutableDouble(1.0);
    @aBP
    private final MutableBoolean smoothMoving = new MutableBoolean(true);
    @aBP
    private final MutableBoolean scrollToZoomIn = new MutableBoolean(true);
    @aBP
    private final MutableDouble scrollZoomInSpeed = new MutableDouble(1.0);
    @aBP
    private final MutableBoolean smoothZoom = new MutableBoolean(true);
    @aBP
    private final Xv.a zoomKeybindKeyToSave = Xv.a.KEY_UNKNOWN;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final az useOptifineZoom = new az(false);
    @aBP
    private final gm zoomKeybind = new gm(Xv.a.KEY_O, false, false, false);
    @aBP
    private final MutableBoolean zoomKeybindToggle = new MutableBoolean(false);
    private transient int aVP;
    private transient boolean aVQ = false;
    private transient float aVR = 0.0f;
    private transient long lastSmoothUpdate = -1L;
    private transient float aVS = Float.MIN_VALUE;
    private transient boolean aVT = false;

    public abW() {
        super(LC.cW("Zoom"), LC.cW("Use a key to lower your FOV and zoom in"), false, Yv.POPULAR, Yv.PVP);
        this.iconDimension = new aU(79, 79);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917120-Zoom-Mod");
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        WD wD2;
        if (!this.migratedKeys) {
            this.zoomKeybind.b(this.zoomKeybindKeyToSave);
            this.migratedKeys = true;
        }
        if ((wD2 = db.minecraft.getGameSettings().et("of.key.zoom")) != null) {
            Xv.a a2 = db.jG.dL(wD2.getKeyCode());
            if (a2 != Xv.a.KEY_UNKNOWN) {
                this.aVP = wD2.getKeyCode();
                aVL = true;
                if (this.zoomKeybind.mh() == Xv.a.KEY_UNKNOWN) {
                    this.zoomKeybind.b(db.jG.dL(this.aVP));
                }
            }
        } else {
            this.useOptifineZoom.a(false, LC.b("This setting is only available when using Optifine.", new Object[0]));
        }
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Zoom", new Object[0]), LC.b("Zoom Keybind", new Object[0]), this.zoomKeybind, new abX(this)));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yQ2.a(new Zp(LC.b("Badlion Zoom", new Object[0]), this.zoomKeybind), new Zh(LC.b("Use Optifine Zoom", new Object[0]), LC.b("Uses the Optifine keybind and zoom instead of BLC. Doesn't support mulit-keybinds or BLC Zoom Mod features.", new Object[0]), this.useOptifineZoom, new abY(this)));
        if (this.useOptifineZoom.isTrue() && aVL) {
            yQ2.a(new YN[]{new Zt(LC.b("Optifine Zoom", new Object[0]), db.minecraft.getGameSettings().et("of.key.zoom"), new abZ(this))});
            return yO2.r(this);
        }
        yQ2.a(new Zh(LC.b("Keybind (Toggle)", new Object[0]), LC.b("If enabled, the keybind will toggle the zoom state, meaning the key won't have to be held down to zoom", new Object[0]), this.zoomKeybindToggle, new aca(this)), new Zh(LC.b("Scroll to Zoom In Farther", new Object[0]), this.scrollToZoomIn), new Zh(LC.b("Smooth Camera Movement", new Object[0]), this.smoothMoving), new Zh(LC.b("Smooth Zoom", new Object[0]), this.smoothZoom), new Zl(LC.b("Scroll Zoom In Speed", new Object[0]), this.scrollZoomInSpeed, 0.1f, 10.0f, 0.1f));
        yQ2.a(new YN[]{new Zl(LC.b("Default Zoom", new Object[0]), new acb(this), this.defaultZoomFactor.floatValue(), 1.0f, 20.0f, 0.1f)});
        yO2.fg(LC.b("Sensitivity", new Object[0])).a(new YN[]{new Zo(LC.b("Zoom Mouse Sensitivity", new Object[0]), LC.b("A ratio of 1.0 means that at 2.0x zoom, your mouse sensitivity is halved, and so on. Higher ratio = higher sensitivity at lower zoom.", new Object[0]), this.adaptiveSensitivityRatio, 0.05f, 2.0f, 0.01f).P(this.adaptiveSensitivity)});
        return yO2.r(this);
    }

    @Override
    public void reset() {
        this.defaultZoomFactor.setValue(4.0);
        this.adaptiveSensitivity.setValue(true);
        this.adaptiveSensitivityRatio.setValue(1.0);
        this.scrollToZoomIn.setValue(true);
        this.scrollZoomInSpeed.setValue(1.0);
        this.smoothMoving.setValue(true);
        this.smoothZoom.setValue(true);
        this.zoomKeybindToggle.setValue(false);
        this.aVO = 0.0f;
        this.aVM = false;
        this.aVN = false;
        this.useOptifineZoom.setValue(false);
        if (!aVL) {
            this.useOptifineZoom.a(false, LC.b("This setting is only available when using Optifine.", new Object[0]));
        }
        this.zoomKeybind.reset();
        super.reset();
    }

    @Override
    public void init() {
        this.registerEvent(a.WORLD_RENDER);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled() || this.useOptifineZoom.isTrue() || this.smoothZoom.isFalse()) {
            return;
        }
        if (event instanceof fY) {
            float f2;
            boolean bl2 = this.aVT || this.zoomKeybind.mh() != Xv.a.KEY_UNKNOWN && this.zoomKeybind.matches();
            if (!(bl2 &= db.minecraft.US() == null) && !this.aVQ && this.aVR > 0.001f) {
                db.minecraft.getGameSettings().ec(false);
            }
            if (this.smoothMoving.isFalse()) {
                if (!bl2 && this.aVS != Float.MIN_VALUE) {
                    db.minecraft.getGameSettings().ct(this.aVS);
                    this.aVS = Float.MIN_VALUE;
                } else if (bl2) {
                    if (this.aVS == Float.MIN_VALUE) {
                        this.aVS = db.minecraft.getGameSettings().ahx();
                    }
                    if (this.adaptiveSensitivity.isTrue()) {
                        float f3 = this.defaultZoomFactor.floatValue() + this.aVO;
                        float f4 = db.minecraft.getGameSettings().ahm();
                        f2 = f4 / f3;
                        float f5 = this.aVS * (f2 / f4) * this.adaptiveSensitivityRatio.floatValue();
                        if (f5 <= 0.0f || f3 <= 1.0f) {
                            f5 = this.aVS;
                        }
                        db.minecraft.getGameSettings().ct(f5);
                    }
                }
            }
            long l2 = System.currentTimeMillis();
            f2 = 0.006f;
            if (this.lastSmoothUpdate != -1L) {
                long l3 = l2 - this.lastSmoothUpdate;
                if (!bl2) {
                    l3 *= -1L;
                }
                this.aVR += f2 * (float)l3;
            } else {
                this.aVR += f2;
            }
            this.aVR = Math.min(1.0f, Math.max(0.0f, this.aVR));
            this.lastSmoothUpdate = l2;
        }
    }

    public float asw() {
        if (this.aVM || this.smoothZoom.isFalse()) {
            return this.defaultZoomFactor.floatValue();
        }
        return 1.0f + Math.max(1.0f, this.defaultZoomFactor.floatValue() - 1.0f) * this.aVR * this.aVR * this.aVR;
    }

    public boolean asx() {
        if (this.smoothMoving.isTrue()) {
            if (this.smoothZoom.isFalse()) {
                return true;
            }
            return this.aVT || this.zoomKeybind.mh() != Xv.a.KEY_UNKNOWN && this.zoomKeybind.matches();
        }
        return false;
    }

    public boolean asy() {
        return this.aVM;
    }

    public boolean isPressed() {
        if (!this.isEnabled() || this.useOptifineZoom.isTrue()) {
            return false;
        }
        if (this.smoothZoom.isFalse()) {
            return this.aVT || this.zoomKeybind.mh() != Xv.a.KEY_UNKNOWN && this.zoomKeybind.matches();
        }
        return this.aVR != 0.0f;
    }

    public void eJ(boolean bl2) {
        this.aVN = bl2;
    }

    public boolean asz() {
        return this.aVN;
    }

    public void cN(float f2) {
        this.aVO = f2;
    }

    public float asA() {
        if (this.smoothZoom.isFalse()) {
            return this.aVO;
        }
        return this.aVO * this.aVR * this.aVR * this.aVR;
    }

    public boolean A(double d2) {
        if (this.isEnabled() && this.scrollToZoomIn.isTrue() && this.isPressed()) {
            this.aVO = d2 > 0.0 ? (float)((double)this.aVO + this.scrollZoomInSpeed.getValue()) : (float)((double)this.aVO - this.scrollZoomInSpeed.getValue());
            this.a(this.defaultZoomFactor);
            return false;
        }
        return true;
    }

    public void a(MutableDouble mutableDouble) {
        if (mutableDouble.floatValue() + this.aVO < 1.0f) {
            this.aVO = -mutableDouble.floatValue() + 1.0f;
        }
        if (this.aVO > 50.0f) {
            this.aVO = 50.0f;
        }
    }

    public void eK(boolean bl2) {
        this.aVQ = bl2;
    }

    public boolean asB() {
        return this.aVQ;
    }

    public boolean asC() {
        if (!this.isEnabled()) {
            return true;
        }
        return this.useOptifineZoom.booleanValue();
    }

    static /* synthetic */ MutableBoolean a(abW abW2) {
        return abW2.zoomKeybindToggle;
    }

    static /* synthetic */ boolean a(abW abW2, boolean bl2) {
        abW2.aVT = bl2;
        return abW2.aVT;
    }

    static /* synthetic */ boolean b(abW abW2) {
        return abW2.aVT;
    }

    static /* synthetic */ int a(abW abW2, int n2) {
        abW2.aVP = n2;
        return abW2.aVP;
    }

    static /* synthetic */ boolean b(abW abW2, boolean bl2) {
        abW2.aVM = bl2;
        return abW2.aVM;
    }

    static /* synthetic */ MutableDouble c(abW abW2) {
        return abW2.defaultZoomFactor;
    }
}

