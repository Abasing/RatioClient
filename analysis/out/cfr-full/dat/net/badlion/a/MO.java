/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.joml.Vector2fc
 *  org.joml.Vector2i
 *  org.joml.Vector2ic
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.awk;
import net.badlion.a.axP;
import net.badlion.a.axR;
import net.badlion.a.ayv;
import net.badlion.a.db;
import net.badlion.a.mn;
import net.badlion.a.yM;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.ac;
import org.joml.Vector2f;
import org.joml.Vector2fc;
import org.joml.Vector2i;
import org.joml.Vector2ic;

public class mo
extends zu<mo> {
    private final awk Fw;
    private Vector2i Fx;
    private ac<Vector2ic> Fy;

    public mo(awk awk2) {
        this.Fw = awk2;
        this.a(Kc.TICK, Kc.RENDER, Kc.MOUSE_SCROLL, Kc.MOUSE_CLICK, Kc.MOUSE_DOUBLE_CLICK);
        this.bo(true);
    }

    @Override
    public void a(IR iR2) {
        boolean bl2 = db.minecraft.cG(0);
        int n2 = db.minecraft.kY();
        int n3 = db.minecraft.kZ();
        if (this.Fx == null) {
            this.Fx = new Vector2i(n2, n3);
        }
        if (bl2) {
            int n4 = n2 - this.Fx.x();
            int n5 = n3 - this.Fx.y();
            this.Fw.move(n4, n5);
            if (this.Fy != null) {
                this.Fy.accept((Vector2ic)this.Fx);
            }
        }
        this.Fx.set(n2, n3);
        this.Fw.render((int)this.x, (int)this.y, (int)this.width, (int)this.height);
        super.a(iR2);
    }

    @Override
    public boolean n(int n2, int n3, int n4) {
        if (n4 == 0 && this.H(n2, n3)) {
            Vector2f vector2f = this.Fw.b((Vector2fc)new Vector2f((float)((int)((float)n2 - this.x)), (float)((int)((float)n3 - this.y))), (int)this.width, (int)this.height);
            double d2 = Math.round(db.minecraft.UP().lP());
            axR axR2 = new axR();
            axR2.B(vector2f.x());
            axR2.C(d2);
            axR2.D(vector2f.y());
            axR2.a(new axP());
            axR2.bmo();
            axR2.bmp().a(axR2.bmp().a(ayv.TYPE).equals("Singleplayer") ? ayv.WORLD_DIMENSION : ayv.SERVER_DIMENSION, (Object)this.Fw.bka());
            db.getInstance().fI().a((yM)new mn(axR2), true);
        }
        return super.n(n2, n3, n4);
    }

    @Override
    public boolean m(int n2, int n3, int n4) {
        return this.H(n2, n3);
    }

    @Override
    public boolean aj(int n2) {
        if (this.Fx == null) {
            this.Fx = new Vector2i(this.Bm(), this.Bn());
        }
        float f2 = n2 > 0 ? 1.1f : 0.9f;
        this.Fw.dz(this.Fw.bjX() * f2);
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        this.Fw.bjY().update();
    }

    @Override
    public void rE() {
        super.rE();
        this.Fw.bjY().cleanUp();
    }

    @Override
    public mo a(ac<Vector2ic> ac2) {
        this.Fy = ac2;
        return this;
    }
}

