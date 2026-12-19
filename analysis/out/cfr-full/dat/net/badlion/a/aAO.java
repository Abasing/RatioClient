/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aKv;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.fj;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBX(bpW="3.9")
public class aaO
extends Ys {
    private static final String aTL = "/who";
    private static final String aTM = "/map";
    @aBP
    private final MutableBoolean runAutoMap = new MutableBoolean(false);

    public aaO() {
        super(LC.cW("AutoWho"), LC.cW("Automatically type /who when joining Bedwars"), false, Yv.HYPIXEL);
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.HYPIXEL_CHANGE_LOCATION);
    }

    @Override
    public void reset() {
        super.reset();
        this.runAutoMap.setValue(false);
        this.refreshSettingsPage();
    }

    @Override
    public void onEvent(Event event) {
        if (!(this.isEnabled() && this.getActiveModProfile().getHypixelDetector().atA() && event instanceof fj)) {
            return;
        }
        fj fj2 = (fj)event;
        aKv.b b2 = fj2.kQ();
        if (b2 == null || b2.bEk() == null) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        Vg vg2 = uP2.YF().cJ(8);
        if (vg2.isEmpty() || vg2.kC() == null) {
            return;
        }
        if (vg2.kC().aaz() && b2.bEk().equals("BEDWARS") && b2.beL() != null) {
            this.fj(aTL);
            if (this.runAutoMap.isTrue()) {
                this.fj(aTM);
            }
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Auto Map", new Object[0]), LC.b("Run the command {0} when the game starts.", aTM), this.runAutoMap)});
        return yO2.r(this);
    }

    private void fj(String string) {
        db.getInstance().fs().push(string);
    }
}

