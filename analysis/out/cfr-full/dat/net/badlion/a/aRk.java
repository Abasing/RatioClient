/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector2i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.arl;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bv;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector2i;

public class ark
extends aiP {
    private static final int bSt = 94;
    private static final aCN bro = new aCN(-65536);
    private static final aCN bSu = new aCN(0x55FF0000);
    private static final aCN bSv = new aCN(0x22FF0000);
    private static final Map<Integer, Vector2i> bSw = new arl();
    private final transient List<Integer> bSx = new ArrayList<Integer>();
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);
    private transient boolean bSy;

    public ark() {
        super(aiO.FARMING_OTHER);
    }

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new alo((YN)new Zh(LC.b("Highlight Garden Plots With Pests", new Object[0]), this.enabled), this.aDV(), runnable).b(new YN[]{new Zp(LC.b("Warp To Plot With Pests Keybind", new Object[0]), aiP.getSkyblockAddons().warpInfectedGardenPlotKeybind)});
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false && this.bSy;
    }

    @aiK(aDT=10, aDR=true)
    private void aZc() {
        if (this.enabled.isFalse() || !super.isEnabled()) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            this.bSy = false;
            return;
        }
        for (int i2 = 0; i2 < 9; ++i2) {
            Vg vg2 = uP2.YF().cJ(i2);
            String string = asA.ad(vg2);
            if (string == null || !string.endsWith("_VACUUM") && !string.contains("_VACUUM_")) continue;
            this.bSy = true;
            return;
        }
        this.bSy = false;
    }

    @aiK(aDT=10)
    private void update() {
        String string = ais.bhA.iA("Pests").flatMap(apl2 -> apl2.iF("Plots")).orElse("");
        String[] stringArray = string.split(", ");
        this.bSx.clear();
        for (String string2 : stringArray) {
            bv.mB(string2).ifPresent(this.bSx::add);
        }
    }

    @aiG
    private void d(fY fY2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        for (int n2 : this.bSx) {
            Vector2i vector2i = bSw.get(n2);
            if (vector2i == null) continue;
            aCN aCN2 = bSu;
            if (uP2.lO() > (double)vector2i.x() && uP2.lO() < (double)(vector2i.x() + 94) && uP2.lQ() > (double)vector2i.y() && uP2.lQ() < (double)(vector2i.y() + 94)) {
                aCN2 = bSv;
            }
            ci.a((double)vector2i.x(), 67.0, (double)vector2i.y(), 94.0, 10.0, 94.0, aCN2, true, 3.0f, true, fY2.lY());
            ci.a((double)vector2i.x(), 67.0, (double)vector2i.y(), 94.0, 10.0, 94.0, bro, false, 3.0f, false, fY2.lY());
        }
    }

    public void aZd() {
        if (!this.isEnabled()) {
            return;
        }
        if (this.bSx.isEmpty()) {
            db.minecraft.UP().f(ab.mr(LC.b("{0}You don't have any active pests in your garden!", new Object[]{WY.RED})));
            return;
        }
        db.minecraft.UP().dP("/plottp " + this.bSx.get(0));
    }
}

