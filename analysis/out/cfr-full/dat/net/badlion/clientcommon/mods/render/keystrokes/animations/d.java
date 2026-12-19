/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.XG;
import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.clientcommon.mods.render.keystrokes.animations.a;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;
import net.badlion.clientcommon.mods.render.keystrokes.animations.f;

public class d {
    private final f ciK;
    private final e ciL;
    private final a timingFunction;

    public d(f f2, e e2, a a2) {
        this.ciK = f2;
        this.ciL = e2;
        this.timingFunction = a2;
    }

    public void a(avo avo2, aCN aCN2) {
        float f2 = this.timingFunction.compute(XG.v(this.ciK.bjs(), 0.0f, 1.0f));
        this.ciL.a(avo2, f2, aCN2);
    }

    public f bjr() {
        return this.ciK;
    }
}

