/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class c
extends Ys {
    protected transient long tick = System.nanoTime();
    @aBP
    protected MutableDouble rotateSpeed = new MutableDouble(1.0);

    public c() {
        super(LC.cW("Item Physics"), LC.cW("Better item physics"), false, Yv.VISUAL);
        this.iconDimension = new aU(83, 78);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991299-Item-Physics-Mod");
        this.names.add("3D Items");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.rotateSpeed.setValue(1.0);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC && !((fC)event).lw()) {
            this.tick = System.nanoTime();
        }
        super.onEvent(event);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zl(LC.b("Rotate Speed", new Object[0]), this.rotateSpeed, 0.0f, 5.0f, 0.1f)});
        return yO2.r(this);
    }
}

