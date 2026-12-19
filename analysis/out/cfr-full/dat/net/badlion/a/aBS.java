/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.alo;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class abS
extends Ys {
    private static long aVj;
    @aBP
    private final MutableDouble timeMultiplier = new MutableDouble(1.0);
    @aBP
    private final MutableBoolean timeFrozen = new MutableBoolean(false);
    @aBP
    private final MutableDouble time = new MutableDouble(0.0);
    @aBP
    @aBX(bpW="3.5")
    private a overWorldSkyType = a.REGULAR;
    private transient b aVk = b.ALWAYS_DAY;
    private transient long aVl = 0L;

    public abS() {
        super(LC.cW("Time Changer"), LC.cW("Change the time of the day or speed of day cycle"), false, Yv.VISUAL);
        this.iconDimension = new aU(90, 90);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931120-TimeChanger-Mod");
    }

    public boolean asg() {
        return this.timeFrozen.booleanValue();
    }

    public a ash() {
        return this.overWorldSkyType;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
        if (this.time.getValue() > 22700.0) {
            this.time.setValue(22700.0 - this.time.getValue());
        }
    }

    @Override
    public void reset() {
        this.timeMultiplier.setValue(1.0);
        this.timeFrozen.setValue(false);
        this.time.setValue(0.0);
        this.overWorldSkyType = a.REGULAR;
        this.aVk = b.ALWAYS_DAY;
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        yO2.fg(LC.b("Settings", new Object[0])).a(new YN[]{new alo(LC.b("General", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Ze<a>(LC.b("Overworld Sky Type", new Object[0]), this.overWorldSkyType, a.values(), a2 -> {
            this.overWorldSkyType = a2;
            this.refreshSettingsPage();
        })}).b(this.timeFrozen.isFalse() && this.overWorldSkyType == a.REGULAR, new Zl(LC.b("Time Speed", new Object[0]), this.timeMultiplier, 0.0f, 20.0f, 0.1f))}).a(this.overWorldSkyType == a.REGULAR, new alo((YN)new Zh(LC.b("Freeze Time", new Object[0]), this.timeFrozen, this.refreshSettingsPageCallback()), "timechanger_freezetime", this::refreshSettingsPage).b(this.timeFrozen.isTrue(), new Ze<b>(LC.b("Time Preset", new Object[0]), this.aVk, b.values(), b2 -> {
            this.time.setValue((double)b2.getTime());
            this.aVk = b2;
            this.refreshSettingsPage();
        }), new Zl(LC.b("Day", new Object[0]), (iq2, f2) -> {
            if (!this.isEnabled()) {
                return;
            }
            this.time.setValue((double)f2);
            this.aVl = (long)f2;
            db.minecraft.kA().r((long)f2);
        }, this.time.floatValue(), -1300.0f, 22700.0f, 10.0f)));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof fT && !this.gameInstance.Vs()) {
            Yc yc2;
            if (!this.timeFrozen.booleanValue() && (yc2 = db.minecraft.kA()) != null) {
                this.aVl = (long)((double)this.aVl + this.timeMultiplier.doubleValue());
                yc2.r(this.aVl);
            }
            this.aVk = this.ei((int)this.time.getValue().doubleValue());
        }
        super.onEvent(event);
    }

    public long a(long l2, long l3) {
        if (this.timeFrozen.booleanValue()) {
            return this.time.getValue().longValue();
        }
        return l3;
    }

    private b ei(int n2) {
        int n3 = Math.abs(b.ALWAYS_DAY.time - n2);
        b b2 = b.ALWAYS_DAY;
        for (b b3 : b.values()) {
            int n4 = Math.abs(b3.time - n2);
            if (n4 >= n3) continue;
            b2 = b3;
            n3 = n4;
        }
        return b2;
    }

    public static void s(long l2) {
        aVj = l2;
    }

    public static long asi() {
        return aVj;
    }

    public static enum a {
        REGULAR(LC.cW("Default")),
        NETHER(LC.cW("Nether")),
        END(LC.cW("The End"));

        private final String niceName;

        private a(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }
    }

    private static enum b {
        ALWAYS_DAY(0, LC.cW("Always Day")),
        ALWAYS_NIGHT(15000, LC.cW("Always Night")),
        ALWAYS_MIDNIGHT(18000, LC.cW("Always Midnight")),
        ALWAYS_SUNSET(13150, LC.cW("Always Sunset"));

        private final int time;
        private final String niceName;

        private b(int n3, String string2) {
            this.time = n3;
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }

        public int getTime() {
            return this.time;
        }
    }
}

