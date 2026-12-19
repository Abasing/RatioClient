/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class ajr
extends afh {
    public static final amk a = amk.a("wet");

    protected ajr() {
        super(arm.m);
        this.j(this.M.b().a(a, false));
        this.a(yz.b);
    }

    @Override
    public String f() {
        return di.a(this.a() + ".dry.name");
    }

    @Override
    public int a(alz alz2) {
        return alz2.b(a) != false ? 1 : 0;
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2) {
        this.e(adm2, cj2, alz2);
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, afh afh2) {
        this.e(adm2, cj2, alz2);
        super.a(adm2, cj2, alz2, afh2);
    }

    protected void e(adm adm2, cj cj2, alz alz2) {
        if (!alz2.b(a).booleanValue() && this.e(adm2, cj2)) {
            adm2.a(cj2, alz2.a(a, true), 2);
            adm2.b(2001, cj2, afh.a(afi.j));
        }
    }

    private boolean e(adm adm22, cj cj2) {
        LinkedList linkedList = Lists.newLinkedList();
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        linkedList.add(new nz<cj, Integer>(cj2, 0));
        int cfr_renamed_2 = 0;
        while (!linkedList.isEmpty()) {
            nz nz2 = (nz)linkedList.poll();
            cj cfr_renamed_4 = (cj)nz2.a();
            int cfr_renamed_5 = (Integer)nz2.b();
            for (cq cq2 : cq.values()) {
                cj cj3 = cfr_renamed_4.a(cq2);
                if (adm22.p(cj3).c().t() != arm.h) continue;
                adm22.a(cj3, afi.a.Q(), 2);
                cfr_renamed_0.add(cj3);
                ++cfr_renamed_2;
                if (cfr_renamed_5 >= 6) continue;
                linkedList.add(new nz<cj, Integer>(cj3, cfr_renamed_5 + 1));
            }
            if (cfr_renamed_2 <= 64) continue;
            break;
        }
        for (cj cfr_renamed_4 : cfr_renamed_0) {
            adm adm22;
            adm22.c(cfr_renamed_4, afi.a);
        }
        return cfr_renamed_2 > 0;
    }

    @Override
    public void a(zw zw2, yz yz2, List<zx> list) {
        list.add(new zx(zw2, 1, 0));
        list.add(new zx(zw2, 1, 1));
    }

    @Override
    public alz a(int n2) {
        return this.Q().a(a, (n2 & 1) == 1);
    }

    @Override
    public int c(alz alz2) {
        return alz2.b(a) != false ? 1 : 0;
    }

    @Override
    protected ama e() {
        return new ama(this, a);
    }

    @Override
    public void c(adm adm2, cj cj2, alz alz2, Random random) {
        if (!alz2.b(a).booleanValue()) {
            return;
        }
        cq cq2 = cq.a(random);
        if (cq2 == cq.b || adm.a(adm2, cj2.a(cq2))) {
            return;
        }
        double cfr_renamed_0 = cj2.n();
        double cfr_renamed_2 = cj2.o();
        double cfr_renamed_4 = cj2.p();
        if (cq2 == cq.a) {
            cfr_renamed_2 -= 0.05;
            cfr_renamed_0 += random.nextDouble();
            cfr_renamed_4 += random.nextDouble();
        } else {
            cfr_renamed_2 += random.nextDouble() * 0.8;
            if (cq2.k() == cq.a.a) {
                cfr_renamed_4 += random.nextDouble();
                cfr_renamed_0 = cq2 == cq.f ? (cfr_renamed_0 += 1.1) : (cfr_renamed_0 += 0.05);
            } else {
                cfr_renamed_0 += random.nextDouble();
                cfr_renamed_4 = cq2 == cq.d ? (cfr_renamed_4 += 1.1) : (cfr_renamed_4 += 0.05);
            }
        }
        adm2.a(cy.s, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, 0.0, 0.0, 0.0, new int[0]);
    }
}

