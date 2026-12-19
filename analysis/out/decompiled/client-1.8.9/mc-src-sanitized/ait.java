import java.util.List;

public class ait extends afd {
   public static final amk a = amk.a("powered");
   private final ait.a b;

   protected ait(arm var1, ait.a var2) {
      super(snowman);
      this.j(this.M.b().a(a, false));
      this.b = snowman;
   }

   @Override
   protected int e(alz var1) {
      return snowman.b(a) ? 15 : 0;
   }

   @Override
   protected alz a(alz var1, int var2) {
      return snowman.a(a, snowman > 0);
   }

   @Override
   protected int f(adm var1, cj var2) {
      aug snowman = this.a(snowman);
      List<? extends pk> snowmanx;
      switch (this.b) {
         case a:
            snowmanx = snowman.b(null, snowman);
            break;
         case b:
            snowmanx = snowman.a(pr.class, snowman);
            break;
         default:
            return 0;
      }

      if (!snowmanx.isEmpty()) {
         for (pk snowman : snowmanx) {
            if (!snowman.aI()) {
               return 15;
            }
         }
      }

      return 0;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, snowman == 1);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a) ? 1 : 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public static enum a {
      a,
      b;
   }
}
