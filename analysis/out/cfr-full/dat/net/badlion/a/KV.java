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
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.XR;
import net.badlion.a.aBV;
import net.badlion.a.aNH;
import net.badlion.a.dI;
import net.badlion.a.db;
import net.badlion.a.ej;
import net.badlion.a.kj;
import net.badlion.clientcommon.emotes.emotes.a;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kv
extends kj {
    private static final Logger LOGGER = LogManager.getLogger(kv.class);
    @aBV
    public static final String CO = LC.b("Emote Menu", new Object[0]);

    public kv() {
        super(aNH.EMOTE);
    }

    @Override
    public boolean aG(String string) {
        return ej.V(string);
    }

    @Override
    public String aH(String string) {
        dI dI2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        a a2 = dI2.U(string);
        if (a2 == null) {
            return "";
        }
        return a2.ks();
    }

    @Override
    public void aI(String string) {
        dI dI2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        a a2 = dI2.U(string);
        if (a2 != null) {
            a2.jI();
        }
    }

    @Override
    public String qz() {
        try {
            return XR.a("https://store.badlion.net/category/emote/badlion", "store", "minecraft", "emotes");
        }
        catch (URISyntaxException uRISyntaxException) {
            LOGGER.error((Object)uRISyntaxException);
            return "https://store.badlion.net/category/emote/badlion";
        }
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Emotes").d("wheelMenu", false).Qr());
    }
}

