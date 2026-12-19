/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.mods.render;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.alo;
import net.badlion.a.axF;
import net.badlion.a.axG;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fR;
import net.badlion.a.h;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBX(bpW="4.3.2")
@aBP
public class BedwarsTweaks
extends aO<axG> {
    private final transient cx<MutableBoolean> refreshSettings = mutableBoolean -> this.refreshSettingsPage();
    @aBP
    private final MutableBoolean customizedTrapAlert = new MutableBoolean(false);
    @aBP
    private final MutableBoolean toggleSoundForTrap = new MutableBoolean(false);
    @aBP
    private final MutableBoolean movableTrapTitle = new MutableBoolean(false);
    @aBP
    private final aCN trapTextColor = new aCN(-43691);
    @aBP
    private final aCN trapSubTextColor = new aCN(-1);
    private transient boolean trapActivated;

    public BedwarsTweaks() {
        super(LC.cW("Tweaks"), LC.cW("Bedwars Tweaks & Upgrades"), false, Yv.HYPIXEL);
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cos);
    }

    @Override
    public void init() {
        this.addTitleBoxes();
        this.registerEvent(a.SOUND_EVENT);
        this.registerEvent(a.CHAT_RECEIVED);
        this.registerEvent(a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.customizedTrapAlert.setFalse();
        this.toggleSoundForTrap.setFalse();
        this.movableTrapTitle.setFalse();
        this.trapTextColor.setColor(-43691);
        this.trapTextColor.d(aCN.a.STATIC);
        this.trapSubTextColor.setColor(-1);
        this.trapSubTextColor.d(aCN.a.STATIC);
        this.clearChildren();
        this.addTitleBoxes();
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        Event event2;
        if (event instanceof fC) {
            this.trapTextColor.awq();
            this.trapSubTextColor.awq();
        }
        if (event instanceof fR && ((fR)(event2 = (fR)event)).lM().equals("mob.endermen.portal") && this.toggleSoundForTrap.isTrue() && this.trapActivated) {
            event2.setCancelled(true);
            this.trapActivated = false;
        }
        if (event instanceof eO) {
            String string;
            event2 = (eO)event;
            String string2 = ((eO)event2).kE().ajq();
            String string3 = string = db.getInstance().fr().is1_12AndUp() ? "" : "\u00a7r";
            if (string2.endsWith(" was set off!\u00a7r") || string2.toLowerCase(Locale.ROOT).startsWith(string + "\u00a7c\u00a7alarm trap set off by ")) {
                this.trapActivated = true;
            }
        }
    }

    @Override
    public h createDefaultBox() {
        return null;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        alo alo2 = new alo((YN)new Zh(LC.b("Customized Trap Alert", new Object[0]), this.customizedTrapAlert, mutableBoolean -> {
            if (mutableBoolean.isFalse()) {
                this.childMods.forEach(axG2 -> axG2.setEnabled(false));
            } else if (mutableBoolean.isTrue() && this.movableTrapTitle.isTrue()) {
                this.childMods.forEach(axG2 -> axG2.setEnabled(true));
            }
            this.refreshSettings.update((MutableBoolean)mutableBoolean);
        }), "bedwars_customized_trap_alert", this::refreshSettingsPage).b(this.customizedTrapAlert.isTrue(), new Zh(LC.b("Mute Alert Sound", new Object[0]), LC.b("Does not affect Alarm Sound trap", new Object[0]), this.toggleSoundForTrap), new Zh(LC.b("Movable Trap Title", new Object[0]), LC.b("This overwrites moveable titles in Animations Mod when traps are triggered", new Object[0]), this.movableTrapTitle, mutableBoolean -> this.childMods.forEach(axG2 -> axG2.setEnabled(mutableBoolean.booleanValue()))), new Zj(LC.b("Alert Primary Color", new Object[0]), this.trapTextColor), new Zj(LC.b("Alert Sub Color", new Object[0]), this.trapSubTextColor));
        yO2.a(YJ.GENERAL).a(new YN[]{alo2});
        return yO2.r(this);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.childMods.forEach(axG2 -> axG2.setEnabled(bl2 && this.customizedTrapAlert.isTrue() && this.movableTrapTitle.isTrue()));
    }

    public boolean isMovableTitles() {
        if (!this.isEnabled() || this.customizedTrapAlert.isFalse() || this.movableTrapTitle.isFalse()) {
            return false;
        }
        aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        aKv.b b2 = aKv2.bEb();
        return b2 != null && b2.beL() != null && b2.bEk() != null && b2.bEk().equalsIgnoreCase("bedwars");
    }

    private void addTitleBoxes() {
        if (this.childMods.isEmpty()) {
            this.addChild(new axG(axF.TITLE_TRAP));
            this.addChild(new axG(axF.SUBTITLE_TRAP));
            if (this.customizedTrapAlert.isTrue() && this.movableTrapTitle.isTrue()) {
                this.childMods.forEach(axG2 -> axG2.setEnabled(true));
            }
            this.unlock();
        }
        this.childMods.forEach(this::setPieceColor);
    }

    private void setPieceColor(axG axG2) {
        if (axG2.type == axF.TITLE_TRAP) {
            axG2.G(this.trapTextColor);
        } else if (axG2.type == axF.SUBTITLE_TRAP) {
            axG2.G(this.trapSubTextColor);
        }
    }

    public void setTitle(axF axF2, String string, int n2) {
        if (string != null && string.trim().isEmpty()) {
            string = null;
        }
        for (axG axG2 : this.childMods) {
            if (axG2.type != axF2) continue;
            axG2.setTitle(WY.stripColorCodesIncludingInvalid(string));
            axG2.setAlpha(n2);
            this.setPieceColor(axG2);
            break;
        }
    }

    public void clearTitle(axF axF2) {
        this.setTitle(axF2, null, 0);
    }
}

