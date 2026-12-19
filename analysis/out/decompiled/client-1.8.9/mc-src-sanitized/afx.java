import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;

public class afx extends agd implements agq {
   public static final amk a = amk.a("powered");
   public static final amm<afx.a> b = amm.a("mode", afx.a.class);

   public afx(boolean var1) {
      super(snowman);
      this.j(this.M.b().a(O, cq.c).a(a, false).a(b, afx.a.a));
      this.A = true;
   }

   @Override
   public String f() {
      return di.a("item.comparator.name");
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.ce;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.ce;
   }

   @Override
   protected int d(alz var1) {
      return 2;
   }

   @Override
   protected alz e(alz var1) {
      Boolean snowman = snowman.b(a);
      afx.a snowmanx = snowman.b(b);
      cq snowmanxx = snowman.b(O);
      return afi.ck.Q().a(O, snowmanxx).a(a, snowman).a(b, snowmanx);
   }

   @Override
   protected alz k(alz var1) {
      Boolean snowman = snowman.b(a);
      afx.a snowmanx = snowman.b(b);
      cq snowmanxx = snowman.b(O);
      return afi.cj.Q().a(O, snowmanxx).a(a, snowman).a(b, snowmanx);
   }

   @Override
   protected boolean l(alz var1) {
      return this.N || snowman.b(a);
   }

   @Override
   protected int a(adq var1, cj var2, alz var3) {
      akw snowman = snowman.s(snowman);
      return snowman instanceof ala ? ((ala)snowman).b() : 0;
   }

   private int j(adm var1, cj var2, alz var3) {
      return snowman.b(b) == afx.a.b ? Math.max(this.f(snowman, snowman, snowman) - this.c(snowman, snowman, snowman), 0) : this.f(snowman, snowman, snowman);
   }

   @Override
   protected boolean e(adm var1, cj var2, alz var3) {
      int snowman = this.f(snowman, snowman, snowman);
      if (snowman >= 15) {
         return true;
      } else if (snowman == 0) {
         return false;
      } else {
         int snowmanx = this.c(snowman, snowman, snowman);
         return snowmanx == 0 ? true : snowman >= snowmanx;
      }
   }

   @Override
   protected int f(adm var1, cj var2, alz var3) {
      int snowman = super.f(snowman, snowman, snowman);
      cq snowmanx = snowman.b(O);
      cj snowmanxx = snowman.a(snowmanx);
      afh snowmanxxx = snowman.p(snowmanxx).c();
      if (snowmanxxx.O()) {
         snowman = snowmanxxx.l(snowman, snowmanxx);
      } else if (snowman < 15 && snowmanxxx.v()) {
         snowmanxx = snowmanxx.a(snowmanx);
         snowmanxxx = snowman.p(snowmanxx).c();
         if (snowmanxxx.O()) {
            snowman = snowmanxxx.l(snowman, snowmanxx);
         } else if (snowmanxxx.t() == arm.a) {
            uo snowmanxxxx = this.a(snowman, snowmanx, snowmanxx);
            if (snowmanxxxx != null) {
               snowman = snowmanxxxx.q();
            }
         }
      }

      return snowman;
   }

   private uo a(adm var1, final cq var2, cj var3) {
      List<uo> snowman = snowman.a(uo.class, new aug(snowman.n(), snowman.o(), snowman.p(), snowman.n() + 1, snowman.o() + 1, snowman.p() + 1), new Predicate<pk>() {
         public boolean a(pk var1) {
            return snowman != null && snowman.aP() == snowman;
         }
      });
      return snowman.size() == 1 ? snowman.get(0) : null;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (!snowman.bA.e) {
         return false;
      } else {
         snowman = snowman.a(b);
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "random.click", 0.3F, snowman.b(b) == afx.a.b ? 0.55F : 0.5F);
         snowman.a(snowman, snowman, 2);
         this.k(snowman, snowman, snowman);
         return true;
      }
   }

   @Override
   protected void g(adm var1, cj var2, alz var3) {
      if (!snowman.a(snowman, this)) {
         int snowman = this.j(snowman, snowman, snowman);
         akw snowmanx = snowman.s(snowman);
         int snowmanxx = snowmanx instanceof ala ? ((ala)snowmanx).b() : 0;
         if (snowman != snowmanxx || this.l(snowman) != this.e(snowman, snowman, snowman)) {
            if (this.i(snowman, snowman, snowman)) {
               snowman.a(snowman, this, 2, -1);
            } else {
               snowman.a(snowman, this, 2, 0);
            }
         }
      }
   }

   private void k(adm var1, cj var2, alz var3) {
      int snowman = this.j(snowman, snowman, snowman);
      akw snowmanx = snowman.s(snowman);
      int snowmanxx = 0;
      if (snowmanx instanceof ala) {
         ala snowmanxxx = (ala)snowmanx;
         snowmanxx = snowmanxxx.b();
         snowmanxxx.a(snowman);
      }

      if (snowmanxx != snowman || snowman.b(b) == afx.a.a) {
         boolean snowmanxxx = this.e(snowman, snowman, snowman);
         boolean snowmanxxxx = this.l(snowman);
         if (snowmanxxxx && !snowmanxxx) {
            snowman.a(snowman, snowman.a(a, false), 2);
         } else if (!snowmanxxxx && snowmanxxx) {
            snowman.a(snowman, snowman.a(a, true), 2);
         }

         this.h(snowman, snowman, snowman);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (this.N) {
         snowman.a(snowman, this.k(snowman).a(a, true), 4);
      }

      this.k(snowman, snowman, snowman);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(snowman, snowman, snowman);
      snowman.a(snowman, this.a(snowman, 0));
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(snowman, snowman, snowman);
      snowman.t(snowman);
      this.h(snowman, snowman, snowman);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, int var4, int var5) {
      super.a(snowman, snowman, snowman, snowman, snowman);
      akw snowman = snowman.s(snowman);
      return snowman == null ? false : snowman.c(snowman, snowman);
   }

   @Override
   public akw a(adm var1, int var2) {
      return new ala();
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(snowman)).a(a, (snowman & 8) > 0).a(b, (snowman & 4) > 0 ? afx.a.b : afx.a.a);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(O).b();
      if (snowman.b(a)) {
         snowman |= 8;
      }

      if (snowman.b(b) == afx.a.b) {
         snowman |= 4;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, O, b, a);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(O, snowman.aP().d()).a(a, false).a(b, afx.a.a);
   }

   public static enum a implements nw {
      a("compare"),
      b("subtract");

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
