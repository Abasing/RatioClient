import com.google.common.collect.Lists;
import java.util.List;

public class aii extends afc {
   private static final List<String> a = Lists.newArrayList(new String[]{"harp", "bd", "snare", "hat", "bassattack"});

   public aii() {
      super(arm.d);
      this.a(yz.d);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      boolean ☃ = ☃.z(☃);
      akw ☃x = ☃.s(☃);
      if (☃x instanceof alm) {
         alm ☃xx = (alm)☃x;
         if (☃xx.f != ☃) {
            if (☃) {
               ☃xx.a(☃, ☃);
            }

            ☃xx.f = ☃;
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alm) {
            alm ☃x = (alm)☃;
            ☃x.b();
            ☃x.a(☃, ☃);
            ☃.b(na.S);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      if (!☃.D) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alm) {
            ((alm)☃).a(☃, ☃);
            ☃.b(na.R);
         }
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alm();
   }

   private String b(int var1) {
      if (☃ < 0 || ☃ >= a.size()) {
         ☃ = 0;
      }

      return a.get(☃);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, int var4, int var5) {
      float ☃ = (float)Math.pow(2.0, (☃ - 12) / 12.0);
      ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "note." + this.b(☃), 3.0F, ☃);
      ☃.a(cy.x, ☃.n() + 0.5, ☃.o() + 1.2, ☃.p() + 0.5, ☃ / 24.0, 0.0, 0.0);
      return true;
   }

   @Override
   public int b() {
      return 3;
   }
}
