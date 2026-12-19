/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avc
 *  blb
 *  ns
 */
import java.util.List;
import java.util.Random;
import net.badlion.a.aDj;
import net.badlion.a.db;

public class bko
implements blb<pr> {
    private final bjl a;

    public bko(bjl bjl2) {
        this.a = bjl2;
    }

    public void a(pr pr2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideStuckArrows().isTrue()) {
            return;
        }
        int n2 = pr2.bv();
        if (n2 > 0) {
            wq wq2 = new wq(pr2.o, pr2.s, pr2.t, pr2.u);
            List<aDj.a> list = pr2.getCosmeticRenderData().bug();
            int n3 = 0;
            int n4 = 0;
            Random random = new Random(pr2.F());
            avc.a();
            for (int i2 = 0; i2 < n2; ++i2) {
                Object object;
                if (n4 < list.size()) {
                    object = list.get(n4);
                    wq2.customCosmetic = ((aDj.a)object).CH();
                    if (++n3 == ((aDj.a)object).getCount()) {
                        ++n4;
                    }
                } else {
                    wq2.customCosmetic = null;
                }
                bfl.E();
                object = this.a.b().a(random);
                bcr bcr2 = ((bct)object).l.get(random.nextInt(((bct)object).l.size()));
                ((bct)object).c(0.0625f);
                float f9 = random.nextFloat();
                float f10 = random.nextFloat();
                float f11 = random.nextFloat();
                float f12 = (bcr2.a + (bcr2.d - bcr2.a) * f9) / 16.0f;
                float f13 = (bcr2.b + (bcr2.e - bcr2.b) * f10) / 16.0f;
                float f14 = (bcr2.c + (bcr2.f - bcr2.c) * f11) / 16.0f;
                bfl.b(f12, f13, f14);
                f9 = f9 * 2.0f - 1.0f;
                f10 = f10 * 2.0f - 1.0f;
                f11 = f11 * 2.0f - 1.0f;
                float f15 = ns.c((float)((f9 *= -1.0f) * f9 + (f11 *= -1.0f) * f11));
                wq2.A = wq2.y = (float)(Math.atan2(f9, f11) * 180.0 / Math.PI);
                wq2.B = wq2.z = (float)(Math.atan2(f10 *= -1.0f, f15) * 180.0 / Math.PI);
                double d2 = 0.0;
                double d3 = 0.0;
                double d4 = 0.0;
                this.a.d().a(wq2, d2, d3, d4, 0.0f, f4);
                bfl.F();
            }
            avc.b();
        }
    }

    public boolean b() {
        return false;
    }
}

