/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.aAB;
import net.badlion.a.aAC;
import net.badlion.a.aAE;
import net.badlion.a.aAF;
import net.badlion.a.aAH;
import net.badlion.a.aAt;
import net.badlion.a.aAw;
import net.badlion.a.aAz;
import net.badlion.a.aBo;
import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.joml.Vector3i;

public class aAx {
    private final aAt cqL;
    private final Vector2i cqM;

    aAx(aAt aAt2, Vector2i vector2i) {
        this.cqL = aAt2;
        this.cqM = vector2i;
    }

    public void a(aAz aAz2, aAH aAH2, Vector3i vector3i, aBo aBo2) {
        int n2 = this.b(aBo2);
        if (aAx.hA(n2)) {
            return;
        }
        boolean bl2 = aAx.hB(n2);
        Vector3i vector3i2 = this.g(vector3i);
        Vector2f vector2f = this.c(aBo2);
        aAF aAF2 = new aAF(vector3i2.x, vector3i2.y, vector3i2.z, vector2f.x, vector2f.y, n2);
        aAC aAC2 = this.cqL.bph();
        if (aAz2 == aAz.FANCY) {
            aAF2.c(aAC2);
        }
        boolean bl3 = false;
        for (aAB aAB2 : aAB.directions()) {
            aAx aAx2 = this.a(aAB2, vector3i);
            aAC aAC3 = aAC2.getRelativeFace(aAB2);
            int n3 = aAx2.b(aBo2);
            if ((aAz2 != aAz.FANCY || bl2 && aAx.hB(n3)) && (aAz2 != aAz.FAST || !aAx.hA(n3))) continue;
            aAF2.c(aAC3);
            bl3 = true;
        }
        if (bl3 && this.bpu()) {
            aAF2.c(aAC2.getOpposite());
        }
        Object object = bl2 ? aAE.SOLID : aAE.TRANSPARENT;
        aAH2.a((aAE)((Object)object), aAF2);
    }

    private aAx a(aAB aAB2, Vector3i vector3i) {
        Vector2i vector2i = this.cqM.add((Vector2ic)aAB2.getVector(), new Vector2i());
        int n2 = this.cqL.getSizeX();
        int n3 = this.cqL.getSizeY();
        if (vector2i.x < 0 || vector2i.y < 0 || vector2i.x >= n2 || vector2i.y >= n3) {
            aAC aAC2 = this.cqL.bph();
            aAC aAC3 = aAC2.getRelativeFace(aAB2);
            aAw aAw2 = this.cqL.bpi();
            aAt aAt2 = aAw2.b(aAC3);
            Vector3i vector3i2 = aAC2.toWorldCoordinates(this.cqM, vector3i);
            Vector2i vector2i2 = aAC3.fromWorldCoordinates(vector3i2, vector3i);
            return aAt2.b(vector2i2);
        }
        return this.cqL.b(vector2i);
    }

    private int b(aBo aBo2) {
        Vector2i vector2i = this.bpv();
        return aBo2.bN(vector2i.x, vector2i.y);
    }

    private boolean bpu() {
        return this.cqM.x == 0 || this.cqM.y == 0 || this.cqM.x == this.cqL.getSizeX() - 1 || this.cqM.y == this.cqL.getSizeY() - 1;
    }

    private Vector3i g(Vector3i vector3i) {
        aAC aAC2 = this.cqL.bph();
        return aAC2.toWorldCoordinates(this.cqM, vector3i);
    }

    private Vector2i bpv() {
        return this.cqL.bpj().add((Vector2ic)this.cqM, new Vector2i());
    }

    private Vector2f c(aBo aBo2) {
        Vector2i vector2i = this.bpv();
        return new Vector2f(((float)vector2i.x + 0.5f) / (float)aBo2.getWidth(), ((float)vector2i.y + 0.5f) / (float)aBo2.getHeight());
    }

    private static boolean hA(int n2) {
        int n3 = n2 >> 24 & 0xFF;
        return n3 <= 25;
    }

    private static boolean hB(int n2) {
        int n3 = n2 >> 24 & 0xFF;
        return n3 == 255;
    }
}

