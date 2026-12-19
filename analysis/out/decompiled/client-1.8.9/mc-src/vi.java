public class vi extends va {
   private int a = -1;

   public vi(adm var1) {
      super(☃);
   }

   public vi(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃);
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
         double ☃ = this.v * this.v + this.x * this.x;
         if (☃ >= 0.01F) {
            this.b(☃);
         }
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      pk ☃ = ☃.i();
      if (☃ instanceof wq) {
         wq ☃x = (wq)☃;
         if (☃x.at()) {
            this.b(☃x.v * ☃x.v + ☃x.w * ☃x.w + ☃x.x * ☃x.x);
         }
      }

      return super.a(☃, ☃);
   }

   @Override
   public void a(ow var1) {
      super.a(☃);
      double ☃ = this.v * this.v + this.x * this.x;
      if (!☃.c() && this.o.Q().b("doEntityDrops")) {
         this.a(new zx(afi.W, 1), 0.0F);
      }

      if (☃.o() || ☃.c() || ☃ >= 0.01F) {
         this.b(☃);
      }
   }

   protected void b(double var1) {
      if (!this.o.D) {
         double ☃ = Math.sqrt(☃);
         if (☃ > 5.0) {
            ☃ = 5.0;
         }

         this.o.a(this, this.s, this.t, this.u, (float)(4.0 + this.V.nextDouble() * 1.5 * ☃), true);
         this.J();
      }
   }

   @Override
   public void e(float var1, float var2) {
      if (☃ >= 3.0F) {
         float ☃ = ☃ / 10.0F;
         this.b(☃ * ☃);
      }

      super.e(☃, ☃);
   }

   @Override
   public void a(int var1, int var2, int var3, boolean var4) {
      if (☃ && this.a < 0) {
         this.j();
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 10) {
         this.j();
      } else {
         super.a(☃);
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
      return !this.y() || !afe.d(☃) && !afe.e(☃, ☃.a()) ? super.a(☃, ☃, ☃, ☃) : 0.0F;
   }

   @Override
   public boolean a(adi var1, adm var2, cj var3, alz var4, float var5) {
      return !this.y() || !afe.d(☃) && !afe.e(☃, ☃.a()) ? super.a(☃, ☃, ☃, ☃, ☃) : false;
   }

   @Override
   protected void a(dn var1) {
      super.a(☃);
      if (☃.b("TNTFuse", 99)) {
         this.a = ☃.f("TNTFuse");
      }
   }

   @Override
   protected void b(dn var1) {
      super.b(☃);
      ☃.a("TNTFuse", this.a);
   }
}
