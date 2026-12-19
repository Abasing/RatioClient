/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Xl;
import net.badlion.a.aBN;
import net.badlion.a.db;

@aBN
public class dq {
    private String serverId = null;
    private String gamemode = null;

    public dq() {
        Wy wy2;
        List<String> list;
        UP uP2 = db.minecraft.UP();
        if (uP2 != null && !(list = (wy2 = uP2.YV()).agj()).isEmpty() && list.contains("www.hypixel.net")) {
            String string;
            Xl xl2 = db.minecraft.UT().afv().afA();
            String string2 = string = xl2 == null ? "" : xl2.ajo();
            if (string.contains("You are playing on MC.HYPIXEL.NET")) {
                this.serverId = "HYPIXEL";
                this.gamemode = "UNKNOWN";
                Wx wx2 = wy2.dr(1);
                if (wx2 != null) {
                    this.gamemode = WY.getTextWithoutFormattingCodes(wx2.getDisplayName());
                }
            }
        }
    }
}

