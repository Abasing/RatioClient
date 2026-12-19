/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  jy
 *  pe
 *  pf
 */
import java.util.Collection;
import net.badlion.a.XR;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.nX;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.bs;

public abstract class ayw
extends ayl {
    private boolean u;

    public ayw(xi xi2) {
        super(xi2);
    }

    @Override
    public void b() {
        super.b();
        this.a();
    }

    protected void a() {
        if (!this.j.h.bl().isEmpty()) {
            this.i = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().isFalse() && Wrapper.getInstance().getActiveModProfile().getPotionStatus().bfi() ? 160 + (this.l - this.f - 200) / 2 : (this.l - this.f) / 2;
            this.u = true;
        } else {
            this.i = (this.l - this.f) / 2;
            this.u = false;
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        if (db.getInstance().fI().p(nX.class) && asw.isOnSkyblock()) {
            return;
        }
        super.a(n2, n3, f2);
        if (this.u && Wrapper.getInstance().getActiveModProfile().getPotionStatus().bfi()) {
            this.f();
        }
    }

    private void f() {
        int n2 = this.i - 124;
        int n3 = this.r;
        int n4 = 166;
        Collection<pf> collection = this.j.h.bl();
        if (!collection.isEmpty()) {
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            bfl.f();
            int n5 = 33;
            if (collection.size() > 5) {
                n5 = 132 / (collection.size() - 1);
            }
            for (pf pf2 : this.j.h.bl()) {
                Object object;
                pe pe2 = pe.a[pf2.a()];
                db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
                this.j.P().a(a);
                this.b(n2, n3, 0, 166, 140, 32);
                if (pe2.e()) {
                    int n6 = pe2.f();
                    bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                    this.b(n2 + 6, n3 + 7, 0 + n6 % 8 * 18, 198 + n6 / 8 * 18, 18, 18);
                } else if ((pe2 == pe.h || pe2 == pe.i || pe2 == pe.y && pe2.a().contains(".")) && (object = bs.ccr.get(pe2.a().split("\\.")[1])) != null) {
                    this.j.P().a((jy)object.getResourceLocation());
                    boolean bl2 = pe2 == pe.y;
                    bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                    gI.b((float)(n2 + (bl2 ? 3 : 2)), (float)(n3 + (bl2 ? 3 : 2)), 0.0f, 0.0f, bl2 ? 23.0f : 27.0f, bl2 ? 23.0f : 27.0f);
                }
                object = bnq.a((String)pe2.a(), (Object[])new Object[0]);
                if (pf2.c() == 1) {
                    object = (String)object + " " + bnq.a((String)"enchantment.level.2", (Object[])new Object[0]);
                } else if (pf2.c() == 2) {
                    object = (String)object + " " + bnq.a((String)"enchantment.level.3", (Object[])new Object[0]);
                } else if (pf2.c() == 3) {
                    object = (String)object + " " + bnq.a((String)"enchantment.level.4", (Object[])new Object[0]);
                } else if (pf2.c() > 3) {
                    object = (String)object + " " + XR.dZ(pf2.c() + 1);
                }
                this.q.a((String)object, (float)(n2 + 10 + 18), (float)(n3 + 6), 0xFFFFFF);
                String string = XR.t(pe.a((pf)pf2), pf2.b());
                this.q.a(string, (float)(n2 + 10 + 18), (float)(n3 + 6 + 10), 0x7F7F7F);
                n3 += n5;
            }
        }
    }
}

