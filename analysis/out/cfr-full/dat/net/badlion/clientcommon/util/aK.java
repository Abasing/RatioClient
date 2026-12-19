/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.util;

import net.badlion.a.aBP;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ak
extends MutableBoolean {
    private transient MutableBoolean cEP = null;
    @aBP
    private boolean set = false;

    public ak() {
    }

    public ak(boolean bl2) {
        super(bl2);
    }

    public void ao(MutableBoolean mutableBoolean) {
        this.cEP = mutableBoolean;
    }

    public void setValue(Boolean bl2) {
        super.setValue(bl2);
        this.set = true;
    }

    public void setValue(boolean bl2) {
        super.setValue(bl2);
        this.set = true;
    }

    public boolean isTrue() {
        return !this.set && this.cEP != null ? this.cEP.isTrue() : super.isTrue();
    }

    public boolean isFalse() {
        return !this.set && this.cEP != null ? this.cEP.isFalse() : super.isFalse();
    }

    public Boolean getValue() {
        return !this.set && this.cEP != null ? this.cEP.getValue() : super.getValue();
    }

    public boolean booleanValue() {
        return !this.set && this.cEP != null ? this.cEP.booleanValue() : super.booleanValue();
    }

    public Boolean toBoolean() {
        return !this.set && this.cEP != null ? this.cEP.toBoolean() : super.toBoolean();
    }

    public boolean equals(Object object) {
        if (object instanceof MutableBoolean) {
            return this.booleanValue() == ((MutableBoolean)object).booleanValue();
        }
        return false;
    }

    public int hashCode() {
        return this.booleanValue() ? Boolean.TRUE.hashCode() : Boolean.FALSE.hashCode();
    }

    public int compareTo(MutableBoolean mutableBoolean) {
        boolean bl2 = mutableBoolean.booleanValue();
        boolean bl3 = this.booleanValue();
        return bl3 == bl2 ? 0 : (bl3 ? 1 : -1);
    }

    public String toString() {
        return String.valueOf(!this.set && this.cEP != null ? this.cEP : Boolean.valueOf(this.booleanValue()));
    }

    public boolean isSet() {
        return this.set;
    }

    public void hA(boolean bl2) {
        this.setValue(bl2);
        this.cEP = null;
        this.set = false;
    }
}

