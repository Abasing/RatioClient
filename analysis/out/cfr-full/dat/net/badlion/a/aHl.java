/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.ahG;
import net.badlion.a.ahH;
import net.badlion.a.ahg;
import net.badlion.a.ahy;

public final class ahl
implements ahg {
    private final ahG bfn;
    private final ahy bff;
    private ahy bfo;
    private boolean bfh;

    public static ahl b(ahG ahG2, ahy ahy2) {
        return new ahl(ahG2, ahy2);
    }

    ahl(ahG ahG2, ahy ahy2) {
        this.bfn = ahG2;
        this.bff = ahy2;
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        this.bfo = this.bfn.aBd();
        this.bfn.b(this.bff);
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        this.bfn.b(this.bfo);
        this.bfh = false;
    }
}

