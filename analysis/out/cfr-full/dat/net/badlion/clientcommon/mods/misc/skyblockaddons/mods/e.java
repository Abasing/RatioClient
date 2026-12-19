/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fa;
import net.badlion.a.fd;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class e
extends ait {
    private transient int bFX = -1;
    private transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1)};

    public e() {
        super("BaitList", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.0234f, 0.5f, 55.0f, 101.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(a.GUI_OPEN_CONTAINER);
        this.registerEvent(a.GUI_CLICK_MOUSE);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event instanceof fd || event instanceof fa) {
            UP uP2 = db.minecraft.UP();
            if (uP2 == null || !(uP2.Zb() instanceof UZ)) {
                return;
            }
            UZ uZ2 = (UZ)uP2.Zb();
            if (uZ2.ZQ() != null && WY.getTextWithoutFormattingCodes(uZ2.ZQ()).equals("Fishing Bag")) {
                ais.bhw.bjQ = false;
            }
        } else if (this.isEnabled() && event instanceof fC) {
            boolean bl2 = db.getInstance().fD().isOpen();
            if (!ais.bhw.aEm() && !bl2) {
                return;
            }
            Map<e.a, Integer> map = ais.bhw.aEr();
            if (bl2) {
                map = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.e.bjM;
            }
            int n2 = 16;
            this.aDY();
            this.bFX = -1;
            db.iW.adX();
            db.iW.adZ();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            int n3 = 0;
            for (Map.Entry<e.a, Integer> entry : map.entrySet()) {
                if (entry.getValue() == 0) continue;
                aF.glPushMatrix();
                aF.glScaled(2.0, 2.0, 1.0);
                db.jl.a(entry.getKey().getResourceLocation());
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                db.iY.b(0, n3, 0.0f, 0.0f, n2, n2, n2, n2);
                aF.glPopMatrix();
                this.a(18, n3, (int)(32.0 * this.getScaleY()), ais2.fancyFont.isTrue(), new cq(this.gn(++this.bFX), String.valueOf(entry.getValue()), 1.0f, ais2.baitListColor));
                n3 += n2;
            }
            this.aDZ();
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.enableBaitList.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.enableBaitList.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Bait List", new Object[0]);
    }

    private MutableInt gn(int n2) {
        while (n2 >= this.bFY.length) {
            this.bFY = (MutableInt[])ArrayUtils.add((Object[])this.bFY, (Object)new MutableInt(-1));
        }
        return this.bFY[n2];
    }
}

