import java.util.List;
import java.util.Random;

public class ajs extends ahj {
   public static final amm<zd> a = amm.a("color", zd.class);

   public ajs(arm var1) {
      super(snowman, false);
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
   public adf m() {
      return adf.d;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   protected boolean I() {
      return true;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, zd.b(snowman));
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         aff.f(snowman, snowman);
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         aff.f(snowman, snowman);
      }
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
