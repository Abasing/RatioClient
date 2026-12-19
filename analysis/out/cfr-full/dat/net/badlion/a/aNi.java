/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 */
package net.badlion.a;

import net.badlion.a.ang;
import net.badlion.a.anh;
import net.badlion.a.ank;
import net.badlion.a.anl;
import org.joml.Vector2i;

public class ani {
    private final anh bAD;
    private final int offsetX;
    private final int offsetY;
    private final ank bAE;

    public ani(anh anh2, int n2, int n3, ank ank2) {
        this.bAD = anh2;
        this.offsetX = n2;
        this.offsetY = n3;
        this.bAE = ank2;
    }

    public int getWidth() {
        return this.bAE.isSwapXY() ? this.bAD.getHeight() : this.bAD.getWidth();
    }

    public int getHeight() {
        return this.bAE.isSwapXY() ? this.bAD.getWidth() : this.bAD.getHeight();
    }

    public Vector2i bu(int n2, int n3) {
        return this.bAE.transform(n2 - this.offsetX, n3 - this.offsetY, this.bAD.getWidth(), this.bAD.getHeight());
    }

    public boolean matches(int n2, int n3) {
        Vector2i vector2i = this.bu(n2, n3);
        if (vector2i.x < 0 || vector2i.x >= this.bAD.getWidth() || vector2i.y < 0 || vector2i.y >= this.bAD.getHeight()) {
            return false;
        }
        return this.bAD.matches(vector2i.x, vector2i.y);
    }

    public boolean a(ang ang2) {
        for (int i2 = 0; i2 < 9; ++i2) {
            for (int i3 = 0; i3 < 6; ++i3) {
                boolean bl2;
                anl anl2 = ang2.bt(i2, i3);
                if (anl2 == anl.UNKNOWN || (!(bl2 = this.matches(i2, i3)) || anl2 != anl.EMPTY) && (bl2 || anl2 != anl.FOSSIL)) continue;
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ani ani2 = (ani)object;
        if (this.offsetX != ani2.offsetX || this.offsetY != ani2.offsetY || this.bAD != ani2.bAD) {
            return false;
        }
        if (this.bAE == ani2.bAE) {
            return true;
        }
        for (int i2 = 0; i2 < this.getWidth(); ++i2) {
            for (int i3 = 0; i3 < this.getHeight(); ++i3) {
                if (this.matches(i2, i3) == ani2.matches(i2, i3)) continue;
                return false;
            }
        }
        return true;
    }
}

