/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.PP;
import net.badlion.a.Qa;
import net.badlion.a.Qd;
import net.badlion.a.Qh;
import net.badlion.a.Qi;
import net.badlion.a.SS;
import net.badlion.a.SU;
import net.badlion.a.SV;
import net.badlion.a.SW;
import net.badlion.a.SX;
import net.badlion.a.SY;
import net.badlion.a.Ui;
import net.badlion.a.Um;

public class ST
extends SS {
    protected <V> void a(String string, boolean bl2, V[] VArray) {
        this.a(string, new String[0], bl2, null, null, VArray, null);
    }

    protected <V> void a(String string, boolean bl2, Um<V> um2, V[] VArray) {
        this.a(string, new String[0], bl2, um2, null, VArray, null);
    }

    protected <V> void a(String string, String[] stringArray, boolean bl2, V[] VArray) {
        this.a(string, stringArray, bl2, null, null, VArray, null);
    }

    protected <V> void a(String string, boolean bl2, V[] VArray, V v2) {
        this.a(string, new String[0], bl2, null, null, VArray, v2);
    }

    protected <V> void a(String string, String[] stringArray, boolean bl2, V[] VArray, V v2) {
        this.a(string, stringArray, bl2, null, null, VArray, v2);
    }

    protected <V> void a(String string, boolean bl2, Ui<V> ui2, V[] VArray, V v2) {
        this.a(string, new String[0], bl2, null, ui2, VArray, v2);
    }

    protected <V> void a(String string, String[] stringArray, boolean bl2, Ui<V> ui2, V[] VArray, V v2) {
        this.a(string, stringArray, bl2, null, ui2, VArray, v2);
    }

    protected <V> void a(String string, boolean bl2, Um<V> um2, Ui<V> ui2, V[] VArray, V v2) {
        this.a(string, new String[0], bl2, um2, ui2, VArray, v2);
    }

    @Override
    protected <V> void a(String string, String[] stringArray, boolean bl2, Um<V> um2, Ui<V> sU2, V[] VArray, V v2) {
        if (VArray == null || VArray.length == 0) {
            return;
        }
        if (sU2 == null) {
            sU2 = new SU(this);
        }
        if (v2 == null) {
            v2 = VArray[0];
        }
        Qa qa2 = new Qa(new SY(-155 + this.aJA % 2 * 160, 21 * (this.aJA / 2) - 12));
        PP.a a2 = PP.a.aGH;
        if (bl2) {
            if (VArray[0] instanceof Float && VArray.length == 2) {
                float f2 = ((Float)VArray[0]).floatValue();
                float f3 = ((Float)VArray[1]).floatValue();
                SU sU3 = sU2;
                Um<V> um3 = um2;
                Float f4 = (Float)v2;
                Qi qi2 = (Qi)this.aJB.a(qa2, a2.width, a2.height, f2, f3, true, new SV(this, um3, string), (Ui<Float>)sU3).Tp();
                qi2.c(f4);
            } else {
                Qh qh2 = (Qh)this.aJB.a(qa2, PP.a.aGH, VArray, new SW(this, um2, string), sU2).Tp();
                qh2.u(v2);
            }
        } else {
            Qd qd2 = (Qd)this.aJB.b(qa2, PP.a.aGH, VArray, new SX(this, um2, string), sU2).Tp();
            qd2.s(v2);
        }
        if (stringArray.length > 0) {
            this.aJB.a(false, stringArray);
        }
        ++this.aJA;
    }
}

