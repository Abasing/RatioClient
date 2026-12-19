import java.util.List;
import java.util.Random;

public abstract class afn extends afh {
   public static final aml a = aml.a("facing");
   public static final amk b = amk.a("powered");
   private final boolean N;

   protected afn(boolean var1) {
      super(arm.q);
      this.j(this.M.b().a(a, cq.c).a(b, false));
      this.a(true);
      this.a(yz.d);
      this.N = ☃;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public int a(adm var1) {
      return this.N ? 30 : 20;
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
   public boolean b(adm var1, cj var2, cq var3) {
      return a(☃, ☃, ☃.d());
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq ☃ : cq.values()) {
         if (a(☃, ☃, ☃)) {
            return true;
         }
      }

      return false;
   }

   protected static boolean a(adm var0, cj var1, cq var2) {
      cj ☃ = ☃.a(☃);
      return ☃ == cq.a ? adm.a(☃, ☃) : ☃.p(☃).c().v();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return a(☃, ☃, ☃.d()) ? this.Q().a(a, ☃).a(b, false) : this.Q().a(a, cq.a).a(b, false);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (this.e(☃, ☃, ☃) && !a(☃, ☃, ☃.b(a).d())) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (this.d(☃, ☃)) {
         return true;
      } else {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
         return false;
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      this.d(☃.p(☃));
   }

   private void d(alz var1) {
      cq ☃ = ☃.b(a);
      boolean ☃x = ☃.b(b);
      float ☃xx = 0.25F;
      float ☃xxx = 0.375F;
      float ☃xxxx = (☃x ? 1 : 2) / 16.0F;
      float ☃xxxxx = 0.125F;
      float ☃xxxxxx = 0.1875F;
      switch (☃) {
         case f:
            this.a(0.0F, 0.375F, 0.3125F, ☃xxxx, 0.625F, 0.6875F);
            break;
         case e:
            this.a(1.0F - ☃xxxx, 0.375F, 0.3125F, 1.0F, 0.625F, 0.6875F);
            break;
         case d:
            this.a(0.3125F, 0.375F, 0.0F, 0.6875F, 0.625F, ☃xxxx);
            break;
         case c:
            this.a(0.3125F, 0.375F, 1.0F - ☃xxxx, 0.6875F, 0.625F, 1.0F);
            break;
         case b:
            this.a(0.3125F, 0.0F, 0.375F, 0.6875F, 0.0F + ☃xxxx, 0.625F);
            break;
         case a:
            this.a(0.3125F, 1.0F - ☃xxxx, 0.375F, 0.6875F, 1.0F, 0.625F);
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.b(b)) {
         return true;
      } else {
         ☃.a(☃, ☃.a(b, true), 3);
         ☃.b(☃, ☃);
         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "random.click", 0.3F, 0.6F);
         this.c(☃, ☃, ☃.b(a));
         ☃.a(☃, this, this.a(☃));
         return true;
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (☃.b(b)) {
         this.c(☃, ☃, ☃.b(a));
      }

      super.b(☃, ☃, ☃);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return ☃.b(b) ? 15 : 0;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      if (!☃.b(b)) {
         return 0;
      } else {
         return ☃.b(a) == ☃ ? 15 : 0;
      }
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         if (☃.b(b)) {
            if (this.N) {
               this.f(☃, ☃, ☃);
            } else {
               ☃.a(☃, ☃.a(b, false));
               this.c(☃, ☃, ☃.b(a));
               ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "random.click", 0.3F, 0.5F);
               ☃.b(☃, ☃);
            }
         }
      }
   }

   @Override
   public void j() {
      float ☃ = 0.1875F;
      float ☃x = 0.125F;
      float ☃xx = 0.125F;
      this.a(0.5F - ☃, 0.5F - ☃x, 0.5F - ☃xx, 0.5F + ☃, 0.5F + ☃x, 0.5F + ☃xx);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!☃.D) {
         if (this.N) {
            if (!☃.b(b)) {
               this.f(☃, ☃, ☃);
            }
         }
      }
   }

   private void f(adm var1, cj var2, alz var3) {
      this.d(☃);
      List<? extends pk> ☃ = ☃.a(wq.class, new aug(☃.n() + this.B, ☃.o() + this.C, ☃.p() + this.D, ☃.n() + this.E, ☃.o() + this.F, ☃.p() + this.G));
      boolean ☃x = !☃.isEmpty();
      boolean ☃xx = ☃.b(b);
      if (☃x && !☃xx) {
         ☃.a(☃, ☃.a(b, true));
         this.c(☃, ☃, ☃.b(a));
         ☃.b(☃, ☃);
         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "random.click", 0.3F, 0.6F);
      }

      if (!☃x && ☃xx) {
         ☃.a(☃, ☃.a(b, false));
         this.c(☃, ☃, ☃.b(a));
         ☃.b(☃, ☃);
         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "random.click", 0.3F, 0.5F);
      }

      if (☃x) {
         ☃.a(☃, this, this.a(☃));
      }
   }

   private void c(adm var1, cj var2, cq var3) {
      ☃.c(☃, this);
      ☃.c(☃.a(☃.d()), this);
   }

   @Override
   public alz a(int var1) {
      cq ☃;
      switch (☃ & 7) {
         case 0:
            ☃ = cq.a;
            break;
         case 1:
            ☃ = cq.f;
            break;
         case 2:
            ☃ = cq.e;
            break;
         case 3:
            ☃ = cq.d;
            break;
         case 4:
            ☃ = cq.c;
            break;
         case 5:
         default:
            ☃ = cq.b;
      }

      return this.Q().a(a, ☃).a(b, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃;
      switch ((cq)☃.b(a)) {
         case f:
            ☃ = 1;
            break;
         case e:
            ☃ = 2;
            break;
         case d:
            ☃ = 3;
            break;
         case c:
            ☃ = 4;
            break;
         case b:
         default:
            ☃ = 5;
            break;
         case a:
            ☃ = 0;
      }

      if (☃.b(b)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
