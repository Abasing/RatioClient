/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.badlion.a.GU;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.aBV;
import net.badlion.a.aHx;
import net.badlion.a.db;
import net.badlion.a.rD;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class rP
extends rD {
    @aBV
    public static final String MD = LC.b("Your uploaded profiles", new Object[0]);
    private zt Bc;
    private List<YB> profiles = new ArrayList<YB>();

    public rP() {
        this.bp(MD);
        this.wc();
    }

    @Override
    public Collection<zu<?>> vR() {
        this.Bc = (zt)((zt)new zt().bT("profile-upload-modal-center-container")).l(this.wa());
        return Collections.singleton(this.Bc);
    }

    private List<zu<?>> wa() {
        ArrayList arrayList = new ArrayList();
        for (YB yB2 : this.profiles) {
            arrayList.add(new GU(this, yB2, true));
        }
        return arrayList;
    }

    public void wb() {
        this.Bc.rE();
        this.Bc.getChildren().clear();
        this.Bc.l(this.wa());
        this.Bc.k(this);
        this.Bc.Bl();
    }

    public void wc() {
        db.getInstance().fU().a(null, null, db.minecraft.lT().getPlayerUUID(), aHx.a.MOST_RECENT, 0, 30);
    }

    public List<YB> vZ() {
        return this.profiles;
    }
}

