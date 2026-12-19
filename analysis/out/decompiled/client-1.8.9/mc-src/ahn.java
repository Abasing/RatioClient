import com.google.common.base.Predicate;
import java.util.List;

public class ahn extends afc {
   public static final aml a = aml.a("facing", new Predicate<cq>() {
      public boolean a(cq var1) {
         return ☃ != cq.b;
      }
   });
   public static final amk b = amk.a("enabled");

   public ahn() {
      super(arm.f, arn.m);
      this.j(this.M.b().a(a, cq.a).a(b, true));
      this.a(yz.d);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void a(adq var1, cj var2) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.625F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      float ☃ = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, ☃, 1.0F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, ☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(1.0F - ☃, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.0F, 0.0F, 1.0F - ☃, 1.0F, 1.0F, 1.0F);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      cq ☃ = ☃.d();
      if (☃ == cq.b) {
         ☃ = cq.a;
      }

      return this.Q().a(a, ☃).a(b, true);
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alj();
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      super.a(☃, ☃, ☃, ☃, ☃);
      if (☃.s()) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alj) {
            ((alj)☃).a(☃.q());
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(☃, ☃, ☃);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alj) {
            ☃.a((og)((alj)☃));
            ☃.b(na.P);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(☃, ☃, ☃);
   }

   private void e(adm var1, cj var2, alz var3) {
      boolean ☃ = !☃.z(☃);
      if (☃ != ☃.b(b)) {
         ☃.a(☃, ☃.a(b, ☃), 4);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof alj) {
         oi.a(☃, ☃, (alj)☃);
         ☃.e(☃, this);
      }

      super.b(☃, ☃, ☃);
   }

   @Override
   public int b() {
      return 3;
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
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   public static cq b(int var0) {
      return cq.a(☃ & 7);
   }

   public static boolean f(int var0) {
      return (☃ & 8) != 8;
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
      return adf.b;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(☃)).a(b, f(☃));
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(a).a();
      if (!☃.b(b)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
