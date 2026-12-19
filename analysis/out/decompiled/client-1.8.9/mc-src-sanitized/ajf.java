import java.util.Random;

public class ajf extends agd {
   public static final amk a = amk.a("locked");
   public static final amn b = amn.a("delay", 1, 4);

   protected ajf(boolean var1) {
      super(snowman);
      this.j(this.M.b().a(O, cq.c).a(b, 1).a(a, false));
   }

   @Override
   public String f() {
      return di.a("item.diode.name");
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return snowman.a(a, this.b(snowman, snowman, snowman));
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (!snowman.bA.e) {
         return false;
      } else {
         snowman.a(snowman, snowman.a(b), 3);
         return true;
      }
   }

   @Override
   protected int d(alz var1) {
      return snowman.b(b) * 2;
   }

   @Override
   protected alz e(alz var1) {
      Integer snowman = snowman.b(b);
      Boolean snowmanx = snowman.b(a);
      cq snowmanxx = snowman.b(O);
      return afi.bc.Q().a(O, snowmanxx).a(b, snowman).a(a, snowmanx);
   }

   @Override
   protected alz k(alz var1) {
      Integer snowman = snowman.b(b);
      Boolean snowmanx = snowman.b(a);
      cq snowmanxx = snowman.b(O);
      return afi.bb.Q().a(O, snowmanxx).a(b, snowman).a(a, snowmanx);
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
      return this.c(snowman, snowman, snowman) > 0;
   }

   @Override
   protected boolean c(afh var1) {
      return d(snowman);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (this.N) {
         cq snowman = snowman.b(O);
         double snowmanx = snowman.n() + 0.5F + (snowman.nextFloat() - 0.5F) * 0.2;
         double snowmanxx = snowman.o() + 0.4F + (snowman.nextFloat() - 0.5F) * 0.2;
         double snowmanxxx = snowman.p() + 0.5F + (snowman.nextFloat() - 0.5F) * 0.2;
         float snowmanxxxx = -5.0F;
         if (snowman.nextBoolean()) {
            snowmanxxxx = snowman.b(b) * 2 - 1;
         }

         snowmanxxxx /= 16.0F;
         double snowmanxxxxx = snowmanxxxx * snowman.g();
         double snowmanxxxxxx = snowmanxxxx * snowman.i();
         snowman.a(cy.E, snowmanx + snowmanxxxxx, snowmanxx, snowmanxxx + snowmanxxxxxx, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(snowman, snowman, snowman);
      this.h(snowman, snowman, snowman);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(snowman)).a(a, false).a(b, 1 + (snowman >> 2));
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(O).b();
      return snowman | snowman.b(b) - 1 << 2;
   }

   @Override
   protected ama e() {
      return new ama(this, O, b, a);
   }
}
