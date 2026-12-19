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
      if (snowman.D) {
         return true;
      } else {
         if (snowman.b(a) != afg.a.a) {
            snowman = snowman.a(snowman.b(O));
            snowman = snowman.p(snowman);
            if (snowman.c() != this) {
               return true;
            }
         }

         if (snowman.t.e() && snowman.b(snowman) != ady.x) {
            if (snowman.b(b)) {
               wn snowman = this.f(snowman, snowman);
               if (snowman != null) {
                  snowman.b(new fb("tile.bed.occupied"));
                  return true;
               }

               snowman = snowman.a(b, false);
               snowman.a(snowman, snowman, 4);
            }

            wn.a snowman = snowman.a(snowman);
            if (snowman == wn.a.a) {
               snowman = snowman.a(b, true);
               snowman.a(snowman, snowman, 4);
               return true;
            } else {
               if (snowman == wn.a.c) {
                  snowman.b(new fb("tile.bed.noSleep"));
               } else if (snowman == wn.a.f) {
                  snowman.b(new fb("tile.bed.notSafe"));
               }

               return true;
            }
         } else {
            snowman.g(snowman);
            cj snowman = snowman.a(snowman.b(O).d());
            if (snowman.p(snowman).c() == this) {
               snowman.g(snowman);
            }

            snowman.a(null, snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, 5.0F, true, true);
            return true;
         }
      }
   }

   private wn f(adm var1, cj var2) {
      for (wn snowman : snowman.j) {
         if (snowman.bJ() && snowman.bx.equals(snowman)) {
            return snowman;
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
      cq snowman = snowman.b(O);
      if (snowman.b(a) == afg.a.a) {
         if (snowman.p(snowman.a(snowman.d())).c() != this) {
            snowman.g(snowman);
         }
      } else if (snowman.p(snowman.a(snowman)).c() != this) {
         snowman.g(snowman);
         if (!snowman.D) {
            this.b(snowman, snowman, snowman, 0);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return snowman.b(a) == afg.a.a ? null : zy.ba;
   }

   private void l() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5625F, 1.0F);
   }

   public static cj a(adm var0, cj var1, int var2) {
      cq snowman = snowman.p(snowman).b(O);
      int snowmanx = snowman.n();
      int snowmanxx = snowman.o();
      int snowmanxxx = snowman.p();

      for (int snowmanxxxx = 0; snowmanxxxx <= 1; snowmanxxxx++) {
         int snowmanxxxxx = snowmanx - snowman.g() * snowmanxxxx - 1;
         int snowmanxxxxxx = snowmanxxx - snowman.i() * snowmanxxxx - 1;
         int snowmanxxxxxxx = snowmanxxxxx + 2;
         int snowmanxxxxxxxx = snowmanxxxxxx + 2;

         for (int snowmanxxxxxxxxx = snowmanxxxxx; snowmanxxxxxxxxx <= snowmanxxxxxxx; snowmanxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxx = snowmanxxxxxx; snowmanxxxxxxxxxx <= snowmanxxxxxxxx; snowmanxxxxxxxxxx++) {
               cj snowmanxxxxxxxxxxx = new cj(snowmanxxxxxxxxx, snowmanxx, snowmanxxxxxxxxxx);
               if (e(snowman, snowmanxxxxxxxxxxx)) {
                  if (snowman <= 0) {
                     return snowmanxxxxxxxxxxx;
                  }

                  snowman--;
               }
            }
         }
      }

      return null;
   }

   protected static boolean e(adm var0, cj var1) {
      return adm.a(snowman, snowman.b()) && !snowman.p(snowman).c().t().a() && !snowman.p(snowman.a()).c().t().a();
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (snowman.b(a) == afg.a.b) {
         super.a(snowman, snowman, snowman, snowman, 0);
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
      if (snowman.bA.d && snowman.b(a) == afg.a.a) {
         cj snowman = snowman.a(snowman.b(O).d());
         if (snowman.p(snowman).c() == this) {
            snowman.g(snowman);
         }
      }
   }

   @Override
   public alz a(int var1) {
      cq snowman = cq.b(snowman);
      return (snowman & 8) > 0 ? this.Q().a(a, afg.a.a).a(O, snowman).a(b, (snowman & 4) > 0) : this.Q().a(a, afg.a.b).a(O, snowman);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      if (snowman.b(a) == afg.a.b) {
         alz snowman = snowman.p(snowman.a(snowman.b(O)));
         if (snowman.c() == this) {
            snowman = snowman.a(b, snowman.b(b));
         }
      }

      return snowman;
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(O).b();
      if (snowman.b(a) == afg.a.a) {
         snowman |= 8;
         if (snowman.b(b)) {
            snowman |= 4;
         }
      }

      return snowman;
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
         this.c = snowman;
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
