package mc;
import net.badlion.a.UJ;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.d;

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
   protected float au;
   protected bmi av;
   public static double aw;
   public static double ax;
   public static double ay;
   protected float particlesPerLine = 16.0F;

   protected beb(adm var1, double var2, double var4, double var6) {
      super(var1);
      this.au = 1.0F;
      this.a(0.2F, 0.2F);
      this.b(var2, var4, var6);
      this.P = this.p = var2;
      this.Q = this.q = var4;
      this.R = this.r = var6;
      this.ar = this.as = this.at = 1.0F;
      this.d = this.V.nextFloat() * 3.0F;
      this.e = this.V.nextFloat() * 3.0F;
      this.h = (this.V.nextFloat() * 0.5F + 0.5F) * 2.0F;
      this.g = (int)(4.0F / (this.V.nextFloat() * 0.9F + 0.1F));
      this.f = 0;
   }

   public beb(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(var1, var2, var4, var6);
      this.v = var8 + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.w = var10 + (Math.random() * 2.0 - 1.0) * 0.4F;
      this.x = var12 + (Math.random() * 2.0 - 1.0) * 0.4F;
      float var14 = (float)(Math.random() + Math.random() + 1.0) * 0.15F;
      float var15 = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
      this.v = this.v / var15 * var14 * 0.4F;
      this.w = this.w / var15 * var14 * 0.4F + 0.1F;
      this.x = this.x / var15 * var14 * 0.4F;
   }

   public beb a(float var1) {
      this.v *= var1;
      this.w = (this.w - 0.1F) * var1 + 0.1F;
      this.x *= var1;
      return this;
   }

   public beb h(float var1) {
      this.a(0.2F * var1, 0.2F * var1);
      this.h *= var1;
      return this;
   }

   public void b(float var1, float var2, float var3) {
      this.ar = var1;
      this.as = var2;
      this.at = var3;
   }

   public void i(float var1) {
      if (this.au == 1.0F && var1 < 1.0F) {
         ave.A().j.b(this);
      } else if (this.au < 1.0F && var1 == 1.0F) {
         ave.A().j.c(this);
      }

      this.au = var1;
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
      float var9 = this.b / this.particlesPerLine;
      float var10 = var9 + 1.0F / this.particlesPerLine;
      float var11 = this.c / this.particlesPerLine;
      float var12 = var11 + 1.0F / this.particlesPerLine;
      float var13 = 0.1F * this.h;
      if (this.av != null) {
         var9 = this.av.e();
         var10 = this.av.f();
         var11 = this.av.g();
         var12 = this.av.h();
      }

      d var14 = db.getInstance().getWrapper().getActiveModProfile().getParticles();
      if (var14.isEnabled() && var14.getRemoveDefaultColorFilter().isTrue() && this instanceof bdm) {
         this.ar = this.as = this.at = 1.0F;
      }

      if (var14.isEnabled()) {
         net.badlion.a.awv var15 = var14.getParticleSettings(this.getClass());
         if (var15 != null && var15.getEnabled().getValue()) {
            aCN var16 = var15.bkC();
            if (var14.particleTypeOverridesColor(this.getClass())) {
               this.ar = var16.bqZ();
               this.as = var16.bra();
               this.at = var16.brb();
            }

            this.au = var16.getAlpha();
            var13 = var15.bkB().floatValue();
         }
      }

      float var21 = (float)(this.p + (this.s - this.p) * var3 - aw);
      float var22 = (float)(this.q + (this.t - this.q) * var3 - ax);
      float var17 = (float)(this.r + (this.u - this.r) * var3 - ay);
      int var18 = this.b(var3);
      int var19 = var18 >> 16 & 65535;
      int var20 = var18 & 65535;
      var1.b((double)(var21 - var4 * var13 - var7 * var13), (double)(var22 - var5 * var13), (double)(var17 - var6 * var13 - var8 * var13))
         .a((double)var10, (double)var12)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
         .d();
      var1.b((double)(var21 - var4 * var13 + var7 * var13), (double)(var22 + var5 * var13), (double)(var17 - var6 * var13 + var8 * var13))
         .a((double)var10, (double)var11)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
         .d();
      var1.b((double)(var21 + var4 * var13 + var7 * var13), (double)(var22 + var5 * var13), (double)(var17 + var6 * var13 + var8 * var13))
         .a((double)var9, (double)var11)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
         .d();
      var1.b((double)(var21 + var4 * var13 - var7 * var13), (double)(var22 - var5 * var13), (double)(var17 + var6 * var13 - var8 * var13))
         .a((double)var9, (double)var12)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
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
      int var2 = this.a();
      if (var2 == 1) {
         this.av = var1;
      } else {
         throw new RuntimeException("Invalid call to Particle.setTex, use coordinate methods");
      }
   }

   public void k(int var1) {
      if (this.a() != 0) {
         throw new RuntimeException("Invalid call to Particle.setMiscTex");
      } else {
         this.b = var1 % 16;
         this.c = var1 / 16;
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

   public UJ getBadlionEntity() {
      return (UJ)super.getBadlionEntity();
   }
}
