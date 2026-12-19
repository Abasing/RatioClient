/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bas
 *  bat
 *  bkx
 *  jy
 *  um
 */
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;

public class big
extends bjl<um> {
    public static final jy a = new jy("textures/entity/armorstand/wood.png");
    public bky heldItem;
    public bks getHead;

    public big(biu biu2) {
        super(biu2, (bbo)new bat(), 0.0f);
        bkx bkx2 = new bkx(this){

            protected void a() {
                this.c = new bas(0.5f);
                this.d = new bas(1.0f);
            }
        };
        this.a(bkx2);
        this.heldItem = new bky(this);
        this.a(this.heldItem);
        this.getHead = new bks(this.a().e);
        this.a(this.getHead);
    }

    @Override
    protected jy a(um um2) {
        return a;
    }

    public bat a() {
        return (bat)super.b();
    }

    @Override
    protected void a(um um2, float f2, float f3, float f4) {
        bfl.b(180.0f - f3, 0.0f, 1.0f, 0.0f);
    }

    @Override
    protected boolean b(um um2) {
        if (ais.bhn.aGA() && (um2.aM().startsWith("\u00a7cThis location isn't perfect! :(") || um2.aM().startsWith("\u00a7c/!\\"))) {
            return false;
        }
        return um2.aN();
    }

    public void doRender(um um2, double d2, double d3, double d4, float f2, float f3) {
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideArmorStands().isTrue()) {
            if (aF.cFR) {
                return;
            }
            this.b(um2, d2, d3, d4);
            return;
        }
        if (um2.ax()) {
            for (zx zx2 : um2.as()) {
                if (zx2 == null) continue;
                super.a(um2, d2, d3, d4, f2, f3);
                return;
            }
            if (!aF.cFR) {
                this.b(um2, d2, d3, d4);
            }
        } else {
            super.a(um2, d2, d3, d4, f2, f3);
        }
    }

    @Override
    protected /* synthetic */ boolean a(pr pr2) {
        return this.b((um)pr2);
    }

    @Override
    public /* synthetic */ void a(pr pr2, double d2, double d3, double d4, float f2, float f3) {
        this.doRender((um)pr2, d2, d3, d4, f2, f3);
    }

    @Override
    public /* synthetic */ bbo b() {
        return this.a();
    }

    @Override
    public /* synthetic */ void a(pk pk2, double d2, double d3, double d4, float f2, float f3) {
        this.doRender((um)pk2, d2, d3, d4, f2, f3);
    }
}

