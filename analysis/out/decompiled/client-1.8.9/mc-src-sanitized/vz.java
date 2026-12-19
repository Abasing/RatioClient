import java.util.Random;

public class vz extends vv {
   private vz.b a;

   public vz(adm var1) {
      super(snowman);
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
      if (this.b(snowman)) {
         return false;
      } else {
         if (snowman instanceof ox || snowman == ow.l) {
            this.a.f();
         }

         return super.a(snowman, snowman);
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
      return this.o.p(snowman.b()).c() == afi.b ? 10.0F : super.a(snowman);
   }

   @Override
   protected boolean n_() {
      return true;
   }

   @Override
   public boolean bR() {
      if (super.bR()) {
         wn snowman = this.o.a(this, 5.0);
         return snowman == null;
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
         super(snowman, 1.0, 10);
         this.a = snowman;
         this.a(1);
      }

      @Override
      public boolean a() {
         if (this.a.u() != null) {
            return false;
         } else if (!this.a.s().m()) {
            return false;
         } else {
            Random snowman = this.a.bc();
            if (snowman.nextInt(10) == 0) {
               this.b = cq.a(snowman);
               cj snowmanx = new cj(this.a.s, this.a.t + 0.5, this.a.u).a(this.b);
               alz snowmanxx = this.a.o.p(snowmanx);
               if (ahz.d(snowmanxx)) {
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
            adm snowman = this.a.o;
            cj snowmanx = new cj(this.a.s, this.a.t + 0.5, this.a.u).a(this.b);
            alz snowmanxx = snowman.p(snowmanx);
            if (ahz.d(snowmanxx)) {
               snowman.a(snowmanx, afi.be.Q().a(ahz.a, ahz.a.a(snowmanxx)), 3);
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
         this.a = snowman;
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
            adm snowman = this.a.o;
            Random snowmanx = this.a.bc();
            cj snowmanxx = new cj(this.a);

            for (int snowmanxxx = 0; snowmanxxx <= 5 && snowmanxxx >= -5; snowmanxxx = snowmanxxx <= 0 ? 1 - snowmanxxx : 0 - snowmanxxx) {
               for (int snowmanxxxx = 0; snowmanxxxx <= 10 && snowmanxxxx >= -10; snowmanxxxx = snowmanxxxx <= 0 ? 1 - snowmanxxxx : 0 - snowmanxxxx) {
                  for (int snowmanxxxxx = 0; snowmanxxxxx <= 10 && snowmanxxxxx >= -10; snowmanxxxxx = snowmanxxxxx <= 0 ? 1 - snowmanxxxxx : 0 - snowmanxxxxx) {
                     cj snowmanxxxxxx = snowmanxx.a(snowmanxxxx, snowmanxxx, snowmanxxxxx);
                     alz snowmanxxxxxxx = snowman.p(snowmanxxxxxx);
                     if (snowmanxxxxxxx.c() == afi.be) {
                        if (snowman.Q().b("mobGriefing")) {
                           snowman.b(snowmanxxxxxx, true);
                        } else {
                           snowman.a(snowmanxxxxxx, snowmanxxxxxxx.b(ahz.a).d(), 3);
                        }

                        if (snowmanx.nextBoolean()) {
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
