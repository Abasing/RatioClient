/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableLong
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.aCN;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableLong;

public abstract class agS {
    public final MutableLong start = new MutableLong();
    public final MutableLong end = new MutableLong();
    protected final aCN effectFrameColor = new aCN(-23296);

    public agS(long l2, long l3) {
        this.start.setValue(l2);
        this.end.setValue(l3);
    }

    public abstract zu<?> getSettings(boolean var1);

    public abstract void applyEffect(long var1);

    protected boolean isNotInRange(long l2) {
        return l2 < this.start.longValue() || l2 > this.end.longValue();
    }

    protected aCN getColor() {
        return this.effectFrameColor;
    }

    public void deserialize(String string) {
    }

    public String getEffectSettings() {
        return "";
    }

    public String getClassName() {
        return this.getClass().getName();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        agS agS2 = (agS)object;
        return Objects.equals(this.start, agS2.start) && Objects.equals(this.end, agS2.end) && Objects.equals(this.effectFrameColor, agS2.effectFrameColor);
    }

    public int hashCode() {
        return Objects.hash(this.start, this.end, this.effectFrameColor);
    }
}

