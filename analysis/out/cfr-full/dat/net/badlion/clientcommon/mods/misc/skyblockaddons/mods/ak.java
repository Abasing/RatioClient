/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;

public class ak
extends ait {
    private static final Vg bKm = db.minecraft.UW().b(Vl.BONE);
    private transient int bKn = 0;

    public ak() {
        super("SkeletonHelmetCounter", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.TOP_LEFT, 0.0f, 0.0f, 94.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fq) {
            int n2 = 0;
            for (UI uI2 : db.minecraft.kA().getEntities()) {
                UI uI3;
                if (!uI2.WW() || (uI3 = uI2.Xe()) == null || !uI3.WL() || !uI3.zM() || !(uI2.f(db.minecraft.UP()) <= 64.0)) continue;
                ++n2;
            }
            this.bKn = Math.min(3, n2);
        }
        if (event instanceof fC) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean bl2 = db.getInstance().fD().isOpen();
            if (asw.isOnSkyblock() && ais2.isEnabled() && ais2.skeletonHelmetBar.isTrue() && (ais.bhb.aFS() && this.bKn != 0 || bl2)) {
                this.aDY();
                aF.glPushMatrix();
                aF.glScaled(2.0, 2.0, 1.0);
                int n3 = bl2 ? 3 : this.bKn;
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                for (int i2 = 0; i2 < n3; ++i2) {
                    this.a(bKm, i2 * 16, 0);
                }
                aF.glPopMatrix();
                this.aDZ();
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return asw.isOnSkyblock() && ais2.isEnabled() && ais2.skeletonHelmetBar.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.skeletonHelmetBar.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Skeleton Helmet Bones Bar", new Object[0]);
    }
}

