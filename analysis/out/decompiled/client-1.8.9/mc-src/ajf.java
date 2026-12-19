import java.util.Random;

public class ajf extends agd {
   public static final amk a = amk.a("locked");
   public static final amn b = amn.a("delay", 1, 4);

   protected ajf(boolean var1) {
      super(☃);
      this.j(this.M.b().a(O, cq.c).a(b, 1).a(a, false));
   }

   @Override
   public String f() {
      return di.a("item.diode.name");
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return ☃.a(a, this.b(☃, ☃, ☃));
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (!☃.bA.e) {
         return false;
      } else {
         ☃.a(☃, ☃.a(b), 3);
         return true;
      }
   }

   @Override
   protected int d(alz var1) {
      return ☃.b(b) * 2;
   }

   @Override
   protected alz e(alz var1) {
      Integer ☃ = ☃.b(b);
      Boolean ☃x = ☃.b(a);
      cq ☃xx = ☃.b(O);
      return afi.bc.Q().a(O, ☃xx).a(b, ☃).a(a, ☃x);
   }

   @Override
   protected alz k(alz var1) {
      Integer ☃ = ☃.b(b);
      Boolean ☃x = ☃.b(a);
      cq ☃xx = ☃.b(O);
      return afi.bb.Q().a(O, ☃xx).a(b, ☃).a(a, ☃x);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bb;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.bb;
   }

   @Override
   public boolean b(adq var1, cj var2, alz var3) {
      return this.c(☃, ☃, ☃) > 0;
   }

   @Override
   protected boolean c(afh var1) {
      return d(☃);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (this.N) {
         cq ☃ = ☃.b(O);
         double ☃x = ☃.n() + 0.5F + (☃.nextFloat() - 0.5F) * 0.2;
         double ☃xx = ☃.o() + 0.4F + (☃.nextFloat() - 0.5F) * 0.2;
         double ☃xxx = ☃.p() + 0.5F + (☃.nextFloat() - 0.5F) * 0.2;
         float ☃xxxx = -5.0F;
         if (☃.nextBoolean()) {
            ☃xxxx = ☃.b(b) * 2 - 1;
         }

         ☃xxxx /= 16.0F;
         double ☃xxxxx = ☃xxxx * ☃.g();
         double ☃xxxxxx = ☃xxxx * ☃.i();
         ☃.a(cy.E, ☃x + ☃xxxxx, ☃xx, ☃xxx + ☃xxxxxx, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(☃, ☃, ☃);
      this.h(☃, ☃, ☃);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(☃)).a(a, false).a(b, 1 + (☃ >> 2));
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(O).b();
      return ☃ | ☃.b(b) - 1 << 2;
   }

   @Override
   protected ama e() {
      return new ama(this, O, b, a);
   }
}
