/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fR;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class aH
extends ait {
    private static final List<String> bLW = Arrays.asList("NECRON_BLADE", "HYPERION", "ASTRAEA", "VALKYRIE", "SCYLLA");
    private static final WJ bJd = db.jd.n("skyblockaddons", "icons/wither.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);
    private transient boolean bLX = false;

    public aH() {
        super("WitherImpactTimer", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_CENTER, 0.259375f, 0.2979351f, 147.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.SOUND_EVENT);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (event instanceof fC && ((Ys)(object2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).isEnabled() && ((ais)object2).showWitherImpactTimer.isTrue() && this.bLX) {
            void var6_14;
            boolean bl2 = db.getInstance().fD().isOpen();
            long l2 = ais.bho.gF("WITHER_IMPACT");
            String object3 = "";
            if (bl2) {
                l2 = 2000L;
            }
            if (l2 != 0L) {
                String string;
                double d2 = (double)l2 / 1000.0;
                String string2 = ((ais)object2).witherImpact1Dp.isTrue() ? String.format(Locale.ROOT, "%.1f", d2) : String.format(Locale.ROOT, "%d", (int)d2 + 1);
                switch (((ais)object2).witherImpactDisplayMode) {
                    case FULL: {
                        string = " second";
                        break;
                    }
                    case REDUCED: {
                        string = " s";
                        break;
                    }
                    case TINY: {
                        string = "s";
                        break;
                    }
                    default: {
                        string = "";
                    }
                }
                object = l2 < 1000L ? WY.GOLD : WY.RED;
                String string3 = object + string2 + string;
            } else {
                if (((ais)object2).witherImpactHideWhenReady.isTrue()) {
                    return;
                }
                switch (((ais)object2).witherImpactDisplayMode) {
                    case FULL: {
                        String string = (Object)((Object)WY.GREEN) + LC.b("Ready", new Object[0]);
                        break;
                    }
                    case REDUCED: {
                        if (((ais)object2).witherImpact1Dp.isTrue()) {
                            String string = (Object)((Object)WY.GREEN) + "0.0 s";
                            break;
                        }
                        String string = (Object)((Object)WY.GREEN) + "0 s";
                        break;
                    }
                    case TINY: {
                        if (((ais)object2).witherImpact1Dp.isTrue()) {
                            String string = (Object)((Object)WY.GREEN) + "0.0s";
                            break;
                        }
                        String string = (Object)((Object)WY.GREEN) + "0s";
                    }
                }
            }
            this.aDY();
            if (((ais)object2).witherImpactDisplayMode != a.TINY) {
                aF.glPushMatrix();
                aF.glScalef(2.0f, 2.0f, 1.0f);
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                db.iW.adZ();
                db.jl.a(bJd);
                db.iY.b(0, 0, 16.0f, 0.0f, 16, 16, 16.0f, 16.0f);
                aF.glPopMatrix();
            }
            this.b(18, 0, ((ais)object2).fancyFont.isTrue(), new cq(this.stringRenderId, (String)var6_14, 1.0f));
            this.aDZ();
        }
        if (event instanceof fT && ((Ys)(object2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons())).isEnabled() && ((ais)object2).showWitherImpactTimer.isTrue()) {
            this.bLX = false;
            UP uP2 = db.minecraft.UP();
            if (uP2 != null) {
                Vi vi2 = uP2.YF();
                for (Vg vg2 : vi2.getContents()) {
                    if (vg2 == null || (object = asA.ad(vg2)) == null || !bLW.contains(object)) continue;
                    this.bLX = true;
                    break;
                }
            }
        }
        if (event instanceof fR && (((fR)(object2 = (fR)event)).lM().equals("mob.zombie.remedy") || ((fR)object2).lM().equals("entity.zombie_villager.cure")) && XG.F(((fR)object2).lS(), 0.698, 0.01) && ((fR)object2).lR() == 1.0f) {
            ais.bho.y("WITHER_IMPACT", 5);
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && asw.isOnSkyblock() && ais2.showWitherImpactTimer.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showWitherImpactTimer.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Wither Impact Timer", new Object[0]);
    }

    public static enum a {
        FULL,
        REDUCED,
        TINY;

    }
}

