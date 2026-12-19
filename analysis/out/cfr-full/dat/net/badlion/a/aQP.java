/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aqg;
import net.badlion.a.aqh;

public class aqp
extends aqh {
    public aqp(aqg aqg2) {
        super(aqg2);
    }

    public int b(String string, int n2, int n3, int n4, int n5) {
        boolean bl2 = this.bNS.D(n2 - 2, n3 - 2, n4 + 4, n5 + 4);
        int n6 = 0;
        if (this.aWr().mT() && bl2) {
            if (this.aWd().bNY) {
                this.bNS.f(n2 - 2, n3 - 2, n4 + 4, n5 + 4, this.aWt().panelBorderOut);
                this.bNS.f(n2 + n4, n3 - 1, 1, n5 + 1, this.aWt().panelBorderLeft);
                this.bNS.f(n2 - 1, n3 + n5, n4 + 2, 1, this.aWt().panelBorderLeft);
                this.bNS.f(n2 - 1, n3 - 1, n4 + 2, 1, this.aWt().panelBorderRight);
                this.bNS.f(n2 - 1, n3 - 1, 1, n5 + 2, this.aWt().panelBorderRight);
                this.bNS.f(n2, n3, n4, n5, this.aWt().insetBackground);
            }
            n6 = 1;
        } else {
            this.bNS.z(n2, n3, n4, n5);
        }
        if (string != null) {
            this.bNS.a(string, n2 + n4 / 2 + n6 - 1, n3 + n5 / 2 + n6 - 1, false, this.bNS.f(string, n4, n5));
        }
        return this.bNS.C(n2 - 2, n3 - 2, n4 + 4, n5 + 4);
    }

    public int a(String string, int n2, int n3, int n4, int n5, int n6) {
        boolean bl2 = this.bNS.D(n2 - 2, n3 - 2, n4 + 4, n5 + 4);
        int n7 = 0;
        if (this.aWr().mT() && bl2) {
            if (this.aWd().bNY) {
                this.bNS.f(n2 - 2, n3 - 2, n4 + 4, n5 + 4, this.aWt().panelBorderOut);
                this.bNS.f(n2 + n4, n3 - 1, 1, n5 + 1, this.aWt().panelBorderLeft);
                this.bNS.f(n2 - 1, n3 + n5, n4 + 2, 1, this.aWt().panelBorderLeft);
                this.bNS.f(n2 - 1, n3 - 1, n4 + 2, 1, this.aWt().panelBorderRight);
                this.bNS.f(n2 - 1, n3 - 1, 1, n5 + 2, this.aWt().panelBorderRight);
                this.bNS.f(n2, n3, n4, n5, this.aWt().insetBackground);
            }
            n7 = 1;
        } else {
            this.bNS.z(n2, n3, n4, n5);
        }
        if (string != null) {
            float f2 = this.bNS.f(string, n4 - 2, n5);
            if (n6 < 2) {
                n6 = 2;
            }
            this.bNS.b(string, n2 + n6 + n7 - 1, (int)((float)(n3 + n5 / 2 + n7 - 2) - 2.0f * f2), false, f2);
        }
        return this.bNS.C(n2 - 2, n3 - 2, n4 + 4, n5 + 4);
    }
}

