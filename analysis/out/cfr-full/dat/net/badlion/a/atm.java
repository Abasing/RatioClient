/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.WD;
import net.badlion.a.Xv;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fQ;
import net.badlion.a.fp;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.gy;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class atm
extends bF {
    private transient boolean bYU;
    private transient int bYV = 0;
    private transient boolean bYW;
    @aBP
    private a toggleSneakRenderMode = a.CLASSIC;
    @aBP
    private final MutableBoolean useSeparateToggleButtons = new MutableBoolean(false);
    @aBP
    private final Xv.a toggleSneakKey = Xv.a.KEY_UNKNOWN;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final gm toggleKeybind = new gm();
    @aBP
    private String sneakingText = "Sneaking";
    @aBP
    private boolean warned;
    @aBP
    private final az inventorySneak = new az(false);
    @aBP
    private final MutableBoolean indicator = new MutableBoolean(true);
    private final transient gp bYX = new gp("ToggleSneak");

    public atm() {
        super(LC.cW("ToggleSneak"), LC.cW("Toggle your sneak key"), false, Yv.PVP);
        this.setShowInModslist(false);
        this.a(gb.GRAPHICS, gb.TEXT);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.toggleKeybind.b(this.toggleSneakKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("ToggleSneak", new Object[0]), LC.b("Toggle Sneak Key", new Object[0]), this.toggleKeybind, null));
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
        this.registerEvent(net.badlion.clientcommon.event.a.SNEAK_EVENT);
        super.init();
    }

    @Override
    protected boolean bcl() {
        return true;
    }

    @Override
    public void reset() {
        for (a a2 : a.values()) {
            a2.reset();
        }
        this.toggleSneakRenderMode = a.CLASSIC;
        this.toggleKeybind.reset();
        this.sneakingText = LC.cW("Sneaking");
        this.warned = false;
        this.inventorySneak.setValue(false);
        this.indicator.setValue(true);
        this.useSeparateToggleButtons.setValue(false);
        super.reset();
        this.bfz();
    }

    @Override
    public f aDS() {
        if (this.ccT == gb.TEXT) {
            return super.aDS();
        }
        return this.toggleSneakRenderMode.defaultBox;
    }

    @Override
    public boolean isEnabled() {
        return db.getInstance().getWrapper().getActiveModProfile().getToggleSprint().isEnabled() && super.isEnabled();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        if (!this.isEnabled()) {
            this.bYU = false;
            super.onEvent(event);
            return;
        }
        if (event instanceof fp) {
            object = (fp)event;
            WD wD2 = db.minecraft.getGameSettings().agL();
            if (db.minecraft.US() == null && !db.minecraft.UP().XM()) {
                if (((fp)object).isPressed()) {
                    if (((fp)object).kO() == wD2.getKeyCode() && !db.minecraft.UP().YL()) {
                        this.bYW = true;
                        this.bYV = 0;
                        if (!this.useSeparateToggleButtons.booleanValue()) {
                            this.bYU = !this.bYU;
                        }
                    } else if (this.useSeparateToggleButtons.booleanValue() && this.toggleKeybind.aa(((fp)object).kO())) {
                        boolean bl2 = this.bYU = !this.bYU;
                        if (!this.bYU) {
                            wD2.setPressed(false);
                        }
                    }
                } else if (((fp)object).kO() == wD2.getKeyCode()) {
                    this.bYW = false;
                    if (this.bco()) {
                        ((fp)object).setPressed(true);
                        ((Event)object).setCancelled(true);
                    }
                }
            }
        }
        if (event instanceof fq) {
            object = db.minecraft.getGameSettings().agL();
            if (this.bYW && db.minecraft.US() == null) {
                this.bYV = Math.min(20, ++this.bYV);
            } else if (!this.bcr()) {
                this.bYV = 0;
            }
            if (this.bcr()) {
                if (this.bYW) {
                    this.bYU = false;
                }
                if (this.bcr() && !db.minecraft.UP().lL()) {
                    this.bYV = 0;
                }
            }
            if (this.bco() && this.bcn()) {
                object.setPressed(true);
            }
            if (db.minecraft.UP().YL() && this.bYU && db.minecraft.UP().lL()) {
                object.setPressed(false);
                this.bYU = false;
            }
        }
        if (event instanceof fQ) {
            object = (fQ)event;
            if (this.bco() && this.bcn()) {
                ((fQ)object).E(true);
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean apH() {
        return this.indicator.isTrue();
    }

    public String bcm() {
        return this.kq(this.sneakingText);
    }

    private String kq(String string) {
        String string2 = LC.translate(string, new Object[0]);
        if (this.bcp()) {
            return LC.b("[{0} (Toggled)]", string2);
        }
        if (this.bco()) {
            return LC.b("[{0} (Toggled)]", string2);
        }
        if (this.bcr() && db.minecraft.UP().lL()) {
            return LC.b("[{0} (Key Held)]", string2);
        }
        return null;
    }

    private boolean bcn() {
        return db.minecraft.US() == null || this.bcq();
    }

    public boolean bco() {
        return this.bYU;
    }

    private boolean bcp() {
        return db.getInstance().fD().isOpen() || this.ccN;
    }

    private boolean bcq() {
        return this.inventorySneak.booleanValue();
    }

    public boolean bcr() {
        return this.bYV >= 10;
    }

    public String bcs() {
        return this.sneakingText;
    }

    public void kr(String string) {
        this.sneakingText = string;
    }

    public gm getToggleKeybind() {
        return this.toggleKeybind;
    }

    public az bct() {
        return this.inventorySneak;
    }

    public boolean bcu() {
        return this.warned;
    }

    public void gh(boolean bl2) {
        this.warned = bl2;
    }

    public MutableBoolean bcv() {
        return this.indicator;
    }

    public void ks(String string) {
        float f2;
        float f3;
        if (this.sneakingText.equals(string)) {
            return;
        }
        this.ccN = true;
        String string2 = this.bYX.getPrefix();
        String string3 = this.textModeSettings.jO().getValue().formatString(string2, this.bcm());
        String string4 = this.textModeSettings.jO().getValue().formatString(string2, this.kq(string));
        if (this.graphicModeSettings.iG().isTrue()) {
            f3 = db.badlionFontRenderer.a(string3, 10.0f, h.a.TITLE);
            f2 = db.badlionFontRenderer.a(string4, 10.0f, h.a.TITLE);
        } else {
            f3 = db.minecraft.UO().cq(string3);
            f2 = db.minecraft.UO().cq(string4);
        }
        this.ccN = false;
        double d2 = f2 - f3;
        d2 *= 2.0;
        if (this.box instanceof i) {
            gy.a((i)this.box);
        }
        this.box.setSize((int)Math.round((double)this.box.getWidth() + d2), this.box.getHeight());
        this.toggleSneakRenderMode.defaultBox.setSize(Math.round(f2 * 2.0f), this.toggleSneakRenderMode.defaultBox.getHeight());
        this.sneakingText = string;
    }

    public static enum a {
        CLASSIC(215, 17),
        ICONS(92, 74);

        private final int width;
        private final int height;
        public final f defaultBox;

        private a(int n3, int n4) {
            this.width = n3;
            this.height = n4;
            this.defaultBox = new b(l.TOP_CENTER, 0.5f, 0.0f, n3, n4, 1920, 1080);
        }

        public void reset() {
            this.defaultBox.setSize(this.width, this.height);
        }
    }
}

