/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  cj
 *  org.apache.logging.log4j.LogManager
 *  yo
 */
package net.badlion.a;

import net.badlion.a.ce;
import org.apache.logging.log4j.LogManager;

public class bZ {
    public static zx a(alz alz2, ce ce2, cj cj2) {
        afh afh2 = alz2.c();
        try {
            zx zx2 = null;
            zw zw2 = afh2.c(ce2, cj2);
            if (zw2 != null) {
                afh afh3 = zw2 instanceof yo && !afh2.M() ? afh.a(zw2) : afh2;
                zx2 = new zx(zw2, 1, afh3.j(ce2, cj2));
            }
            if (zx2 != null) {
                return zx2;
            }
        }
        catch (Exception exception) {
            LogManager.getLogger().debug("Could not get the pick block for: {}", (Object)alz2, (Object)exception);
        }
        return null;
    }
}

