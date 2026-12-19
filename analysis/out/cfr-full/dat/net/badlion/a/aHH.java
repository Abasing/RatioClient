/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import net.badlion.a.ahH;
import net.badlion.a.ahg;

public class ahh
implements ahg {
    private final List<ahg> bfj;
    private boolean bfh;

    public static ahh a(ahg ... ahgArray) {
        return new ahh(Arrays.asList(ahgArray), false);
    }

    public static ahh b(ahg ... ahgArray) {
        return new ahh(Arrays.asList(ahgArray), true);
    }

    ahh(List<ahg> list, boolean bl2) {
        this.bfj = list;
        this.bfh = bl2;
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        for (ahg ahg2 : this.bfj) {
            ahg2.a(ahH2);
        }
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        ListIterator<ahg> listIterator = this.bfj.listIterator(this.bfj.size());
        while (listIterator.hasPrevious()) {
            listIterator.previous().b(ahH2);
        }
        this.bfh = false;
    }
}

