import java.io.IOException;

public class hp implements ff<fj> {
   private float a;
   private int b;
   private float c;

   public hp() {
   }

   public hp(float var1, int var2, float var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readFloat();
      this.b = snowman.e();
      this.c = snowman.readFloat();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeFloat(this.a);
      snowman.b(this.b);
      snowman.writeFloat(this.c);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public float a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public float c() {
      return this.c;
   }
}
