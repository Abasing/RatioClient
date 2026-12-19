import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class ajb extends afh {
   public static final amm<ajb.a> a = amm.a("north", ajb.a.class);
   public static final amm<ajb.a> b = amm.a("east", ajb.a.class);
   public static final amm<ajb.a> N = amm.a("south", ajb.a.class);
   public static final amm<ajb.a> O = amm.a("west", ajb.a.class);
   public static final amn P = amn.a("power", 0, 15);
   private boolean Q = true;
   private final Set<cj> R = Sets.newHashSet();

   public ajb() {
      super(arm.q);
      this.j(this.M.b().a(a, ajb.a.c).a(b, ajb.a.c).a(N, ajb.a.c).a(O, ajb.a.c).a(P, 0));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      snowman = snowman.a(O, this.c(snowman, snowman, cq.e));
      snowman = snowman.a(b, this.c(snowman, snowman, cq.f));
      snowman = snowman.a(a, this.c(snowman, snowman, cq.c));
      return snowman.a(N, this.c(snowman, snowman, cq.d));
   }

   private ajb.a c(adq var1, cj var2, cq var3) {
      cj snowman = snowman.a(snowman);
      afh snowmanx = snowman.p(snowman.a(snowman)).c();
      if (!a(snowman.p(snowman), snowman) && (snowmanx.u() || !d(snowman.p(snowman.b())))) {
         afh snowmanxx = snowman.p(snowman.a()).c();
         return !snowmanxx.u() && snowmanx.u() && d(snowman.p(snowman.a())) ? ajb.a.a : ajb.a.c;
      } else {
         return ajb.a.b;
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      alz snowman = snowman.p(snowman);
      return snowman.c() != this ? super.a(snowman, snowman, snowman) : this.b(snowman.b(P));
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return adm.a(snowman, snowman.b()) || snowman.p(snowman.b()).c() == afi.aX;
   }

   private alz e(adm var1, cj var2, alz var3) {
      snowman = this.a(snowman, snowman, snowman, snowman);
      List<cj> snowman = Lists.newArrayList(this.R);
      this.R.clear();

      for (cj snowmanx : snowman) {
         snowman.c(snowmanx, this);
      }

      return snowman;
   }

   private alz a(adm var1, cj var2, cj var3, alz var4) {
      alz snowman = snowman;
      int snowmanx = snowman.b(P);
      int snowmanxx = 0;
      snowmanxx = this.a(snowman, snowman, snowmanxx);
      this.Q = false;
      int snowmanxxx = snowman.A(snowman);
      this.Q = true;
      if (snowmanxxx > 0 && snowmanxxx > snowmanxx - 1) {
         snowmanxx = snowmanxxx;
      }

      int snowmanxxxx = 0;

      for (cq snowmanxxxxx : cq.c.a) {
         cj snowmanxxxxxx = snowman.a(snowmanxxxxx);
         boolean snowmanxxxxxxx = snowmanxxxxxx.n() != snowman.n() || snowmanxxxxxx.p() != snowman.p();
         if (snowmanxxxxxxx) {
            snowmanxxxx = this.a(snowman, snowmanxxxxxx, snowmanxxxx);
         }

         if (snowman.p(snowmanxxxxxx).c().v() && !snowman.p(snowman.a()).c().v()) {
            if (snowmanxxxxxxx && snowman.o() >= snowman.o()) {
               snowmanxxxx = this.a(snowman, snowmanxxxxxx.a(), snowmanxxxx);
            }
         } else if (!snowman.p(snowmanxxxxxx).c().v() && snowmanxxxxxxx && snowman.o() <= snowman.o()) {
            snowmanxxxx = this.a(snowman, snowmanxxxxxx.b(), snowmanxxxx);
         }
      }

      if (snowmanxxxx > snowmanxx) {
         snowmanxx = snowmanxxxx - 1;
      } else if (snowmanxx > 0) {
         snowmanxx--;
      } else {
         snowmanxx = 0;
      }

      if (snowmanxxx > snowmanxx - 1) {
         snowmanxx = snowmanxxx;
      }

      if (snowmanx != snowmanxx) {
         snowman = snowman.a(P, snowmanxx);
         if (snowman.p(snowman) == snowman) {
            snowman.a(snowman, snowman, 2);
         }

         this.R.add(snowman);

         for (cq snowmanxxxxx : cq.values()) {
            this.R.add(snowman.a(snowmanxxxxx));
         }
      }

      return snowman;
   }

   private void e(adm var1, cj var2) {
      if (snowman.p(snowman).c() == this) {
         snowman.c(snowman, this);

         for (cq snowman : cq.values()) {
            snowman.c(snowman.a(snowman), this);
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         this.e(snowman, snowman, snowman);

         for (cq snowman : cq.c.b) {
            snowman.c(snowman.a(snowman), this);
         }

         for (cq snowman : cq.c.a) {
            this.e(snowman, snowman.a(snowman));
         }

         for (cq snowman : cq.c.a) {
            cj snowmanx = snowman.a(snowman);
            if (snowman.p(snowmanx).c().v()) {
               this.e(snowman, snowmanx.a());
            } else {
               this.e(snowman, snowmanx.b());
            }
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(snowman, snowman, snowman);
      if (!snowman.D) {
         for (cq snowman : cq.values()) {
            snowman.c(snowman.a(snowman), this);
         }

         this.e(snowman, snowman, snowman);

         for (cq snowman : cq.c.a) {
            this.e(snowman, snowman.a(snowman));
         }

         for (cq snowman : cq.c.a) {
            cj snowmanx = snowman.a(snowman);
            if (snowman.p(snowmanx).c().v()) {
               this.e(snowman, snowmanx.a());
            } else {
               this.e(snowman, snowmanx.b());
            }
         }
      }
   }

   private int a(adm var1, cj var2, int var3) {
      if (snowman.p(snowman).c() != this) {
         return snowman;
      } else {
         int snowman = snowman.p(snowman).b(P);
         return snowman > snowman ? snowman : snowman;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         if (this.d(snowman, snowman)) {
            this.e(snowman, snowman, snowman);
         } else {
            this.b(snowman, snowman, snowman, 0);
            snowman.g(snowman);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.aC;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return !this.Q ? 0 : this.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      if (!this.Q) {
         return 0;
      } else {
         int snowman = snowman.b(P);
         if (snowman == 0) {
            return 0;
         } else if (snowman == cq.b) {
            return snowman;
         } else {
            EnumSet<cq> snowmanx = EnumSet.noneOf(cq.class);

            for (cq snowmanxx : cq.c.a) {
               if (this.d(snowman, snowman, snowmanxx)) {
                  snowmanx.add(snowmanxx);
               }
            }

            if (snowman.k().c() && snowmanx.isEmpty()) {
               return snowman;
            } else {
               return snowmanx.contains(snowman) && !snowmanx.contains(snowman.f()) && !snowmanx.contains(snowman.e()) ? snowman : 0;
            }
         }
      }
   }

   private boolean d(adq var1, cj var2, cq var3) {
      cj snowman = snowman.a(snowman);
      alz snowmanx = snowman.p(snowman);
      afh snowmanxx = snowmanx.c();
      boolean snowmanxxx = snowmanxx.v();
      boolean snowmanxxxx = snowman.p(snowman.a()).c().v();
      if (!snowmanxxxx && snowmanxxx && e(snowman, snowman.a())) {
         return true;
      } else if (a(snowmanx, snowman)) {
         return true;
      } else {
         return snowmanxx == afi.bc && snowmanx.b(agd.O) == snowman ? true : !snowmanxxx && e(snowman, snowman.b());
      }
   }

   protected static boolean e(adq var0, cj var1) {
      return d(snowman.p(snowman));
   }

   protected static boolean d(alz var0) {
      return a(snowman, null);
   }

   protected static boolean a(alz var0, cq var1) {
      afh snowman = snowman.c();
      if (snowman == afi.af) {
         return true;
      } else if (afi.bb.e(snowman)) {
         cq snowmanx = snowman.b(ajf.O);
         return snowmanx == snowman || snowmanx.d() == snowman;
      } else {
         return snowman.i() && snowman != null;
      }
   }

   @Override
   public boolean i() {
      return this.Q;
   }

   private int b(int var1) {
      float snowman = snowman / 15.0F;
      float snowmanx = snowman * 0.6F + 0.4F;
      if (snowman == 0) {
         snowmanx = 0.3F;
      }

      float snowmanxx = snowman * snowman * 0.7F - 0.5F;
      float snowmanxxx = snowman * snowman * 0.6F - 0.7F;
      if (snowmanxx < 0.0F) {
         snowmanxx = 0.0F;
      }

      if (snowmanxxx < 0.0F) {
         snowmanxxx = 0.0F;
      }

      int snowmanxxxx = ns.a((int)(snowmanx * 255.0F), 0, 255);
      int snowmanxxxxx = ns.a((int)(snowmanxx * 255.0F), 0, 255);
      int snowmanxxxxxx = ns.a((int)(snowmanxxx * 255.0F), 0, 255);
      return 0xFF000000 | snowmanxxxx << 16 | snowmanxxxxx << 8 | snowmanxxxxxx;
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      int snowman = snowman.b(P);
      if (snowman != 0) {
         double snowmanx = snowman.n() + 0.5 + (snowman.nextFloat() - 0.5) * 0.2;
         double snowmanxx = snowman.o() + 0.0625F;
         double snowmanxxx = snowman.p() + 0.5 + (snowman.nextFloat() - 0.5) * 0.2;
         float snowmanxxxx = snowman / 15.0F;
         float snowmanxxxxx = snowmanxxxx * 0.6F + 0.4F;
         float snowmanxxxxxx = Math.max(0.0F, snowmanxxxx * snowmanxxxx * 0.7F - 0.5F);
         float snowmanxxxxxxx = Math.max(0.0F, snowmanxxxx * snowmanxxxx * 0.6F - 0.7F);
         snowman.a(cy.E, snowmanx, snowmanxx, snowmanxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
      }
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.aC;
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(P, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(P);
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O, P);
   }

   static enum a implements nw {
      a("up"),
      b("side"),
      c("none");

      private final String d;

      private a(String var3) {
         this.d = snowman;
      }

      @Override
      public String toString() {
         return this.l();
      }

      @Override
      public String l() {
         return this.d;
      }
   }
}
