/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.Xv;
import net.badlion.a.Xw;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.abl;
import net.badlion.a.abm;
import net.badlion.a.abn;
import net.badlion.a.aeW;
import net.badlion.a.aeX;
import net.badlion.a.db;
import net.badlion.a.eS;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.nB;
import net.badlion.a.yM;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class abk
extends Ys {
    @aBP
    private Xv.a openMenuKeybind = Xv.a.KEY_SEMICOLON;
    @aBP
    private Xv.a secondaryIngameKeybind = Xv.a.KEY_UNKNOWN;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private gm openKeybind = new gm(Xv.a.KEY_SEMICOLON, false, false, false);
    @aBP
    private gm secondaryKeybind = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
    @aBP
    private MutableBoolean allowShiftRightClick = new MutableBoolean(false);
    @aBP
    private MutableBoolean enableChatCommand = new MutableBoolean(true);

    public abk() {
        super(LC.cW("Name History"), LC.cW("Check the name history of a player."), false, new Yv[0]);
        this.iconDimension = new aU(57, 80);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.openKeybind.b(this.openMenuKeybind);
            this.secondaryKeybind.b(this.secondaryIngameKeybind);
            this.migratedKeys = true;
        }
        this.openKeybind.c(Xv.a.KEY_SEMICOLON);
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Name History", new Object[0]), LC.b("Open Menu", new Object[0]), this.openKeybind, new abl(this)));
        yr2.a(new gn(LC.b("Name History", new Object[0]), LC.b("Secondary Key (HOLD)", new Object[0]), this.secondaryKeybind, null));
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zp(LC.b("Open Menu", new Object[0]), this.openKeybind), new Zp(LC.b("Secondary Key (HOLD)", new Object[0]), this.secondaryKeybind), new Zh(LC.b("Hold hotkey + right click on player shows history", new Object[0]), this.allowShiftRightClick), new Zh(LC.b("Enable /namehistory chat command", new Object[0]), this.enableChatCommand));
        return yO2.r(this);
    }

    @Override
    public void init() {
        super.init();
        db.minecraft.Vl().a(new aeX(this));
        this.registerEvent(a.CLICK_MOUSE);
    }

    @Override
    public void reset() {
        this.openKeybind.reset();
        this.secondaryKeybind.reset();
        this.allowShiftRightClick.setValue(false);
        this.enableChatCommand.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        boolean bl2;
        UI uI2;
        Xw xw2;
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof eS && this.allowShiftRightClick.booleanValue() && ((eS)event).kI() == 1 && !db.getInstance().fD().isOpen() && (xw2 = db.minecraft.UU()) != null && (uI2 = xw2.ajV()) != null && uI2.Wz() && !uI2.lb() && (bl2 = db.minecraft.isKeyDown(db.jG.j(this.secondaryKeybind.mh()))) && this.secondaryKeybind.matches()) {
            String string = uI2.WI().toString().replace("-", "");
            db.jp.l(new abm(this, string));
        }
    }

    private void aqQ() {
        yM yM2;
        if (!db.getInstance().fD().isOpen() && (yM2 = db.getInstance().fI().f(new nB(null))) != null) {
            yM2.focus();
        }
    }

    public void a(ArrayList<aeW> arrayList, String string) {
        db.minecraft.q(new abn(this, string, arrayList));
    }

    public MutableBoolean aqR() {
        return this.enableChatCommand;
    }

    static /* synthetic */ void a(abk abk2) {
        abk2.aqQ();
    }
}

