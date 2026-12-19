/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.net.URISyntaxException;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.XR;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lY
extends qH {
    private static final Logger LOGGER = LogManager.getLogger(lY.class);

    public lY(String string) {
        Object t2 = ((Ab)new Ab().bT("popup-menu")).d(new zu[]{((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Upgrade Today!", new Object[0])).bT("popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))}), ((zt)((zt)new zt().bT("popup-menu-anchor")).bT("popup-insider-anchor")).d(new zu[]{new Ae(gP.wp).bT("popup-insider-image")}), ((zt)new zt().bT("popup-menu-anchor")).d(new zu[]{new Ah(LC.b("Come check out the store and see what being a member of Badlion's Premium is all about!", new Object[0])).bT("popup-menu-label")}), ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Close", new Object[0])).bT("popup-menu-btn")).f(this::close), ((AO)((AO)new AO(LC.b("Purchase", new Object[0])).f(() -> {
            try {
                db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", string));
            }
            catch (URISyntaxException uRISyntaxException) {
                LOGGER.error((Object)uRISyntaxException);
                db.minecraft.dI("https://store.badlion.net/category/premium");
            }
            this.close();
        })).bT("popup-confirm")).bT("popup-menu-btn")})});
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

