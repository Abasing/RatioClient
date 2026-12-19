/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  bhs
 *  org.lwjgl.opengl.GL11
 */
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bft
extends bfh {
    @Override
    public void a(adf adf2) {
        if (this.b) {
            List list = this.a;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                bhs bhs2;
                bhs bhs3 = bhs2 = (bhs)list.get(i2);
                bfl.E();
                this.a((bht)bhs2);
                GL11.glCallList((int)bhs3.a(adf2, bhs3.g()));
                bfl.F();
            }
            bfl.G();
            this.a.clear();
        }
    }
}

