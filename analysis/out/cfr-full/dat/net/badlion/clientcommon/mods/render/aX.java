/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.nio.FloatBuffer;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.abq;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aU;

public class aX
extends Ys {
    private static final U cbR = new U(0, 0, 0, 0);
    @aBP
    protected aCN damageColor = new aCN(aX.beT());

    public aX() {
        super(LC.cW("Hit Color"), LC.cW("Change damage color for entities"), false, Yv.PVP);
        this.iconDimension = new aU(81, 48);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917160-Hit-Color-Mod");
        this.names.add("Damage Color");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(a.RENDER_GAME);
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zj(LC.b("Damage Animation Color", new Object[0]), this.damageColor).aoK()});
        this.damageColor.init();
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.damageColor.awq();
        }
        super.onEvent(event);
    }

    @Override
    public void reset() {
        this.damageColor.setColor(aX.beT());
        this.damageColor.d(aCN.a.STATIC);
        super.reset();
    }

    public U beS() {
        abq abq2 = db.getInstance().getActiveModProfile().getPackTweaks();
        if (abq2.arw()) {
            return cbR;
        }
        if (this.isEnabled()) {
            return this.damageColor.Ay();
        }
        int n2 = aX.beT();
        return new U(W.getRed(n2), W.getGreen(n2), W.getBlue(n2), W.getAlpha(n2));
    }

    private static int beT() {
        aBS aBS2 = db.getInstance().fr();
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (aBS2 == aBS.v1_7 || aBS2 == aBS.v1_8 && yl2 != null && yl2.getAnimations().isEnabled()) {
            return 0x66FF0000;
        }
        return 1308557312;
    }

    @aBP
    public static void loadColor(FloatBuffer floatBuffer) {
        U u2 = db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
        floatBuffer.put((float)u2.getRed() / 255.0f);
        floatBuffer.put((float)u2.getGreen() / 255.0f);
        floatBuffer.put((float)u2.getBlue() / 255.0f);
        floatBuffer.put((float)u2.getAlpha() / 255.0f);
    }

    @aBP
    public static void loadToOpenGL() {
        U u2 = db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
        db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
    }
}

