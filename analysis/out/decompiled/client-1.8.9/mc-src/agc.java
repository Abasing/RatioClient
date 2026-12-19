import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;

public class agc extends afe {
   public static final amm<afe.b> b = amm.a("shape", afe.b.class, new Predicate<afe.b>() {
      public boolean a(afe.b var1) {
         return ☃ != afe.b.j && ☃ != afe.b.i && ☃ != afe.b.g && ☃ != afe.b.h;
      }
   });
   public static final amk N = amk.a("powered");

   public agc() {
      super(true);
      this.j(this.M.b().a(N, false).a(b, afe.b.a));
      this.a(true);
   }

   @Override
   public int a(adm var1) {
      return 20;
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!☃.D) {
         if (!☃.b(N)) {
            this.e(☃, ☃, ☃);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D && ☃.b(N)) {
         this.e(☃, ☃, ☃);
      }
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return ☃.b(N) ? 15 : 0;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      if (!☃.b(N)) {
         return 0;
      } else {
         return ☃ == cq.b ? 15 : 0;
      }
   }

   private void e(adm var1, cj var2, alz var3) {
      boolean ☃ = ☃.b(N);
      boolean ☃x = false;
      List<va> ☃xx = this.a(☃, ☃, va.class);
      if (!☃xx.isEmpty()) {
         ☃x = true;
      }

      if (☃x && !☃) {
         ☃.a(☃, ☃.a(N, true), 3);
         ☃.c(☃, this);
         ☃.c(☃.b(), this);
         ☃.b(☃, ☃);
      }

      if (!☃x && ☃) {
         ☃.a(☃, ☃.a(N, false), 3);
         ☃.c(☃, this);
         ☃.c(☃.b(), this);
         ☃.b(☃, ☃);
      }

      if (☃x) {
         ☃.a(☃, this, this.a(☃));
      }

      ☃.e(☃, this);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(☃, ☃, ☃);
      this.e(☃, ☃, ☃);
   }

   @Override
   public amo<afe.b> n() {
      return b;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      if (☃.p(☃).b(N)) {
         List<vc> ☃ = this.a(☃, ☃, vc.class);
         if (!☃.isEmpty()) {
            return ☃.get(0).j().j();
         }

         List<va> ☃x = this.a(☃, ☃, va.class, po.c);
         if (!☃x.isEmpty()) {
            return xi.b((og)☃x.get(0));
         }
      }

      return 0;
   }

   protected <T extends va> List<T> a(adm var1, cj var2, Class<T> var3, Predicate<pk>... var4) {
      aug ☃ = this.a(☃);
      return ☃.length != 1 ? ☃.a(☃, ☃) : ☃.a(☃, ☃, ☃[0]);
   }

   private aug a(cj var1) {
      float ☃ = 0.2F;
      return new aug(☃.n() + 0.2F, ☃.o(), ☃.p() + 0.2F, ☃.n() + 1 - 0.2F, ☃.o() + 1 - 0.2F, ☃.p() + 1 - 0.2F);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, afe.b.a(☃ & 7)).a(N, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(b).a();
      if (☃.b(N)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, b, N);
   }
}
