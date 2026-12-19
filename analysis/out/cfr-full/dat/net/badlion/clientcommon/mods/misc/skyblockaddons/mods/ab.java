/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableInt;

public class ab
extends ait {
    private final transient List<MutableInt> bJh = new ArrayList<MutableInt>();
    private transient List<String> bJi = new ArrayList<String>();
    private final transient auh aUF;
    private transient int width = 0;
    private transient int height = 0;
    private transient int bJj = 0;

    public ab() {
        super("PotionEffectsDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.1f, 0.1f, 300.0f, 64.0f, 1920, 1080));
        this.aUF = new auh(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.TICK_EVENT);
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT) {
            ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (ais2.showPotionOverlay.isFalse() || !asw.isOnSkyblock()) {
                return;
            }
            ++this.bJj;
            if (this.bJj % 20 != 0) {
                return;
            }
            this.bJj = 0;
            boolean bl2 = db.getInstance().fD().isOpen();
            this.bJi = ais.bhY.fh(bl2);
            while (this.bJi.size() > this.bJh.size()) {
                this.bJh.add(new MutableInt(-1));
            }
            this.aUB();
            float f2 = this.mz().getWidth();
            float f3 = this.mz().getHeight();
            if (f2 / f3 != 4.0f) {
                f2 = f3 * 300.0f / 64.0f;
                this.mz().setSize(f2, f3);
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        int n2;
        int n3;
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (ais2.showPotionOverlay.isFalse() || !asw.isOnSkyblock()) {
            return;
        }
        this.bn(this.width, this.height);
        boolean bl3 = ais2.fancyFont.isTrue();
        boolean bl4 = this.graphicModeSettings.jp().booleanValue();
        int n4 = n3 = bl3 ? 1 : 2;
        int n5 = n2 = bl3 ? 11 : 10;
        if (ais2.showPotionOverlayBackground.isTrue()) {
            this.aUF.c(0.0f, 0.0f, this.width, this.height, this.graphicModeSettings.jg());
        }
        int n6 = 0;
        for (String string : this.bJi) {
            this.a(this.bJh.get(n6), (float)n3, (float)n4, string, bl3, bl4, aCN.afV);
            n4 += n2;
            ++n6;
        }
        this.aDZ();
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showPotionOverlay.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showPotionOverlay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Potion Overlay", new Object[0]);
    }

    private void aUB() {
        boolean bl2 = this.graphicModeSettings.iG().booleanValue();
        int n2 = bl2 ? 22 : 20;
        int n3 = bl2 ? 1 : 2;
        int n4 = 0;
        int n5 = this.bJi.size() * n2 + n3 * 2;
        for (String string : this.bJi) {
            int n6 = this.cq(string);
            if (n6 <= n4) continue;
            n4 = n6;
        }
        this.width = n4 + n3 * 2;
        this.height = n5;
        this.width = (int)((double)this.width * (2.0 * this.getScaleY() / this.getScaleX()));
    }

    private int cq(String string) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.fancyFont.isTrue()) {
            return db.badlionFontRenderer.a(string, 12.0f, h.a.TEXT);
        }
        return db.minecraft.UO().cq(string);
    }
}

