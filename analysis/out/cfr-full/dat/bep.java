/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cy
 */
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.d;

public class bep
extends beb {
    private pk a;
    private int az;
    private int aA;
    private cy aB;

    public bep(adm adm2, pk pk2, cy cy2) {
        super(adm2, pk2.s, pk2.aR().b + (double)(pk2.K / 2.0f), pk2.u, pk2.v, pk2.w, pk2.x);
        this.a = pk2;
        this.aA = 3;
        this.aB = cy2;
        this.t_();
    }

    @Override
    public void a(bfd bfd2, pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
    }

    @Override
    public void t_() {
        int n2 = 16;
        if (this.aB == cy.j || this.aB == cy.k) {
            d d2 = db.getInstance().getActiveModProfile().getParticles();
            n2 = d2.getParticleSpawnLoopAmount(this.aB == cy.k);
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            double d3;
            double d4;
            double d5 = this.V.nextFloat() * 2.0f - 1.0f;
            if (!(d5 * d5 + (d4 = (double)(this.V.nextFloat() * 2.0f - 1.0f)) * d4 + (d3 = (double)(this.V.nextFloat() * 2.0f - 1.0f)) * d3 <= 1.0)) continue;
            double d6 = this.a.s + d5 * (double)this.a.J / 4.0;
            double d7 = this.a.aR().b + (double)(this.a.K / 2.0f) + d4 * (double)this.a.K / 4.0;
            double d8 = this.a.u + d3 * (double)this.a.J / 4.0;
            this.o.a(this.aB, false, d6, d7, d8, d5, d4 + 0.2, d3, new int[0]);
        }
        ++this.az;
        if (this.az >= this.aA) {
            this.J();
        }
    }

    @Override
    public int a() {
        return 3;
    }
}

