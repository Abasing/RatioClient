/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.gc;
import net.badlion.clientcommon.util.aj;
import net.badlion.clientcommon.util.ak;
import net.badlion.clientcommon.util.al;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBN
public class eh {
    @Deprecated
    private al<Float> guiScaling = new al<Float>(Float.valueOf(100.0f));
    private ak textShadow = new ak(true);
    private ak fancyFont = new ak(false);
    private ak vanillaFont = new ak(false);
    private aj prefixColor = new aj(-22016);
    private aj bracketsColor = new aj(-5592406);
    private aj valueColor = new aj(-1);
    private aj underlineColor = new aj(-8882056);
    private aj italicColor = new aj(-8882056);
    private aj boldColor = new aj(-8882056);
    private al<gc> formattingMode = new al<gc>(gc.MODE_1);
    private ak showPrefix = new ak(true);
    private aj textBracketsColor = new aj(-1, false);

    public eh() {
        this.textBracketsColor.P(new aCN(-1, false));
    }

    public ak jl() {
        return this.textShadow;
    }

    public ak jm() {
        return this.fancyFont;
    }

    public ak jn() {
        return this.vanillaFont;
    }

    public MutableBoolean jp() {
        if (db.eX()) {
            dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            return dF2.getLiteTextShadow();
        }
        return this.textShadow;
    }

    public MutableBoolean iG() {
        if (db.eX()) {
            dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            return dF2.getLiteFancyFont();
        }
        return this.fancyFont;
    }

    public MutableBoolean jq() {
        if (db.eX()) {
            dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            return dF2.getLiteVanillaFont();
        }
        return this.vanillaFont;
    }

    public aj jJ() {
        return this.prefixColor;
    }

    public aj jj() {
        return this.bracketsColor;
    }

    public aj jK() {
        return this.valueColor;
    }

    public aj jL() {
        return this.underlineColor;
    }

    public aj jM() {
        return this.italicColor;
    }

    public aj jN() {
        return this.boldColor;
    }

    public al<gc> jO() {
        return this.formattingMode;
    }

    public ak jP() {
        return this.showPrefix;
    }

    public aj jQ() {
        return this.textBracketsColor;
    }

    public eh jR() {
        eh eh2 = new eh();
        eh2.guiScaling.a(this.guiScaling);
        eh2.textShadow.ao(this.textShadow);
        eh2.fancyFont.ao(this.fancyFont);
        eh2.vanillaFont.ao(this.vanillaFont);
        eh2.prefixColor.P(this.prefixColor);
        eh2.bracketsColor.P(this.bracketsColor);
        eh2.valueColor.P(this.valueColor);
        eh2.underlineColor.P(this.underlineColor);
        eh2.italicColor.P(this.italicColor);
        eh2.boldColor.P(this.boldColor);
        eh2.formattingMode.a(this.formattingMode);
        eh2.showPrefix.ao(this.showPrefix);
        eh2.textBracketsColor.P(this.textBracketsColor);
        return eh2;
    }
}

