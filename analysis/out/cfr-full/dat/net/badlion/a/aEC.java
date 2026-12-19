/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.UA;
import net.badlion.a.aed;
import net.badlion.a.aee;

public class aec {
    private final ByteBuffer aYf;
    private final int scale;
    private final aed[] aYg;
    private UA aYh;
    private boolean aaf;

    public aec(ByteBuffer byteBuffer, int n2) {
        this.scale = n2;
        this.aYf = byteBuffer;
        this.aYg = new aed[1847296 / n2 / n2];
    }

    public int a(int n2, int n3, int n4, int n5, UA uA2) {
        this.aYh = uA2;
        this.aaf = uA2 == UA.DOWN || uA2 == UA.EAST || uA2 == UA.SOUTH;
        Arrays.fill(this.aYg, null);
        ArrayList<aed> arrayList = new ArrayList<aed>();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n6 = i2 + n3;
            aed aed3 = this.et(n6);
            this.a(aed3, n4, n5);
            arrayList.add(aed3);
        }
        for (aed aed4 : arrayList) {
            if (aed4.removed) continue;
            this.a(aed4);
        }
        arrayList.removeIf(aed2 -> aed2.removed);
        this.aYf.position(n3 * 10 * 4);
        for (aed aed5 : arrayList) {
            this.b(aed5);
        }
        return arrayList.size();
    }

    private void a(aed aed2) {
        boolean bl2;
        ArrayList<aed> arrayList;
        aed2.aYq = true;
        while (aed2.d(aed2.aYn)) {
            aed2 = aed2.aYn;
        }
        ArrayList<aed> arrayList2 = new ArrayList<aed>();
        ArrayList<aed> arrayList3 = new ArrayList<aed>();
        arrayList2.add(aed2.aYo);
        arrayList3.add(aed2.aYp);
        while (aed2.d(aed2.aYm)) {
            arrayList = aed2.aYm;
            ((aed)((Object)arrayList)).removed = true;
            aed2.aYj = ((aed)((Object)arrayList)).aYj;
            aed2.aYi = ((aed)((Object)arrayList)).aYi;
            aed2.aYm = ((aed)((Object)arrayList)).aYm;
            if (((aed)((Object)arrayList)).aYo != null) {
                ((aed)((Object)arrayList)).aYo.aYp = aed2;
            }
            if (((aed)((Object)arrayList)).aYp != null) {
                ((aed)((Object)arrayList)).aYp.aYo = aed2;
            }
            arrayList2.add(((aed)((Object)arrayList)).aYo);
            arrayList3.add(((aed)((Object)arrayList)).aYp);
        }
        block2: while (true) {
            for (aed aed3 : arrayList2) {
                bl2 = aed2.e(aed3);
                if (bl2) continue;
                break block2;
            }
            arrayList = new ArrayList();
            for (aed aed4 : arrayList2) {
                aed2.aYj = aed4.aYj;
                aed4.removed = true;
                if (aed4.aYo == null) continue;
                arrayList.add(aed4.aYo);
            }
            aed2.aYk = ((aed)arrayList2.get((int)0)).aYk;
            if (arrayList2.size() != arrayList.size()) break;
            arrayList2 = arrayList;
        }
        block5: while (true) {
            for (aed aed5 : arrayList3) {
                bl2 = aed2.e(aed5);
                if (bl2) continue;
                break block5;
            }
            arrayList = new ArrayList<aed>();
            for (aed aed6 : arrayList3) {
                aed2.aYi = aed6.aYi;
                aed6.removed = true;
                if (aed6.aYp == null) continue;
                arrayList.add(aed6.aYp);
            }
            aed2.aYl = ((aed)arrayList3.get((int)0)).aYl;
            if (arrayList3.size() != arrayList.size()) break;
            arrayList3 = arrayList;
        }
    }

    private void a(aed aed2, int n2, int n3) {
        aed aed3;
        aed aed4;
        aed aed5;
        aed aed6;
        int n4 = this.scale;
        int n5 = aed2.aYk.x - n2;
        short s2 = aed2.aYk.y;
        int n6 = aed2.aYk.aYs - n3;
        if (this.aaf) {
            int n7 = n5;
            n5 = n6;
            n6 = n7;
        }
        this.aYg[this.u((int)n5, (int)s2, (int)n6)] = aed2;
        if (n6 >= n4 + 1 && (aed6 = this.aYg[this.u(n5, s2, n6 - n4)]) != null) {
            aed2.aYo = aed6;
            aed6.aYp = aed2;
        }
        if (n6 <= 64 - n4 - 1 && (aed5 = this.aYg[this.u(n5, s2, n6 + n4)]) != null) {
            aed2.aYp = aed5;
            aed5.aYo = aed2;
        }
        if (n5 >= n4 + 1 && (aed4 = this.aYg[this.u(n5 - n4, s2, n6)]) != null) {
            aed2.aYn = aed4;
            aed4.aYm = aed2;
        }
        if (n5 < 64 - n4 - 1 && (aed3 = this.aYg[this.u(n5 + n4, s2, n6)]) != null) {
            aed2.aYm = aed3;
            aed3.aYn = aed2;
        }
    }

    private aed et(int n2) {
        int n3 = n2 * 10 * 4;
        aee aee2 = this.eu(n3);
        aee aee3 = this.eu(n3 + 10);
        aee aee4 = this.eu(n3 + 20);
        aee aee5 = this.eu(n3 + 30);
        return new aed(aee2, aee3, aee4, aee5);
    }

    private void b(aed aed2) {
        this.a(aed2.aYi);
        this.a(aed2.aYj);
        this.a(aed2.aYk);
        this.a(aed2.aYl);
    }

    private aee eu(int n2) {
        byte by2 = this.aYf.get(n2);
        byte by3 = this.aYf.get(n2 + 1);
        byte by4 = this.aYf.get(n2 + 2);
        short s2 = this.aYf.getShort(n2 + 3);
        short s3 = this.aYf.getShort(n2 + 5);
        short s4 = this.aYf.getShort(n2 + 7);
        byte by5 = this.aYf.get(n2 + 9);
        return new aee(by2, by3, by4, s2, s3, s4, by5);
    }

    private void a(aee aee2) {
        this.aYf.put(aee2.aYr);
        this.aYf.put(aee2.g);
        this.aYf.put(aee2.b);
        this.aYf.putShort(aee2.x);
        this.aYf.putShort(aee2.y);
        this.aYf.putShort(aee2.aYs);
        this.aYf.put(aee2.aYt);
    }

    private int u(int n2, int n3, int n4) {
        int n5 = n2 / this.scale;
        int n6 = n3 / this.scale;
        int n7 = n4 / this.scale;
        return (n6 - -68) * 16 * 16 * 4 * 4 / this.scale / this.scale + n5 * 16 * 4 / this.scale + n7;
    }
}

