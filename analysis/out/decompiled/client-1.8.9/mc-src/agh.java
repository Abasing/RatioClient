import java.util.Random;

public class agh extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amk b = amk.a("open");
   public static final amm<agh.b> N = amm.a("hinge", agh.b.class);
   public static final amk O = amk.a("powered");
   public static final amm<agh.a> P = amm.a("half", agh.a.class);

   protected agh(arm var1) {
      super(☃);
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
      return g(e(☃, ☃));
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(☃, ☃);
      return super.b(☃, ☃);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.k(e(☃, ☃));
   }

   private void k(int var1) {
      float ☃ = 0.1875F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F);
      cq ☃x = f(☃);
      boolean ☃xx = g(☃);
      boolean ☃xxx = j(☃);
      if (☃xx) {
         if (☃x == cq.f) {
            if (!☃xxx) {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, ☃);
            } else {
               this.a(0.0F, 0.0F, 1.0F - ☃, 1.0F, 1.0F, 1.0F);
            }
         } else if (☃x == cq.d) {
            if (!☃xxx) {
               this.a(1.0F - ☃, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, ☃, 1.0F, 1.0F);
            }
         } else if (☃x == cq.e) {
            if (!☃xxx) {
               this.a(0.0F, 0.0F, 1.0F - ☃, 1.0F, 1.0F, 1.0F);
            } else {
               this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, ☃);
            }
         } else if (☃x == cq.c) {
            if (!☃xxx) {
               this.a(0.0F, 0.0F, 0.0F, ☃, 1.0F, 1.0F);
            } else {
               this.a(1.0F - ☃, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      } else if (☃x == cq.f) {
         this.a(0.0F, 0.0F, 0.0F, ☃, 1.0F, 1.0F);
      } else if (☃x == cq.d) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, ☃);
      } else if (☃x == cq.e) {
         this.a(1.0F - ☃, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      } else if (☃x == cq.c) {
         this.a(0.0F, 0.0F, 1.0F - ☃, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (this.J == arm.f) {
         return true;
      } else {
         cj ☃ = ☃.b(P) == agh.a.b ? ☃ : ☃.b();
         alz ☃x = ☃.equals(☃) ? ☃ : ☃.p(☃);
         if (☃x.c() != this) {
            return false;
         } else {
            ☃ = ☃x.a(b);
            ☃.a(☃, ☃, 2);
            ☃.b(☃, ☃);
            ☃.a(☃, ☃.b(b) ? 1003 : 1006, ☃, 0);
            return true;
         }
      }
   }

   public void a(adm var1, cj var2, boolean var3) {
      alz ☃ = ☃.p(☃);
      if (☃.c() == this) {
         cj ☃x = ☃.b(P) == agh.a.b ? ☃ : ☃.b();
         alz ☃xx = ☃ == ☃x ? ☃ : ☃.p(☃x);
         if (☃xx.c() == this && ☃xx.b(b) != ☃) {
            ☃.a(☃x, ☃xx.a(b, ☃), 2);
            ☃.b(☃x, ☃);
            ☃.a(null, ☃ ? 1003 : 1006, ☃, 0);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (☃.b(P) == agh.a.a) {
         cj ☃ = ☃.b();
         alz ☃x = ☃.p(☃);
         if (☃x.c() != this) {
            ☃.g(☃);
         } else if (☃ != this) {
            this.a(☃, ☃, ☃x, ☃);
         }
      } else {
         boolean ☃ = false;
         cj ☃x = ☃.a();
         alz ☃xx = ☃.p(☃x);
         if (☃xx.c() != this) {
            ☃.g(☃);
            ☃ = true;
         }

         if (!adm.a(☃, ☃.b())) {
            ☃.g(☃);
            ☃ = true;
            if (☃xx.c() == this) {
               ☃.g(☃x);
            }
         }

         if (☃) {
            if (!☃.D) {
               this.b(☃, ☃, ☃, 0);
            }
         } else {
            boolean ☃xxx = ☃.z(☃) || ☃.z(☃x);
            if ((☃xxx || ☃.i()) && ☃ != this && ☃xxx != ☃xx.b(O)) {
               ☃.a(☃x, ☃xx.a(O, ☃xxx), 2);
               if (☃xxx != ☃.b(b)) {
                  ☃.a(☃, ☃.a(b, ☃xxx), 2);
                  ☃.b(☃, ☃);
                  ☃.a(null, ☃xxx ? 1003 : 1006, ☃, 0);
               }
            }
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return ☃.b(P) == agh.a.a ? null : this.l();
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃, ☃);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return ☃.o() >= 255 ? false : adm.a(☃, ☃.b()) && super.d(☃, ☃) && super.d(☃, ☃.a());
   }

   @Override
   public int k() {
      return 1;
   }

   public static int e(adq var0, cj var1) {
      alz ☃ = ☃.p(☃);
      int ☃x = ☃.c().c(☃);
      boolean ☃xx = i(☃x);
      alz ☃xxx = ☃.p(☃.b());
      int ☃xxxx = ☃xxx.c().c(☃xxx);
      int ☃xxxxx = ☃xx ? ☃xxxx : ☃x;
      alz ☃xxxxxx = ☃.p(☃.a());
      int ☃xxxxxxx = ☃xxxxxx.c().c(☃xxxxxx);
      int ☃xxxxxxxx = ☃xx ? ☃x : ☃xxxxxxx;
      boolean ☃xxxxxxxxx = (☃xxxxxxxx & 1) != 0;
      boolean ☃xxxxxxxxxx = (☃xxxxxxxx & 2) != 0;
      return b(☃xxxxx) | (☃xx ? 8 : 0) | (☃xxxxxxxxx ? 16 : 0) | (☃xxxxxxxxxx ? 32 : 0);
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
      cj ☃ = ☃.b();
      if (☃.bA.d && ☃.b(P) == agh.a.a && ☃.p(☃).c() == this) {
         ☃.g(☃);
      }
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (☃.b(P) == agh.a.b) {
         alz ☃ = ☃.p(☃.a());
         if (☃.c() == this) {
            ☃ = ☃.a(N, ☃.b(N)).a(O, ☃.b(O));
         }
      } else {
         alz ☃ = ☃.p(☃.b());
         if (☃.c() == this) {
            ☃ = ☃.a(a, ☃.b(a)).a(b, ☃.b(b));
         }
      }

      return ☃;
   }

   @Override
   public alz a(int var1) {
      return (☃ & 8) > 0
         ? this.Q().a(P, agh.a.a).a(N, (☃ & 1) > 0 ? agh.b.b : agh.b.a).a(O, (☃ & 2) > 0)
         : this.Q().a(P, agh.a.b).a(a, cq.b(☃ & 3).f()).a(b, (☃ & 4) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      if (☃.b(P) == agh.a.a) {
         ☃ |= 8;
         if (☃.b(N) == agh.b.b) {
            ☃ |= 1;
         }

         if (☃.b(O)) {
            ☃ |= 2;
         }
      } else {
         ☃ |= ☃.b(a).e().b();
         if (☃.b(b)) {
            ☃ |= 4;
         }
      }

      return ☃;
   }

   protected static int b(int var0) {
      return ☃ & 7;
   }

   public static boolean f(adq var0, cj var1) {
      return g(e(☃, ☃));
   }

   public static cq h(adq var0, cj var1) {
      return f(e(☃, ☃));
   }

   public static cq f(int var0) {
      return cq.b(☃ & 3).f();
   }

   protected static boolean g(int var0) {
      return (☃ & 4) != 0;
   }

   protected static boolean i(int var0) {
      return (☃ & 8) != 0;
   }

   protected static boolean j(int var0) {
      return (☃ & 16) != 0;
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
