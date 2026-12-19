import java.io.IOException;

public class fk implements ff<fj> {
   private int a;
   private int b;
   private int c;
   private int d;
   private int e;
   private int f;
   private int g;
   private int h;
   private int i;
   private int j;
   private int k;

   public fk() {
   }

   public fk(pk var1, int var2) {
      this(snowman, snowman, 0);
   }

   public fk(pk var1, int var2, int var3) {
      this.a = snowman.F();
      this.b = ns.c(snowman.s * 32.0);
      this.c = ns.c(snowman.t * 32.0);
      this.d = ns.c(snowman.u * 32.0);
      this.h = ns.d(snowman.z * 256.0F / 360.0F);
      this.i = ns.d(snowman.y * 256.0F / 360.0F);
      this.j = snowman;
      this.k = snowman;
      if (snowman > 0) {
         double snowman = snowman.v;
         double snowmanx = snowman.w;
         double snowmanxx = snowman.x;
         double snowmanxxx = 3.9;
         if (snowman < -snowmanxxx) {
            snowman = -snowmanxxx;
         }

         if (snowmanx < -snowmanxxx) {
            snowmanx = -snowmanxxx;
         }

         if (snowmanxx < -snowmanxxx) {
            snowmanxx = -snowmanxxx;
         }

         if (snowman > snowmanxxx) {
            snowman = snowmanxxx;
         }

         if (snowmanx > snowmanxxx) {
            snowmanx = snowmanxxx;
         }

         if (snowmanxx > snowmanxxx) {
            snowmanxx = snowmanxxx;
         }

         this.e = (int)(snowman * 8000.0);
         this.f = (int)(snowmanx * 8000.0);
         this.g = (int)(snowmanxx * 8000.0);
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.j = snowman.readByte();
      this.b = snowman.readInt();
      this.c = snowman.readInt();
      this.d = snowman.readInt();
      this.h = snowman.readByte();
      this.i = snowman.readByte();
      this.k = snowman.readInt();
      if (this.k > 0) {
         this.e = snowman.readShort();
         this.f = snowman.readShort();
         this.g = snowman.readShort();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.writeByte(this.j);
      snowman.writeInt(this.b);
      snowman.writeInt(this.c);
      snowman.writeInt(this.d);
      snowman.writeByte(this.h);
      snowman.writeByte(this.i);
      snowman.writeInt(this.k);
      if (this.k > 0) {
         snowman.writeShort(this.e);
         snowman.writeShort(this.f);
         snowman.writeShort(this.g);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public int e() {
      return this.e;
   }

   public int f() {
      return this.f;
   }

   public int g() {
      return this.g;
   }

   public int h() {
      return this.h;
   }

   public int i() {
      return this.i;
   }

   public int j() {
      return this.j;
   }

   public int k() {
      return this.k;
   }

   public void a(int var1) {
      this.b = snowman;
   }

   public void b(int var1) {
      this.c = snowman;
   }

   public void c(int var1) {
      this.d = snowman;
   }

   public void d(int var1) {
      this.e = snowman;
   }

   public void e(int var1) {
      this.f = snowman;
   }

   public void f(int var1) {
      this.g = snowman;
   }

   public void g(int var1) {
      this.k = snowman;
   }
}
