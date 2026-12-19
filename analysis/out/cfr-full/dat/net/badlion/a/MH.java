/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Collections2
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import net.badlion.a.Ab;
import net.badlion.a.EN;
import net.badlion.a.JD;
import net.badlion.a.aeN;
import net.badlion.a.db;
import net.badlion.a.mi;
import net.badlion.a.mj;
import net.badlion.a.zJ;
import net.badlion.a.zV;
import net.badlion.a.zu;

public class mh
extends Ab<mh> {
    private final zu<?> ET;
    private final EN<?> EU;
    private final Collection<aeN> EV;

    public mh(Collection<aeN> collection) {
        this.EV = collection;
        zu[] zuArray = new zu[2];
        this.ET = ((zV)new zV().bT("jei-items-list")).l(this.rt());
        zuArray[0] = this.ET;
        this.EU = this.rv().B(new mi(this));
        zuArray[1] = this.EU;
        ((mh)this.bT("jei-main-container-tiny")).d(zuArray);
    }

    public boolean rr() {
        return this.EU.Eg().isFocused();
    }

    public boolean rs() {
        float f2 = db.minecraft.UH();
        float f3 = db.minecraft.UI();
        JD jD2 = db.getInstance().fI().Ae();
        float f4 = jD2.getX() + 10;
        float f5 = jD2.getY() + 20;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 + this.EU.width > f2) {
            f4 = f2 - this.EU.width;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        } else if (f5 + this.EU.height > f3) {
            f5 = f3 - this.EU.height;
        }
        return this.ET.H((int)f4, (int)f5);
    }

    private Collection<zu<?>> rt() {
        return this.aO("");
    }

    private Collection<zu<?>> aO(String string) {
        Collection collection;
        ArrayList arrayList = new ArrayList();
        if (string.isEmpty()) {
            collection = this.EV;
        } else {
            String string2 = string.toLowerCase(Locale.ROOT);
            collection = Collections2.filter(this.EV, (Predicate)new mj(this, string2));
        }
        for (aeN aeN2 : collection) {
            arrayList.add(this.a(aeN2));
        }
        return arrayList;
    }

    private void ru() {
        for (zu<?> zu2 : this.ET.getChildren()) {
            zu2.rE();
        }
        this.ET.getChildren().clear();
    }

    protected EN<?> rv() {
        return (EN)new EN().bT("jei-search-field");
    }

    protected zJ a(aeN aeN2) {
        return (zJ)new zJ(aeN2).bT("jei-item-stack-tiny");
    }

    static /* synthetic */ void a(mh mh2) {
        mh2.ru();
    }

    static /* synthetic */ Collection a(mh mh2, String string) {
        return mh2.aO(string);
    }

    static /* synthetic */ zu b(mh mh2) {
        return mh2.ET;
    }
}

