/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.dh;
import net.badlion.a.fC;
import net.badlion.a.fJ;
import net.badlion.a.fM;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class abi
extends bF {
    private transient MutableInt renderStringId = new MutableInt(-1);
    private transient auh aUF = new auh(this);
    @aBP
    private MutableBoolean showText = new MutableBoolean(true);
    @aBP
    private MutableBoolean fancyFont = new MutableBoolean(true);
    @aBP
    private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
    @aBP
    private aCN labelColor = new aCN(-1);

    public abi() {
        super(LC.cW("Minecraft Monday"), LC.cW("Turn off all mods at once"), false, new Yv[0]);
        this.setShowInModslist(db.getInstance().getWrapper().getPermissions().contains("famous"));
        this.iconDimension = new aU(95, 42);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.SERVER_JOIN);
        this.registerEvent(a.SINGLEPLAYER_JOIN);
        if (this.isEnabled()) {
            this.aqO();
        }
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (bl2) {
            this.aqO();
        }
    }

    @Override
    public void onEvent(Event event) {
        if ((event instanceof fJ || event instanceof fM) && this.isEnabled()) {
            this.aqO();
        }
        if (event instanceof fC && this.isEnabled() && this.showText.isTrue()) {
            this.backgroundColor.awq();
            this.labelColor.awq();
            boolean bl2 = this.fancyFont.getValue() != false || !db.jn.Mm() || ((fC)event).lw();
            this.fd(bl2);
            this.aUF.c(0.0f, 0.0f, 90.0f, 12.0f, this.backgroundColor);
            if (!this.fancyFont.getValue().booleanValue()) {
                if (!((fC)event).lw() && db.jn.Mm()) {
                    db.jn.a(this.renderStringId, LC.translate("Minecraft Monday", new Object[0]), 6, 3, this.labelColor, false);
                } else {
                    db.minecraft.UO().a(LC.translate("Minecraft Monday", new Object[0]), 6, 3, this.labelColor, false, false);
                }
            } else {
                db.badlionFontRenderer.a(2.0f, 1.0f, LC.translate("Minecraft Monday", new Object[0]), 11.0f, h.a.TITLE, this.labelColor, true);
            }
            this.fe(bl2);
            if (bl2) {
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        super.onEvent(event);
    }

    private void aqO() {
        dh dh2 = db.getInstance().getWrapper();
        for (Yq yq2 : dh2.getActiveModProfile().getAllMods()) {
            if (yq2 == this || !(yq2 instanceof Ys)) continue;
            boolean bl2 = ((Ys)yq2).isEnabledByDefault();
            if (bl2) {
                yq2.setForceEnabled(true);
                yq2.setForceDisabled(false);
                continue;
            }
            yq2.setForceEnabled(false);
            yq2.setForceDisabled(true);
        }
    }
}

