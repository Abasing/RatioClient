/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bmu
 *  cj
 *  org.lwjgl.opengl.GL11
 */
import java.nio.ByteBuffer;
import net.badlion.clientcommon.util.T;
import org.lwjgl.opengl.GL11;

public class bmt {
    private int a;
    private final bmu b;
    private int c;
    public int[] faceVertexCount;

    public bmt(bmu bmu2) {
        this.b = bmu2;
        this.a = bqs.e();
    }

    public void a() {
        bqs.g(bqs.R, this.a);
    }

    public void a(ByteBuffer byteBuffer) {
        this.a();
        bqs.a(bqs.R, byteBuffer, 35044);
        this.b();
        this.c = byteBuffer.limit() / this.b.g();
    }

    public void a(int n2) {
        GL11.glDrawArrays((int)n2, (int)0, (int)this.c);
    }

    public void drawArraysCulled(cj cj2, int n2) {
        T.a(cj2.n() >> 4, cj2.o() >> 4, cj2.p() >> 4, this.faceVertexCount, this.c, n2);
    }

    public void b() {
        bqs.g(bqs.R, 0);
    }

    public void c() {
        if (this.a >= 0) {
            bqs.g(this.a);
            this.a = -1;
        }
    }
}

