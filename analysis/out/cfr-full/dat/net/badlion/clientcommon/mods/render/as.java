/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.KN;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.at;
import net.badlion.clientcommon.util.aU;

public class as
extends Ys {
    @aBP
    private String currentMCFont = "Default";

    public as() {
        super(LC.cW("Custom Fonts"), LC.cW("Choose alternative fonts for MC"), false, new Yv[0]);
        this.iconDimension = new aU(73, 80);
    }

    @Override
    public void init() {
        if (this.isEnabled()) {
            List<KN.a> list = db.customFontManager.Lu().get(this.currentMCFont);
            if (list != null) {
                db.customFontManager.s(list);
            }
        } else {
            db.customFontManager.s(null);
        }
        super.init();
    }

    @Override
    public void reset() {
        this.currentMCFont = "Default";
        db.customFontManager.s(null);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        String[] stringArray = db.customFontManager.Lu().keySet().toArray(new String[0]);
        yO2.a(YJ.GENERAL).a(new YN[]{new Ze<String>(LC.b("MC Font", new Object[0]), this.currentMCFont, stringArray, new at(this))});
        return yO2.r(this);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (bl2) {
            List<KN.a> list = db.customFontManager.Lu().get(this.currentMCFont);
            if (list != null) {
                db.customFontManager.s(list);
            }
        } else {
            db.customFontManager.s(null);
        }
    }

    @Override
    public void setForceDisabled(boolean bl2) {
        super.setForceDisabled(bl2);
        if (bl2) {
            db.customFontManager.s(null);
        } else {
            List<KN.a> list = db.customFontManager.Lu().get(this.currentMCFont);
            if (list != null) {
                db.customFontManager.s(list);
            }
        }
    }

    @Override
    public boolean isForceDisabled() {
        return super.isForceDisabled() || db.getInstance().fr().is1_17AndUp();
    }

    static /* synthetic */ String a(as as2, String string) {
        as2.currentMCFont = string;
        return as2.currentMCFont;
    }
}

