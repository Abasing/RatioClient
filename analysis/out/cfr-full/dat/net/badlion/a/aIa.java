/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.agC;
import net.badlion.a.agw;
import net.badlion.a.ahD;
import net.badlion.a.db;

public abstract class aia {
    private Collection<a> bgo;
    protected long startTime;
    protected long endTime;

    public aia(long l2, long l3) {
        this.startTime = l2;
        this.endTime = l3;
    }

    public final void init() {
        this.bgo = this.aBU();
    }

    public final Collection<ahD> c(agC agC2) {
        ArrayList<ahD> arrayList = new ArrayList<ahD>();
        int n2 = db.minecraft.kA().ani().getId();
        for (a a2 : this.bgo) {
            ahD ahD2 = agC2.aAo().B(a2.time);
            if (ahD2 != null) continue;
            agC2.a(a2.time, a2.bdK, -1, n2);
            arrayList.add(agC2.aAo().B(a2.time));
        }
        agC2.aAo().aBa();
        return arrayList;
    }

    public Collection<a> aBT() {
        return this.bgo;
    }

    protected abstract Collection<a> aBU();

    public static class a {
        private long time;
        private agw bdK;

        public a(long l2, agw agw2) {
            this.time = l2;
            this.bdK = agw2;
        }

        public long getTime() {
            return this.time;
        }

        public agw aBV() {
            return this.bdK;
        }
    }
}

