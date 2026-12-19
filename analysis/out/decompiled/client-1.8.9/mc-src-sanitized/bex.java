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
      super(snowman, snowman);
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
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
      this.b = snowman;
   }

   @Override
   public void t_() {
      this.bZ = 0.0F;
      super.t_();
      this.aA = this.aB;
      double snowman = this.s - this.p;
      double snowmanx = this.u - this.r;
      float snowmanxx = ns.a(snowman * snowman + snowmanx * snowmanx) * 4.0F;
      if (snowmanxx > 1.0F) {
         snowmanxx = 1.0F;
      }

      this.aB = this.aB + (snowmanxx - this.aB) * 0.4F;
      this.aC = this.aC + this.aB;
      if (!this.a && this.ay() && this.bi.a[this.bi.c] != null) {
         zx snowmanxxx = this.bi.a[this.bi.c];
         this.a(this.bi.a[this.bi.c], snowmanxxx.b().d(snowmanxxx));
         this.a = true;
      } else if (this.a && !this.ay()) {
         this.bV();
         this.a = false;
      }
   }

   @Override
   public void m() {
      if (this.b > 0) {
         double snowman = this.s + (this.c - this.s) / this.b;
         double snowmanx = this.t + (this.d - this.t) / this.b;
         double snowmanxx = this.u + (this.e - this.u) / this.b;
         double snowmanxxx = this.f - this.y;

         while (snowmanxxx < -180.0) {
            snowmanxxx += 360.0;
         }

         while (snowmanxxx >= 180.0) {
            snowmanxxx -= 360.0;
         }

         this.y = (float)(this.y + snowmanxxx / this.b);
         this.z = (float)(this.z + (this.g - this.z) / this.b);
         this.b--;
         this.b(snowman, snowmanx, snowmanxx);
         this.b(this.y, this.z);
      }

      this.bn = this.bo;
      this.bx();
      float snowman = ns.a(this.v * this.v + this.x * this.x);
      float snowmanx = (float)Math.atan(-this.w * 0.2F) * 15.0F;
      if (snowman > 0.1F) {
         snowman = 0.1F;
      }

      if (!this.C || this.bn() <= 0.0F) {
         snowman = 0.0F;
      }

      if (this.C || this.bn() <= 0.0F) {
         snowmanx = 0.0F;
      }

      this.bo = this.bo + (snowman - this.bo) * 0.4F;
      this.aF = this.aF + (snowmanx - this.aF) * 0.8F;
   }

   @Override
   public void c(int var1, zx var2) {
      if (snowman == 0) {
         this.bi.a[this.bi.c] = snowman;
      } else {
         this.bi.b[snowman - 1] = snowman;
      }
   }

   @Override
   public void a(eu var1) {
      ave.A().q.d().a(snowman);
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
