import java.util.Random;

public class agh extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amk b = amk.a("open");
   public static final amm<agh.b> N = amm.a("hinge", agh.b.class);
   public static final amk O = amk.a("powered");
   public static final amm<agh.a> P = amm.a("half", agh.a.class);

   protected agh(arm var1) {
      super(snowman);
      this.j(this.M.b().a(a, cq.c).a(b, false).a(N, agh.b.a).a(O, false).a(P, agh.a.b));
   }

   @Override
   public String f() {
      return di.a((this.a() + ".name").replaceAll("tile", "item"));
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return g(e(snowman, snowman));
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(snowman, snowman);
      return super.b(snowman, snowman);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.k(e(snowman, snowman));
   }

   private void k(int var1) {
      float snowman = 0.1875F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F);
      cq snowmanx = f(snowman);
      boolean snowmanxx = g(snowman);
      boolean snowmanxxx = j(snowman);
      if (snowmanxx) {
         if (snowmanx == cq.f) {
            if (!snowmanxxx) {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, snowman);
            } else {
               this.a(0.0F, 0.0F, 1.0F - snowman, 1.0F, 1.0F, 1.0F);
            }
         } else if (snowmanx == cq.d) {
            if (!snowmanxxx) {
               this.a(1.0F - snowman, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, snowman, 1.0F, 1.0F);
            }
         } else if (snowmanx == cq.e) {
            if (!snowmanxxx) {
               this.a(0.0F, 0.0F, 1.0F - snowman, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, snowman);
            }
         } else if (snowmanx == cq.c) {
            if (!snowmanxxx) {
               this.a(0.0F, 0.0F, 0.0F, snowman, 1.0F, 1.0F);
            } else {
               this.a(1.0F - snowman, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      } else if (snowmanx == cq.f) {
         this.a(0.0F, 0.0F, 0.0F, snowman, 1.0F, 1.0F);
      } else if (snowmanx == cq.d) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, snowman);
      } else if (snowmanx == cq.e) {
         this.a(1.0F - snowman, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else if (snowmanx == cq.c) {
         this.a(0.0F, 0.0F, 1.0F - snowman, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (this.J == arm.f) {
         return true;
      } else {
         cj snowman = snowman.b(P) == agh.a.b ? snowman : snowman.b();
         alz snowmanx = snowman.equals(snowman) ? snowman : snowman.p(snowman);
         if (snowmanx.c() != this) {
            return false;
         } else {
            snowman = snowmanx.a(b);
            snowman.a(snowman, snowman, 2);
            snowman.b(snowman, snowman);
            snowman.a(snowman, snowman.b(b) ? 1003 : 1006, snowman, 0);
            return true;
         }
      }
   }

   public void a(adm var1, cj var2, boolean var3) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() == this) {
         cj snowmanx = snowman.b(P) == agh.a.b ? snowman : snowman.b();
         alz snowmanxx = snowman == snowmanx ? snowman : snowman.p(snowmanx);
         if (snowmanxx.c() == this && snowmanxx.b(b) != snowman) {
            snowman.a(snowmanx, snowmanxx.a(b, snowman), 2);
            snowman.b(snowmanx, snowman);
            snowman.a(null, snowman ? 1003 : 1006, snowman, 0);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (snowman.b(P) == agh.a.a) {
         cj snowman = snowman.b();
         alz snowmanx = snowman.p(snowman);
         if (snowmanx.c() != this) {
            snowman.g(snowman);
         } else if (snowman != this) {
            this.a(snowman, snowman, snowmanx, snowman);
         }
      } else {
         boolean snowman = false;
         cj snowmanx = snowman.a();
         alz snowmanxx = snowman.p(snowmanx);
         if (snowmanxx.c() != this) {
            snowman.g(snowman);
            snowman = true;
         }

         if (!adm.a(snowman, snowman.b())) {
            snowman.g(snowman);
            snowman = true;
            if (snowmanxx.c() == this) {
               snowman.g(snowmanx);
            }
         }

         if (snowman) {
            if (!snowman.D) {
               this.b(snowman, snowman, snowman, 0);
            }
         } else {
            boolean snowmanxxx = snowman.z(snowman) || snowman.z(snowmanx);
            if ((snowmanxxx || snowman.i()) && snowman != this && snowmanxxx != snowmanxx.b(O)) {
               snowman.a(snowmanx, snowmanxx.a(O, snowmanxxx), 2);
               if (snowmanxxx != snowman.b(b)) {
                  snowman.a(snowman, snowman.a(b, snowmanxxx), 2);
                  snowman.b(snowman, snowman);
                  snowman.a(null, snowmanxxx ? 1003 : 1006, snowman, 0);
               }
            }
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return snowman.b(P) == agh.a.a ? null : this.l();
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return snowman.o() >= 255 ? false : adm.a(snowman, snowman.b()) && super.d(snowman, snowman) && super.d(snowman, snowman.a());
   }

   @Override
   public int k() {
      return 1;
   }

   public static int e(adq var0, cj var1) {
      alz snowman = snowman.p(snowman);
      int snowmanx = snowman.c().c(snowman);
      boolean snowmanxx = i(snowmanx);
      alz snowmanxxx = snowman.p(snowman.b());
      int snowmanxxxx = snowmanxxx.c().c(snowmanxxx);
      int snowmanxxxxx = snowmanxx ? snowmanxxxx : snowmanx;
      alz snowmanxxxxxx = snowman.p(snowman.a());
      int snowmanxxxxxxx = snowmanxxxxxx.c().c(snowmanxxxxxx);
      int snowmanxxxxxxxx = snowmanxx ? snowmanx : snowmanxxxxxxx;
      boolean snowmanxxxxxxxxx = (snowmanxxxxxxxx & 1) != 0;
      boolean snowmanxxxxxxxxxx = (snowmanxxxxxxxx & 2) != 0;
      return b(snowmanxxxxx) | (snowmanxx ? 8 : 0) | (snowmanxxxxxxxxx ? 16 : 0) | (snowmanxxxxxxxxxx ? 32 : 0);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return this.l();
   }

   private zw l() {
      if (this == afi.aA) {
         return zy.aB;
      } else if (this == afi.ap) {
         return zy.ar;
      } else if (this == afi.aq) {
         return zy.as;
      } else if (this == afi.ar) {
         return zy.at;
      } else if (this == afi.as) {
         return zy.au;
      } else {
         return this == afi.at ? zy.av : zy.aq;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      cj snowman = snowman.b();
      if (snowman.bA.d && snowman.b(P) == agh.a.a && snowman.p(snowman).c() == this) {
         snowman.g(snowman);
      }
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (snowman.b(P) == agh.a.b) {
         alz snowman = snowman.p(snowman.a());
         if (snowman.c() == this) {
            snowman = snowman.a(N, snowman.b(N)).a(O, snowman.b(O));
         }
      } else {
         alz snowman = snowman.p(snowman.b());
         if (snowman.c() == this) {
            snowman = snowman.a(a, snowman.b(a)).a(b, snowman.b(b));
         }
      }

      return snowman;
   }

   @Override
   public alz a(int var1) {
      return (snowman & 8) > 0
         ? this.Q().a(P, agh.a.a).a(N, (snowman & 1) > 0 ? agh.b.b : agh.b.a).a(O, (snowman & 2) > 0)
         : this.Q().a(P, agh.a.b).a(a, cq.b(snowman & 3).f()).a(b, (snowman & 4) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      if (snowman.b(P) == agh.a.a) {
         snowman |= 8;
         if (snowman.b(N) == agh.b.b) {
            snowman |= 1;
         }

         if (snowman.b(O)) {
            snowman |= 2;
         }
      } else {
         snowman |= snowman.b(a).e().b();
         if (snowman.b(b)) {
            snowman |= 4;
         }
      }

      return snowman;
   }

   protected static int b(int var0) {
      return snowman & 7;
   }

   public static boolean f(adq var0, cj var1) {
      return g(e(snowman, snowman));
   }

   public static cq h(adq var0, cj var1) {
      return f(e(snowman, snowman));
   }

   public static cq f(int var0) {
      return cq.b(snowman & 3).f();
   }

   protected static boolean g(int var0) {
      return (snowman & 4) != 0;
   }

   protected static boolean i(int var0) {
      return (snowman & 8) != 0;
   }

   protected static boolean j(int var0) {
      return (snowman & 16) != 0;
   }

   @Override
   protected ama e() {
      return new ama(this, P, a, b, N, O);
   }

   public static enum a implements nw {
      a,
      b;

      @Override
      public String toString() {
         return this.l();
      }

      @Override
      public String l() {
         return this == a ? "upper" : "lower";
      }
   }

   public static enum b implements nw {
      a,
      b;

      @Override
      public String toString() {
         return this.l();
      }

      @Override
      public String l() {
         return this == a ? "left" : "right";
      }
   }
}
