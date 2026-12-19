/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  bms
 *  bmv
 *  bmv$b
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.W;
import net.badlion.a.bN;
import net.badlion.a.bS;
import org.lwjgl.opengl.GL11;

public class bP
extends bN {
    @Override
    public void a(adf adf2) {
        Object object;
        Object object22;
        GL11.glEnableClientState((int)32884);
        bqs.l(bqs.q);
        GL11.glEnableClientState((int)32888);
        bqs.l(bqs.r);
        GL11.glEnableClientState((int)32888);
        bqs.l(bqs.q);
        GL11.glEnableClientState((int)32886);
        if (this.b) {
            if (ave.A().t.ofRenderRegions) {
                this.renderChunkLayer(this.a, this, adf2);
            } else {
                for (Object object22 : this.a) {
                    object = ((bht)object22).b(adf2.ordinal());
                    bfl.E();
                    this.a((bht)object22);
                    ((bht)object22).f();
                    ((bmt)object).a();
                    W.cX();
                    ((bmt)object).a(7);
                    bfl.F();
                }
            }
            bqs.g(bqs.R, 0);
            bfl.G();
            this.a.clear();
        }
        List list = bms.a.h();
        object22 = list.iterator();
        while (object22.hasNext()) {
            object = (bmv)object22.next();
            bmv.b b2 = object.b();
            int n2 = object.d();
            switch (b2) {
                case a: {
                    GL11.glDisableClientState((int)32884);
                    break;
                }
                case d: {
                    bqs.l(bqs.q + n2);
                    GL11.glDisableClientState((int)32888);
                    bqs.l(bqs.q);
                    break;
                }
                case c: {
                    GL11.glDisableClientState((int)32886);
                    bfl.G();
                }
            }
        }
    }

    @Override
    public void ee() {
        if (this.b) {
            GL11.glEnableClientState((int)32884);
            GL11.glEnableClientState((int)32886);
            for (bS bS2 : this.gD) {
                bmt bmt2 = bS2.b(adf.d.ordinal());
                bfl.E();
                this.a((bht)bS2);
                bS2.f();
                bmt2.a();
                this.ef();
                bmt2.a(7);
                bfl.F();
            }
            bqs.g(bqs.R, 0);
            bfl.G();
            this.gD.clear();
            GL11.glDisableClientState((int)32886);
            GL11.glDisableClientState((int)32884);
        }
    }

    private void ef() {
        GL11.glVertexPointer((int)3, (int)5126, (int)16, (long)0L);
        GL11.glColorPointer((int)4, (int)5121, (int)16, (long)12L);
    }
}

