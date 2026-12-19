/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.UT;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3i;

public class aoh
extends aiP {
    private static final Vector3i[] bDz = new Vector3i[]{new Vector3i(-110, 69, 34), new Vector3i(-109, 69, 35), new Vector3i(-109, 69, 36), new Vector3i(-109, 69, 37), new Vector3i(-110, 69, 38)};
    private static final int bDA = 1;
    private static final int bDB = 8;
    private static final int bDC = 7;
    private int[] bDD = null;

    @aiG
    private void c(fY fY2) {
        if (this.bDD == null) {
            return;
        }
        int n2 = 0;
        for (Vector3i vector3i : bDz) {
            ci.a((double)vector3i.x + 0.5, vector3i.y + 1, (double)vector3i.z + 0.5, "" + this.bDD[n2], false, true, true, false, fY2.lY());
            ++n2;
        }
    }

    @aiG
    private void e(fT fT2) {
        ais ais2 = aiP.getSkyblockAddons();
        if (!asw.isInTheRift() || ais2.riftRuneTreeSolver.isFalse()) {
            this.bDD = null;
            return;
        }
        int[] nArray = this.aRd();
        if (nArray == null) {
            return;
        }
        this.bDD = this.o(nArray);
    }

    private int[] o(int[] nArray) {
        for (int i2 = 0; i2 < 8; ++i2) {
            int n2;
            int[] nArray2 = (int[])nArray.clone();
            int[] nArray3 = new int[5];
            nArray3[0] = i2;
            this.d(nArray2, 0, i2);
            for (n2 = 1; n2 < 5; ++n2) {
                nArray3[n2] = 7 * nArray2[n2 - 1] % 8;
                this.d(nArray2, n2, nArray3[n2]);
            }
            n2 = 1;
            for (int n3 : nArray2) {
                if (n3 == 0) continue;
                n2 = 0;
            }
            if (n2 == 0) continue;
            return nArray3;
        }
        return null;
    }

    private void d(int[] nArray, int n2, int n3) {
        if (n2 > 0) {
            nArray[n2 - 1] = (nArray[n2 - 1] + n3) % 8;
        }
        nArray[n2] = (nArray[n2] + n3) % 8;
        if (n2 < 4) {
            nArray[n2 + 1] = (nArray[n2 + 1] + n3) % 8;
        }
    }

    private int[] aRd() {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return null;
        }
        int[] nArray = new int[5];
        int n2 = 0;
        for (Vector3i vector3i : bDz) {
            int n3;
            Xk xk2 = db.minecraft.Vr().T(vector3i.x, vector3i.y, vector3i.z);
            UT uT2 = yc2.l(xk2);
            if (uT2 == null) {
                return null;
            }
            Integer n4 = uT2.ZD();
            if (n4 == null) {
                return null;
            }
            nArray[n2] = n3 = (n4 / 2 + 14) % 8;
            ++n2;
        }
        return nArray;
    }
}

