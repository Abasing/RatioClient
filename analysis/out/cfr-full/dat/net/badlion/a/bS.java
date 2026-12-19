/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  adq
 *  alz
 *  bff
 *  bhq
 *  bhw
 *  bms
 *  cj
 */
package net.badlion.a;

import net.badlion.a.XH;
import net.badlion.a.awE;
import net.badlion.a.bE;
import net.badlion.a.bK;
import net.badlion.a.ce;
import net.badlion.a.db;

public class bS
extends bht {
    private final bmt gE = bqs.f() ? new bmt(bms.f) : null;

    public bS(adm adm2, bfr bfr2, cj cj2, int n2) {
        super(adm2, bfr2, cj2, n2);
    }

    @Override
    public bmt b(int n2) {
        return this.gE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(float f2, float f3, float f4, bhn bhn2) {
        bK bK2 = new bK();
        cj cj2 = this.j();
        cj cj3 = cj2.a(15, 15, 15);
        bhn2.f().lock();
        ce ce2 = (ce)this.d;
        awE.gI(true);
        try {
            bhw bhw2;
            block29: {
                bff bff2;
                try {
                    if (bhn2.a() != bhn.a.b) {
                        return;
                    }
                    if (cj2.n() < 0 || cj2.p() < 0 || cj2.n() >= ce2.eh().getWidth() || cj2.p() >= ce2.eh().getLength()) {
                        bhn2.a(bhq.a);
                        return;
                    }
                    bff2 = new bff(this.d, cj2.a(-1, -1, -1), cj3.a(1, 1, 1), 1);
                    bhn2.a(bK2);
                }
                finally {
                    bhn2.f().unlock();
                }
                bhw2 = new bhw();
                if (bff2.W()) break block29;
                ++a;
                bdb bdb2 = ave.A().f;
                awE awE2 = db.getInstance().getWrapper().getActiveModProfile().getSchematica();
                adf adf2 = adf.d;
                bfd bfd2 = bhn2.d().a(adf2);
                bE.d(awE2.blockDelta.doubleValue());
                for (cj cj4 : cj.a((cj)cj2, (cj)cj3)) {
                    int n2;
                    int n3;
                    boolean bl2;
                    block30: {
                        afh afh2;
                        block31: {
                            boolean bl3;
                            block32: {
                                if (!ce2.I(cj4) || !ce2.ej().shouldUseLayer(ce2, cj4.o())) continue;
                                bl2 = false;
                                n3 = 0;
                                n2 = 0;
                                alz alz2 = ce2.p(cj4);
                                afh2 = alz2.c();
                                if (afh2.c()) {
                                    bhw2.a(cj4);
                                }
                                XH xH2 = ce2.em();
                                cj cj5 = cj4.a(xH2.getX(), xH2.getY(), xH2.getZ());
                                alz alz3 = bdb2.p(cj5);
                                afh afh3 = alz3.c();
                                bl3 = ce2.d(cj4);
                                boolean bl4 = bdb2.d(cj5);
                                if (!bl4 && bl3 && awE2.highlightAir.isTrue()) {
                                    bl2 = true;
                                    n3 = 63;
                                    n2 = 0xBF00BF;
                                }
                                if (bl2) break block30;
                                if (!awE2.highlight.isTrue()) break block31;
                                if (bl4) break block32;
                                if (afh2 != afh3) {
                                    bl2 = true;
                                    n2 = 0xFF0000;
                                    break block31;
                                } else if (afh2.c(alz2) != afh3.c(alz3)) {
                                    bl2 = true;
                                    n2 = 12541696;
                                }
                                break block31;
                            }
                            if (!bl3) {
                                bl2 = true;
                                n2 = 49151;
                            }
                        }
                        if (bl2) {
                            if (afh2.a((adq)ce2, cj4.a(cq.a), cq.a)) {
                                n3 |= 1;
                            }
                            if (afh2.a((adq)ce2, cj4.a(cq.b), cq.b)) {
                                n3 |= 2;
                            }
                            if (afh2.a((adq)ce2, cj4.a(cq.c), cq.c)) {
                                n3 |= 4;
                            }
                            if (afh2.a((adq)ce2, cj4.a(cq.d), cq.d)) {
                                n3 |= 8;
                            }
                            if (afh2.a((adq)ce2, cj4.a(cq.e), cq.e)) {
                                n3 |= 0x10;
                            }
                            if (afh2.a((adq)ce2, cj4.a(cq.f), cq.f)) {
                                n3 |= 0x20;
                            }
                        }
                    }
                    if (!bl2 || n3 == 0) continue;
                    if (!bK2.d(adf2)) {
                        bK2.c(adf2);
                        this.a(bfd2, cj2);
                    }
                    bE.a(bfd2, cj4, n3, 0x3F000000 | n2);
                    bK2.a(adf2);
                }
                if (bK2.d(adf2)) {
                    this.a(adf2, f2, f3, f4, bfd2, bK2);
                }
            }
            bK2.a(bhw2.a());
            return;
        }
        finally {
            awE.gI(false);
        }
    }

    @Override
    public void a(bfd bfd2, cj cj2) {
        bfd2.a(7, bms.f);
        bfd2.c((double)(-cj2.n()), (double)(-cj2.o()), (double)(-cj2.p()));
    }

    @Override
    public void a() {
        super.a();
        if (this.gE != null) {
            this.gE.c();
        }
    }
}

