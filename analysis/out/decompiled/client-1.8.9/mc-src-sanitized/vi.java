public class vi extends va {
   private int a = -1;

   public vi(adm var1) {
      super(snowman);
   }

   public vi(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   public va.a s() {
      return va.a.d;
   }

   @Override
   public alz u() {
      return afi.W.Q();
   }

   @Override
   public void t_() {
      super.t_();
      if (this.a > 0) {
         this.a--;
         this.o.a(cy.l, this.s, this.t + 0.5, this.u, 0.0, 0.0, 0.0);
      } else if (this.a == 0) {
         this.b(this.v * this.v + this.x * this.x);
      }

      if (this.D) {
         double snowman = this.v * this.v + this.x * this.x;
         if (snowman >= 0.01F) {
            this.b(snowman);
         }
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      pk snowman = snowman.i();
      if (snowman instanceof wq) {
         wq snowmanx = (wq)snowman;
         if (snowmanx.at()) {
            this.b(snowmanx.v * snowmanx.v + snowmanx.w * snowmanx.w + snowmanx.x * snowmanx.x);
         }
      }

      return super.a(snowman, snowman);
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      double snowman = this.v * this.v + this.x * this.x;
      if (!snowman.c() && this.o.Q().b("doEntityDrops")) {
         this.a(new zx(afi.W, 1), 0.0F);
      }

      if (snowman.o() || snowman.c() || snowman >= 0.01F) {
         this.b(snowman);
      }
   }

   protected void b(double var1) {
      if (!this.o.D) {
         double snowman = Math.sqrt(snowman);
         if (snowman > 5.0) {
            snowman = 5.0;
         }

         this.o.a(this, this.s, this.t, this.u, (float)(4.0 + this.V.nextDouble() * 1.5 * snowman), true);
         this.J();
      }
   }

   @Override
   public void e(float var1, float var2) {
      if (snowman >= 3.0F) {
         float snowman = snowman / 10.0F;
         this.b(snowman * snowman);
      }

      super.e(snowman, snowman);
   }

   @Override
   public void a(int var1, int var2, int var3, boolean var4) {
      if (snowman && this.a < 0) {
         this.j();
      }
   }

   @Override
   public void a(byte var1) {
      if (snowman == 10) {
         this.j();
      } else {
         super.a(snowman);
      }
   }

   public void j() {
      this.a = 80;
      if (!this.o.D) {
         this.o.a(this, (byte)10);
         if (!this.R()) {
            this.o.a(this, "game.tnt.primed", 1.0F, 1.0F);
         }
      }
   }

   public int l() {
      return this.a;
   }

   public boolean y() {
      return this.a > -1;
   }

   @Override
   public float a(adi var1, adm var2, cj var3, alz var4) {
      return !this.y() || !afe.d(snowman) && !afe.e(snowman, snowman.a()) ? super.a(snowman, snowman, snowman, snowman) : 0.0F;
   }

   @Override
   public boolean a(adi var1, adm var2, cj var3, alz var4, float var5) {
      return !this.y() || !afe.d(snowman) && !afe.e(snowman, snowman.a()) ? super.a(snowman, snowman, snowman, snowman, snowman) : false;
   }

   @Override
   protected void a(dn var1) {
      super.a(snowman);
      if (snowman.b("TNTFuse", 99)) {
         this.a = snowman.f("TNTFuse");
      }
   }

   @Override
   protected void b(dn var1) {
      super.b(snowman);
      snowman.a("TNTFuse", this.a);
   }
}
