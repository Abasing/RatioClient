/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.common.collect.ImmutableList;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class ad
extends ait {
    private static final Vg bJl = asp.i("", UUID.randomUUID().toString(), "bc8b15e85ed225c21c32367da7be244779e36afe7f7563a6a570a717cb5be1b1");
    private final transient MutableInt bIW = new MutableInt(-1);
    private transient ais bGf;
    private transient int bJm;
    private transient int adj = 0;

    public ad() {
        super("Prehistoric Egg Display", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.6594f, 0.375f, 130.0f, 30.0f, 1920, 1080));
    }

    @Override
    public boolean isEnabled() {
        if (this.bGf == null) {
            this.bGf = this.getActiveModProfile().getSkyblockAddons();
        }
        return this.bGf.isEnabled() && asw.isOnSkyblock() && this.bGf.showPrehistoricEggSteps.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showPrehistoricEggSteps.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Prehistoric Egg Blocks Walked", new Object[0]);
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(a.TICK_EVENT);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            aCN aCN2;
            int n2;
            boolean bl2 = db.getInstance().fD().isOpen();
            int n3 = n2 = bl2 ? 999999 : this.bJm;
            if (!bl2 && n2 == -1) {
                return;
            }
            this.aDY();
            aF.glPushMatrix();
            aF.glScaled(2.0, 2.0, 1.0);
            this.aUC();
            aF.glPopMatrix();
            aCN aCN3 = this.bGf.prehistoricDynamicColor.isTrue() ? ((aCN2 = this.gs(n2)) == null ? this.bGf.prehistoricTextColor : aCN2) : this.bGf.prehistoricTextColor;
            this.b(20, 0, this.bGf.fancyFont.booleanValue(), new cq(this.bIW, String.valueOf(n2), aCN3));
            this.aDZ();
        } else if (event instanceof fT) {
            if (this.adj == 0) {
                this.bJm = this.aUD();
            }
            this.adj = (this.adj + 1) % 10;
        }
    }

    private aCN gs(int n2) {
        if (n2 <= 4000) {
            return WY.WHITE.getModColor();
        }
        if (n2 <= 10000) {
            return WY.GREEN.getModColor();
        }
        if (n2 <= 20000) {
            return WY.BLUE.getModColor();
        }
        if (n2 <= 40000) {
            return WY.DARK_PURPLE.getModColor();
        }
        if (n2 <= 100000) {
            return WY.GOLD.getModColor();
        }
        return null;
    }

    private void aUC() {
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        this.a(bJl, 0, -1);
    }

    private int aUD() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return -1;
        }
        ImmutableList immutableList = uP2.YF() == null ? ImmutableList.of() : uP2.YF().getContents();
        for (Vg vg2 : immutableList) {
            VN vN2;
            if (vg2.isEmpty()) continue;
            Optional<VN> optional = vg2.aaO();
            if (vg2.getDisplayName() == null || !WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).contains("Prehistoric Egg") || !optional.isPresent() || !(vN2 = optional.get()).ej("blocks_walked")) continue;
            return vN2.ek("blocks_walked");
        }
        return -1;
    }
}

