/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cj
 *  ix
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.bb;

public class bd
extends bb {
    @Override
    public boolean a(wn wn2, adm adm2, cj cj2, adm adm3, cj cj3) {
        Object[] objectArray;
        Object[] objectArray2;
        akw akw2 = adm2.s(cj2);
        akw akw3 = adm3.s(cj3);
        if (akw2 instanceof aln && akw3 instanceof aln && !Arrays.equals(objectArray2 = ((aln)akw2).a, objectArray = ((aln)akw3).a)) {
            return this.c(new ix(cj3, (eu[])objectArray2));
        }
        return false;
    }
}

