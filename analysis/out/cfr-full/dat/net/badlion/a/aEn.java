/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.XT;
import net.badlion.a.Yc;
import net.badlion.a.Yh;
import net.badlion.a.adV;
import net.badlion.a.aeo;
import net.badlion.a.db;

public class aen {
    private final Map<adV, a> map = new HashMap<adV, a>();
    private final Yc qA = db.minecraft.kA();

    private a b(adV adV2) {
        return this.map.computeIfAbsent(adV2, adV3 -> new a(adV2, null));
    }

    public a bj(int n2, int n3) {
        return this.b(new adV(n2, n3));
    }

    public XT ani() {
        return this.qA.ani();
    }

    public Yc kA() {
        return this.qA;
    }

    public class a {
        private final adV aXz;
        private Yh aYz;

        private a(adV adV2) {
            this.aXz = adV2;
        }

        public List<a> eB(int n2) {
            ArrayList<a> arrayList = new ArrayList<a>();
            for (int i2 = -n2; i2 <= n2; ++i2) {
                for (int i3 = -n2; i3 <= n2; ++i3) {
                    arrayList.add(aen.this.bj(i3 + this.aXz.auT(), i2 + this.aXz.auU()));
                }
            }
            return arrayList;
        }

        public int auM() {
            return this.aXz.auT();
        }

        public int auN() {
            return this.aXz.auU();
        }

        public Yh auZ() {
            return this.aYz;
        }

        public void a(Yh yh2) {
            this.aYz = yh2;
        }

        /* synthetic */ a(adV adV2, aeo aeo2) {
            this(adV2);
        }
    }
}

