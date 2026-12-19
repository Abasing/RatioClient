/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  wb
 */
import net.badlion.a.ais;
import net.badlion.a.asc;
import net.badlion.a.asw;
import net.badlion.a.db;

public class bcc
extends bbo {
    bct a;
    bct b;
    bct c;
    bct d;

    public bcc(int n2) {
        this.a = new bct(this, 0, n2);
        this.a.a(-4.0f, 16.0f, -4.0f, 8, 8, 8);
        if (n2 > 0) {
            this.a = new bct(this, 0, n2);
            this.a.a(-3.0f, 17.0f, -3.0f, 6, 6, 6);
            this.b = new bct(this, 32, 0);
            this.b.a(-3.25f, 18.0f, -3.5f, 2, 2, 2);
            this.c = new bct(this, 32, 4);
            this.c.a(1.25f, 18.0f, -3.5f, 2, 2, 2);
            this.d = new bct(this, 32, 8);
            this.d.a(0.0f, 21.0f, -3.5f, 1, 1, 1);
        }
    }

    @Override
    public void a(pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a(f2, f3, f4, f5, f6, f7, pk2);
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        boolean bl2 = false;
        if (asw.getCurrentLocation() == asw.SPIDERS_DEN && ais2.toxicRainSlimeRecolor.isTrue()) {
            asc asc2 = ais2.aDw();
            wb wb2 = (wb)pk2;
            boolean bl3 = bl2 = wb2.cm() > 8 && asc2.baf().bVW;
            if (bl2) {
                bfl.c(1.0f, 0.0f, 1.0f, 0.6f);
            }
        }
        this.a.a(f7);
        if (bl2) {
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.b != null) {
            this.b.a(f7);
            this.c.a(f7);
            this.d.a(f7);
        }
    }
}

