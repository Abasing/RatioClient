package mc;
import java.nio.ByteBuffer;
import net.badlion.clientcommon.util.T;
import org.lwjgl.opengl.GL11;

public class bmt {
   private int a;
   private final bmu b;
   private int c;
   public int[] faceVertexCount;

   public bmt(bmu var1) {
      this.b = var1;
      this.a = bqs.e();
   }

   public void a() {
      bqs.g(bqs.R, this.a);
   }

   public void a(ByteBuffer var1) {
      this.a();
      bqs.a(bqs.R, var1, 35044);
      this.b();
      this.c = var1.limit() / this.b.g();
   }

   public void a(int var1) {
      GL11.glDrawArrays(var1, 0, this.c);
   }

   public void drawArraysCulled(cj var1, int var2) {
      T.a(var1.n() >> 4, var1.o() >> 4, var1.p() >> 4, this.faceVertexCount, this.c, var2);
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
