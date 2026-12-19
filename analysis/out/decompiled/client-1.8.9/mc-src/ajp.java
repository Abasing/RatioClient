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
      return ☃.p(☃).b(a) < 5;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      int ☃ = ☃.b(a) - 1;
      float ☃x = 0.125F;
      return new aug(☃.n() + this.B, ☃.o() + this.C, ☃.p() + this.D, ☃.n() + this.E, ☃.o() + ☃ * ☃x, ☃.p() + this.G);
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
      alz ☃ = ☃.p(☃);
      this.b(☃.b(a));
   }

   protected void b(int var1) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, ☃ / 8.0F, 1.0F);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      alz ☃ = ☃.p(☃.b());
      afh ☃x = ☃.c();
      if (☃x != afi.aI && ☃x != afi.cB) {
         if (☃x.t() == arm.j) {
            return true;
         } else {
            return ☃x == this && ☃.b(a) >= 7 ? true : ☃x.c() && ☃x.J.c();
         }
      } else {
         return false;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(☃, ☃, ☃);
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (!this.d(☃, ☃)) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      a(☃, ☃, new zx(zy.aD, ☃.b(a) + 1, 0));
      ☃.g(☃);
      ☃.b(na.ab[afh.a(this)]);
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
      if (☃.b(ads.b, ☃) > 11) {
         this.b(☃, ☃, ☃.p(☃), 0);
         ☃.g(☃);
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return ☃ == cq.b ? true : super.a(☃, ☃, ☃);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (☃ & 7) + 1);
   }

   @Override
   public boolean a(adm var1, cj var2) {
      return ☃.p(☃).b(a) == 1;
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a) - 1;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
