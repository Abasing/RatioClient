/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.aHf;
import net.badlion.a.abo;
import net.badlion.a.afG;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class afD
implements aHf {
    @aBP
    private MutableBoolean enabled = new MutableBoolean(true);
    @aBP
    private afG pvpStatisticType;
    private transient boolean subMenuOpen;

    public afD(afG afG2) {
        if (afG2 != null) {
            this.pvpStatisticType = afG2;
        }
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public void reset() {
        this.enabled.setValue(true);
        this.axI();
    }

    public abstract void l(int var1, float var2);

    protected abstract void axI();

    public abstract float axJ();

    public abstract String a(abo.b var1, boolean var2);

    public boolean axK() {
        return false;
    }

    public afG axL() {
        return this.pvpStatisticType;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled.booleanValue();
    }

    @Override
    public void setEnabled(boolean bl2) {
        this.enabled.setValue(bl2);
    }

    @Override
    public String apv() {
        return this.pvpStatisticType.toString();
    }

    @Override
    public String aqI() {
        return this.pvpStatisticType.toString();
    }

    @Override
    public String getName() {
        return this.pvpStatisticType.toString();
    }

    @Override
    public void setName(String string) {
    }

    @Override
    public boolean aqJ() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl2) {
        this.subMenuOpen = bl2;
    }

    @Override
    public boolean aqK() {
        return false;
    }

    @Override
    public void eI(boolean bl2) {
    }
}

