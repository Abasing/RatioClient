/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Spliterators;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import net.badlion.a.Vg;
import net.badlion.a.ani;
import net.badlion.a.anj;
import net.badlion.a.anl;

public class ang {
    private final anl[][] bAC;

    private ang(anl[][] anlArray) {
        this.bAC = anlArray;
    }

    public static ang al(List<Vg> list) {
        anl[][] anlArray = new anl[9][];
        for (int i2 = 0; i2 < 9; ++i2) {
            anlArray[i2] = new anl[6];
            for (int i3 = 0; i3 < 6; ++i3) {
                anl anl2;
                int n2 = i2 + i3 * 9;
                Vg vg2 = n2 < list.size() ? list.get(n2) : null;
                anlArray[i2][i3] = anl2 = anl.from(vg2);
            }
        }
        return new ang(anlArray);
    }

    public List<ani> aPw() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new anj(), 0), false).filter(ani2 -> ani2.a(this)).collect(Collectors.toList());
    }

    public anl bt(int n2, int n3) {
        return this.bAC[n2][n3];
    }

    public boolean aPx() {
        for (int i2 = 0; i2 < 9; ++i2) {
            for (int i3 = 0; i3 < 6; ++i3) {
                if (this.bAC[i2][i3] != anl.FOSSIL) continue;
                return true;
            }
        }
        return false;
    }
}

