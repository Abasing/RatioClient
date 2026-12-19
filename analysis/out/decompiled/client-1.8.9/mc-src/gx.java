import java.io.IOException;

public class gx implements ff<fj> {
   private boolean a;
   private boolean b;
   private boolean c;
   private boolean d;
   private float e;
   private float f;

   public gx() {
   }

   public gx(wl var1) {
      this.a(☃.a);
      this.b(☃.b);
      this.c(☃.c);
      this.d(☃.d);
      this.a(☃.a());
      this.b(☃.b());
   }

   @Override
   public void a(em var1) throws IOException {
      byte ☃ = ☃.readByte();
      this.a((☃ & 1) > 0);
      this.b((☃ & 2) > 0);
      this.c((☃ & 4) > 0);
      this.d((☃ & 8) > 0);
      this.a(☃.readFloat());
      this.b(☃.readFloat());
   }

   @Override
   public void b(em var1) throws IOException {
      byte ☃ = 0;
      if (this.a()) {
         ☃ = (byte)(☃ | 1);
      }

      if (this.b()) {
         ☃ = (byte)(☃ | 2);
      }

      if (this.c()) {
         ☃ = (byte)(☃ | 4);
      }

      if (this.d()) {
         ☃ = (byte)(☃ | 8);
      }

      ☃.writeByte(☃);
      ☃.writeFloat(this.e);
      ☃.writeFloat(this.f);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public boolean a() {
      return this.a;
   }

   public void a(boolean var1) {
      this.a = ☃;
   }

   public boolean b() {
      return this.b;
   }

   public void b(boolean var1) {
      this.b = ☃;
   }

   public boolean c() {
      return this.c;
   }

   public void c(boolean var1) {
      this.c = ☃;
   }

   public boolean d() {
      return this.d;
   }

   public void d(boolean var1) {
      this.d = ☃;
   }

   public float e() {
      return this.e;
   }

   public void a(float var1) {
      this.e = ☃;
   }

   public float f() {
      return this.f;
   }

   public void b(float var1) {
      this.f = ☃;
   }
}
