/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Iterables
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahG;
import net.badlion.a.ahH;
import net.badlion.a.ahg;
import net.badlion.a.ahy;

public final class ahj
implements ahg {
    private final int bfi;
    private final int index;
    private volatile ahD bfk;
    private volatile ahy bfl;
    private boolean bfh;

    public static ahj c(ahE ahE2, ahD ahD2) {
        return new ahj(ahE2.aAW().getPaths().indexOf(ahE2), Iterables.indexOf(ahE2.aAX(), (Predicate)Predicates.equalTo((Object)ahD2)));
    }

    ahj(int n2, int n3) {
        this.bfi = n2;
        this.index = n3;
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        ahE ahE2 = ahH2.getPaths().get(this.bfi);
        if (!ahE2.aAY().isEmpty()) {
            this.bfl = this.index == ahE2.aAY().size() ? ((ahG)Iterables.get(ahE2.aAY(), (int)(this.index - 1))).aBd() : ((ahG)Iterables.get(ahE2.aAY(), (int)this.index)).aBd();
        }
        this.bfk = (ahD)Iterables.get(ahE2.aAX(), (int)this.index);
        ahE2.a(this.bfk, true);
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        ahE ahE2 = ahH2.getPaths().get(this.bfi);
        ahE2.b(this.bfk);
        if (this.bfl != null) {
            if (this.index == ahE2.aAY().size()) {
                ((ahG)Iterables.get(ahE2.aAY(), (int)(this.index - 1))).b(this.bfl);
            } else {
                ((ahG)Iterables.get(ahE2.aAY(), (int)this.index)).b(this.bfl);
            }
        }
        this.bfh = false;
    }

    public int getIndex() {
        return this.index;
    }
}

