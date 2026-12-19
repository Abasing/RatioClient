import java.util.List;

public class aks extends afh {
   public static final amm<zd> a = amm.a("color", zd.class);

   protected aks() {
      super(arm.r);
      this.j(this.M.b().a(a, zd.a));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
      this.a(true);
      this.a(yz.c);
      this.b(0);
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(a).e();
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
      this.b(0);
   }

   protected void b(int var1) {
      int snowman = 0;
      float snowmanx = 1 * (1 + snowman) / 16.0F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, snowmanx, 1.0F);
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return super.d(snowman, snowman) && this.e(snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(snowman, snowman, snowman);
   }

   private boolean e(adm var1, cj var2, alz var3) {
      if (!this.e(snowman, snowman)) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
         return false;
      } else {
         return true;
      }
   }

   private boolean e(adm var1, cj var2) {
      return !snowman.d(snowman.b());
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return snowman == cq.b ? true : super.a(snowman, snowman, snowman);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (int snowman = 0; snowman < 16; snowman++) {
         snowman.add(new zx(snowman, 1, snowman));
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, zd.b(snowman));
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
