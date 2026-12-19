/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableInt;

public class aw {
    private final MutableInt cFc = new MutableInt(-1);
    private final MutableInt cFd = new MutableInt(-1);
    private final MutableInt cFe = new MutableInt(-1);
    private long cFf = -1L;
    private List<Integer> cFg = new ArrayList<Integer>();

    public void tick() {
        if (System.currentTimeMillis() >= this.cFf + 1000L) {
            if (!db.minecraft.Vi()) {
                return;
            }
            this.cFf = System.currentTimeMillis();
            if (db.minecraft.UY() != null && db.minecraft.UP() != null && db.minecraft.kA() != null) {
                this.cFg.add(db.minecraft.UL());
                this.bBq();
            } else {
                this.cFg.clear();
                this.cFc.setValue(-1);
                this.cFd.setValue(-1);
                this.cFe.setValue(-1);
            }
        }
    }

    private void bBq() {
        int n2;
        if (this.cFg.size() < 60) {
            this.cFc.setValue(-1);
            this.cFd.setValue(-1);
            this.cFe.setValue(-1);
            return;
        }
        int n3 = 0;
        for (n2 = this.cFg.size() - 60; n2 < this.cFg.size(); ++n2) {
            n3 += this.cFg.get(n2).intValue();
        }
        this.cFc.setValue((int)((float)n3 / 60.0f));
        if (this.cFg.size() < 300) {
            this.cFd.setValue(-1);
            this.cFe.setValue(-1);
            return;
        }
        n3 = 0;
        for (n2 = this.cFg.size() - 300; n2 < this.cFg.size(); ++n2) {
            n3 += this.cFg.get(n2).intValue();
        }
        this.cFd.setValue((int)((float)n3 / 300.0f));
        if (this.cFg.size() < 900) {
            this.cFe.setValue(-1);
            return;
        }
        n3 = 0;
        for (n2 = this.cFg.size() - 900; n2 < this.cFg.size(); ++n2) {
            n3 += this.cFg.get(n2).intValue();
        }
        this.cFe.setValue((int)((float)n3 / 900.0f));
        this.cFg.subList(0, this.cFg.size() - 900).clear();
    }

    public Integer bBr() {
        return aw.e(this.cFc);
    }

    public Integer bBs() {
        return aw.e(this.cFd);
    }

    public Integer bBt() {
        return aw.e(this.cFe);
    }

    private static Integer e(MutableInt mutableInt) {
        int n2 = mutableInt.intValue();
        return n2 == -1 ? null : Integer.valueOf(n2);
    }
}

