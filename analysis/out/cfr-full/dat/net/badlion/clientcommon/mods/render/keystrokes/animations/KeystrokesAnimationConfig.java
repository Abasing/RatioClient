/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render.keystrokes.animations;

import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.avI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.a;
import net.badlion.clientcommon.mods.render.keystrokes.animations.b;
import net.badlion.clientcommon.mods.render.keystrokes.animations.c;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBP
@aBN
public class KeystrokesAnimationConfig {
    public MutableBoolean animate = new MutableBoolean(true);
    public b animationType = b.STACKED;
    public avI timerType = avI.HALF;
    public c animation = c.RIPPLE;
    public MutableBoolean animateColor = new MutableBoolean(true);
    public aCN color = new aCN(0x40FFFFFF);
    public aCN startColor = new aCN(-1056964609);
    public aCN centerColor = new aCN(0x40FFFFFF);
    public aCN endColor = new aCN(0x40FFFFFF);
    public MutableDouble duration = new MutableDouble(0.5);
    public a timingFunction = a.LINEAR;
}

