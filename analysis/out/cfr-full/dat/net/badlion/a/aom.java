/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YN;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiP;
import net.badlion.a.asr;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class aom
extends aiP {
    private static final Vector3ic[] bDW = new Vector3ic[]{new Vector3i(150, 73, 95), new Vector3i(193, 87, 119), new Vector3i(235, 104, 147), new Vector3i(293, 90, 134), new Vector3i(262, 93, 94), new Vector3i(240, 123, 118)};
    private final transient List<Vector3ic> bDX = new ArrayList<Vector3ic>();
    @aBP
    @aiM
    private MutableBoolean enabled = new MutableBoolean(true);

    @Override
    public YN<?, ?> B(Runnable runnable) {
        return new Zh(LC.b("Effigy waypoints", new Object[0]), this.enabled);
    }

    @aiK(aDT=20)
    private void update() {
        this.bDX.clear();
        block0: for (asr.a a2 : asr.aSy()) {
            if (!a2.baO().startsWith("Effigies: ")) continue;
            String[] stringArray = a2.baM().split(": ");
            if (stringArray.length != 2) {
                return;
            }
            String string = stringArray[1].replaceAll("[^\u00a7a-zA-Z1-9]", "");
            String[] stringArray2 = string.split("\u00a7");
            int n2 = 0;
            for (String string2 : stringArray2) {
                if (string2.isEmpty() || string2.charAt(0) == 'r') continue;
                if (string2.charAt(0) == '7') {
                    this.bDX.add(bDW[n2]);
                }
                if (++n2 >= bDW.length) continue block0;
            }
        }
    }

    @aiG
    private void d(fY fY2) {
        for (Vector3ic vector3ic : this.bDX) {
            ci.a((double)vector3ic.x(), (double)vector3ic.y(), (double)vector3ic.z(), 1.0, 7.0, 1.0, WY.RED.getModColor(), false, 3.0f, false, fY2.lY());
        }
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.getValue() != false;
    }
}

