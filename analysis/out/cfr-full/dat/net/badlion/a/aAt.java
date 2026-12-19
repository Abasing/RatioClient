/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2i
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.aAC;
import net.badlion.a.aAH;
import net.badlion.a.aAw;
import net.badlion.a.aAx;
import net.badlion.a.aAz;
import net.badlion.a.aBo;
import org.joml.Vector2i;
import org.joml.Vector3i;

public class aAt {
    private final aAw cqt;
    private final aAC cqu;
    private final Vector2i cqv;
    private final int sizeX;
    private final int sizeY;
    private final aAx[][] cqw;

    public aAt(aAw aAw2, aAC aAC2, Vector2i vector2i, int n2, int n3) {
        this.cqt = aAw2;
        this.cqu = aAC2;
        this.cqv = vector2i;
        this.sizeX = n2;
        this.sizeY = n3;
        this.cqw = new aAx[n2][n3];
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n3; ++i3) {
                this.cqw[i2][i3] = new aAx(this, new Vector2i(i2, i3));
            }
        }
    }

    public void a(aAz aAz2, aAH aAH2, Vector3i vector3i, aBo aBo2) {
        aAx[][] aAxArray = this.cqw;
        int n2 = aAxArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            aAx[] aAxArray2;
            for (aAx aAx2 : aAxArray2 = aAxArray[i2]) {
                aAx2.a(aAz2, aAH2, vector3i, aBo2);
            }
        }
    }

    public aAC bph() {
        return this.cqu;
    }

    public aAw bpi() {
        return this.cqt;
    }

    public aAx b(Vector2i vector2i) {
        return this.cqw[vector2i.x][vector2i.y];
    }

    public Vector2i bpj() {
        return this.cqv;
    }

    public int getSizeX() {
        return this.sizeX;
    }

    public int getSizeY() {
        return this.sizeY;
    }
}

