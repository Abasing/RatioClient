public class ata extends asw {
   private boolean f;
   private boolean g;
   private boolean h;
   private boolean i;
   private boolean j;

   @Override
   public void a(adq var1, pk var2) {
      super.a(snowman, snowman);
      this.j = this.h;
   }

   @Override
   public void a() {
      super.a();
      this.h = this.j;
   }

   @Override
   public asv a(pk var1) {
      int snowman;
      if (this.i && snowman.V()) {
         snowman = (int)snowman.aR().b;
         cj.a snowmanx = new cj.a(ns.c(snowman.s), snowman, ns.c(snowman.u));

         for (afh snowmanxx = this.a.p(snowmanx).c(); snowmanxx == afi.i || snowmanxx == afi.j; snowmanxx = this.a.p(snowmanx).c()) {
            snowmanx.c(ns.c(snowman.s), ++snowman, ns.c(snowman.u));
         }

         this.h = false;
      } else {
         snowman = ns.c(snowman.aR().b + 0.5);
      }

      return this.a(ns.c(snowman.aR().a), snowman, ns.c(snowman.aR().c));
   }

   @Override
   public asv a(pk var1, double var2, double var4, double var6) {
      return this.a(ns.c(snowman - snowman.J / 2.0F), ns.c(snowman), ns.c(snowman - snowman.J / 2.0F));
   }

   @Override
   public int a(asv[] var1, pk var2, asv var3, asv var4, float var5) {
      int snowman = 0;
      int snowmanx = 0;
      if (this.a(snowman, snowman.a, snowman.b + 1, snowman.c) == 1) {
         snowmanx = 1;
      }

      asv snowmanxx = this.a(snowman, snowman.a, snowman.b, snowman.c + 1, snowmanx);
      asv snowmanxxx = this.a(snowman, snowman.a - 1, snowman.b, snowman.c, snowmanx);
      asv snowmanxxxx = this.a(snowman, snowman.a + 1, snowman.b, snowman.c, snowmanx);
      asv snowmanxxxxx = this.a(snowman, snowman.a, snowman.b, snowman.c - 1, snowmanx);
      if (snowmanxx != null && !snowmanxx.i && snowmanxx.a(snowman) < snowman) {
         snowman[snowman++] = snowmanxx;
      }

      if (snowmanxxx != null && !snowmanxxx.i && snowmanxxx.a(snowman) < snowman) {
         snowman[snowman++] = snowmanxxx;
      }

      if (snowmanxxxx != null && !snowmanxxxx.i && snowmanxxxx.a(snowman) < snowman) {
         snowman[snowman++] = snowmanxxxx;
      }

      if (snowmanxxxxx != null && !snowmanxxxxx.i && snowmanxxxxx.a(snowman) < snowman) {
         snowman[snowman++] = snowmanxxxxx;
      }

      return snowman;
   }

   private asv a(pk var1, int var2, int var3, int var4, int var5) {
      asv snowman = null;
      int snowmanx = this.a(snowman, snowman, snowman, snowman);
      if (snowmanx == 2) {
         return this.a(snowman, snowman, snowman);
      } else {
         if (snowmanx == 1) {
            snowman = this.a(snowman, snowman, snowman);
         }

         if (snowman == null && snowman > 0 && snowmanx != -3 && snowmanx != -4 && this.a(snowman, snowman, snowman + snowman, snowman) == 1) {
            snowman = this.a(snowman, snowman + snowman, snowman);
            snowman += snowman;
         }

         if (snowman != null) {
            int snowmanxx = 0;

            int snowmanxxx;
            for (snowmanxxx = 0; snowman > 0; snowman = this.a(snowman, snowman, snowman)) {
               snowmanxxx = this.a(snowman, snowman, snowman - 1, snowman);
               if (this.h && snowmanxxx == -1) {
                  return null;
               }

               if (snowmanxxx != 1) {
                  break;
               }

               if (snowmanxx++ >= snowman.aE()) {
                  return null;
               }

               if (--snowman <= 0) {
                  return null;
               }
            }

            if (snowmanxxx == -2) {
               return null;
            }
         }

         return snowman;
      }
   }

   private int a(pk var1, int var2, int var3, int var4) {
      return a(this.a, snowman, snowman, snowman, snowman, this.c, this.d, this.e, this.h, this.g, this.f);
   }

   public static int a(adq var0, pk var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10) {
      boolean snowman = false;
      cj snowmanx = new cj(snowman);
      cj.a snowmanxx = new cj.a();

      for (int snowmanxxx = snowman; snowmanxxx < snowman + snowman; snowmanxxx++) {
         for (int snowmanxxxx = snowman; snowmanxxxx < snowman + snowman; snowmanxxxx++) {
            for (int snowmanxxxxx = snowman; snowmanxxxxx < snowman + snowman; snowmanxxxxx++) {
               snowmanxx.c(snowmanxxx, snowmanxxxx, snowmanxxxxx);
               afh snowmanxxxxxx = snowman.p(snowmanxx).c();
               if (snowmanxxxxxx.t() != arm.a) {
                  if (snowmanxxxxxx == afi.bd || snowmanxxxxxx == afi.cw) {
                     snowman = true;
                  } else if (snowmanxxxxxx != afi.i && snowmanxxxxxx != afi.j) {
                     if (!snowman && snowmanxxxxxx instanceof agh && snowmanxxxxxx.t() == arm.d) {
                        return 0;
                     }
                  } else {
                     if (snowman) {
                        return -1;
                     }

                     snowman = true;
                  }

                  if (snowman.o.p(snowmanxx).c() instanceof afe) {
                     if (!(snowman.o.p(snowmanx).c() instanceof afe) && !(snowman.o.p(snowmanx.b()).c() instanceof afe)) {
                        return -3;
                     }
                  } else if (!snowmanxxxxxx.b(snowman, snowmanxx) && (!snowman || !(snowmanxxxxxx instanceof agh) || snowmanxxxxxx.t() != arm.d)) {
                     if (snowmanxxxxxx instanceof agt || snowmanxxxxxx instanceof agu || snowmanxxxxxx instanceof akl) {
                        return -3;
                     }

                     if (snowmanxxxxxx == afi.bd || snowmanxxxxxx == afi.cw) {
                        return -4;
                     }

                     arm snowmanxxxxxxx = snowmanxxxxxx.t();
                     if (snowmanxxxxxxx != arm.i) {
                        return 0;
                     }

                     if (!snowman.ab()) {
                        return -2;
                     }
                  }
               }
            }
         }
      }

      return snowman ? 2 : 1;
   }

   public void a(boolean var1) {
      this.f = snowman;
   }

   public void b(boolean var1) {
      this.g = snowman;
   }

   public void c(boolean var1) {
      this.h = snowman;
   }

   public void d(boolean var1) {
      this.i = snowman;
   }

   public boolean b() {
      return this.f;
   }

   public boolean d() {
      return this.i;
   }

   public boolean e() {
      return this.h;
   }
}
