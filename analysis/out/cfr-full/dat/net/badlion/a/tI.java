/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.FF;
import net.badlion.a.FH;
import net.badlion.a.Yq;
import net.badlion.a.db;
import net.badlion.a.tJ;
import net.badlion.a.tN;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class tI
extends tN {
    private final Yq GR;

    public tI(Yq yq2) {
        this.GR = yq2;
        this.p(this.wH());
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    protected zu<?> wH() {
        Ab ab2 = (Ab)new Ab().bT("replay-effects-menu-center-mod-settings");
        zt zt2 = (zt)((zt)new zt().bT("replay-effects-mod-options")).d(new zu[]{((zt)new zt().bT("smm-mod-options-header")).d(new zu[]{new Ah(this.GR.getDisplayName()).bT("smm-mod-options-header-title")})});
        this.j(zt2);
        ab2.d(new zu[]{zt2});
        return ((zt)new zt().bT("replay-effects-menu-container")).d(new zu[]{new Aa(this.GR.getDisplayName(), new zu[0]).d(new tJ(this)), ab2});
    }

    private void j(zu<?> zu2) {
        Map<String, Map<zu<?>, String>> map = this.GR.getSettings(this.TW, 600.0f);
        for (Map.Entry<String, Map<zu<?>, String>> entry : map.entrySet()) {
            for (Map.Entry<zu<?>, String> entry2 : entry.getValue().entrySet()) {
                if (entry2.getKey() instanceof FF || entry2.getKey() instanceof FH && ((FH)entry2.getKey()).EG()) continue;
                zu2.d(entry2.getKey());
            }
        }
    }
}

