/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  org.lwjgl.opengl.GL11
 */
import java.util.List;
import net.badlion.a.cM;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;

public class bfy
extends bfh {
    @Override
    public void a(adf adf2) {
        if (this.b) {
            List list = this.a;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                bht bht2 = (bht)list.get(i2);
                bmt bmt2 = bht2.b(adf2.ordinal());
                bfl.E();
                this.a(bht2);
                bht2.f();
                bmt2.a();
                this.a();
                if (bmt2.faceVertexCount != null && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue() && cM.eQ()) {
                    bmt2.drawArraysCulled(bht2.j(), 7);
                } else {
                    bmt2.a(7);
                }
                bfl.F();
            }
            bqs.g(bqs.R, 0);
            bfl.G();
            this.a.clear();
        }
    }

    private void a() {
        GL11.glVertexPointer((int)3, (int)5126, (int)28, (long)0L);
        GL11.glColorPointer((int)4, (int)5121, (int)28, (long)12L);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)28, (long)16L);
        bqs.l(bqs.r);
        GL11.glTexCoordPointer((int)2, (int)5122, (int)28, (long)24L);
        bqs.l(bqs.q);
    }
}

