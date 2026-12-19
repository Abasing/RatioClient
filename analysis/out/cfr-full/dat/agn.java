/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  afc
 *  alp
 *  alz
 *  arm
 *  arn
 *  cj
 *  cy
 */
import java.util.List;
import java.util.Random;
import net.badlion.client.Wrapper;

public class agn
extends afc {
    protected agn(arm arm2) {
        super(arm2);
        this.a(1.0f);
    }

    public akw a(adm adm2, int n2) {
        return new alp();
    }

    public void a(adq adq2, cj cj2) {
        float f2 = 0.0625f;
        this.a(0.0f, 0.0f, 0.0f, 1.0f, f2, 1.0f);
    }

    public boolean a(adq adq2, cj cj2, cq cq2) {
        return cq2 == cq.a ? super.a(adq2, cj2, cq2) : false;
    }

    public void a(adm adm2, cj cj2, alz alz2, aug aug2, List<aug> list, pk pk2) {
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public int a(Random random) {
        return 0;
    }

    public void a(adm adm2, cj cj2, alz alz2, pk pk2) {
        if (pk2.m == null && pk2.l == null && !adm2.D) {
            pk2.c(1);
        }
    }

    public void c(adm adm2, cj cj2, alz alz2, Random random) {
        if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisablePortalTextures().booleanValue()) {
            double d2 = (float)cj2.n() + random.nextFloat();
            double d3 = (float)cj2.o() + 0.8f;
            double d4 = (float)cj2.p() + random.nextFloat();
            double d5 = 0.0;
            double d6 = 0.0;
            double d7 = 0.0;
            adm2.a(cy.l, d2, d3, d4, d5, d6, d7, new int[0]);
        }
    }

    public zw c(adm adm2, cj cj2) {
        return null;
    }

    public arn g(alz alz2) {
        return arn.E;
    }
}

