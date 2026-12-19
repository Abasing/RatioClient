/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.nj;
import net.badlion.a.nt;
import org.jetbrains.annotations.NotNull;

public abstract class ns
implements nt {
    public int a(@NotNull nt nt2) {
        int n2;
        int n3 = 0;
        int n4 = 0;
        n3 += this.isFavorite() ? 1 : 0;
        n4 += nt2.isFavorite() ? 1 : 0;
        if (asw.isOnSkyblock()) {
            if (this instanceof nj) {
                n3 += ((nj)this).sy() instanceof ais ? 2 : 0;
            }
            if (nt2 instanceof nj) {
                n4 += ((nj)nt2).sy() instanceof ais ? 2 : 0;
            }
        }
        if ((n2 = Integer.compare(n4, n3)) == 0 && db.getInstance().getActiveModProfile().getBetterframesConfig().getEnhancedModSorting().booleanValue()) {
            n2 = Integer.compare(n4 += nt2.isEnabled() ? 1 : 0, n3 += this.isEnabled() ? 1 : 0);
        }
        if (n2 == 0) {
            n2 = this.getDisplayName().compareTo(nt2.getDisplayName());
        }
        return n2;
    }

    @Override
    public /* synthetic */ int compareTo(@NotNull Object object) {
        return this.a((nt)object);
    }
}

