/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.axS;
import net.badlion.a.ayD;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ayC
extends qH {
    private final ayD cnO;

    public ayC(Collection<axS> collection, Consumer<List<axS>> consumer) {
        super(false);
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().c("popup-menu-header", "lite-popup-menu-header")).d(new zu[]{new Ah(LC.b("Import Waypoints", new Object[0])).c("popup-menu-header-title", "lite-popup-menu-header-title"), new AB("lite-popup-menu").f(() -> this.close(true))});
        zu[] zuArray2 = new zu[1];
        this.cnO = new ayD(600.0f, collection, true);
        zuArray2[0] = this.cnO;
        zuArray[1] = ((zt)new zt().c("popup-menu-anchor", "lite-popup-menu-anchor", "export-waypoints-popup-container")).d(zuArray2);
        zuArray[2] = ((Ab)new Ab().c("popup-menu-footer", "lite-popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Close", new Object[0])).f(() -> this.close(true))).c("popup-menu-btn", "lite-popup-menu-btn"), ((AO)new AO(LC.b("Import", new Object[0])).f(() -> {
            consumer.accept(this.cnO.blH());
            this.close(true);
        })).c("popup-menu-btn", "lite-popup-menu-btn")});
        Object t2 = ((Ab)new Ab().c("popup-menu", "lite-popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.bQ("waypoints-edit-waypoint-visual-menu");
        this.init();
        this.aG(false);
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

