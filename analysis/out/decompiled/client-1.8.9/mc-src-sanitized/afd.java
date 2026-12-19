import java.util.Random;

public abstract class afd extends afh {
   protected afd(arm var1) {
      this(snowman, snowman.r());
   }

   protected afd(arm var1, arn var2) {
      super(snowman, snowman);
      this.a(yz.d);
      this.a(true);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.d(snowman.p(snowman));
   }

   protected void d(alz var1) {
      boolean snowman = this.e(snowman) > 0;
      float snowmanx = 0.0625F;
      if (snowman) {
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
      return this.m(snowman, snowman.b());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.m(snowman, snowman.b())) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }
   }

   private boolean m(adm var1, cj var2) {
      return adm.a(snowman, snowman) || snowman.p(snowman).c() instanceof agt;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         int snowman = this.e(snowman);
         if (snowman > 0) {
            this.a(snowman, snowman, snowman, snowman);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!snowman.D) {
         int snowman = this.e(snowman);
         if (snowman == 0) {
            this.a(snowman, snowman, snowman, snowman);
         }
      }
   }

   protected void a(adm var1, cj var2, alz var3, int var4) {
      int snowman = this.f(snowman, snowman);
      boolean snowmanx = snowman > 0;
      boolean snowmanxx = snowman > 0;
      if (snowman != snowman) {
         snowman = this.a(snowman, snowman);
         snowman.a(snowman, snowman, 2);
         this.e(snowman, snowman);
         snowman.b(snowman, snowman);
      }

      if (!snowmanxx && snowmanx) {
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.1, snowman.p() + 0.5, "random.click", 0.3F, 0.5F);
      } else if (snowmanxx && !snowmanx) {
         snowman.a(snowman.n() + 0.5, snowman.o() + 0.1, snowman.p() + 0.5, "random.click", 0.3F, 0.6F);
      }

      if (snowmanxx) {
         snowman.a(snowman, this, this.a(snowman));
      }
   }

   protected aug a(cj var1) {
      float snowman = 0.125F;
      return new aug(snowman.n() + 0.125F, snowman.o(), snowman.p() + 0.125F, snowman.n() + 1 - 0.125F, snowman.o() + 0.25, snowman.p() + 1 - 0.125F);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (this.e(snowman) > 0) {
         this.e(snowman, snowman);
      }

      super.b(snowman, snowman, snowman);
   }

   protected void e(adm var1, cj var2) {
      snowman.c(snowman, this);
      snowman.c(snowman.b(), this);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return this.e(snowman);
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return snowman == cq.b ? this.e(snowman) : 0;
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public void j() {
      float snowman = 0.5F;
      float snowmanx = 0.125F;
      float snowmanxx = 0.5F;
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
