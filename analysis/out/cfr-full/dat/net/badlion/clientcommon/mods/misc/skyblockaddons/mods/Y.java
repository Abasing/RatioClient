/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VF;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class Y
extends ait {
    private static final WJ bJd = db.jd.n("skyblockaddons", "icons/book.png");
    private final transient MutableInt stringRenderId = new MutableInt(-1);

    public Y() {
        super("LegionCounter", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_RIGHT, 0.2484375f, 0.2979351f, 147.0f, 31.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            String string;
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!ais2.isEnabled() || ais2.showLegionCounter.isFalse()) {
                return;
            }
            UP uP2 = db.minecraft.UP();
            if (uP2 == null) {
                return;
            }
            this.aDY();
            boolean bl2 = false;
            for (int i2 = 1; i2 < 5; ++i2) {
                VN object;
                Object object2;
                Vg vg2 = uP2.cI(i2);
                if (vg2.isEmpty() || !vg2.aaM() || !((Optional)(object2 = vg2.aaO())).isPresent() || !(object = (VN)((Optional)object2).get()).ej("enchantments") || !object.en("enchantments").ej("ultimate_legion")) continue;
                bl2 = true;
                break;
            }
            if (bl2) {
                int n2 = 0;
                for (UP uP3 : db.minecraft.kA().ang()) {
                    UUID uUID = uP3.WI();
                    VF vF2 = db.minecraft.UY();
                    if (Objects.equals(uP2.WI(), uUID) || uUID.version() != 4 || !(uP2.c(uP3) <= 900.0) || vF2 == null || vF2.o(uUID) == null) continue;
                    ++n2;
                }
                string = String.valueOf(Math.min(n2, 20));
                if (n2 > 20) {
                    string = string + "+";
                }
            } else {
                string = (Object)((Object)WY.RED) + "0";
            }
            aF.glPushMatrix();
            aF.glScalef(2.0f, 2.0f, 1.0f);
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.adZ();
            db.jl.a(bJd);
            db.iY.b(0, 0, 16.0f, 0.0f, 16, 16, 16.0f, 16.0f);
            aF.glPopMatrix();
            this.b(20, 0, ais2.fancyFont.isTrue(), new cq(this.stringRenderId, string, 1.0f));
            this.aDZ();
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.showLegionCounter.isTrue() && asw.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showLegionCounter.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Legion Player Counter", new Object[0]);
    }
}

