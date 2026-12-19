import java.util.Random;

public abstract class afd extends afh {
   protected afd(arm var1) {
      this(☃, ☃.r());
   }

   protected afd(arm var1, arn var2) {
      super(☃, ☃);
      this.a(yz.d);
      this.a(true);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.d(☃.p(☃));
   }

   protected void d(alz var1) {
      boolean ☃ = this.e(☃) > 0;
      float ☃x = 0.0625F;
      if (☃) {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.03125F, 0.9375F);
      } else {
         this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.0625F, 0.9375F);
      }
   }

   @Override
   public int a(adm var1) {
      return 20;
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
   public boolean b(adq var1, cj var2) {
      return true;
   }

   @Override
   public boolean g() {
      return true;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return this.m(☃, ☃.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.m(☃, ☃.b())) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }
   }

   private boolean m(adm var1, cj var2) {
      return adm.a(☃, ☃) || ☃.p(☃).c() instanceof agt;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         int ☃ = this.e(☃);
         if (☃ > 0) {
            this.a(☃, ☃, ☃, ☃);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!☃.D) {
         int ☃ = this.e(☃);
         if (☃ == 0) {
            this.a(☃, ☃, ☃, ☃);
         }
      }
   }

   protected void a(adm var1, cj var2, alz var3, int var4) {
      int ☃ = this.f(☃, ☃);
      boolean ☃x = ☃ > 0;
      boolean ☃xx = ☃ > 0;
      if (☃ != ☃) {
         ☃ = this.a(☃, ☃);
         ☃.a(☃, ☃, 2);
         this.e(☃, ☃);
         ☃.b(☃, ☃);
      }

      if (!☃xx && ☃x) {
         ☃.a(☃.n() + 0.5, ☃.o() + 0.1, ☃.p() + 0.5, "random.click", 0.3F, 0.5F);
      } else if (☃xx && !☃x) {
         ☃.a(☃.n() + 0.5, ☃.o() + 0.1, ☃.p() + 0.5, "random.click", 0.3F, 0.6F);
      }

      if (☃xx) {
         ☃.a(☃, this, this.a(☃));
      }
   }

   protected aug a(cj var1) {
      float ☃ = 0.125F;
      return new aug(☃.n() + 0.125F, ☃.o(), ☃.p() + 0.125F, ☃.n() + 1 - 0.125F, ☃.o() + 0.25, ☃.p() + 1 - 0.125F);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (this.e(☃) > 0) {
         this.e(☃, ☃);
      }

      super.b(☃, ☃, ☃);
   }

   protected void e(adm var1, cj var2) {
      ☃.c(☃, this);
      ☃.c(☃.b(), this);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return this.e(☃);
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return ☃ == cq.b ? this.e(☃) : 0;
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public void j() {
      float ☃ = 0.5F;
      float ☃x = 0.125F;
      float ☃xx = 0.5F;
      this.a(0.0F, 0.375F, 0.0F, 1.0F, 0.625F, 1.0F);
   }

   @Override
   public int k() {
      return 1;
   }

   protected abstract int f(adm var1, cj var2);

   protected abstract int e(alz var1);

   protected abstract alz a(alz var1, int var2);
}
