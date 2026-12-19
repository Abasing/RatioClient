/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.At;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class amK
extends yM {
    private final Map<String, AO<?>> byS = new HashMap();
    private final zt byT;

    public amK() {
        this.bQ("skyblock-container-buttons");
        this.byT = (zt)new zt().bT("sba-sign-autofill-container");
        this.p(this.byT);
        this.init();
        this.aG(false);
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public void d(String string, At.a a2) {
        if (!ais.bia.C(amK.class)) {
            return;
        }
        if (this.byS.containsKey(string)) {
            return;
        }
        AO aO2 = (AO)((AO)new AO(string).f(a2)).bT("sba-sign-autofill-button");
        this.byS.put(string, aO2);
        this.aOs();
    }

    private void aOs() {
        for (zu<?> aO2 : this.byT.getChildren()) {
            aO2.rE();
        }
        this.byT.getChildren().clear();
        for (AO aO2 : this.byS.values()) {
            this.byT.y(aO2);
            aO2.k(this);
        }
        this.byT.bm(true);
    }
}

