/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.anh;
import net.badlion.a.ani;
import net.badlion.a.ank;

public class anj
implements Iterator<ani> {
    public static final int bAF = 9;
    public static final int bAG = 6;
    private final List<anh> bAH = Lists.newArrayList((Object[])anh.values());
    private final List<ank> bAI = this.aPz();
    private int acb = 0;
    private int acc = 0;

    @Override
    public boolean hasNext() {
        return !this.bAH.isEmpty();
    }

    public ani aPy() {
        ank ank3;
        int n2;
        int n3;
        anh anh2 = this.bAH.get(this.bAH.size() - 1);
        ani ani2 = new ani(anh2, n3 = this.acb++, n2 = this.acc++, ank3 = this.bAI.get(this.bAI.size() - 1));
        if (this.acb + ani2.getWidth() > 9) {
            this.acb = 0;
            if (this.acc + ani2.getHeight() > 6) {
                this.acc = 0;
                this.bAI.remove(this.bAI.size() - 1);
                if (this.bAI.isEmpty()) {
                    this.bAH.remove(this.bAH.size() - 1);
                    if (!this.bAH.isEmpty()) {
                        anh anh3 = this.bAH.get(this.bAH.size() - 1);
                        this.bAI.addAll(this.aPz());
                        this.bAI.removeIf(ank2 -> 6 < (ank2.isSwapXY() ? anh3.getWidth() : anh3.getHeight()));
                    }
                }
            }
        }
        return ani2;
    }

    private List<ank> aPz() {
        anh anh2 = this.bAH.get(this.bAH.size() - 1);
        ArrayList<ank> arrayList = new ArrayList<ank>();
        block0: for (ank ank2 : ank.values()) {
            ani ani2 = new ani(anh2, 0, 0, ank2);
            for (ank ank3 : arrayList) {
                ani ani3 = new ani(anh2, 0, 0, ank3);
                if (!ani2.equals(ani3)) continue;
                continue block0;
            }
            arrayList.add(ank2);
        }
        return arrayList;
    }

    @Override
    public /* synthetic */ Object next() {
        return this.aPy();
    }
}

