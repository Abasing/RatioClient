/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  beu
 */
import net.badlion.a.fQ;
import net.badlion.client.Wrapper;

public class bev
extends beu {
    private final avh e;

    public bev(avh avh2) {
        this.e = avh2;
    }

    public void a() {
        this.a = 0.0f;
        this.b = 0.0f;
        if (this.e.Y.d()) {
            this.b += 1.0f;
        }
        if (this.e.aa.d()) {
            this.b -= 1.0f;
        }
        if (this.e.Z.d()) {
            this.a += 1.0f;
        }
        if (this.e.ab.d()) {
            this.a -= 1.0f;
        }
        this.c = this.e.ac.d();
        fQ fQ2 = new fQ(this.e.ad.d());
        Wrapper.getInstance().getActiveModProfile().passEvent(fQ2);
        this.d = fQ2.lL();
        if (this.d) {
            this.a = (float)((double)this.a * 0.3);
            this.b = (float)((double)this.b * 0.3);
        }
    }
}

