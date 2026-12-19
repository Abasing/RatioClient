import com.mojang.authlib.GameProfile;

public class bex extends bet {
   private boolean a;
   private int b;
   private double c;
   private double d;
   private double e;
   private double f;
   private double g;

   public bex(adm var1, GameProfile var2) {
      super(☃, ☃);
      this.S = 0.0F;
      this.T = true;
      this.bZ = 0.25F;
      this.j = 10.0;
   }

   @Override
   public boolean a(ow var1, float var2) {
      return true;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.f = ☃;
      this.g = ☃;
      this.b = ☃;
   }

   @Override
   public void t_() {
      this.bZ = 0.0F;
      super.t_();
      this.aA = this.aB;
      double ☃ = this.s - this.p;
      double ☃x = this.u - this.r;
      float ☃xx = ns.a(☃ * ☃ + ☃x * ☃x) * 4.0F;
      if (☃xx > 1.0F) {
         ☃xx = 1.0F;
      }

      this.aB = this.aB + (☃xx - this.aB) * 0.4F;
      this.aC = this.aC + this.aB;
      if (!this.a && this.ay() && this.bi.a[this.bi.c] != null) {
         zx ☃xxx = this.bi.a[this.bi.c];
         this.a(this.bi.a[this.bi.c], ☃xxx.b().d(☃xxx));
         this.a = true;
      } else if (this.a && !this.ay()) {
         this.bV();
         this.a = false;
      }
   }

   @Override
   public void m() {
      if (this.b > 0) {
         double ☃ = this.s + (this.c - this.s) / this.b;
         double ☃x = this.t + (this.d - this.t) / this.b;
         double ☃xx = this.u + (this.e - this.u) / this.b;
         double ☃xxx = this.f - this.y;

         while (☃xxx < -180.0) {
            ☃xxx += 360.0;
         }

         while (☃xxx >= 180.0) {
            ☃xxx -= 360.0;
         }

         this.y = (float)(this.y + ☃xxx / this.b);
         this.z = (float)(this.z + (this.g - this.z) / this.b);
         this.b--;
         this.b(☃, ☃x, ☃xx);
         this.b(this.y, this.z);
      }

      this.bn = this.bo;
      this.bx();
      float ☃ = ns.a(this.v * this.v + this.x * this.x);
      float ☃x = (float)Math.atan(-this.w * 0.2F) * 15.0F;
      if (☃ > 0.1F) {
         ☃ = 0.1F;
      }

      if (!this.C || this.bn() <= 0.0F) {
         ☃ = 0.0F;
      }

      if (this.C || this.bn() <= 0.0F) {
         ☃x = 0.0F;
      }

      this.bo = this.bo + (☃ - this.bo) * 0.4F;
      this.aF = this.aF + (☃x - this.aF) * 0.8F;
   }

   @Override
   public void c(int var1, zx var2) {
      if (☃ == 0) {
         this.bi.a[this.bi.c] = ☃;
      } else {
         this.bi.b[☃ - 1] = ☃;
      }
   }

   @Override
   public void a(eu var1) {
      ave.A().q.d().a(☃);
   }

   @Override
   public boolean a(int var1, String var2) {
      return false;
   }

   @Override
   public cj c() {
      return new cj(this.s + 0.5, this.t + 0.5, this.u + 0.5);
   }
}
