/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.Date;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Fj;
import net.badlion.a.Hw;
import net.badlion.a.Hx;
import net.badlion.a.Kc;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.aIM;
import net.badlion.a.gP;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Hv
extends Ab<Hv> {
    private final Fj<?> ajn;
    private final aIM ajo;

    public Hv(aIM aIM2, String string, String string2, String string3, String string4, Date date, int n2, int n3, int n4) {
        this.ajo = aIM2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String string5 = simpleDateFormat.format(date);
        zu[] zuArray = new zu[3];
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ae(aIM2.thumbnailKey).bT("resource-pack-search-menu-pack-search-element-icon");
        zu[] zuArray3 = new zu[6];
        zt zt2 = (zt)((zt)new zt().bT("resource-pack-search-menu-pack-search-element-text-section-header")).d(new zu[]{new Ah(string).bT("resource-pack-search-menu-pack-search-element-text-section-header-text")});
        zuArray3[0] = zt2;
        zuArray3[1] = new Ah(string3).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        zuArray3[2] = new Ah(LC.b("Size: {0}kb", n2)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        zuArray3[3] = new Ah(LC.b("Tags: {0}", string4)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        zuArray3[4] = new Ah(LC.b("Created: {0}", string5)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        zuArray3[5] = new Ah(LC.b("Downloads: {0}", n3)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text");
        zuArray2[1] = ((zt)new zt().bT("resource-pack-search-menu-pack-search-element-text-section")).d(zuArray3);
        zuArray[0] = ((zt)new zt().bT("resource-pack-search-menu-pack-search-element-top-section")).d(zuArray2);
        zuArray[1] = ((zt)new zt().bT("resource-pack-search-menu-pack-search-element-button-container")).d(new zu[]{((AO)((AO)new AO(LC.b("Preview", new Object[0])).f(new Hw(this))).bT("resource-pack-search-menu-pack-search-element-button")).bj(aIM2.screenshots.size() == 0), ((AO)new AO(LC.b("Download", new Object[0])).f(new Hx(this))).bT("resource-pack-search-menu-pack-search-element-button")});
        this.ajn = (Fj)new Fj().bT("resource-pack-search-menu-pack-search-element-bar");
        zuArray[2] = this.ajn;
        ((Hv)this.bT("resource-pack-search-menu-pack-search-element-container")).d(zuArray);
        Ae[] aeArray = new Ae[5];
        for (int i2 = 0; i2 < 5; ++i2) {
            aeArray[i2] = (Ae)new Ae(gP.vx).bT("resource-pack-search-menu-pack-search-element-star");
            if (i2 >= n4) continue;
            aeArray[i2].a(new aCN(-80570));
        }
        zt2.d(aeArray);
        this.c(Kc.TICK);
    }

    @Override
    public void tick() {
        super.tick();
        this.ajn.bj(!this.ajo.downloading);
        this.ajn.aG((float)this.ajo.downloadProgress / 100.0f);
        if (this.ajo.downloadProgress == 100) {
            this.ajn.bT("resource-pack-search-menu-pack-search-element-bar-done");
            this.ajn.nx();
        }
    }

    static /* synthetic */ aIM a(Hv hv2) {
        return hv2.ajo;
    }
}

