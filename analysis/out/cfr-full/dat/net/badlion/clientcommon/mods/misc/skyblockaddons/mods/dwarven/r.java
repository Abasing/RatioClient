/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3d
 *  org.joml.Vector3i
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.UP;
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
import net.badlion.clientcommon.util.bi;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3d;
import org.joml.Vector3i;

public class r
extends ait {
    private final transient MutableInt[] bHL = new MutableInt[3];
    private transient ais bGf;

    public r() {
        super("MetalDetectorDisplay", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new b(l.MIDDLE_LEFT, 0.6594f, 0.375f, 265.0f, 84.0f, 1920, 1080));
        for (int i2 = 0; i2 < this.bHL.length; ++i2) {
            this.bHL[i2] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        super.init();
    }

    @Override
    public boolean isEnabled() {
        if (this.bGf == null) {
            this.bGf = this.getActiveModProfile().getSkyblockAddons();
        }
        if (db.getInstance().fD().isOpen() && asw.isOnSkyblock()) {
            return this.bGf.isEnabled() && this.bGf.minesOfDivanMetalDetectorHelper.isTrue();
        }
        asw asw2 = asw.getCurrentLocation();
        return this.bGf.isEnabled() && asw2 == asw.MINES_OF_DIVAN && this.bGf.minesOfDivanMetalDetectorHelper.isTrue();
    }

    @Override
    public String aDP() {
        return LC.b("Metal Detector Helper", new Object[0]);
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.minesOfDivanMetalDetectorHelper.setValue(false);
        ais2.minesOfDivanAllToolsAlert.setValue(false);
        super.setDisabled();
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            String string;
            this.aDY();
            int n2 = 3;
            int n3 = 0;
            Set<Vector3i> set = ais.bht.aEd();
            double d2 = ais.bht.aEf();
            String string2 = LC.b("Possible Blocks: {0}", set.size());
            String string3 = d2 == 0.0 ? LC.b("Hold the metal detector", new Object[0]) : LC.b("Pinged Distance: {0}", d2);
            if (set.isEmpty()) {
                string = LC.b("Move to another block", new Object[0]);
            } else if (set.size() != 1) {
                UP uP2 = db.minecraft.UP();
                Vector3d vector3d = bi.Z(uP2.lO(), uP2.lP(), uP2.lQ());
                string = ais.bht.aEe().contains(vector3d) || set.size() > 1 ? LC.b("Move to another block", new Object[0]) : LC.b("Stand still", new Object[0]);
            } else {
                string = LC.b("Predicted Distance: {0}", this.c(set.iterator().next()));
            }
            this.a(this.bHL[n3++], 15.0f, (float)n2, string2, set.size() == 1 ? WY.GREEN.getModColor() : WY.RED.getModColor());
            this.a(this.bHL[n3++], 15.0f, (float)(n2 + 13), string3, d2 != 0.0 ? WY.GREEN.getModColor() : WY.RED.getModColor());
            this.a(this.bHL[n3], 15.0f, (float)(n2 + 26), string, set.size() == 1 ? WY.GREEN.getModColor() : WY.RED.getModColor());
            this.aDZ();
        }
    }

    private String c(Vector3i vector3i) {
        UP uP2 = db.minecraft.UP();
        double d2 = uP2.lO() - (double)vector3i.x;
        double d3 = uP2.lP() - (double)vector3i.y;
        double d4 = uP2.lQ() - (double)vector3i.z;
        double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = (int)d5;
        int n3 = (int)((d5 - (double)n2) * 10.0);
        stringBuilder.append(n2);
        if (n3 != 0) {
            stringBuilder.append(".").append(n3);
        }
        stringBuilder.append("m");
        return stringBuilder.toString();
    }
}

