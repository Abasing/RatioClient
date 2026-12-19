/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import net.badlion.a.LC;
import net.badlion.a.WM;
import net.badlion.a.Wf;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aU;

public class cq
extends Ys {
    public transient boolean cdL = false;
    private transient boolean aRL;

    public cq() {
        super(LC.cW("Shinypots"), LC.cW("Highlight potions in your inventory"), false, Yv.VISUAL);
        this.iconDimension = new aU(97, 91);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991179-ShinyPots-Mod");
        this.names.addAll(Arrays.asList("Glowing Pots", "Enchanted Potions"));
        this.forceNoLiteIcon = true;
        this.hasModOptions = false;
        this.setSection(ayT.cot);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.RENDER_GAME_PRE);
        this.registerEvent(a.RENDER_GAME_POST);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event.getEventType() == a.RENDER_GAME_PRE) {
            this.aRL = true;
        }
        if (event.getEventType() == a.RENDER_GAME_POST) {
            this.aRL = false;
        }
    }

    public boolean apN() {
        if (!this.isEnabled()) {
            return false;
        }
        if (!this.aRL) {
            return true;
        }
        db.minecraft.UM().q(db.jd.dY("blc/textures/enchanted_item_glint.png"));
        int n2 = db.getInstance().getActiveModProfile().getEnchantGlint().getGlintColor().brc();
        db.iW.dM(false);
        db.iW.adW();
        db.iW.adZ();
        db.iW.aW(768, 1);
        aF.matrixMode(5890, false);
        aF.glPushMatrix(false);
        aF.glScalef(8.0f, 8.0f, 8.0f, false);
        float f2 = (float)(db.minecraft.Vd() % 3000L) / 3000.0f / 8.0f;
        aF.glTranslatef(f2, 0.0f, 0.0f, false);
        aF.glRotatef(-50.0f, 0.0f, 0.0f, 1.0f, false);
        this.hb(n2);
        aF.glPopMatrix(false);
        aF.glPushMatrix(false);
        aF.glScalef(8.0f, 8.0f, 8.0f, false);
        float f3 = (float)(db.minecraft.Vd() % 4873L) / 4873.0f / 8.0f;
        aF.glTranslatef(-f3, 0.0f, 0.0f, false);
        aF.glRotatef(10.0f, 0.0f, 0.0f, 1.0f, false);
        this.hb(n2);
        aF.glPopMatrix(false);
        aF.matrixMode(5888, false);
        db.iW.aW(770, 771);
        db.iW.adV();
        db.iW.dM(true);
        db.minecraft.UM().q(db.jd.dY("textures/atlas/blocks.png"));
        return true;
    }

    public void hb(int n2) {
        WM wM2 = db.minecraft.dG("minecraft:items/potion_overlay");
        WM wM3 = db.minecraft.dG("minecraft:items/potion_bottle_splash");
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_TEX_COLOR);
        wf2.A(0.0, 1.0, 1.0).b(wM3.aiC(), wM3.aiE()).dj(n2).endVertex();
        wf2.A(0.0, 0.0, 1.0).b(wM3.aiC(), wM3.aiF()).dj(n2).endVertex();
        wf2.A(1.0, 0.0, 1.0).b(wM3.aiD(), wM3.aiF()).dj(n2).endVertex();
        wf2.A(1.0, 1.0, 1.0).b(wM3.aiD(), wM3.aiE()).dj(n2).endVertex();
        wf2.A(0.0, 1.0, 1.0).b(wM2.aiC(), wM2.aiE()).dj(n2).endVertex();
        wf2.A(0.0, 0.0, 1.0).b(wM2.aiC(), wM2.aiF()).dj(n2).endVertex();
        wf2.A(1.0, 0.0, 1.0).b(wM2.aiD(), wM2.aiF()).dj(n2).endVertex();
        wf2.A(1.0, 1.0, 1.0).b(wM2.aiD(), wM2.aiE()).dj(n2).endVertex();
        wf2.RH();
    }
}

