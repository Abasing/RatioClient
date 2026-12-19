import java.util.Random;

public class afg extends age {
   public static final amm<afg.a> a = amm.a("part", afg.a.class);
   public static final amk b = amk.a("occupied");

   public afg() {
      super(arm.n);
      this.j(this.M.b().a(a, afg.a.b).a(b, false));
      this.l();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         if (☃.b(a) != afg.a.a) {
            ☃ = ☃.a(☃.b(O));
            ☃ = ☃.p(☃);
            if (☃.c() != this) {
               return true;
            }
         }

         if (☃.t.e() && ☃.b(☃) != ady.x) {
            if (☃.b(b)) {
               wn ☃ = this.f(☃, ☃);
               if (☃ != null) {
                  ☃.b(new fb("tile.bed.occupied"));
                  return true;
               }

               ☃ = ☃.a(b, false);
               ☃.a(☃, ☃, 4);
            }

            wn.a ☃ = ☃.a(☃);
            if (☃ == wn.a.a) {
               ☃ = ☃.a(b, true);
               ☃.a(☃, ☃, 4);
               return true;
            } else {
               if (☃ == wn.a.c) {
                  ☃.b(new fb("tile.bed.noSleep"));
               } else if (☃ == wn.a.f) {
                  ☃.b(new fb("tile.bed.notSafe"));
               }

               return true;
            }
         } else {
            ☃.g(☃);
            cj ☃ = ☃.a(☃.b(O).d());
            if (☃.p(☃).c() == this) {
               ☃.g(☃);
            }

            ☃.a(null, ☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, 5.0F, true, true);
            return true;
         }
      }
   }

   private wn f(adm var1, cj var2) {
      for (wn ☃ : ☃.j) {
         if (☃.bJ() && ☃.bx.equals(☃)) {
            return ☃;
         }
      }

      return null;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public void a(adq var1, cj var2) {
      this.l();
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq ☃ = ☃.b(O);
      if (☃.b(a) == afg.a.a) {
         if (☃.p(☃.a(☃.d())).c() != this) {
            ☃.g(☃);
         }
      } else if (☃.p(☃.a(☃)).c() != this) {
         ☃.g(☃);
         if (!☃.D) {
            this.b(☃, ☃, ☃, 0);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return ☃.b(a) == afg.a.a ? null : zy.ba;
   }

   private void l() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5625F, 1.0F);
   }

   public static cj a(adm var0, cj var1, int var2) {
      cq ☃ = ☃.p(☃).b(O);
      int ☃x = ☃.n();
      int ☃xx = ☃.o();
      int ☃xxx = ☃.p();

      for (int ☃xxxx = 0; ☃xxxx <= 1; ☃xxxx++) {
         int ☃xxxxx = ☃x - ☃.g() * ☃xxxx - 1;
         int ☃xxxxxx = ☃xxx - ☃.i() * ☃xxxx - 1;
         int ☃xxxxxxx = ☃xxxxx + 2;
         int ☃xxxxxxxx = ☃xxxxxx + 2;

         for (int ☃xxxxxxxxx = ☃xxxxx; ☃xxxxxxxxx <= ☃xxxxxxx; ☃xxxxxxxxx++) {
            for (int ☃xxxxxxxxxx = ☃xxxxxx; ☃xxxxxxxxxx <= ☃xxxxxxxx; ☃xxxxxxxxxx++) {
               cj ☃xxxxxxxxxxx = new cj(☃xxxxxxxxx, ☃xx, ☃xxxxxxxxxx);
               if (e(☃, ☃xxxxxxxxxxx)) {
                  if (☃ <= 0) {
                     return ☃xxxxxxxxxxx;
                  }

                  ☃--;
               }
            }
         }
      }

      return null;
   }

   protected static boolean e(adm var0, cj var1) {
      return adm.a(☃, ☃.b()) && !☃.p(☃).c().t().a() && !☃.p(☃.a()).c().t().a();
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (☃.b(a) == afg.a.b) {
         super.a(☃, ☃, ☃, ☃, 0);
      }
   }

   @Override
   public int k() {
      return 1;
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.ba;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (☃.bA.d && ☃.b(a) == afg.a.a) {
         cj ☃ = ☃.a(☃.b(O).d());
         if (☃.p(☃).c() == this) {
            ☃.g(☃);
         }
      }
   }

   @Override
   public alz a(int var1) {
      cq ☃ = cq.b(☃);
      return (☃ & 8) > 0 ? this.Q().a(a, afg.a.a).a(O, ☃).a(b, (☃ & 4) > 0) : this.Q().a(a, afg.a.b).a(O, ☃);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (☃.b(a) == afg.a.b) {
         alz ☃ = ☃.p(☃.a(☃.b(O)));
         if (☃.c() == this) {
            ☃ = ☃.a(b, ☃.b(b));
         }
      }

      return ☃;
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(O).b();
      if (☃.b(a) == afg.a.a) {
         ☃ |= 8;
         if (☃.b(b)) {
            ☃ |= 4;
         }
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, O, a, b);
   }

   public static enum a implements nw {
      a("head"),
      b("foot");

      private final String c;

      private a(String var3) {
         this.c = ☃;
      }

      @Override
      public String toString() {
         return this.c;
      }

      @Override
      public String l() {
         return this.c;
      }
   }
}
