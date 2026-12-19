import java.util.Random;

public class ajp extends afh {
   public static final amn a = amn.a("layers", 1, 8);

   protected ajp() {
      super(arm.y);
      this.j(this.M.b().a(a, 1));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
      this.a(true);
      this.a(yz.c);
      this.j();
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return snowman.p(snowman).b(a) < 5;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      int snowman = snowman.b(a) - 1;
      float snowmanx = 0.125F;
      return new aug(snowman.n() + this.B, snowman.o() + this.C, snowman.p() + this.D, snowman.n() + this.E, snowman.o() + snowman * snowmanx, snowman.p() + this.G);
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
   public void j() {
      this.b(0);
   }

   @Override
   public void a(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      this.b(snowman.b(a));
   }

   protected void b(int var1) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, snowman / 8.0F, 1.0F);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      alz snowman = snowman.p(snowman.b());
      afh snowmanx = snowman.c();
      if (snowmanx != afi.aI && snowmanx != afi.cB) {
         if (snowmanx.t() == arm.j) {
            return true;
         } else {
            return snowmanx == this && snowman.b(a) >= 7 ? true : snowmanx.c() && snowmanx.J.c();
         }
      } else {
         return false;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(snowman, snowman, snowman);
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (!this.d(snowman, snowman)) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      a(snowman, snowman, new zx(zy.aD, snowman.b(a) + 1, 0));
      snowman.g(snowman);
      snowman.b(na.ab[afh.a(this)]);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.aD;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.b(ads.b, snowman) > 11) {
         this.b(snowman, snowman, snowman.p(snowman), 0);
         snowman.g(snowman);
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return snowman == cq.b ? true : super.a(snowman, snowman, snowman);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (snowman & 7) + 1);
   }

   @Override
   public boolean a(adm var1, cj var2) {
      return snowman.p(snowman).b(a) == 1;
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a) - 1;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
