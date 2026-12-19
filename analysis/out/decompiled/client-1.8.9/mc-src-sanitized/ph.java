public abstract class ph extends py {
   protected int a;
   protected int b;
   protected int c;
   private float bm = -1.0F;
   private float bn;

   public ph(adm var1) {
      super(snowman);
   }

   public abstract ph a(ph var1);

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman != null && snowman.b() == zy.bJ) {
         if (!this.o.D) {
            Class<? extends pk> snowmanx = pm.a(snowman.i());
            if (snowmanx != null && this.getClass() == snowmanx) {
               ph snowmanxx = this.a(this);
               if (snowmanxx != null) {
                  snowmanxx.b(-24000);
                  snowmanxx.b(this.s, this.t, this.u, 0.0F, 0.0F);
                  this.o.d(snowmanxx);
                  if (snowman.s()) {
                     snowmanxx.a(snowman.q());
                  }

                  if (!snowman.bA.d) {
                     snowman.b--;
                     if (snowman.b <= 0) {
                        snowman.bi.a(snowman.bi.c, null);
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
      int snowman = this.l();
      snowman += snowman * 20;
      if (snowman > 0) {
         snowman = 0;
         if (snowman < 0) {
            this.n();
         }
      }

      int snowmanx = snowman - snowman;
      this.b(snowman);
      if (snowman) {
         this.b += snowmanx;
         if (this.c == 0) {
            this.c = 40;
         }
      }

      if (this.l() == 0) {
         this.b(this.b);
      }
   }

   public void a(int var1) {
      this.a(snowman, false);
   }

   public void b(int var1) {
      this.ac.b(12, (byte)ns.a(snowman, -1, 1));
      this.a = snowman;
      this.a(this.j_());
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Age", this.l());
      snowman.a("ForcedAge", this.b);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.b(snowman.f("Age"));
      this.b = snowman.f("ForcedAge");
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
         int snowman = this.l();
         if (snowman < 0) {
            this.b(++snowman);
            if (snowman == 0) {
               this.n();
            }
         } else if (snowman > 0) {
            this.b(--snowman);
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
      this.a(snowman ? 0.5F : 1.0F);
   }

   @Override
   protected final void a(float var1, float var2) {
      boolean snowman = this.bm > 0.0F;
      this.bm = snowman;
      this.bn = snowman;
      if (!snowman) {
         this.a(1.0F);
      }
   }

   protected final void a(float var1) {
      super.a(this.bm * snowman, this.bn * snowman);
   }
}
