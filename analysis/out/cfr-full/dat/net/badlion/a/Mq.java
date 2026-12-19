/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import net.badlion.a.Mn;
import org.joml.Vector3f;

public class Mq {
    public float[] amn;
    private Vector3f awk;
    public Mn.f awl;
    public int awm = 6;

    public Mq(float[] fArray) {
        this.amn = fArray;
    }

    public Vector3f NR() {
        if (this.awk != null) {
            return this.awk;
        }
        float f2 = this.amn[3] - this.amn[0];
        float f3 = this.amn[4] - this.amn[1];
        float f4 = this.amn[5] - this.amn[2];
        float f5 = this.amn[6] - this.amn[0];
        float f6 = this.amn[7] - this.amn[1];
        float f7 = this.amn[8] - this.amn[2];
        float f8 = f3 * f7 - f4 * f6;
        float f9 = f4 * f5 - f2 * f7;
        float f10 = f2 * f6 - f3 * f5;
        this.awk = new Vector3f(f8, f9, f10);
        this.awk.normalize();
        return this.awk;
    }

    public int hashCode() {
        return Arrays.hashCode(this.amn);
    }

    public boolean equals(Object object) {
        if (!(object instanceof Mq)) {
            return false;
        }
        return Arrays.equals(this.amn, ((Mq)object).amn);
    }

    public Mq NS() {
        Mq mq2 = new Mq((float[])this.amn.clone());
        mq2.awl = this.awl;
        return mq2;
    }

    public /* synthetic */ Object clone() {
        return this.NS();
    }

    public static class a
    extends Mq {
        public List<Mq> awn = new ArrayList<Mq>();
        private final float width;
        private final float height;
        private final float dR;

        public a(Mq mq2) {
            super(new float[12]);
            this.e(mq2);
            float[] fArray = mq2.amn;
            float f2 = Math.min(Math.min(fArray[0], fArray[3]), Math.min(fArray[6], fArray[9]));
            float f3 = Math.min(Math.min(fArray[1], fArray[4]), Math.min(fArray[7], fArray[10]));
            float f4 = Math.min(Math.min(fArray[2], fArray[5]), Math.min(fArray[8], fArray[11]));
            float f5 = Math.max(Math.max(fArray[0], fArray[3]), Math.max(fArray[6], fArray[9]));
            float f6 = Math.max(Math.max(fArray[1], fArray[4]), Math.max(fArray[7], fArray[10]));
            float f7 = Math.max(Math.max(fArray[2], fArray[5]), Math.max(fArray[8], fArray[11]));
            this.width = f5 - f2;
            this.height = f6 - f3;
            this.dR = f7 - f4;
        }

        public void e(Mq mq2) {
            if (mq2 instanceof a) {
                this.awn.addAll(((a)mq2).awn);
            } else {
                this.awn.add(mq2);
            }
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            if (!super.equals(object)) {
                return false;
            }
            a a2 = (a)object;
            return Float.compare(this.width, a2.width) == 0 && Float.compare(this.height, a2.height) == 0 && Float.compare(this.dR, a2.dR) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), Float.valueOf(this.width), Float.valueOf(this.height), Float.valueOf(this.dR));
        }

        @Override
        public /* synthetic */ Object clone() {
            return super.NS();
        }
    }
}

