/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fq;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aar
extends Ys {
    @aBP
    private MutableBoolean f5MenuOption = new MutableBoolean(false);
    @aBP
    private Xv.a keyBind = Xv.a.KEY_LMENU;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private gm toggleKeybind = new gm(Xv.a.KEY_LMENU, false, false, false);
    @aBP
    @aBX(bpW="3.18.2")
    private MutableBoolean togglePerspective = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.18.2")
    private MutableBoolean smoothCamera = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.18.2")
    private a start = a.BACK;
    private transient int lastPov = -1;
    protected static float prevUnlockedYaw = 0.0f;
    protected static float prevUnlockedPitch = 0.0f;
    protected static float unlockedYaw = 0.0f;
    protected static float unlockedPitch = 0.0f;
    public static boolean unlocked = false;
    private transient boolean keybindWasHeld = false;
    private transient boolean state = false;
    private transient float smoothProgress = 0.5f;
    private transient float smoothProgressPrev = 0.5f;
    private transient long lastSmoothUpdate = -1L;

    public aar() {
        super(LC.cW("Perspective"), LC.cW("View your player from 360 degrees"), false, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991119-Perspective-Mod");
        this.names.addAll(Arrays.asList("360", "Freelook", "F5"));
        this.iconDimension = new aU(106, 86);
        this.forceAddMod = true;
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.keyBind);
            this.migratedKeys = true;
        }
        this.toggleKeybind.c(Xv.a.KEY_LMENU);
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Perspective", new Object[0]), LC.b("Perspective Keybind", new Object[0]), this.toggleKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue()) {
                this.state = !this.state;
                return true;
            }
            return false;
        })));
    }

    @Override
    public void reset() {
        this.f5MenuOption.setValue(false);
        this.toggleKeybind.reset();
        this.togglePerspective.setValue(false);
        this.smoothCamera.setValue(false);
        this.start = a.BACK;
        this.state = false;
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("F5 Menu", new Object[0]), LC.b("Add an extra F5 mode to look around unlocked.", new Object[0]), this.f5MenuOption), new Zp(LC.b("Perspective Keybind", new Object[0]), this.toggleKeybind), new Zh(LC.b("Toggle Perspective", new Object[0]), this.togglePerspective, mutableBoolean -> {
            this.state = false;
        }), new Zh(LC.b("Smooth Camera", new Object[0]), this.smoothCamera, mutableBoolean -> {
            this.lastSmoothUpdate = -1L;
        }), new Ze<a>(LC.b("Perspective Start", new Object[0]), this.start, a.values(), a2 -> {
            this.start = a2;
        }, a::getDisplay));
        return yO2.r(this);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.state = false;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
        this.state = false;
        super.init();
    }

    @Override
    public boolean isEnabled() {
        UP uP2 = db.minecraft.UP();
        return super.isEnabled() || uP2 != null && uP2.cB();
    }

    public boolean isActuallyEnabled() {
        return super.isEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (db.minecraft.UP() == null && event instanceof fT) {
            this.state = false;
            this.lastSmoothUpdate = -1L;
        }
        if (event instanceof fq) {
            boolean bl2 = unlocked;
            boolean bl3 = db.minecraft.UP().cB();
            int n2 = db.minecraft.getGameSettings().ahf();
            if (this.isEnabled() && (n2 == 3 || db.minecraft.Vi())) {
                boolean bl4 = this.isPressed();
                if ((n2 == 3 || bl4) && bl4) {
                    this.keybindWasHeld = true;
                }
                if (!unlocked) {
                    if (bl4) {
                        if (this.gameInstance.getGameSettings().ahf() != 3) {
                            this.lastPov = this.gameInstance.getGameSettings().ahf();
                            this.gameInstance.getGameSettings().dv(1);
                        }
                        unlocked = true;
                        prevUnlockedYaw = this.gameInstance.Vj().WG();
                        prevUnlockedPitch = this.gameInstance.Vj().WH();
                        unlockedYaw = this.gameInstance.Vj().WG();
                        unlockedPitch = this.gameInstance.Vj().WH();
                        if (bl3 || this.start == a.FRONT) {
                            prevUnlockedYaw -= 180.0f;
                            unlockedYaw -= 180.0f;
                            prevUnlockedPitch = -prevUnlockedPitch;
                            unlockedPitch = -unlockedPitch;
                        }
                        db.minecraft.Vk();
                    }
                } else if (!bl4) {
                    if (this.keybindWasHeld) {
                        this.keybindWasHeld = false;
                        if (this.lastPov >= 0 && this.lastPov < 3) {
                            this.gameInstance.getGameSettings().dv(this.lastPov);
                            this.lastPov = -1;
                        } else {
                            this.gameInstance.getGameSettings().dv(0);
                        }
                    }
                    unlocked = false;
                    this.gameInstance.Vk();
                } else if (n2 == 0) {
                    this.lastPov = 0;
                    this.gameInstance.getGameSettings().dv(1);
                }
            } else if (unlocked) {
                if (this.lastPov != -1) {
                    this.gameInstance.getGameSettings().dv(this.lastPov);
                    this.lastPov = -1;
                } else {
                    this.gameInstance.getGameSettings().dv(0);
                }
                unlocked = false;
                this.gameInstance.Vk();
            }
            if (bl2 != unlocked) {
                this.smoothProgressPrev = this.lastPov != 0 ? 1.0f : 0.5f;
                this.smoothProgress = this.smoothProgressPrev;
            }
        }
        if (this.smoothCamera.isTrue() && event instanceof fY) {
            long l2 = System.currentTimeMillis();
            float f2 = 0.004f;
            if (this.lastSmoothUpdate != -1L) {
                long l3 = l2 - this.lastSmoothUpdate;
                this.smoothProgress += f2 * (float)l3;
            } else {
                this.smoothProgress += f2;
            }
            this.smoothProgress = Math.min(1.0f, Math.max(0.0f, this.smoothProgress));
            this.lastSmoothUpdate = l2;
        }
        super.onEvent(event);
    }

    public boolean isF5MenuOption() {
        return this.f5MenuOption.getValue();
    }

    public gm getToggleKeybind() {
        return this.toggleKeybind;
    }

    public boolean isPressed() {
        if (!this.isEnabled()) {
            return false;
        }
        return this.toggleKeybind.mh() != Xv.a.KEY_UNKNOWN && this.toggleKeybind.matches() || this.gameInstance.getGameSettings().ahf() == 3 || this.togglePerspective.isTrue() && this.state;
    }

    public static float getSmoothProgress(float f2) {
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (yl2 == null) {
            return 1.0f;
        }
        aar aar2 = yl2.getPerspective();
        if (!aar2.smoothCamera.isTrue() || !aar2.isActuallyEnabled()) {
            return 1.0f;
        }
        float f3 = 1.0f * aar2.smoothProgress * aar2.smoothProgress * aar2.smoothProgress;
        float f4 = aar2.smoothProgressPrev + (f3 - aar2.smoothProgressPrev) * f2;
        aar2.smoothProgressPrev = f3;
        return f4;
    }

    public static enum a {
        BACK(LC.cW("Back")),
        FRONT(LC.cW("Front"));

        private final String display;

        private a(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return LC.translate(this.display, new Object[0]);
        }
    }
}

