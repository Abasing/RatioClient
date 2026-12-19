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
      super(snowman);
      this.a(0.2F, 0.2F);
      this.b(snowman, snowman, snowman);
      this.P = this.p = snowman;
      this.Q = this.q = snowman;
      this.R = this.r = snowman;
      this.ar = this.as = this.at = 1.0F;
      this.d = this.V.nextFloat() * 3.0F;
      this.e = this.V.nextFloat() * 3.0F;
      this.h = (this.V.nextFloat() * 0.5F + 0.5F) * 2.0F;
      this.g = (int)(4.0F / (this.V.nextFloat() * 0.9F + 0.1F));
      this.f = 0;
   }

   public beb(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(snowman, snowman, snowman, snowman);
      this.v = snowman + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.w = snowman + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.x = snowman + (Math.random() * 2.0 - 1.0) * 0.4F;
      float snowman = (float)(Math.random() + Math.random() + 1.0) * 0.15F;
      float snowmanx = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
      this.v = this.v / snowmanx * snowman * 0.4F;
      this.w = this.w / snowmanx * snowman * 0.4F + 0.1F;
      this.x = this.x / snowmanx * snowman * 0.4F;
   }

   public beb a(float var1) {
      this.v *= snowman;
      this.w = (this.w - 0.1F) * snowman + 0.1F;
      this.x *= snowman;
      return this;
   }

   public beb h(float var1) {
      this.a(0.2F * snowman, 0.2F * snowman);
      this.h *= snowman;
      return this;
   }

   public void b(float var1, float var2, float var3) {
      this.ar = snowman;
      this.as = snowman;
      this.at = snowman;
   }

   public void i(float var1) {
      if (this.au == 1.0F && snowman < 1.0F) {
         ave.A().j.b(this);
      } else if (this.au < 1.0F && snowman == 1.0F) {
         ave.A().j.c(this);
      }

      this.au = snowman;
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
      float snowman = this.b / 16.0F;
      float snowmanx = snowman + 0.0624375F;
      float snowmanxx = this.c / 16.0F;
      float snowmanxxx = snowmanxx + 0.0624375F;
      float snowmanxxxx = 0.1F * this.h;
      if (this.av != null) {
         snowman = this.av.e();
         snowmanx = this.av.f();
         snowmanxx = this.av.g();
         snowmanxxx = this.av.h();
      }

      float snowmanxxxxx = (float)(this.p + (this.s - this.p) * snowman - aw);
      float snowmanxxxxxx = (float)(this.q + (this.t - this.q) * snowman - ax);
      float snowmanxxxxxxx = (float)(this.r + (this.u - this.r) * snowman - ay);
      int snowmanxxxxxxxx = this.b(snowman);
      int snowmanxxxxxxxxx = snowmanxxxxxxxx >> 16 & 65535;
      int snowmanxxxxxxxxxx = snowmanxxxxxxxx & 65535;
      snowman.b((double)(snowmanxxxxx - snowman * snowmanxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxx - snowman * snowmanxxxx))
         .a((double)snowmanx, (double)snowmanxxx)
         .a(this.ar, this.as, this.at, this.au)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx - snowman * snowmanxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxx + snowman * snowmanxxxx))
         .a((double)snowmanx, (double)snowmanxx)
         .a(this.ar, this.as, this.at, this.au)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx + snowman * snowmanxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxx + snowman * snowmanxxxx))
         .a((double)snowman, (double)snowmanxx)
         .a(this.ar, this.as, this.at, this.au)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx + snowman * snowmanxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxx - snowman * snowmanxxxx))
         .a((double)snowman, (double)snowmanxxx)
         .a(this.ar, this.as, this.at, this.au)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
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
      int snowman = this.a();
      if (snowman == 1) {
         this.av = snowman;
      } else {
         throw new RuntimeException("Invalid call to Particle.setTex, use coordinate methods");
      }
   }

   public void k(int var1) {
      if (this.a() != 0) {
         throw new RuntimeException("Invalid call to Particle.setMiscTex");
      } else {
         this.b = snowman % 16;
         this.c = snowman / 16;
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
