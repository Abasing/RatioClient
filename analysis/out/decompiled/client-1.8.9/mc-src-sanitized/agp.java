import java.util.Random;

public class agp extends afc {
   public static final aml a = aml.a("facing", cq.c.a);

   protected agp() {
      super(arm.e);
      this.j(this.M.b().a(a, cq.c));
      this.a(yz.c);
      this.a(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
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
   public int b() {
      return 2;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.Z);
   }

   @Override
   public int a(Random var1) {
      return 8;
   }

   @Override
   protected boolean I() {
      return true;
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, snowman.aP().d());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      snowman.a(snowman, snowman.a(a, snowman.aP().d()), 2);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      yd snowman = snowman.co();
      akw snowmanx = snowman.s(snowman);
      if (snowman == null || !(snowmanx instanceof alf)) {
         return true;
      } else if (snowman.p(snowman.a()).c().v()) {
         return true;
      } else if (snowman.D) {
         return true;
      } else {
         snowman.a((alf)snowmanx);
         snowman.a(snowman);
         snowman.b(na.V);
         return true;
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alf();
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      for (int snowman = 0; snowman < 3; snowman++) {
         int snowmanx = snowman.nextInt(2) * 2 - 1;
         int snowmanxx = snowman.nextInt(2) * 2 - 1;
         double snowmanxxx = snowman.n() + 0.5 + 0.25 * snowmanx;
         double snowmanxxxx = snowman.o() + snowman.nextFloat();
         double snowmanxxxxx = snowman.p() + 0.5 + 0.25 * snowmanxx;
         double snowmanxxxxxx = snowman.nextFloat() * snowmanx;
         double snowmanxxxxxxx = (snowman.nextFloat() - 0.5) * 0.125;
         double snowmanxxxxxxxx = snowman.nextFloat() * snowmanxx;
         snowman.a(cy.y, snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx);
      }
   }

   @Override
   public alz a(int var1) {
      cq snowman = cq.a(snowman);
      if (snowman.k() == cq.a.b) {
         snowman = cq.c;
      }

      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
