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
      if (!this.e(snowman, snowman, snowman)) {
         this.f(snowman, snowman, snowman);
      } else if (snowman.s.nextInt(5) == 0) {
         int snowman = snowman.b(a);
         if (snowman < 2) {
            snowman.a(snowman, snowman.a(a, snowman + 1), 2);
         }
      }
   }

   public boolean e(adm var1, cj var2, alz var3) {
      snowman = snowman.a(snowman.b(O));
      alz snowman = snowman.p(snowman);
      return snowman.c() == afi.r && snowman.b(aio.a) == aio.a.d;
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
      this.a(snowman, snowman);
      return super.a(snowman, snowman, snowman);
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a(snowman, snowman);
      return super.b(snowman, snowman);
   }

   @Override
   public void a(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      cq snowmanx = snowman.b(O);
      int snowmanxx = snowman.b(a);
      int snowmanxxx = 4 + snowmanxx * 2;
      int snowmanxxxx = 5 + snowmanxx * 2;
      float snowmanxxxxx = snowmanxxx / 2.0F;
      switch (snowmanx) {
         case d:
            this.a((8.0F - snowmanxxxxx) / 16.0F, (12.0F - snowmanxxxx) / 16.0F, (15.0F - snowmanxxx) / 16.0F, (8.0F + snowmanxxxxx) / 16.0F, 0.75F, 0.9375F);
            break;
         case c:
            this.a((8.0F - snowmanxxxxx) / 16.0F, (12.0F - snowmanxxxx) / 16.0F, 0.0625F, (8.0F + snowmanxxxxx) / 16.0F, 0.75F, (1.0F + snowmanxxx) / 16.0F);
            break;
         case e:
            this.a(0.0625F, (12.0F - snowmanxxxx) / 16.0F, (8.0F - snowmanxxxxx) / 16.0F, (1.0F + snowmanxxx) / 16.0F, 0.75F, (8.0F + snowmanxxxxx) / 16.0F);
            break;
         case f:
            this.a((15.0F - snowmanxxx) / 16.0F, (12.0F - snowmanxxxx) / 16.0F, (8.0F - snowmanxxxxx) / 16.0F, 0.9375F, 0.75F, (8.0F + snowmanxxxxx) / 16.0F);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      cq snowman = cq.a((double)snowman.y);
      snowman.a(snowman, snowman.a(O, snowman), 2);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      if (!snowman.k().c()) {
         snowman = cq.c;
      }

      return this.Q().a(O, snowman.d()).a(a, 0);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(snowman, snowman, snowman)) {
         this.f(snowman, snowman, snowman);
      }
   }

   private void f(adm var1, cj var2, alz var3) {
      snowman.a(snowman, afi.a.Q(), 3);
      this.b(snowman, snowman, snowman, 0);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      int snowman = snowman.b(a);
      int snowmanx = 1;
      if (snowman >= 2) {
         snowmanx = 3;
      }

      for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
         a(snowman, snowman, new zx(zy.aW, 1, zd.m.b()));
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
      return snowman.b(a) < 2;
   }

   @Override
   public boolean a(adm var1, Random var2, cj var3, alz var4) {
      return true;
   }

   @Override
   public void b(adm var1, Random var2, cj var3, alz var4) {
      snowman.a(snowman, snowman.a(a, snowman.b(a) + 1), 2);
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(snowman)).a(a, (snowman & 15) >> 2);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(O).b();
      return snowman | snowman.b(a) << 2;
   }

   @Override
   protected ama e() {
      return new ama(this, O, a);
   }
}
