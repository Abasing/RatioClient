import java.util.Random;

public class vz extends vv {
   private vz.b a;

   public vz(adm var1) {
      super(☃);
      this.a(0.4F, 0.3F);
      this.i.a(1, new ra(this));
      this.i.a(3, this.a = new vz.b(this));
      this.i.a(4, new rl(this, wn.class, 1.0, false));
      this.i.a(5, new vz.a(this));
      this.bi.a(1, new sm(this, true));
      this.bi.a(2, new sp<>(this, wn.class, true));
   }

   @Override
   public double am() {
      return 0.2;
   }

   @Override
   public float aS() {
      return 0.1F;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(8.0);
      this.a(vy.d).a(0.25);
      this.a(vy.e).a(1.0);
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected String z() {
      return "mob.silverfish.say";
   }

   @Override
   protected String bo() {
      return "mob.silverfish.hit";
   }

   @Override
   protected String bp() {
      return "mob.silverfish.kill";
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         if (☃ instanceof ox || ☃ == ow.l) {
            this.a.f();
         }

         return super.a(☃, ☃);
      }
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.silverfish.step", 0.15F, 1.0F);
   }

   @Override
   protected zw A() {
      return null;
   }

   @Override
   public void t_() {
      this.aI = this.y;
      super.t_();
   }

   @Override
   public float a(cj var1) {
      return this.o.p(☃.b()).c() == afi.b ? 10.0F : super.a(☃);
   }

   @Override
   protected boolean n_() {
      return true;
   }

   @Override
   public boolean bR() {
      if (super.bR()) {
         wn ☃ = this.o.a(this, 5.0);
         return ☃ == null;
      } else {
         return false;
      }
   }

   @Override
   public pw bz() {
      return pw.c;
   }

   static class a extends rz {
      private final vz a;
      private cq b;
      private boolean c;

      public a(vz var1) {
         super(☃, 1.0, 10);
         this.a = ☃;
         this.a(1);
      }

      @Override
      public boolean a() {
         if (this.a.u() != null) {
            return false;
         } else if (!this.a.s().m()) {
            return false;
         } else {
            Random ☃ = this.a.bc();
            if (☃.nextInt(10) == 0) {
               this.b = cq.a(☃);
               cj ☃x = new cj(this.a.s, this.a.t + 0.5, this.a.u).a(this.b);
               alz ☃xx = this.a.o.p(☃x);
               if (ahz.d(☃xx)) {
                  this.c = true;
                  return true;
               }
            }

            this.c = false;
            return super.a();
         }
      }

      @Override
      public boolean b() {
         return this.c ? false : super.b();
      }

      @Override
      public void c() {
         if (!this.c) {
            super.c();
         } else {
            adm ☃ = this.a.o;
            cj ☃x = new cj(this.a.s, this.a.t + 0.5, this.a.u).a(this.b);
            alz ☃xx = ☃.p(☃x);
            if (ahz.d(☃xx)) {
               ☃.a(☃x, afi.be.Q().a(ahz.a, ahz.a.a(☃xx)), 3);
               this.a.y();
               this.a.J();
            }
         }
      }
   }

   static class b extends rd {
      private vz a;
      private int b;

      public b(vz var1) {
         this.a = ☃;
      }

      public void f() {
         if (this.b == 0) {
            this.b = 20;
         }
      }

      @Override
      public boolean a() {
         return this.b > 0;
      }

      @Override
      public void e() {
         this.b--;
         if (this.b <= 0) {
            adm ☃ = this.a.o;
            Random ☃x = this.a.bc();
            cj ☃xx = new cj(this.a);

            for (int ☃xxx = 0; ☃xxx <= 5 && ☃xxx >= -5; ☃xxx = ☃xxx <= 0 ? 1 - ☃xxx : 0 - ☃xxx) {
               for (int ☃xxxx = 0; ☃xxxx <= 10 && ☃xxxx >= -10; ☃xxxx = ☃xxxx <= 0 ? 1 - ☃xxxx : 0 - ☃xxxx) {
                  for (int ☃xxxxx = 0; ☃xxxxx <= 10 && ☃xxxxx >= -10; ☃xxxxx = ☃xxxxx <= 0 ? 1 - ☃xxxxx : 0 - ☃xxxxx) {
                     cj ☃xxxxxx = ☃xx.a(☃xxxx, ☃xxx, ☃xxxxx);
                     alz ☃xxxxxxx = ☃.p(☃xxxxxx);
                     if (☃xxxxxxx.c() == afi.be) {
                        if (☃.Q().b("mobGriefing")) {
                           ☃.b(☃xxxxxx, true);
                        } else {
                           ☃.a(☃xxxxxx, ☃xxxxxxx.b(ahz.a).d(), 3);
                        }

                        if (☃x.nextBoolean()) {
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
