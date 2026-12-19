import java.util.List;
import java.util.Random;

public class aga extends afc {
   public static final amn a = amn.a("power", 0, 15);
   private final boolean b;

   public aga(boolean var1) {
      super(arm.d);
      this.b = ☃;
      this.j(this.M.b().a(a, 0));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.375F, 1.0F);
      this.a(yz.d);
      this.c(0.2F);
      this.a(f);
      this.c("daylightDetector");
   }

   @Override
   public void a(adq var1, cj var2) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.375F, 1.0F);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      return ☃.b(a);
   }

   public void f(adm var1, cj var2) {
      if (!☃.t.o()) {
         alz ☃ = ☃.p(☃);
         int ☃x = ☃.b(ads.a, ☃) - ☃.ab();
         float ☃xx = ☃.d(1.0F);
         float ☃xxx = ☃xx < (float) Math.PI ? 0.0F : (float) (Math.PI * 2);
         ☃xx += (☃xxx - ☃xx) * 0.2F;
         ☃x = Math.round(☃x * ns.b(☃xx));
         ☃x = ns.a(☃x, 0, 15);
         if (this.b) {
            ☃x = 15 - ☃x;
         }

         if (☃.b(a) != ☃x) {
            ☃.a(☃, ☃.a(a, ☃x), 3);
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.cn()) {
         if (☃.D) {
            return true;
         } else {
            if (this.b) {
               ☃.a(☃, afi.cl.Q().a(a, ☃.b(a)), 4);
               afi.cl.f(☃, ☃);
            } else {
               ☃.a(☃, afi.cm.Q().a(a, ☃.b(a)), 4);
               afi.cm.f(☃, ☃);
            }

            return true;
         }
      } else {
         return super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.cl);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.cl);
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
   public int b() {
      return 3;
   }

   @Override
   public boolean i() {
      return true;
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alb();
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      if (!this.b) {
         super.a(☃, ☃, ☃);
      }
   }
}
