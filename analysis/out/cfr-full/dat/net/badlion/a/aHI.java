/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.ahH;
import net.badlion.a.ahL;
import net.badlion.a.ahg;
import net.badlion.a.ahy;

public final class ahi
implements ahg {
    private final ahy bff;
    private final ahL bfg;
    private boolean bfh;

    public static ahi b(ahy ahy2, ahL ahL2) {
        return new ahi(ahy2, ahL2);
    }

    ahi(ahy ahy2, ahL ahL2) {
        this.bff = ahy2;
        this.bfg = ahL2;
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        this.bff.g(this.bfg);
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        this.bff.f(this.bfg);
        this.bfh = false;
    }
}

