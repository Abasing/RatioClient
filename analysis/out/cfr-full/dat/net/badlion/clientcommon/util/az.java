/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.util;

import net.badlion.a.aBP;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class az
extends MutableBoolean {
    private transient Boolean cFj = null;
    private transient String forceReason;

    public az() {
    }

    public az(boolean bl2) {
        super(bl2);
    }

    public az(Boolean bl2) {
        super(bl2);
    }

    public Boolean getValue() {
        return this.cFj == null ? super.getValue() : this.cFj;
    }

    public boolean isFalse() {
        return (this.cFj == null ? super.getValue() : this.cFj) == false;
    }

    public boolean isTrue() {
        return this.cFj == null ? super.getValue() : this.cFj;
    }

    @aBP
    public boolean booleanValue() {
        return this.cFj == null ? super.getValue() : this.cFj;
    }

    public boolean bBu() {
        return this.cFj != null;
    }

    public void Z(Boolean bl2) {
        this.cFj = bl2;
        this.forceReason = null;
    }

    public void a(Boolean bl2, String string) {
        this.cFj = bl2;
        this.forceReason = string;
    }

    public void setFalse() {
        super.setValue(false);
    }

    public void setTrue() {
        super.setValue(true);
    }

    public String getForceReason() {
        return this.forceReason;
    }

    public boolean bBv() {
        return super.booleanValue();
    }

    public String toString() {
        return "ForcableMutableBoolean(value=" + this.booleanValue() + ", force=" + this.cFj + ", forceReason=" + this.forceReason + ")";
    }
}

