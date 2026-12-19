import java.util.Random;

public class afu extends age implements afj {
   public static final amn a = amn.a("age", 0, 2);

   public afu() {
      super(arm.k);
      this.j(this.M.b().a(O, cq.c).a(a, 0));
      this.a(true);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!this.e(☃, ☃, ☃)) {
         this.f(☃, ☃, ☃);
      } else if (☃.s.nextInt(5) == 0) {
         int ☃ = ☃.b(a);
         if (☃ < 2) {
            ☃.a(☃, ☃.a(a, ☃ + 1), 2);
         }
      }
   }

   public boolean e(adm var1, cj var2, alz var3) {
      ☃ = ☃.a(☃.b(O));
      alz ☃ = ☃.p(☃);
      return ☃.c() == afi.r && ☃.b(aio.a) == aio.a.d;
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
   public aug a(adm var1, cj var2, alz var3) {
      this.a(☃, ☃);
      return super.a(☃, ☃, ☃);
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(☃, ☃);
      return super.b(☃, ☃);
   }

   @Override
   public void a(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      cq ☃x = ☃.b(O);
      int ☃xx = ☃.b(a);
      int ☃xxx = 4 + ☃xx * 2;
      int ☃xxxx = 5 + ☃xx * 2;
      float ☃xxxxx = ☃xxx / 2.0F;
      switch (☃x) {
         case d:
            this.a((8.0F - ☃xxxxx) / 16.0F, (12.0F - ☃xxxx) / 16.0F, (15.0F - ☃xxx) / 16.0F, (8.0F + ☃xxxxx) / 16.0F, 0.75F, 0.9375F);
            break;
         case c:
            this.a((8.0F - ☃xxxxx) / 16.0F, (12.0F - ☃xxxx) / 16.0F, 0.0625F, (8.0F + ☃xxxxx) / 16.0F, 0.75F, (1.0F + ☃xxx) / 16.0F);
            break;
         case e:
            this.a(0.0625F, (12.0F - ☃xxxx) / 16.0F, (8.0F - ☃xxxxx) / 16.0F, (1.0F + ☃xxx) / 16.0F, 0.75F, (8.0F + ☃xxxxx) / 16.0F);
            break;
         case f:
            this.a((15.0F - ☃xxx) / 16.0F, (12.0F - ☃xxxx) / 16.0F, (8.0F - ☃xxxxx) / 16.0F, 0.9375F, 0.75F, (8.0F + ☃xxxxx) / 16.0F);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      cq ☃ = cq.a((double)☃.y);
      ☃.a(☃, ☃.a(O, ☃), 2);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      if (!☃.k().c()) {
         ☃ = cq.c;
      }

      return this.Q().a(O, ☃.d()).a(a, 0);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(☃, ☃, ☃)) {
         this.f(☃, ☃, ☃);
      }
   }

   private void f(adm var1, cj var2, alz var3) {
      ☃.a(☃, afi.a.Q(), 3);
      this.b(☃, ☃, ☃, 0);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      int ☃ = ☃.b(a);
      int ☃x = 1;
      if (☃ >= 2) {
         ☃x = 3;
      }

      for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
         a(☃, ☃, new zx(zy.aW, 1, zd.m.b()));
      }
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.aW;
   }

   @Override
   public int j(adm var1, cj var2) {
      return zd.m.b();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, boolean var4) {
      return ☃.b(a) < 2;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      ☃.a(☃, ☃.a(a, ☃.b(a) + 1), 2);
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(☃)).a(a, (☃ & 15) >> 2);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(O).b();
      return ☃ | ☃.b(a) << 2;
   }

   @Override
   protected ama e() {
      return new ama(this, O, a);
   }
}
