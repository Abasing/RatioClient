import java.util.List;

public class afv extends afh {
   public static final amm<zd> a = amm.a("color", zd.class);

   public afv(arm var1) {
      super(snowman);
      this.j(this.M.b().a(a, zd.a));
      this.a(yz.b);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (zd snowman : zd.values()) {
         snowman.add(new zx(snowman, 1, snowman.a()));
      }
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(a).e();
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
