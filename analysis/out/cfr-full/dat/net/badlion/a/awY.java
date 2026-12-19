/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YK;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.awB;
import net.badlion.a.awz;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class awy
extends bF {
    @aBP
    aCN textColor = new aCN(-1);
    @aBP
    awz.a displayMode = awz.a.ICON;
    @aBP
    @aBX(bpW="4.4.1")
    aCN hungerBarOverlayColor = new aCN(-1192156);
    @aBP
    @aBX(bpW="4.4.1")
    MutableBoolean itemHoverStat = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.4.1")
    a mode = a.MODERN;
    private final transient awB ckO;
    private final transient awz ckP;

    public awy() {
        super(LC.cW("Saturation"), LC.cW("Display your saturation level"), false, Yv.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991139-Saturation-Mod");
        this.iconDimension = new aU(114, 114);
        this.names.addAll(Arrays.asList("Food", "Hunger"));
        this.cdb = true;
        this.horizontalAlignment = null;
        this.verticalAlignment = null;
        this.ckP = new awz(this);
        this.ckO = new awB(this);
    }

    @Override
    public Set<YK> getModTags() {
        HashSet<YK> hashSet = new HashSet<YK>();
        hashSet.add(YK.PVE);
        hashSet.add(YK.FACTIONS);
        hashSet.add(YK.UHC);
        return hashSet;
    }

    @Override
    public void init() {
        super.init();
        this.ckP.init();
    }

    @Override
    public void reset() {
        this.mode = a.MODERN;
        this.ckP.reset();
        this.ckO.reset();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.NONE).a(new YN[]{new Ze<a>(LC.b("Mode", new Object[0]), this.mode, a.values(), this::a, a::getDisplayName)});
        if (this.mode == a.LEGACY) {
            this.ckP.b(yO2);
        } else {
            this.ckO.b(yO2);
        }
        return yO2.r(this);
    }

    private void a(a a2) {
        if (this.mode == a2) {
            return;
        }
        this.mode = a2;
        if (a2 == a.MODERN) {
            f f2 = this.mz();
            this.getActiveModProfile().unregisterBox(f2);
            this.getActiveModProfile().removeBox(f2);
        } else {
            this.getActiveModProfile().registerBox(this.mz());
        }
        this.refreshSettingsPage();
    }

    @Override
    public f aDS() {
        if (this.mode == a.MODERN) {
            return null;
        }
        return this.displayMode.defaultBox;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled() && this.mode == a.LEGACY) {
            this.ckP.render();
        }
        super.onEvent(event);
    }

    void a(int n2, int n3, cq cq2) {
        this.a(0, 0, n2, n3, cq2);
    }

    public static awB bkJ() {
        return db.getInstance().getActiveModProfile().getSaturation().ckO;
    }

    static enum a {
        LEGACY(LC.cW("Legacy")),
        MODERN(LC.cW("Modern"));

        private final String displayName;

        private a(String string2) {
            this.displayName = string2;
        }

        public String getDisplayName() {
            return LC.translate(this.displayName, new Object[0]);
        }
    }
}

