/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  arm
 *  bjo
 *  bkq
 *  bkw
 *  blb
 *  jy
 *  ps
 */
import java.util.Random;
import net.badlion.a.aQl;
import net.badlion.a.ais;

public class bis
extends bjo<vo> {
    private static final jy a = new jy("textures/entity/enderman/enderman.png");
    private bbd e;
    private Random j = new Random();

    public bis(biu biu2) {
        super(biu2, (bbo)new bbd(0.0f), 0.5f);
        this.e = (bbd)this.f;
        this.a((blb)new bkw(this));
        this.a((blb)new bkq(this));
    }

    public void a(vo vo2, double d2, double d3, double d4, float f2, float f3) {
        this.e.a = vo2.cm().c().t() != arm.a;
        this.e.b = vo2.co();
        if (vo2.co()) {
            double d5 = 0.02;
            d2 += this.j.nextGaussian() * d5;
            d4 += this.j.nextGaussian() * d5;
        }
        super.a((ps)vo2, d2, d3, d4, f2, f3);
    }

    protected jy a(vo vo2) {
        if (ais.bhn.aGs()) {
            return ((aQl)ais.bhn.aGt()).getResourceLocation();
        }
        return a;
    }

    protected /* synthetic */ boolean a(pr pr2) {
        return super.b((ps)((vo)((Object)pr2)));
    }
}

