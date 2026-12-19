/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  bhs
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.bN;
import net.badlion.a.bS;
import net.badlion.a.bT;
import org.lwjgl.opengl.GL11;

public class bO
extends bN {
    @Override
    public void a(adf adf2) {
        if (this.b) {
            for (bht bht2 : this.a) {
                bhs bhs2 = (bhs)bht2;
                bfl.E();
                this.a(bht2);
                GL11.glCallList((int)bhs2.a(adf2, bhs2.g()));
                bfl.F();
            }
            bfl.G();
            this.a.clear();
        }
    }

    @Override
    public void ee() {
        if (this.b) {
            for (bS bS2 : this.gD) {
                bT bT2 = (bT)bS2;
                bfl.E();
                this.a((bht)bS2);
                GL11.glCallList((int)bT2.a(adf.d, bT2.g()));
                bfl.F();
            }
        }
        bfl.G();
        this.gD.clear();
    }
}

