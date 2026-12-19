/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  ff
 *  io
 */
import net.badlion.a.ml;

public class axs
extends axu {
    private bcy a;
    private int f;

    public axs(bcy bcy2) {
        this.a = bcy2;
    }

    @Override
    protected void a(char c2, int n2) {
    }

    @Override
    public void b() {
        this.n.clear();
    }

    @Override
    public void e() {
        ++this.f;
        if (this.f % 20 == 0) {
            this.a.a((ff)new io());
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        ave.A().getLoadingScreenManager().a(this, bnq.a((String)"multiplayer.downloadingTerrain", (Object[])new Object[0]), ml.SINGLEPLAYER_JOIN);
        super.a(n2, n3, f2);
    }

    @Override
    public boolean d() {
        return false;
    }
}

