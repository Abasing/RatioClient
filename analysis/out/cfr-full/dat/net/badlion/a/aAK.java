/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aal;
import net.badlion.a.aam;
import net.badlion.a.aan;
import net.badlion.a.aaq;
import net.badlion.a.aeK;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class aak
extends Ys {
    @aBP
    private boolean legacy;
    @aBP
    private final MutableBoolean enableAllGlints = new MutableBoolean(true);
    @aBP
    private final aCN glintColor = new aCN(-8372020);
    @aBP
    private final List<aeK> glintSettings = new ArrayList<aeK>();
    private static final aCN DEFAULT_COLOR = new aCN(-8372020);
    public static final String ENCH_GLINT_PATH = "blc/textures/enchanted_item_glint.png";
    protected transient boolean forceUpdate = true;

    public aak() {
        super(LC.cW("Enchant Glint"), LC.cW("Customize the enchantment glint effect"), true, Yv.VISUAL);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931740-Enchant-Glint-Mod");
        this.iconDimension = new aU(104, 91);
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(a.MOTION_UPDATE);
        this.registerEvent(a.RENDER_GAME);
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        String string = LC.b("Add Item Element", new Object[0]);
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Enchantment Glints", new Object[0]), this.enableAllGlints, new aal(this)), new Zj(LC.b("Glint Color", new Object[0]), this.glintColor, false).aoK());
        yO2.fg(LC.b("Item Glint Elements", new Object[0])).b("", new FC(this, f2, this.glintSettings, new aam(this), new aan(this))).b(string, (zu<?>)((AO)new AO(string).bT("mod-option-button")).f(new aaq(this)));
        this.glintColor.init();
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.glintColor.awq();
            for (aeK aeK2 : this.glintSettings) {
                aeK2.avS().awq();
            }
        }
        if (event instanceof fq) {
            this.legacy = false;
        }
        super.onEvent(event);
    }

    @Override
    public void reset() {
        super.reset();
        this.glintColor.setColor(-8372020);
        this.enableAllGlints.setValue(true);
        for (aeK aeK2 : new ArrayList<aeK>(this.glintSettings)) {
            this.deleteSetting(aeK2);
        }
        this.refreshSettingsPage();
    }

    public abstract boolean renderEffect(Object var1, Object var2, Object var3);

    public aCN getGlintColor() {
        return !this.isEnabled() ? DEFAULT_COLOR : this.glintColor;
    }

    public aCN getGlintColor(Object object) {
        if (!this.isEnabled()) {
            return DEFAULT_COLOR;
        }
        aeK aeK2 = this.getGlintSetting(object);
        return aeK2 != null ? aeK2.avS() : this.glintColor;
    }

    public boolean stackHasEnabledCustomSetting(Object object) {
        aeK aeK2 = this.getGlintSetting(object);
        return aeK2 != null && aeK2.isEnabled();
    }

    public aeK getGlintSetting(Object object) {
        for (aeK aeK2 : this.glintSettings) {
            if (aeK2.avR() == null || aeK2.avR().getItem() != object) continue;
            return aeK2;
        }
        return null;
    }

    protected void deleteSetting(aeK aeK2) {
        this.glintSettings.remove(aeK2);
    }

    public void setLegacy(boolean bl2) {
        this.legacy = bl2;
    }

    public boolean isLegacy() {
        return this.legacy;
    }

    public boolean isDisableAllGlints() {
        return this.isEnabled() && this.enableAllGlints.isFalse();
    }

    static /* synthetic */ MutableBoolean access$000(aak aak2) {
        return aak2.enableAllGlints;
    }

    static /* synthetic */ List access$100(aak aak2) {
        return aak2.glintSettings;
    }
}

