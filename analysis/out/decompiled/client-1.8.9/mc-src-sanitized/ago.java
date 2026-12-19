import java.util.List;
import java.util.Random;

public class ago extends afh {
   public static final aml a = aml.a("facing", cq.c.a);
   public static final amk b = amk.a("eye");

   public ago() {
      super(arm.e, arn.C);
      this.j(this.M.b().a(a, cq.c).a(b, false));
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public void j() {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.8125F, 1.0F);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.8125F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      if (snowman.p(snowman).b(b)) {
         this.a(0.3125F, 0.8125F, 0.3125F, 0.6875F, 1.0F, 0.6875F);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      this.j();
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, snowman.aP().d()).a(b, false);
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return snowman.p(snowman).b(b) ? 15 : 0;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, (snowman & 4) != 0).a(a, cq.b(snowman & 3));
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(a).b();
      if (snowman.b(b)) {
         snowman |= 4;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b);
   }
}
