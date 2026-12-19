/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.clientcommon.util.cl;

public class eE {
    public short pT;
    public float value;
    public byte pU = 0;
    public float pV;
    public float pW;

    public static eE d(List<cl> list) {
        if (list.size() == 8) {
            float f2 = list.get(4).bDg();
            float f3 = list.get(5).bDg();
            float f4 = list.get(6).bDg();
            float f5 = list.get(7).bDg();
            return new eE(list.get(1).parseInt(), list.get(2).bDg(), list.get(3).toString(), f2, f3, f4, f5);
        }
        if (list.size() == 4) {
            return new eE(list.get(1).parseInt(), list.get(2).bDg(), list.get(3).toString());
        }
        if (list.size() == 3) {
            return new eE(list.get(1).parseInt(), list.get(2).bDg());
        }
        return null;
    }

    public static byte ak(String string) {
        if (string.equals("CONSTANT")) {
            return 1;
        }
        if (string.equals("BEZIER")) {
            return 2;
        }
        return 0;
    }

    public static float e(float f2, float f3, float f4) {
        return f2 + (f3 - f2) * f4;
    }

    public eE(int n2, float f2) {
        this.pT = (short)n2;
        this.value = f2;
    }

    public eE(int n2, float f2, String string) {
        this(n2, f2);
        this.pU = eE.ak(string);
    }

    public eE(int n2, float f2, String string, float f3, float f4, float f5, float f6) {
        this(n2, f2, string);
        this.pV = f4;
        this.pW = f6;
    }

    public float a(float f2, eE eE2) {
        if (this.pU == 1) {
            return this.value;
        }
        if (this.pU == 2) {
            float f3 = eE.e(this.value, this.pW, f2);
            float f4 = eE.e(this.pW, eE2.pV, f2);
            float f5 = eE.e(eE2.pV, eE2.value, f2);
            float f6 = eE.e(f3, f4, f2);
            float f7 = eE.e(f4, f5, f2);
            return eE.e(f6, f7, f2);
        }
        return eE.e(this.value, eE2.value, f2);
    }
}

