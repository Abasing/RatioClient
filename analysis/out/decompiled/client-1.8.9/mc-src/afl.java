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
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.j();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof akx) {
            ☃.a((og)((akx)☃));
            ☃.b(na.M);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      if (☃.s()) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof akx) {
            ((akx)☃).a(☃.q());
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      double ☃ = ☃.n() + 0.4F + ☃.nextFloat() * 0.2F;
      double ☃x = ☃.o() + 0.7F + ☃.nextFloat() * 0.3F;
      double ☃xx = ☃.p() + 0.4F + ☃.nextFloat() * 0.2F;
      ☃.a(cy.l, ☃, ☃x, ☃xx, 0.0, 0.0, 0.0);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof akx) {
         oi.a(☃, ☃, (akx)☃);
      }

      super.b(☃, ☃, ☃);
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
      return xi.a(☃.s(☃));
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      alz ☃ = this.Q();

      for (int ☃x = 0; ☃x < 3; ☃x++) {
         ☃ = ☃.a(a[☃x], (☃ & 1 << ☃x) > 0);
      }

      return ☃;
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;

      for (int ☃x = 0; ☃x < 3; ☃x++) {
         if (☃.b(a[☃x])) {
            ☃ |= 1 << ☃x;
         }
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a[0], a[1], a[2]);
   }
}
