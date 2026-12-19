/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.XS;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.amC;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.mutable.MutableInt;

public class ard
extends ait {
    private static DecimalFormat bJk = new DecimalFormat();
    private final transient MutableInt[] bHL = new MutableInt[6];
    private final transient auh aUF = new auh(this);

    public ard() {
        super("SkyblockCropMilestoneTracker", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.5f, 0.5f, 340.0f, 145.0f, 1920, 1080));
        for (int i2 = 0; i2 < this.bHL.length; ++i2) {
            this.bHL[i2] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event.getEventType() == a.RENDER_GAME) {
            boolean bl2 = db.getInstance().fD().isOpen();
            this.eF(bl2);
        }
    }

    @Override
    protected void eF(boolean bl2) {
        int n2;
        this.aDY();
        boolean bl3 = db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
        boolean bl4 = this.graphicModeSettings.jp().booleanValue();
        int n3 = n2 = bl3 ? 1 : 2;
        int n4 = bl3 ? 12 : 11;
        int n5 = this.ayg();
        int n6 = this.ayf();
        this.aUF.c(0.0f, 0.0f, n5, n6, this.graphicModeSettings.jg());
        String string = LC.b("{0}Crop Milestones", (Object)((Object)WY.GOLD) + "" + (Object)((Object)WY.BOLD));
        this.a(this.bHL[0], (float)n2, (float)n3, string, bl3, bl4, aCN.afV);
        String string2 = "";
        if (amC.P(db.minecraft.UP().YD()) == -1) {
            string2 = LC.b("{0}Use a tool with Cultivating!", new Object[]{WY.RED});
        }
        if (string2.isEmpty() && !ais.biv.aNq().isPresent()) {
            string2 = LC.b("{0}Harvest crops to start tracking!", new Object[]{WY.RED});
        }
        Optional<amC.b> optional = ais.biv.aNm();
        if (string2.isEmpty() && optional.isPresent() && optional.get().aNx() == 0L) {
            string2 = LC.b("{0}Initialising...", new Object[]{WY.RED});
        }
        if (!string2.isEmpty()) {
            this.a(this.bHL[1], (float)n2, (float)(n3 += n4 + (bl3 ? 4 : 3)), string2, bl3, bl4, aCN.afV);
        }
        if (optional.isPresent() && string2.isEmpty()) {
            String string3;
            amC.b b2 = optional.get();
            XS xS2 = ais.biv.aNq().get();
            long l2 = b2.aNy();
            int n7 = bl3 ? 4 : 3;
            aF.glScaled(1.5, 1.5, 1.0);
            this.a(xS2.getCropItem(), n2, (n3 += n4 + n7) + 1);
            aF.glScaled(0.6666666666666666, 0.6666666666666666, 1.0);
            int n8 = amC.a(xS2, l2);
            boolean bl5 = n8 == -1;
            String string4 = (Object)((Object)WY.GRAY) + xS2.getName() + " ";
            string4 = bl5 ? LC.b("{0}MAXED", string4 + (Object)((Object)WY.GOLD)) : string4 + n8 + " \u279c " + (n8 + 1);
            this.a(this.bHL[1], (float)(n2 + 12), (float)n3, string4, bl3, bl4, aCN.afV);
            if (!bl5) {
                int n9 = amC.a(xS2, n8 + 1);
                string3 = (Object)((Object)WY.YELLOW) + bJk.format(l2) + (Object)((Object)WY.DARK_GRAY) + " / " + (Object)((Object)WY.YELLOW) + bJk.format(n9);
                this.a(this.bHL[2], (float)n2, (float)(n3 += n4), string3, bl3, bl4, aCN.afV);
            }
            n3 += n4;
            if (!bl5) {
                String string5 = LC.b("{0}In {1}", new Object[]{WY.GRAY, (Object)((Object)WY.AQUA) + this.a(b2, asA.an((long)b2.aNz() * 1000L))});
                this.a(this.bHL[3], (float)n2, (float)n3, string5, bl3, bl4, aCN.afV);
            }
            String string6 = LC.b("{0}Crops/Min: {1}", new Object[]{WY.GRAY, (Object)((Object)WY.YELLOW) + this.a(b2, bJk.format((int)b2.aNA()))});
            this.a(this.bHL[4], (float)n2, (float)(n3 += n4), string6, bl3, bl4, aCN.afV);
            string3 = LC.b("{0}Blocks/Sec: {1}", new Object[]{WY.GRAY, (Object)((Object)WY.YELLOW) + this.a(b2, String.format("%.2f", b2.aNv()))});
            this.a(this.bHL[5], (float)n2, (float)(n3 += n4), string3, bl3, bl4, aCN.afV);
        }
        this.aDZ();
    }

    private String a(amC.b b2, String string) {
        if (!b2.aNw()) {
            return "...";
        }
        return string;
    }

    private ais getSkyblockAddons() {
        return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableCropMilestoneTracker.isTrue() && asw.isOnSkyblock() && asw.getCurrentLocation() == asw.THE_GARDEN && !asw.isGuesting();
    }

    @Override
    public Ys getParentMod() {
        return this.getSkyblockAddons();
    }

    @Override
    public void setDisabled() {
        this.getSkyblockAddons().enableCropMilestoneTracker.setFalse();
    }

    @Override
    public String aDP() {
        return LC.b("Crop Milestone Tracker", new Object[0]);
    }

    static {
        bJk.setGroupingUsed(true);
        bJk.setGroupingSize(3);
    }
}

