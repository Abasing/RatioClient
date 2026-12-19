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
import net.badlion.a.ahH;
import net.badlion.a.ahg;

public final class ahe
implements ahg {
    private final int bfi;
    private final long time;
    private int index;
    private boolean bfh;

    public static ahe d(ahE ahE2, long l2) {
        return new ahe(ahE2.aAW().getPaths().indexOf(ahE2), l2);
    }

    ahe(int n2, long l2) {
        this.bfi = n2;
        this.time = l2;
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        ahE ahE2 = ahH2.getPaths().get(this.bfi);
        ahD ahD2 = ahE2.A(this.time);
        this.index = Iterables.indexOf(ahE2.aAX(), (Predicate)Predicates.equalTo((Object)ahD2));
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        ahE ahE2 = ahH2.getPaths().get(this.bfi);
        ahE2.a((ahD)Iterables.get(ahE2.aAX(), (int)this.index), true);
        this.bfh = false;
    }
}

