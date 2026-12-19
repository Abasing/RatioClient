import java.io.IOException;

public class hp implements ff<fj> {
   private float a;
   private int b;
   private float c;

   public hp() {
   }

   public hp(float var1, int var2, float var3) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.readFloat();
      this.b = ☃.e();
      this.c = ☃.readFloat();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeFloat(this.a);
      ☃.b(this.b);
      ☃.writeFloat(this.c);
   }

   public void a(fj var1) {
      ☃.a(this);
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
