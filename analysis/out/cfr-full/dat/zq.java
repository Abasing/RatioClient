/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  na
 *  yz
 */
import net.badlion.a.ais;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.f;

public class zq
extends zw {
    public zq() {
        this.d(64);
        this.c(1);
        this.a(yz.i);
    }

    @Override
    public boolean w_() {
        return true;
    }

    @Override
    public boolean e() {
        f f2 = Wrapper.getInstance().getActiveModProfile().getAnimations();
        return f2.isEnabled() && f2.bcR().isTrue();
    }

    @Override
    public zx a(zx zx2, adm adm2, wn wn2) {
        if (wn2.bG != null) {
            int n2 = wn2.bG.l();
            zx2.a(n2, (pr)wn2);
            wn2.bw();
            if (ais.bhw.aEm()) {
                ais.bhK.fB(false);
            }
        } else {
            adm2.a((pk)wn2, "random.bow", 0.5f, 0.4f / (g.nextFloat() * 0.4f + 0.8f));
            if (!adm2.D) {
                adm2.d(new ur(adm2, wn2));
            }
            wn2.bw();
            wn2.b(na.ad[zw.b(this)]);
            if (ais.bhw.aEm()) {
                ais.bhK.fB(true);
                ais.bhK.R(System.currentTimeMillis());
            }
        }
        return zx2;
    }

    @Override
    public boolean f_(zx zx2) {
        return super.f_(zx2);
    }

    @Override
    public int b() {
        return 1;
    }
}

