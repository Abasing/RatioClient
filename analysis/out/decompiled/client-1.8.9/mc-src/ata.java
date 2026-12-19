public class ata extends asw {
   private boolean f;
   private boolean g;
   private boolean h;
   private boolean i;
   private boolean j;

   @Override
   public void a(adq var1, pk var2) {
      super.a(☃, ☃);
      this.j = this.h;
   }

   @Override
   public void a() {
      super.a();
      this.h = this.j;
   }

   @Override
   public asv a(pk var1) {
      int ☃;
      if (this.i && ☃.V()) {
         ☃ = (int)☃.aR().b;
         cj.a ☃x = new cj.a(ns.c(☃.s), ☃, ns.c(☃.u));

         for (afh ☃xx = this.a.p(☃x).c(); ☃xx == afi.i || ☃xx == afi.j; ☃xx = this.a.p(☃x).c()) {
            ☃x.c(ns.c(☃.s), ++☃, ns.c(☃.u));
         }

         this.h = false;
      } else {
         ☃ = ns.c(☃.aR().b + 0.5);
      }

      return this.a(ns.c(☃.aR().a), ☃, ns.c(☃.aR().c));
   }

   @Override
   public asv a(pk var1, double var2, double var4, double var6) {
      return this.a(ns.c(☃ - ☃.J / 2.0F), ns.c(☃), ns.c(☃ - ☃.J / 2.0F));
   }

   @Override
   public int a(asv[] var1, pk var2, asv var3, asv var4, float var5) {
      int ☃ = 0;
      int ☃x = 0;
      if (this.a(☃, ☃.a, ☃.b + 1, ☃.c) == 1) {
         ☃x = 1;
      }

      asv ☃xx = this.a(☃, ☃.a, ☃.b, ☃.c + 1, ☃x);
      asv ☃xxx = this.a(☃, ☃.a - 1, ☃.b, ☃.c, ☃x);
      asv ☃xxxx = this.a(☃, ☃.a + 1, ☃.b, ☃.c, ☃x);
      asv ☃xxxxx = this.a(☃, ☃.a, ☃.b, ☃.c - 1, ☃x);
      if (☃xx != null && !☃xx.i && ☃xx.a(☃) < ☃) {
         ☃[☃++] = ☃xx;
      }

      if (☃xxx != null && !☃xxx.i && ☃xxx.a(☃) < ☃) {
         ☃[☃++] = ☃xxx;
      }

      if (☃xxxx != null && !☃xxxx.i && ☃xxxx.a(☃) < ☃) {
         ☃[☃++] = ☃xxxx;
      }

      if (☃xxxxx != null && !☃xxxxx.i && ☃xxxxx.a(☃) < ☃) {
         ☃[☃++] = ☃xxxxx;
      }

      return ☃;
   }

   private asv a(pk var1, int var2, int var3, int var4, int var5) {
      asv ☃ = null;
      int ☃x = this.a(☃, ☃, ☃, ☃);
      if (☃x == 2) {
         return this.a(☃, ☃, ☃);
      } else {
         if (☃x == 1) {
            ☃ = this.a(☃, ☃, ☃);
         }

         if (☃ == null && ☃ > 0 && ☃x != -3 && ☃x != -4 && this.a(☃, ☃, ☃ + ☃, ☃) == 1) {
            ☃ = this.a(☃, ☃ + ☃, ☃);
            ☃ += ☃;
         }

         if (☃ != null) {
            int ☃xx = 0;

            int ☃xxx;
            for (☃xxx = 0; ☃ > 0; ☃ = this.a(☃, ☃, ☃)) {
               ☃xxx = this.a(☃, ☃, ☃ - 1, ☃);
               if (this.h && ☃xxx == -1) {
                  return null;
               }

               if (☃xxx != 1) {
                  break;
               }

               if (☃xx++ >= ☃.aE()) {
                  return null;
               }

               if (--☃ <= 0) {
                  return null;
               }
            }

            if (☃xxx == -2) {
               return null;
            }
         }

         return ☃;
      }
   }

   private int a(pk var1, int var2, int var3, int var4) {
      return a(this.a, ☃, ☃, ☃, ☃, this.c, this.d, this.e, this.h, this.g, this.f);
   }

   public static int a(adq var0, pk var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10) {
      boolean ☃ = false;
      cj ☃x = new cj(☃);
      cj.a ☃xx = new cj.a();

      for (int ☃xxx = ☃; ☃xxx < ☃ + ☃; ☃xxx++) {
         for (int ☃xxxx = ☃; ☃xxxx < ☃ + ☃; ☃xxxx++) {
            for (int ☃xxxxx = ☃; ☃xxxxx < ☃ + ☃; ☃xxxxx++) {
               ☃xx.c(☃xxx, ☃xxxx, ☃xxxxx);
               afh ☃xxxxxx = ☃.p(☃xx).c();
               if (☃xxxxxx.t() != arm.a) {
                  if (☃xxxxxx == afi.bd || ☃xxxxxx == afi.cw) {
                     ☃ = true;
                  } else if (☃xxxxxx != afi.i && ☃xxxxxx != afi.j) {
                     if (!☃ && ☃xxxxxx instanceof agh && ☃xxxxxx.t() == arm.d) {
                        return 0;
                     }
                  } else {
                     if (☃) {
                        return -1;
                     }

                     ☃ = true;
                  }

                  if (☃.o.p(☃xx).c() instanceof afe) {
                     if (!(☃.o.p(☃x).c() instanceof afe) && !(☃.o.p(☃x.b()).c() instanceof afe)) {
                        return -3;
                     }
                  } else if (!☃xxxxxx.b(☃, ☃xx) && (!☃ || !(☃xxxxxx instanceof agh) || ☃xxxxxx.t() != arm.d)) {
                     if (☃xxxxxx instanceof agt || ☃xxxxxx instanceof agu || ☃xxxxxx instanceof akl) {
                        return -3;
                     }

                     if (☃xxxxxx == afi.bd || ☃xxxxxx == afi.cw) {
                        return -4;
                     }

                     arm ☃xxxxxxx = ☃xxxxxx.t();
                     if (☃xxxxxxx != arm.i) {
                        return 0;
                     }

                     if (!☃.ab()) {
                        return -2;
                     }
                  }
               }
            }
         }
      }

      return ☃ ? 2 : 1;
   }

   public void a(boolean var1) {
      this.f = ☃;
   }

   public void b(boolean var1) {
      this.g = ☃;
   }

   public void c(boolean var1) {
      this.h = ☃;
   }

   public void d(boolean var1) {
      this.i = ☃;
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
