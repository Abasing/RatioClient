/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.XH;
import net.badlion.a.asb;

public class asa {
    private final List<b> nodes;

    public asa(a[][] aArray) {
        int n2 = aArray.length;
        int n3 = aArray[0].length;
        int n4 = n3 / 2;
        b b2 = null;
        ArrayList<b> arrayList = new ArrayList<b>();
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                if (aArray[i2][i3].value() != 0) continue;
                boolean bl2 = i2 == 0 && i3 == n4;
                b b3 = new b(i2, i3, bl2, aArray[i2][i3].bab(), null);
                if (i2 == n2 - 1 && i3 == n4) {
                    b2 = b3;
                }
                arrayList.add(b3);
            }
        }
        for (b b4 : arrayList) {
            for (b b3 : arrayList) {
                if (!b4.a(b3)) continue;
                b4.bad().add(b3);
            }
        }
        this.nodes = this.a(b2, arrayList, new ArrayList<b>());
    }

    private List<b> a(b b2, List<b> list, List<b> list2) {
        if (list.isEmpty()) {
            return null;
        }
        list.remove(b2);
        list2.add(b2);
        for (b b3 : b2.bad()) {
            if (list2.contains(b3)) continue;
            if (list.size() == 1 && list.get(0).bac()) {
                list2.add(list.get(0));
                return list2;
            }
            ArrayList<b> arrayList = new ArrayList<b>(list);
            ArrayList<b> arrayList2 = new ArrayList<b>(list2);
            List<b> list3 = this.a(b3, arrayList, arrayList2);
            if (list3 == null) continue;
            return list3;
        }
        return null;
    }

    public List<b> baa() {
        return this.nodes;
    }

    public static class b {
        private final int x;
        private final int y;
        private final boolean bVM;
        private final List<b> bVN = new ArrayList<b>();
        private final XH kZ;

        private b(int n2, int n3, boolean bl2, XH xH2) {
            this.x = n2;
            this.y = n3;
            this.bVM = bl2;
            this.kZ = xH2;
        }

        public boolean a(b b2) {
            return Math.abs(this.x - b2.x) == 1 && Math.abs(this.y - b2.y) == 0 || Math.abs(this.x - b2.x) == 0 && Math.abs(this.y - b2.y) == 1;
        }

        public boolean bac() {
            return this.bVM;
        }

        public List<b> bad() {
            return this.bVN;
        }

        public XH bae() {
            return this.kZ;
        }

        /* synthetic */ b(int n2, int n3, boolean bl2, XH xH2, asb asb2) {
            this(n2, n3, bl2, xH2);
        }
    }

    public static class a {
        private final int value;
        private final XH bVL;

        public a(int n2, XH xH2) {
            this.value = n2;
            this.bVL = xH2;
        }

        public int value() {
            return this.value;
        }

        public XH bab() {
            return this.bVL;
        }
    }
}

