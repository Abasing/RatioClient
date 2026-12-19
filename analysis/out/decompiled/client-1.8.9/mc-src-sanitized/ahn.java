import com.google.common.base.Predicate;
import java.util.List;

public class ahn extends afc {
   public static final aml a = aml.a("facing", new Predicate<cq>() {
      public boolean a(cq var1) {
         return snowman != cq.b;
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
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      float snowman = 0.125F;
      this.a(0.0F, 0.0F, 0.0F, snowman, 1.0F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(1.0F - snowman, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.0F, 0.0F, 1.0F - snowman, 1.0F, 1.0F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      cq snowman = snowman.d();
      if (snowman == cq.b) {
         snowman = cq.a;
      }

      return this.Q().a(a, snowman).a(b, true);
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alj();
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      super.a(snowman, snowman, snowman, snowman, snowman);
      if (snowman.s()) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alj) {
            ((alj)snowman).a(snowman.q());
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(snowman, snowman, snowman);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alj) {
            snowman.a((og)((alj)snowman));
            snowman.b(na.P);
         }

         return true;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(snowman, snowman, snowman);
   }

   private void e(adm var1, cj var2, alz var3) {
      boolean snowman = !snowman.z(snowman);
      if (snowman != snowman.b(b)) {
         snowman.a(snowman, snowman.a(b, snowman), 4);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof alj) {
         oi.a(snowman, snowman, (alj)snowman);
         snowman.e(snowman, this);
      }

      super.b(snowman, snowman, snowman);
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
      return cq.a(snowman & 7);
   }

   public static boolean f(int var0) {
      return (snowman & 8) != 8;
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return xi.a(snowman.s(snowman));
   }

   @Override
   public adf m() {
      return adf.b;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, b(snowman)).a(b, f(snowman));
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).a();
      if (!snowman.b(b)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
