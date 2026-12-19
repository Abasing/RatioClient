/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 */
package net.badlion.a;

import com.google.common.base.Preconditions;
import net.badlion.a.ahH;
import net.badlion.a.ahg;

public final class ahf
implements ahg {
    private boolean bfh;

    public static ahf aAT() {
        return new ahf();
    }

    @Override
    public void a(ahH ahH2) {
        Preconditions.checkState((!this.bfh ? 1 : 0) != 0, (Object)"Already applied!");
        ahH2.aBe();
        this.bfh = true;
    }

    @Override
    public void b(ahH ahH2) {
        Preconditions.checkState((boolean)this.bfh, (Object)"Not yet applied!");
        ahH2.getPaths().remove(ahH2.getPaths().size() - 1);
        this.bfh = false;
    }
}

