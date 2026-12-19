/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  boq
 */
package net.badlion.client.mods.misc;

import net.badlion.a.aBP;
import net.badlion.a.aak;
import net.badlion.a.db;

@aBP
public class EnchantGlint
extends aak {
    @Override
    public boolean renderEffect(Object object, Object object2, Object object3) {
        return this.renderEffect((boq)object, (bjh)object2, (zx)object3);
    }

    private boolean renderEffect(boq boq2, bjh bjh2, zx zx2) {
        if (!this.isEnabled() || this.isDisableAllGlints() || !this.stackHasEnabledCustomSetting(zx2.b())) {
            return false;
        }
        int n2 = this.getGlintColor(zx2 == null ? null : zx2.b()).brc();
        boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getAnimations().bcW().isTrue() && db.getInstance().getWrapper().getActiveModProfile().getAnimations().isEnabled();
        db.iW.dM(false);
        db.iW.dd(514);
        db.iW.adW();
        db.iW.adZ();
        db.iW.aW(768, 1);
        bjh2.e.a(bjh.b);
        db.iW.matrixMode(5890);
        db.iW.aes();
        db.iW.r(8.0f, 8.0f, 8.0f);
        long l2 = bl2 ? 2000L : 3000L;
        float f2 = (float)(db.minecraft.Vd() % l2) / (float)l2 / 8.0f;
        db.iW.s(f2, 0.0f, 0.0f);
        db.iW.A(bl2 ? -120.0f : -50.0f, 0.0f, 0.0f, 1.0f);
        bjh2.a(boq2, n2);
        db.iW.aet();
        db.iW.aes();
        if (bl2) {
            db.iW.r(4.0f, 4.0f, 4.0f);
            float f3 = (float)(db.minecraft.Vd() % 4873L) / 4873.0f / 4.0f;
            db.iW.s(f3, 0.0f, 0.0f);
        } else {
            db.iW.r(8.0f, 8.0f, 8.0f);
            float f4 = (float)(db.minecraft.Vd() % 4873L) / 4873.0f / 8.0f;
            db.iW.s(-f4, 0.0f, 0.0f);
        }
        db.iW.A(10.0f, 0.0f, 0.0f, 1.0f);
        bjh2.a(boq2, n2);
        db.iW.aet();
        db.iW.matrixMode(5888);
        db.iW.aW(770, 771);
        db.iW.adV();
        db.iW.dd(515);
        db.iW.dM(true);
        bjh2.e.a(bmh.g);
        return true;
    }
}

