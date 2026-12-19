public abstract class ph extends py {
   protected int a;
   protected int b;
   protected int c;
   private float bm = -1.0F;
   private float bn;

   public ph(adm var1) {
      super(☃);
   }

   public abstract ph a(ph var1);

   @Override
   public boolean a(wn var1) {
      zx ☃ = ☃.bi.h();
      if (☃ != null && ☃.b() == zy.bJ) {
         if (!this.o.D) {
            Class<? extends pk> ☃x = pm.a(☃.i());
            if (☃x != null && this.getClass() == ☃x) {
               ph ☃xx = this.a(this);
               if (☃xx != null) {
                  ☃xx.b(-24000);
                  ☃xx.b(this.s, this.t, this.u, 0.0F, 0.0F);
                  this.o.d(☃xx);
                  if (☃.s()) {
                     ☃xx.a(☃.q());
                  }

                  if (!☃.bA.d) {
                     ☃.b--;
                     if (☃.b <= 0) {
                        ☃.bi.a(☃.bi.c, null);
                     }
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(12, Byte.valueOf((byte)0));
   }

   public int l() {
      return this.o.D ? this.ac.a(12) : this.a;
   }

   public void a(int var1, boolean var2) {
      int ☃ = this.l();
      ☃ += ☃ * 20;
      if (☃ > 0) {
         ☃ = 0;
         if (☃ < 0) {
            this.n();
         }
      }

      int ☃x = ☃ - ☃;
      this.b(☃);
      if (☃) {
         this.b += ☃x;
         if (this.c == 0) {
            this.c = 40;
         }
      }

      if (this.l() == 0) {
         this.b(this.b);
      }
   }

   public void a(int var1) {
      this.a(☃, false);
   }

   public void b(int var1) {
      this.ac.b(12, (byte)ns.a(☃, -1, 1));
      this.a = ☃;
      this.a(this.j_());
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("Age", this.l());
      ☃.a("ForcedAge", this.b);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.b(☃.f("Age"));
      this.b = ☃.f("ForcedAge");
   }

   @Override
   public void m() {
      super.m();
      if (this.o.D) {
         if (this.c > 0) {
            if (this.c % 4 == 0) {
               this.o
                  .a(
                     cy.v,
                     this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                     this.t + 0.5 + this.V.nextFloat() * this.K,
                     this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                     0.0,
                     0.0,
                     0.0
                  );
            }

            this.c--;
         }

         this.a(this.j_());
      } else {
         int ☃ = this.l();
         if (☃ < 0) {
            this.b(++☃);
            if (☃ == 0) {
               this.n();
            }
         } else if (☃ > 0) {
            this.b(--☃);
         }
      }
   }

   @Override
   protected void n() {
   }

   @Override
   public boolean j_() {
      return this.l() < 0;
   }

   public void a(boolean var1) {
      this.a(☃ ? 0.5F : 1.0F);
   }

   @Override
   protected final void a(float var1, float var2) {
      boolean ☃ = this.bm > 0.0F;
      this.bm = ☃;
      this.bn = ☃;
      if (!☃) {
         this.a(1.0F);
      }
   }

   protected final void a(float var1) {
      super.a(this.bm * ☃, this.bn * ☃);
   }
}
