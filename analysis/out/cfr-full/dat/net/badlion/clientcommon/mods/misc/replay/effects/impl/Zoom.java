/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.misc.replay.effects.impl;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.badlion.a.LC;
import net.badlion.a.aBP;
import net.badlion.a.agS;
import net.badlion.a.ahU;
import net.badlion.a.ty;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBP
public class Zoom
extends agS {
    private final double initialFOV = ahU.aBE();
    @aBP
    private final MutableDouble cameraZoom = new MutableDouble(30.0);

    public Zoom(long l2, long l3) {
        super(l2, l3);
        this.effectFrameColor.setColor(-11678004);
    }

    @Override
    public zu<?> getSettings(boolean bl2) {
        Object t2 = new zt().bT("replay-effects-effect-entry");
        ty ty2 = new ty(this, LC.cW("Zoom Effect"));
        zt zt2 = ty2.a(LC.cW("Zoom"), this.cameraZoom, 30.0f, 110.0f, 0.01f);
        if (bl2) {
            return zt2;
        }
        ((ty)ty2.d(zt2)).wF();
        ((zu)t2).d(ty2);
        return t2;
    }

    @Override
    public void applyEffect(long l2) {
        if (this.isNotInRange(l2)) {
            return;
        }
        float f2 = (float)this.initialFOV;
        float f3 = this.cameraZoom.floatValue();
        long l3 = this.start.longValue();
        long l4 = this.end.longValue();
        float f4 = f2 + (f3 - f2) / (float)(l4 - l3) * (float)(l2 - l3);
        ahU.cT(f4);
    }

    @Override
    public String getEffectSettings() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("cameraZoom", (Number)this.cameraZoom.doubleValue());
        return jsonObject.toString();
    }

    @Override
    public void deserialize(String string) {
        JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
        this.cameraZoom.setValue(jsonObject.get("cameraZoom").getAsDouble());
    }
}

