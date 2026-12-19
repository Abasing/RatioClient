/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.ahE;
import net.badlion.a.ahH;
import net.badlion.a.ahg;

public final class ahk
implements ahg {
    private final int bfi;
    private volatile ahE bfm;
    private boolean bfh;

    public static ahk b(ahE ahE2) {
        return new ahk(ahE2.aAW().getPaths().indexOf(ahE2));
    }

    ahk(int n2) {
        this.bfi = n2;
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        this.bfm = ahH2.getPaths().remove(this.bfi);
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        ahH2.getPaths().add(this.bfi, this.bfm);
        this.bfh = false;
    }
}

