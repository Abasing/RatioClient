import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;

public class bmt {
   private int a;
   private final bmu b;
   private int c;

   public bmt(bmu var1) {
      this.b = snowman;
      this.a = bqs.e();
   }

   public void a() {
      bqs.g(bqs.R, this.a);
   }

   public void a(ByteBuffer var1) {
      this.a();
      bqs.a(bqs.R, snowman, 35044);
      this.b();
      this.c = snowman.limit() / this.b.g();
   }

   public void a(int var1) {
      GL11.glDrawArrays(snowman, 0, this.c);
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
