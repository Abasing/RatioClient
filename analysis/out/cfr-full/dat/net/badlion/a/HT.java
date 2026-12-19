/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.HA;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.uT;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.hooks.o;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ht
extends HA {
    private static final Logger LOGGER = LogManager.getLogger(Ht.class);

    public Ht(uT uT2, String string) {
        super(uT2);
        BufferedImage bufferedImage = null;
        try {
            bufferedImage = o.readBufferedImage(net.badlion.clientcommon.util.x.getResourceAsStream("pack.png"));
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to get pack.png", throwable);
        }
        ((HA)this.bT("resource-pack-menu-column-resource-pack-container")).d(new zu[]{((zu)new Ae(bufferedImage).by(true)).bT("resource-pack-menu-column-resource-pack-image"), ((zt)new zt().bT("resource-pack-menu-column-resource-pack-info")).d(new zu[]{((Ah)new Ah("Default Pack").bT("resource-pack-menu-column-resource-pack-title")).bT(string), ((Ah)new Ah(db.getInstance().fr().is1_16AndUp() ? LC.b("The default look and feel of Minecraft", new Object[0]) : LC.b("The default look of Minecraft", new Object[0])).bT("resource-pack-menu-column-resource-pack-description")).bT(string)})});
    }
}

