/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aqg;
import net.badlion.a.aqh;

public class aqs
extends aqh {
    public aqs(aqg aqg2) {
        super(aqg2);
    }

    public void z(int n2, int n3, int n4, int n5) {
        if (this.aWd().bNY) {
            this.bNS.f(n2 - 2, n3 - 2, n4 + 4, n5 + 4, this.aWt().panelBorderOut);
            this.bNS.f(n2 - 1, n3 - 1, n4 + 1, 1, this.aWt().panelBorderLeft);
            this.bNS.f(n2 - 1, n3 - 1, 1, n5 + 1, this.aWt().panelBorderLeft);
            this.bNS.f(n2 + n4, n3 - 1, 1, n5 + 1, this.aWt().panelBorderRight);
            this.bNS.f(n2 - 1, n3 + n5, n4 + 2, 1, this.aWt().panelBorderRight);
            this.bNS.f(n2, n3, n4, n5, this.aWt().panelBackground);
        }
    }

    public void A(int n2, int n3, int n4, int n5) {
        if (this.aWd().bNY) {
            this.bNS.f(n2 - 1, n3 - 1, n4 + 2, n5 + 2, this.aWt().insetBackground);
            this.bNS.f(n2 - 1, n3 - 1, n4 + 2, 1, this.aWt().insetBorderLeft);
            this.bNS.f(n2 - 1, n3 - 1, 1, n5 + 2, this.aWt().insetBorderLeft);
            this.bNS.f(n2 + n4, n3 - 1, 1, n5 + 2, this.aWt().insetBorderRight);
            this.bNS.f(n2 - 1, n3 + n5, n4 + 2, 1, this.aWt().insetBorderRight);
        }
    }

    public void aj(int n2, int n3, int n4) {
        if (this.aWd().bNY) {
            this.bNS.f(n2, n3, n4, 1, this.aWt().insetBorderLeft);
        }
    }
}

