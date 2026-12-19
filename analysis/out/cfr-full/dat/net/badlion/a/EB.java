/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.Xv;
import net.badlion.a.Yr;
import net.badlion.a.aBN;
import net.badlion.a.ec;
import net.badlion.a.gl;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBN
public class eb
implements gl {
    private Xv.a openKey = Xv.a.KEY_RSHIFT;
    private boolean migratedKeys = false;
    private gm openKeybind = new gm(Xv.a.KEY_RSHIFT, false, false, false);
    private az quickSlideout = new az(false);
    private MutableDouble slideoutOpacity = new MutableDouble(0.6);

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.openKeybind.b(this.openKey);
            this.migratedKeys = true;
        }
        this.openKeybind.c(Xv.a.KEY_RSHIFT);
        yr2.a(new gn(LC.b("Slideout", new Object[0]), LC.b("Toggle Slideout", new Object[0]), this.openKeybind, new ec(this)));
    }

    public gm jv() {
        return this.openKeybind;
    }

    public az jE() {
        return this.quickSlideout;
    }

    public MutableDouble jF() {
        return this.slideoutOpacity;
    }

    public static enum a {
        MODS,
        SETTINGS,
        PROFILES;

    }
}

