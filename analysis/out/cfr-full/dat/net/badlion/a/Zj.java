/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.zi;

public class zj {
    private final List<zi> VF = new ArrayList<zi>();
    private final List<zi> VG = new ArrayList<zi>();
    private boolean VH = false;

    public void a(zi zi2, boolean bl2) {
        if (bl2) {
            this.VF.add(zi2);
        } else {
            this.VG.add(zi2);
        }
    }

    public List<zi> AH() {
        return this.VF;
    }

    public List<zi> AI() {
        return this.VG;
    }

    public void reset() {
        this.VF.clear();
        this.VG.clear();
    }

    public void bi(boolean bl2) {
        this.VH = bl2;
    }

    public boolean AJ() {
        return this.VH;
    }
}

