/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eD;
import net.badlion.a.ez;

public class ew {
    public ez ps;
    public float pt;
    public int duration;
    public int pu;
    public float pv = 1.0f;
    public boolean pw;
    public boolean supportsRunning = false;
    public int px = -1;
    public boolean py = false;
    public boolean playing = true;
    public int priority;

    public ew(ez ez2) {
        this(ez2, false);
    }

    public ew(ez ez2, boolean bl2) {
        this.ps = ez2;
        this.duration = ez2.ke();
        this.pw = bl2;
    }

    public ew(ez ez2, boolean bl2, int n2) {
        this(ez2, bl2);
        this.priority = n2;
    }

    public boolean isFinished() {
        return this.pw ? this.px == 0 : this.pt > (float)this.duration;
    }

    public void update() {
        if (!this.playing) {
            return;
        }
        if (this.pw || this.pt <= (float)this.duration) {
            this.pt += this.pv;
        }
        if (this.pw) {
            if (this.pt >= (float)this.duration && this.pv > 0.0f) {
                this.pt -= (float)this.duration;
                if (this.px > 0) {
                    --this.px;
                }
            } else if (this.pt < 0.0f && this.pv < 0.0f) {
                this.pt = (float)this.duration + this.pt;
                if (this.px > 0) {
                    --this.px;
                }
            }
        }
    }

    public float u(float f2) {
        float f3 = this.pt + f2 * this.pv;
        if (this.pw) {
            if (f3 >= (float)this.duration && this.pv > 0.0f) {
                f3 -= (float)this.duration;
                if (this.px > 0) {
                    --this.px;
                }
            } else if (this.pt < 0.0f && this.pv < 0.0f) {
                f3 = (float)this.duration + f3;
                if (this.px > 0) {
                    --this.px;
                }
            }
        }
        return f3;
    }

    public void a(eA eA2, float f2) {
        for (eD eD2 : this.ps.pD) {
            eB eB2 = eA2.pF.get(eD2.name);
            if (eB2 == null) continue;
            eD2.a(eB2, this.u(f2));
        }
    }

    public void a(eA eA2, float f2, float f3) {
        for (eD eD2 : this.ps.pD) {
            eB eB2 = eA2.pF.get(eD2.name);
            if (eB2 == null) continue;
            eD2.a(eB2, this.pt, f3);
        }
    }
}

