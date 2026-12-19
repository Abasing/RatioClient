/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgc
 *  bnj
 *  boq
 *  db
 *  jy
 */
public class bou
implements bnj {
    private db<bov, boq> a;
    private final bmh b;
    private final bgc c;
    private boq d;
    private boolean antiXray;
    public bot modelBakery;

    public bou(bmh bmh2) {
        this.b = bmh2;
        this.c = new bgc(this);
    }

    public void a(bni bni2) {
        bot bot2;
        this.modelBakery = bot2 = new bot(bni2, this.b, this.c);
        this.a = bot2.a();
        this.d = (boq)this.a.a((Object)bot.a);
        this.c.c();
    }

    public boq a(bov bov2) {
        if (bov2 == null) {
            return this.d;
        }
        boq boq2 = null;
        if (this.antiXray) {
            boq2 = (boq)this.a.a((Object)new bov(new jy(bov2.b(), bov2.a() + "_antixray"), bov2.c()));
        }
        if (boq2 == null) {
            boq2 = (boq)this.a.a((Object)bov2);
        }
        return boq2 == null ? this.d : boq2;
    }

    public boq a() {
        return this.d;
    }

    public bmh b() {
        return this.b;
    }

    public bgc c() {
        return this.c;
    }

    public void setAntiXray(boolean bl2) {
        if (this.antiXray != bl2) {
            this.antiXray = bl2;
            if (this.a != null) {
                this.c.c();
            }
        }
    }
}

