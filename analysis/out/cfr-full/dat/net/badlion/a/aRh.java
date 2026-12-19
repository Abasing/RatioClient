/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.aRe;
import net.badlion.a.aRg;

public class aRh {
    public String name;
    public double ceJ = 0.0;
    public final boolean cZd;
    public final Map<aRg, List<a>> cZe = new HashMap<aRg, List<a>>();
    private final transient aRe cZf;

    public aRh(String string, boolean bl2, aRe aRe2) {
        this.name = string;
        this.cZd = bl2;
        this.cZf = aRe2;
    }

    public void a(double d2, aRg aRg3, int n2, String string) {
        this.ceJ += d2;
        if (this.cZf.bJV() && d2 != 0.0) {
            a a2 = new a(n2, string, d2, aRg3);
            List list = this.cZe.computeIfAbsent(aRg3, aRg2 -> new ArrayList());
            list.add(a2);
        }
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof aRh)) {
            return false;
        }
        aRh aRh2 = (aRh)object;
        return Double.compare(this.ceJ, aRh2.ceJ) == 0 && this.cZd == aRh2.cZd && Objects.equals(this.name, aRh2.name) && Objects.equals(this.cZe, aRh2.cZe) && Objects.equals(this.cZf, aRh2.cZf);
    }

    public int hashCode() {
        return Objects.hash(this.name, this.ceJ, this.cZd, this.cZe, this.cZf);
    }

    public static class a {
        public final int count;
        public final String cZg;
        public final double cZh;
        public final aRg cZi;

        public a(int n2, String string, double d2, aRg aRg2) {
            this.count = n2;
            this.cZg = string;
            this.cZh = d2;
            this.cZi = aRg2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            return this.count == a2.count && Double.compare(this.cZh, a2.cZh) == 0 && Objects.equals(this.cZg, a2.cZg) && this.cZi == a2.cZi;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.count, this.cZg, this.cZh, this.cZi});
        }
    }
}

