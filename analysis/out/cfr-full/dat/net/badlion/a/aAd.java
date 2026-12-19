/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.Yl;
import net.badlion.a.ZS;
import net.badlion.a.f;
import net.badlion.a.gy;
import net.badlion.a.i;
import net.badlion.clientcommon.mods.render.bF;

public class aad
implements ZS {
    private final String aSS;
    private final Function<Yl, bF> aST;
    private double width;

    public aad(String string) {
        this.aSS = string;
        this.aST = null;
    }

    public aad(Function<Yl, bF> function) {
        this.aSS = null;
        this.aST = function;
    }

    public aad y(double d2) {
        this.width = d2;
        return this;
    }

    @Override
    public Yl r(Yl yl2) {
        double d2;
        bF bF2;
        if (this.aSS != null) {
            bF2 = (bF)yl2.getModFromName(this.aSS);
        } else if (this.aST != null) {
            bF2 = (bF)this.aST.apply((Object)yl2);
        } else {
            throw new IllegalStateException("migration must have a mod name or function");
        }
        if (bF2 == null) {
            return yl2;
        }
        f f2 = yl2.getBoxForName(bF2.getBoxId());
        if (f2 == null) {
            return yl2;
        }
        if (f2 instanceof i) {
            gy.a((i)f2, yl2);
            f2 = yl2.getBoxForName(bF2.getBoxId());
        }
        if (this.width <= 0.0) {
            this.width = bF2.aDS().getWidth();
        }
        if ((d2 = (double)f2.getWidth() / this.width) == 0.0) {
            d2 = 1.0;
        }
        f2.setSize((int)((double)bF2.ayg() * d2), (int)((double)bF2.ayf() * d2));
        return yl2;
    }
}

