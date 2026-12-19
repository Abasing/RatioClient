/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHf;
import net.badlion.a.aww;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class awv
implements aHf {
    @aBP
    private MutableBoolean enabled = new MutableBoolean(false);
    @aBP
    private MutableFloat particleScale = new MutableFloat(0.1f);
    @aBP
    private aCN particleColor = new aCN(-1);
    @aBP
    private aww particleType;
    private transient boolean subMenuOpen;

    public awv(aww aww2) {
        this.particleType = aww2;
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public MutableFloat bkB() {
        return this.particleScale;
    }

    public aCN bkC() {
        return this.particleColor;
    }

    public aww bkD() {
        return this.particleType;
    }

    public void reset() {
        this.enabled.setValue(false);
        this.particleScale.setValue(0.1f);
        this.particleColor.setColor(-1);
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
        return this.particleType.getDisplayName();
    }

    @Override
    public String aqI() {
        return this.particleType.getDisplayName();
    }

    @Override
    public String getName() {
        return this.particleType.getDisplayName();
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

