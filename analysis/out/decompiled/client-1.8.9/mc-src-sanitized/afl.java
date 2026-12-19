import java.util.List;
import java.util.Random;

public class afl extends afc {
   public static final amk[] a = new amk[]{amk.a("has_bottle_0"), amk.a("has_bottle_1"), amk.a("has_bottle_2")};

   public afl() {
      super(arm.f);
      this.j(this.M.b().a(a[0], false).a(a[1], false).a(a[2], false));
   }

   @Override
   public String f() {
      return di.a("item.brewingStand.name");
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public akw a(adm var1, int var2) {
      return new akx();
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.a(0.4375F, 0.0F, 0.4375F, 0.5625F, 0.875F, 0.5625F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.j();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof akx) {
            snowman.a((og)((akx)snowman));
            snowman.b(na.M);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      if (snowman.s()) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof akx) {
            ((akx)snowman).a(snowman.q());
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      double snowman = snowman.n() + 0.4F + snowman.nextFloat() * 0.2F;
      double snowmanx = snowman.o() + 0.7F + snowman.nextFloat() * 0.3F;
      double snowmanxx = snowman.p() + 0.4F + snowman.nextFloat() * 0.2F;
      snowman.a(cy.l, snowman, snowmanx, snowmanxx, 0.0, 0.0, 0.0);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof akx) {
         oi.a(snowman, snowman, (akx)snowman);
      }

      super.b(snowman, snowman, snowman);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bF;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.bF;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return xi.a(snowman.s(snowman));
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q();

      for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
         snowman = snowman.a(a[snowmanx], (snowman & 1 << snowmanx) > 0);
      }

      return snowman;
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;

      for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
         if (snowman.b(a[snowmanx])) {
            snowman |= 1 << snowmanx;
         }
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a[0], a[1], a[2]);
   }
}
