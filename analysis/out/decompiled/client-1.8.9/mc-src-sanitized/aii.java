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
      boolean snowman = snowman.z(snowman);
      akw snowmanx = snowman.s(snowman);
      if (snowmanx instanceof alm) {
         alm snowmanxx = (alm)snowmanx;
         if (snowmanxx.f != snowman) {
            if (snowman) {
               snowmanxx.a(snowman, snowman);
            }

            snowmanxx.f = snowman;
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alm) {
            alm snowmanx = (alm)snowman;
            snowmanx.b();
            snowmanx.a(snowman, snowman);
            snowman.b(na.S);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, wn var3) {
      if (!snowman.D) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alm) {
            ((alm)snowman).a(snowman, snowman);
            snowman.b(na.R);
         }
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alm();
   }

   private String b(int var1) {
      if (snowman < 0 || snowman >= a.size()) {
         snowman = 0;
      }

      return a.get(snowman);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, int var4, int var5) {
      float snowman = (float)Math.pow(2.0, (snowman - 12) / 12.0);
      snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "note." + this.b(snowman), 3.0F, snowman);
      snowman.a(cy.x, snowman.n() + 0.5, snowman.o() + 1.2, snowman.p() + 0.5, snowman / 24.0, 0.0, 0.0);
      return true;
   }

   @Override
   public int b() {
      return 3;
   }
}
