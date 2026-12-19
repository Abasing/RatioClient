/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bfe
 */
public class bfx {
    private bfd a;
    private bfe b = new bfe();
    private static final bfx c = new bfx(0x200000);

    public static bfx a() {
        return c;
    }

    public bfx(int n2) {
        this.a = new bfd(n2);
    }

    public void b() {
        boolean bl2;
        boolean bl3 = bl2 = ave.A().g != null && ave.A().g.renderingTileEntities && this == bfx.a();
        if (bl2) {
            ave.A().g.finishTileEntities();
        }
        this.a.e();
        this.b.a(this.a);
        if (bl2) {
            ave.A().g.startTileEntities();
        }
    }

    public bfd c() {
        return this.a;
    }
}

