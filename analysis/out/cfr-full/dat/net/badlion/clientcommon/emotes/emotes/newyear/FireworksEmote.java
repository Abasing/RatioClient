/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.clientcommon.emotes.emotes.newyear;

import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aOk;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector4f;
import org.joml.Vector4fc;

@aBP
public class FireworksEmote
extends PropEmote {
    private transient Vg lighter;
    private transient VN firework;

    public FireworksEmote() {
        this.props("prop_rocket", "prop_rocket_base");
        if (db.getInstance() != null) {
            this.lighter = db.minecraft.UW().b(Vl.FLINT_AND_STEEL);
            this.firework = this.version().ordinal() >= aBS.v1_20_5.ordinal() ? db.jd.dX("{explosions:[{colors:[I;14602026,2437522],shape:\"small_ball\"}],flight_duration:1b}") : (this.version().ordinal() >= aBS.v1_12.ordinal() ? db.jd.dX("{Explosions:[{Colors:[I;14602026,2437522],Type:0b}],Flight:1b}") : db.jd.dX("{Flight:1b,Explosions:[0:{Type:0b,Colors:[2437522,14602026,]}]}"));
        }
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        eH2.a(this.lighter);
        eH2.o(0.0f);
    }

    @Override
    public void stopAnimation(eH eH2) {
        super.stopAnimation(eH2);
        eH2.a((Vg)null);
        eH2.o(0.0f);
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        int n3;
        Vector4f vector4f;
        eB eB2 = eA2.pF.get("misc_bone_3");
        eH2.o(agv.f((float)n2 + f2, this.tick(74), this.tick(84), this.tick(101), this.tick(115)));
        if (n2 >= this.tick(115) && n2 < this.tick(155) && n2 % 3 == 0) {
            vector4f = eH2.a(eA2.pF.get("misc_bone_2"), 0.0f, 0.0f, 0.0f, f2);
            for (n3 = 0; n3 < 2; ++n3) {
                eH2.a(aOk.EXPLODE, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.5f), 0.0, (double)this.rand(0.5f));
            }
        }
        if (n2 >= this.tick(101) && n2 < this.tick(153) && n2 % 5 == 0) {
            vector4f = eH2.a(eB2, 0.0f, -0.1f, 0.0f, f2);
            eH2.a(aOk.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, (double)-0.1f, 0.0);
        }
        if (n2 >= this.tick(153) && n2 < this.tick(165)) {
            vector4f = eH2.a(eB2, 0.0f, -0.1f, 0.0f, f2);
            eH2.a(aOk.END_ROD, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.1f), (double)this.rand(0.1f), (double)this.rand(0.1f));
        }
        if (n2 == this.tick(160)) {
            vector4f = eH2.a(eB2, 0.0f, 0.0f, 0.0f, f2);
            for (n3 = 0; n3 < 15; ++n3) {
                this.spawnParticle(eH2, aOk.EXPLODE, vector4f.x, vector4f.y, vector4f.z, 0.01f);
            }
            eH2.a(vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.0, 0.0, this.firework);
            float f3 = 0.75f;
            Vector4f vector4f2 = bi.bBT();
            Vector4f vector4f3 = bi.bBT();
            Vector4f vector4f4 = bi.bBT();
            Vector4f vector4f5 = bi.bBT();
            Vector4f vector4f6 = bi.bBT();
            Vector4f vector4f7 = bi.bBT();
            this.drawParticleLine(eH2, aOk.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)eH2.a(eB2, 2.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)eH2.a(eB2, 1.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)eH2.a(eB2, 1.75f * f3, 0.0f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)eH2.a(eB2, 2.75f * f3, 0.0f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)eH2.a(eB2, 2.75f * f3, -0.5f * f3, 0.0f, f2)), vector4f7.set((Vector4fc)eH2.a(eB2, 1.75f * f3, -0.5f * f3, 0.0f, f2))});
            this.drawParticleLine(eH2, aOk.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)eH2.a(eB2, 1.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)eH2.a(eB2, 0.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)eH2.a(eB2, 0.25f * f3, -0.5f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)eH2.a(eB2, 1.25f * f3, -0.5f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)eH2.a(eB2, 1.25f * f3, 0.5f * f3, 0.0f, f2))});
            this.drawParticleLine(eH2, aOk.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)eH2.a(eB2, -0.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)eH2.a(eB2, -1.25f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)eH2.a(eB2, -1.25f * f3, 0.0f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)eH2.a(eB2, -0.25f * f3, 0.0f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)eH2.a(eB2, -0.25f * f3, -0.5f * f3, 0.0f, f2)), vector4f7.set((Vector4fc)eH2.a(eB2, -1.25f * f3, -0.5f * f3, 0.0f, f2))});
            this.drawParticleLine(eH2, aOk.END_ROD, 40, (Vector4fc[])new Vector4f[]{vector4f2.set((Vector4fc)eH2.a(eB2, -1.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f3.set((Vector4fc)eH2.a(eB2, -2.75f * f3, 0.5f * f3, 0.0f, f2)), vector4f4.set((Vector4fc)eH2.a(eB2, -2.75f * f3, -0.5f * f3, 0.0f, f2)), vector4f5.set((Vector4fc)eH2.a(eB2, -1.75f * f3, -0.5f * f3, 0.0f, f2)), vector4f6.set((Vector4fc)eH2.a(eB2, -1.75f * f3, 0.5f * f3, 0.0f, f2))});
        }
    }

    private void drawParticleLine(eH eH2, aOk aOk2, int n2, Vector4fc[] vector4fcArray) {
        int n3 = n2 / vector4fcArray.length;
        if (n3 <= 0) {
            return;
        }
        Vector4fc vector4fc = vector4fcArray[0];
        for (int i2 = 0; i2 < vector4fcArray.length; ++i2) {
            Vector4fc vector4fc2 = vector4fcArray[i2];
            for (int i3 = 0; i3 < n3; ++i3) {
                float f2 = agv.e(vector4fc.x(), vector4fc2.x(), (float)i3 / (float)n3);
                float f3 = agv.e(vector4fc.y(), vector4fc2.y(), (float)i3 / (float)n3);
                float f4 = agv.e(vector4fc.z(), vector4fc2.z(), (float)i3 / (float)n3);
                eH2.a(aOk2, (double)(f2 + this.rand(0.05f)), (double)(f3 + this.rand(0.05f)), (double)(f4 + this.rand(0.05f)), 0.0, 0.0, 0.0);
            }
            vector4fc = vector4fc2;
        }
        eH2.a(aOk2, (double)vector4fc.x(), (double)vector4fc.y(), (double)vector4fc.z(), 0.0, 0.0, 0.0);
    }
}

