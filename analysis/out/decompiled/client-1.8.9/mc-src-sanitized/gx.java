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
      this.a(snowman.a);
      this.b(snowman.b);
      this.c(snowman.c);
      this.d(snowman.d);
      this.a(snowman.a());
      this.b(snowman.b());
   }

   @Override
   public void a(em var1) throws IOException {
      byte snowman = snowman.readByte();
      this.a((snowman & 1) > 0);
      this.b((snowman & 2) > 0);
      this.c((snowman & 4) > 0);
      this.d((snowman & 8) > 0);
      this.a(snowman.readFloat());
      this.b(snowman.readFloat());
   }

   @Override
   public void b(em var1) throws IOException {
      byte snowman = 0;
      if (this.a()) {
         snowman = (byte)(snowman | 1);
      }

      if (this.b()) {
         snowman = (byte)(snowman | 2);
      }

      if (this.c()) {
         snowman = (byte)(snowman | 4);
      }

      if (this.d()) {
         snowman = (byte)(snowman | 8);
      }

      snowman.writeByte(snowman);
      snowman.writeFloat(this.e);
      snowman.writeFloat(this.f);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public boolean a() {
      return this.a;
   }

   public void a(boolean var1) {
      this.a = snowman;
   }

   public boolean b() {
      return this.b;
   }

   public void b(boolean var1) {
      this.b = snowman;
   }

   public boolean c() {
      return this.c;
   }

   public void c(boolean var1) {
      this.c = snowman;
   }

   public boolean d() {
      return this.d;
   }

   public void d(boolean var1) {
      this.d = snowman;
   }

   public float e() {
      return this.e;
   }

   public void a(float var1) {
      this.e = snowman;
   }

   public float f() {
      return this.f;
   }

   public void b(float var1) {
      this.f = snowman;
   }
}
