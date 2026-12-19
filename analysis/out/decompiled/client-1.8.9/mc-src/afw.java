import java.util.Random;

public class afw extends afc {
   public static final amk a = amk.a("triggered");

   public afw() {
      super(arm.f, arn.q);
      this.j(this.M.b().a(a, false));
   }

   @Override
   public akw a(adm var1, int var2) {
      return new akz();
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D) {
         boolean ☃ = ☃.z(☃);
         boolean ☃x = ☃.b(a);
         if (☃ && !☃x) {
            ☃.a(☃, ☃.a(a, true), 4);
            ☃.a(☃, this, this.a(☃));
         } else if (!☃ && ☃x) {
            ☃.a(☃, ☃.a(a, false), 4);
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof akz) {
         ((akz)☃).b().a(☃);
         ☃.e(☃, this);
      }
   }

   @Override
   public int a(adm var1) {
      return 1;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      akw ☃ = ☃.s(☃);
      return ☃ instanceof akz ? ((akz)☃).b().a(☃) : false;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      akw ☃ = ☃.s(☃);
      return ☃ instanceof akz ? ((akz)☃).b().j() : 0;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof akz) {
         adc ☃x = ((akz)☃).b();
         if (☃.s()) {
            ☃x.b(☃.q());
         }

         if (!☃.D) {
            ☃x.a(☃.Q().b("sendCommandFeedback"));
         }
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (☃ & 1) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      if (☃.b(a)) {
         ☃ |= 1;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, false);
   }
}
