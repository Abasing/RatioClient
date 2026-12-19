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
      return this.Q().a(a, ☃.aP().d());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      ☃.a(☃, ☃.a(a, ☃.aP().d()), 2);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      yd ☃ = ☃.co();
      akw ☃x = ☃.s(☃);
      if (☃ == null || !(☃x instanceof alf)) {
         return true;
      } else if (☃.p(☃.a()).c().v()) {
         return true;
      } else if (☃.D) {
         return true;
      } else {
         ☃.a((alf)☃x);
         ☃.a(☃);
         ☃.b(na.V);
         return true;
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alf();
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      for (int ☃ = 0; ☃ < 3; ☃++) {
         int ☃x = ☃.nextInt(2) * 2 - 1;
         int ☃xx = ☃.nextInt(2) * 2 - 1;
         double ☃xxx = ☃.n() + 0.5 + 0.25 * ☃x;
         double ☃xxxx = ☃.o() + ☃.nextFloat();
         double ☃xxxxx = ☃.p() + 0.5 + 0.25 * ☃xx;
         double ☃xxxxxx = ☃.nextFloat() * ☃x;
         double ☃xxxxxxx = (☃.nextFloat() - 0.5) * 0.125;
         double ☃xxxxxxxx = ☃.nextFloat() * ☃xx;
         ☃.a(cy.y, ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx);
      }
   }

   @Override
   public alz a(int var1) {
      cq ☃ = cq.a(☃);
      if (☃.k() == cq.a.b) {
         ☃ = cq.c;
      }

      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
