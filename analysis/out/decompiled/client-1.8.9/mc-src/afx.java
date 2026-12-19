import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;

public class afx extends agd implements agq {
   public static final amk a = amk.a("powered");
   public static final amm<afx.a> b = amm.a("mode", afx.a.class);

   public afx(boolean var1) {
      super(☃);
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
      Boolean ☃ = ☃.b(a);
      afx.a ☃x = ☃.b(b);
      cq ☃xx = ☃.b(O);
      return afi.ck.Q().a(O, ☃xx).a(a, ☃).a(b, ☃x);
   }

   @Override
   protected alz k(alz var1) {
      Boolean ☃ = ☃.b(a);
      afx.a ☃x = ☃.b(b);
      cq ☃xx = ☃.b(O);
      return afi.cj.Q().a(O, ☃xx).a(a, ☃).a(b, ☃x);
   }

   @Override
   protected boolean l(alz var1) {
      return this.N || ☃.b(a);
   }

   @Override
   protected int a(adq var1, cj var2, alz var3) {
      akw ☃ = ☃.s(☃);
      return ☃ instanceof ala ? ((ala)☃).b() : 0;
   }

   private int j(adm var1, cj var2, alz var3) {
      return ☃.b(b) == afx.a.b ? Math.max(this.f(☃, ☃, ☃) - this.c(☃, ☃, ☃), 0) : this.f(☃, ☃, ☃);
   }

   @Override
   protected boolean e(adm var1, cj var2, alz var3) {
      int ☃ = this.f(☃, ☃, ☃);
      if (☃ >= 15) {
         return true;
      } else if (☃ == 0) {
         return false;
      } else {
         int ☃x = this.c(☃, ☃, ☃);
         return ☃x == 0 ? true : ☃ >= ☃x;
      }
   }

   @Override
   protected int f(adm var1, cj var2, alz var3) {
      int ☃ = super.f(☃, ☃, ☃);
      cq ☃x = ☃.b(O);
      cj ☃xx = ☃.a(☃x);
      afh ☃xxx = ☃.p(☃xx).c();
      if (☃xxx.O()) {
         ☃ = ☃xxx.l(☃, ☃xx);
      } else if (☃ < 15 && ☃xxx.v()) {
         ☃xx = ☃xx.a(☃x);
         ☃xxx = ☃.p(☃xx).c();
         if (☃xxx.O()) {
            ☃ = ☃xxx.l(☃, ☃xx);
         } else if (☃xxx.t() == arm.a) {
            uo ☃xxxx = this.a(☃, ☃x, ☃xx);
            if (☃xxxx != null) {
               ☃ = ☃xxxx.q();
            }
         }
      }

      return ☃;
   }

   private uo a(adm var1, final cq var2, cj var3) {
      List<uo> ☃ = ☃.a(uo.class, new aug(☃.n(), ☃.o(), ☃.p(), ☃.n() + 1, ☃.o() + 1, ☃.p() + 1), new Predicate<pk>() {
         public boolean a(pk var1) {
            return ☃ != null && ☃.aP() == ☃;
         }
      });
      return ☃.size() == 1 ? ☃.get(0) : null;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (!☃.bA.e) {
         return false;
      } else {
         ☃ = ☃.a(b);
         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "random.click", 0.3F, ☃.b(b) == afx.a.b ? 0.55F : 0.5F);
         ☃.a(☃, ☃, 2);
         this.k(☃, ☃, ☃);
         return true;
      }
   }

   @Override
   protected void g(adm var1, cj var2, alz var3) {
      if (!☃.a(☃, this)) {
         int ☃ = this.j(☃, ☃, ☃);
         akw ☃x = ☃.s(☃);
         int ☃xx = ☃x instanceof ala ? ((ala)☃x).b() : 0;
         if (☃ != ☃xx || this.l(☃) != this.e(☃, ☃, ☃)) {
            if (this.i(☃, ☃, ☃)) {
               ☃.a(☃, this, 2, -1);
            } else {
               ☃.a(☃, this, 2, 0);
            }
         }
      }
   }

   private void k(adm var1, cj var2, alz var3) {
      int ☃ = this.j(☃, ☃, ☃);
      akw ☃x = ☃.s(☃);
      int ☃xx = 0;
      if (☃x instanceof ala) {
         ala ☃xxx = (ala)☃x;
         ☃xx = ☃xxx.b();
         ☃xxx.a(☃);
      }

      if (☃xx != ☃ || ☃.b(b) == afx.a.a) {
         boolean ☃xxx = this.e(☃, ☃, ☃);
         boolean ☃xxxx = this.l(☃);
         if (☃xxxx && !☃xxx) {
            ☃.a(☃, ☃.a(a, false), 2);
         } else if (!☃xxxx && ☃xxx) {
            ☃.a(☃, ☃.a(a, true), 2);
         }

         this.h(☃, ☃, ☃);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (this.N) {
         ☃.a(☃, this.k(☃).a(a, true), 4);
      }

      this.k(☃, ☃, ☃);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(☃, ☃, ☃);
      ☃.a(☃, this.a(☃, 0));
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(☃, ☃, ☃);
      ☃.t(☃);
      this.h(☃, ☃, ☃);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, int var4, int var5) {
      super.a(☃, ☃, ☃, ☃, ☃);
      akw ☃ = ☃.s(☃);
      return ☃ == null ? false : ☃.c(☃, ☃);
   }

   @Override
   public akw a(adm var1, int var2) {
      return new ala();
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(☃)).a(a, (☃ & 8) > 0).a(b, (☃ & 4) > 0 ? afx.a.b : afx.a.a);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(O).b();
      if (☃.b(a)) {
         ☃ |= 8;
      }

      if (☃.b(b) == afx.a.b) {
         ☃ |= 4;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, O, b, a);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(O, ☃.aP().d()).a(a, false).a(b, afx.a.a);
   }

   public static enum a implements nw {
      a("compare"),
      b("subtract");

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
