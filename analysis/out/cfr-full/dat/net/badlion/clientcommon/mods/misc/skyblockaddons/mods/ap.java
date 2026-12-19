/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.apm;
import net.badlion.a.apn;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class ap
extends ait {
    private transient int bFX = -1;
    private transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1)};

    public ap() {
        super("TabEffectTimers", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 327.0f, 80.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && this.isEnabled()) {
            String string;
            String string2;
            int n2;
            boolean bl2 = db.getInstance().fD().isOpen();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            List<apm> list = ais.bhs.aSQ();
            List<apm> list2 = ais.bhs.aSR();
            if (list.isEmpty() && list2.isEmpty()) {
                if (!bl2 && ais.bhs.aSV() == 0) {
                    return;
                }
                list = apn.aSS();
                list2 = apn.aST();
            }
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl3 = ais2.fancyFont.isTrue() || !db.jn.Mm();
            this.fd(bl3);
            int n3 = db.minecraft.UI();
            int n4 = db.minecraft.UH();
            boolean bl4 = false;
            boolean bl5 = false;
            if ((float)this.getY() < (float)n3 / 2.0f) {
                bl4 = true;
            }
            if ((float)this.getX() > (float)n4 / 2.0f) {
                bl5 = true;
            }
            int n5 = !list.isEmpty() && !list2.isEmpty() ? 3 : 0;
            int n6 = 156;
            this.bFX = -1;
            int n7 = ais.bhs.aSV();
            String string3 = n7 == 1 ? "1 Effect Active" : n7 + " Effects Active";
            int n8 = n2 = bl4 ? 0 : n5;
            if (bl5) {
                this.drawString(string3, (float)n6 - this.iC(string3), n2);
            } else {
                this.drawString(string3, 0.0f, n2);
            }
            int n9 = 1;
            for (apm apm2 : list) {
                n2 = (bl4 ? 0 : n5) + n9 * 9;
                string2 = apm2.aSM();
                string = apm2.aSN();
                if (bl5) {
                    this.drawString(string + " ", (float)n6 - this.iC(string + " ") - this.iC(string2.trim()), n2);
                    this.drawString(string2.trim(), (float)n6 - this.iC(string2.trim()), n2);
                } else {
                    this.drawString(string2, 0.0f, n2);
                    this.drawString(string, this.iC(string2), n2);
                }
                n9 += bl4 ? 1 : -1;
            }
            for (apm apm2 : list2) {
                n2 = (bl4 ? n5 : 0) + n9 * 9;
                string2 = apm2.aSM();
                string = apm2.aSN();
                if (bl5) {
                    this.drawString(string + " ", (float)n6 - this.iC(string + " ") - this.iC(string2.trim()), n2);
                    this.drawString(string2, (float)n6 - this.iC(string2.trim()), n2);
                } else {
                    this.drawString(string2, 0.0f, n2);
                    this.drawString(string, this.iC(string2), n2);
                }
                n9 += bl4 ? 1 : -1;
            }
            this.fe(bl3);
        }
        super.onEvent(event);
    }

    private MutableInt gn(int n2) {
        while (n2 >= this.bFY.length) {
            this.bFY = (MutableInt[])ArrayUtils.add((Object[])this.bFY, (Object)new MutableInt(-1));
        }
        return this.bFY[n2];
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showTabEffectTimers.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showTabEffectTimers.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Tab Effect Timers", new Object[0]);
    }

    private void drawString(String string, float f2, float f3) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.a(this.gn(++this.bFX), f2, f3, string, ais2.fancyFont.isTrue(), ais2.tabEffectTimersColor);
    }

    private float iC(String string) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.fancyFont.isTrue()) {
            float f2 = 2.0f * (float)this.getScaleY();
            return db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f * f2, string) / f2;
        }
        return db.minecraft.UO().cq(string);
    }
}

