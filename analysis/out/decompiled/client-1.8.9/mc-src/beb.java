public class beb extends pk {
   protected int b;
   protected int c;
   protected float d;
   protected float e;
   protected int f;
   protected int g;
   protected float h;
   protected float i;
   protected float ar;
   protected float as;
   protected float at;
   protected float au = 1.0F;
   protected bmi av;
   public static double aw;
   public static double ax;
   public static double ay;

   protected beb(adm var1, double var2, double var4, double var6) {
      super(☃);
      this.a(0.2F, 0.2F);
      this.b(☃, ☃, ☃);
      this.P = this.p = ☃;
      this.Q = this.q = ☃;
      this.R = this.r = ☃;
      this.ar = this.as = this.at = 1.0F;
      this.d = this.V.nextFloat() * 3.0F;
      this.e = this.V.nextFloat() * 3.0F;
      this.h = (this.V.nextFloat() * 0.5F + 0.5F) * 2.0F;
      this.g = (int)(4.0F / (this.V.nextFloat() * 0.9F + 0.1F));
      this.f = 0;
   }

   public beb(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(☃, ☃, ☃, ☃);
      this.v = ☃ + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.w = ☃ + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.x = ☃ + (Math.random() * 2.0 - 1.0) * 0.4F;
      float ☃ = (float)(Math.random() + Math.random() + 1.0) * 0.15F;
      float ☃x = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
      this.v = this.v / ☃x * ☃ * 0.4F;
      this.w = this.w / ☃x * ☃ * 0.4F + 0.1F;
      this.x = this.x / ☃x * ☃ * 0.4F;
   }

   public beb a(float var1) {
      this.v *= ☃;
      this.w = (this.w - 0.1F) * ☃ + 0.1F;
      this.x *= ☃;
      return this;
   }

   public beb h(float var1) {
      this.a(0.2F * ☃, 0.2F * ☃);
      this.h *= ☃;
      return this;
   }

   public void b(float var1, float var2, float var3) {
      this.ar = ☃;
      this.as = ☃;
      this.at = ☃;
   }

   public void i(float var1) {
      if (this.au == 1.0F && ☃ < 1.0F) {
         ave.A().j.b(this);
      } else if (this.au < 1.0F && ☃ == 1.0F) {
         ave.A().j.c(this);
      }

      this.au = ☃;
   }

   public float b() {
      return this.ar;
   }

   public float g() {
      return this.as;
   }

   public float i() {
      return this.at;
   }

   public float j() {
      return this.au;
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected void h() {
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.f++ >= this.g) {
         this.J();
      }

      this.w = this.w - 0.04 * this.i;
      this.d(this.v, this.w, this.x);
      this.v *= 0.98F;
      this.w *= 0.98F;
      this.x *= 0.98F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float ☃ = this.b / 16.0F;
      float ☃x = ☃ + 0.0624375F;
      float ☃xx = this.c / 16.0F;
      float ☃xxx = ☃xx + 0.0624375F;
      float ☃xxxx = 0.1F * this.h;
      if (this.av != null) {
         ☃ = this.av.e();
         ☃x = this.av.f();
         ☃xx = this.av.g();
         ☃xxx = this.av.h();
      }

      float ☃xxxxx = (float)(this.p + (this.s - this.p) * ☃ - aw);
      float ☃xxxxxx = (float)(this.q + (this.t - this.q) * ☃ - ax);
      float ☃xxxxxxx = (float)(this.r + (this.u - this.r) * ☃ - ay);
      int ☃xxxxxxxx = this.b(☃);
      int ☃xxxxxxxxx = ☃xxxxxxxx >> 16 & 65535;
      int ☃xxxxxxxxxx = ☃xxxxxxxx & 65535;
      ☃.b((double)(☃xxxxx - ☃ * ☃xxxx - ☃ * ☃xxxx), (double)(☃xxxxxx - ☃ * ☃xxxx), (double)(☃xxxxxxx - ☃ * ☃xxxx - ☃ * ☃xxxx))
         .a((double)☃x, (double)☃xxx)
         .a(this.ar, this.as, this.at, this.au)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx - ☃ * ☃xxxx + ☃ * ☃xxxx), (double)(☃xxxxxx + ☃ * ☃xxxx), (double)(☃xxxxxxx - ☃ * ☃xxxx + ☃ * ☃xxxx))
         .a((double)☃x, (double)☃xx)
         .a(this.ar, this.as, this.at, this.au)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx + ☃ * ☃xxxx + ☃ * ☃xxxx), (double)(☃xxxxxx + ☃ * ☃xxxx), (double)(☃xxxxxxx + ☃ * ☃xxxx + ☃ * ☃xxxx))
         .a((double)☃, (double)☃xx)
         .a(this.ar, this.as, this.at, this.au)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx + ☃ * ☃xxxx - ☃ * ☃xxxx), (double)(☃xxxxxx - ☃ * ☃xxxx), (double)(☃xxxxxxx + ☃ * ☃xxxx - ☃ * ☃xxxx))
         .a((double)☃, (double)☃xxx)
         .a(this.ar, this.as, this.at, this.au)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
   }

   public int a() {
      return 0;
   }

   @Override
   public void b(dn var1) {
   }

   @Override
   public void a(dn var1) {
   }

   public void a(bmi var1) {
      int ☃ = this.a();
      if (☃ == 1) {
         this.av = ☃;
      } else {
         throw new RuntimeException("Invalid call to Particle.setTex, use coordinate methods");
      }
   }

   public void k(int var1) {
      if (this.a() != 0) {
         throw new RuntimeException("Invalid call to Particle.setMiscTex");
      } else {
         this.b = ☃ % 16;
         this.c = ☃ / 16;
      }
   }

   public void k() {
      this.b++;
   }

   @Override
   public boolean aD() {
      return false;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName()
         + ", Pos ("
         + this.s
         + ","
         + this.t
         + ","
         + this.u
         + "), RGBA ("
         + this.ar
         + ","
         + this.as
         + ","
         + this.at
         + ","
         + this.au
         + "), Age "
         + this.f;
   }
}
