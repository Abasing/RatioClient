/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.net.URISyntaxException;
import net.badlion.a.LC;
import net.badlion.a.XR;
import net.badlion.a.aBV;
import net.badlion.a.aFJ;
import net.badlion.a.aFL;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.ed;
import net.badlion.a.kj;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kx
extends kj {
    private static final Logger LOGGER = LogManager.getLogger(kx.class);
    @aBV
    public static final String CQ = LC.b("Spray Menu", new Object[0]);

    public kx() {
        super(aNH.SPRAY);
    }

    @Override
    public boolean aG(String string) {
        return aFL.X(Integer.parseInt(string));
    }

    @Override
    public String aH(String string) {
        ed ed2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        aFJ aFJ2 = ed2.Z(string);
        if (aFJ2 != null) {
            return aFJ2.hs(false);
        }
        return null;
    }

    @Override
    public void aI(String string) {
        ed ed2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
        aFJ aFJ2 = ed2.Z(string);
        if (aFJ2 != null) {
            aFJ2.getKey();
        }
    }

    @Override
    public String qz() {
        try {
            return XR.a("https://store.badlion.net/category/spray/badlion", "store", "minecraft", "sprays");
        }
        catch (URISyntaxException uRISyntaxException) {
            LOGGER.error((Object)uRISyntaxException);
            return "https://store.badlion.net/category/spray/badlion";
        }
    }
}

