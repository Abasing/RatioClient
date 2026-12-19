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
import java.util.Random;
import net.badlion.a.LC;
import net.badlion.a.aBP;
import net.badlion.a.agS;
import net.badlion.a.ahU;
import net.badlion.a.ty;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBP
public class Shake
extends agS {
    private final Random random = new Random();
    @aBP
    private final MutableDouble intensity = new MutableDouble(1.0);

    public Shake(long l2, long l3) {
        super(l2, l3);
        this.effectFrameColor.setColor(-11114078);
    }

    @Override
    public zu<?> getSettings(boolean bl2) {
        Object t2 = new zt().bT("replay-effects-effect-entry");
        ty ty2 = new ty(this, LC.cW("Shake Effect"));
        zt zt2 = ty2.a(LC.cW("Intensity"), this.intensity, -2.5f, 2.5f, 0.01f);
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
        ahU.cS(ahU.aBC() + (float)this.random.nextInt(2) - this.intensity.floatValue());
    }

    @Override
    public String getEffectSettings() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("intensity", (Number)Float.valueOf(this.intensity.floatValue()));
        return jsonObject.toString();
    }

    @Override
    public void deserialize(String string) {
        JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
        this.intensity.setValue(jsonObject.get("intensity").getAsDouble());
    }
}

