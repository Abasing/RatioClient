/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.FN;
import net.badlion.a.IR;
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.asH;
import net.badlion.a.asI;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.nc;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class asG
extends Ys {
    private final transient asI soundsMod;
    private transient asH bXp;
    private final transient List<String> bXq = new ArrayList<String>();
    private transient a bXr;

    public asG(asI asI2) {
        super(LC.cW("Sounds Mod"), LC.cW("Sounds"), false, new Yv[0]);
        this.soundsMod = asI2;
    }

    @Override
    public Ys getParentMod() {
        return db.getInstance().getWrapper().getActiveModProfile().getSoundsMod();
    }

    public void setName(String string) {
        this.name = string;
    }

    public void a(String string, asH asH2) {
        this.name = string;
        this.bXp = asH2;
    }

    @Override
    public void reset() {
        if (this.bXp != null) {
            this.bXp.subCategories.forEach(asH2 -> asH2.volume.setValue(1.0));
            super.reset();
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        nc nc2 = db.getInstance().fI().r(nc.rb());
        boolean bl2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().getValue();
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.NONE);
        FN fN2 = new FN(this, nc2, LC.b("Nested", new Object[0]), f2);
        FN fN3 = new FN(this, nc2, LC.b("Sounds", new Object[0]), f2);
        boolean bl3 = false;
        for (asH asH2 : this.bXp.subCategories) {
            if (asH2.subCategories != null && !asH2.subCategories.isEmpty()) {
                bl3 = true;
                fN2.a(asH2.bXw, this.soundsMod.a(nc2, asH2, bl2, false, () -> {
                    this.bXr = this.bXr == null ? new a(null, this.bXp.bXv) : new a(this.bXr, this.bXp.bXv);
                }));
                continue;
            }
            fN3.a(asH2.bXw, this.c(asH2));
        }
        if (bl3) {
            yQ2.K(fN2);
        }
        yQ2.K(fN3);
        return yO2.r(this);
    }

    private zu<?> b(asH asH2) {
        WJ wJ2 = asH2.getResourceLocation();
        return ((AC)new AC(gP.wh).f(() -> {
            asI.bXA = true;
            if (db.minecraft.b(wJ2, asH2.volume.floatValue())) {
                db.minecraft.q(() -> db.minecraft.c(wJ2, asH2.volume.floatValue()));
            } else {
                db.minecraft.q(() -> db.minecraft.a(wJ2, asH2.volume.floatValue()));
            }
        })).i(() -> {
            if (db.minecraft.b(wJ2, asH2.volume.floatValue())) {
                return gP.xh;
            }
            return gP.wh;
        });
    }

    private zu<?> c(asH asH2) {
        String string = asH2.bbj();
        return ((Ab)new Ab().bT("sounds-mod-sound-element-container")).d(new zu[]{new Ah((Object)((Object)WY.AQUA) + asH2.bbi()).bT("sounds-mod-sound-title"), ((zt)new zt().bT("sounds-mod-sound-slider-container")).d(new zu[]{this.b(asH2), ((Ir)new Ir((iq2, f2) -> {
            asH2.volume.setValue((double)f2);
            if (!this.bXq.contains(string)) {
                this.bXq.add(string);
            }
        }).D(0.0f, 1.0f)).aR(0.1f).aQ(asH2.volume.floatValue()).bT("sounds-mod-sound-slider")})});
    }

    @Override
    public At.a getCustomBackButtonCallback() {
        if (!this.bXq.isEmpty()) {
            this.soundsMod.az(this.bXq);
            this.bXq.clear();
        }
        nc nc2 = db.getInstance().fI().r(nc.rb());
        return () -> {
            if (this.bXr != null) {
                this.a(this.bXr.bXt.bXw, this.bXr.bXt);
                nc2.d(this);
                this.bXr = this.bXr.bXs;
            } else {
                nc2.d(this.getParentMod());
            }
        };
    }

    @Override
    public boolean isEnabled() {
        return this.getParentMod().isEnabled();
    }

    @Override
    public void setEnabled(boolean bl2) {
        this.getParentMod().setEnabled(bl2);
    }

    public class a {
        public a bXs;
        public asH bXt;

        public a(a a2, asH asH2) {
            this.bXs = a2;
            this.bXt = asH2;
        }
    }
}

