import java.util.List;

public class ait extends afd {
   public static final amk a = amk.a("powered");
   private final ait.a b;

   protected ait(arm var1, ait.a var2) {
      super(☃);
      this.j(this.M.b().a(a, false));
      this.b = ☃;
   }

   @Override
   protected int e(alz var1) {
      return ☃.b(a) ? 15 : 0;
   }

   @Override
   protected alz a(alz var1, int var2) {
      return ☃.a(a, ☃ > 0);
   }

   @Override
   protected int f(adm var1, cj var2) {
      aug ☃ = this.a(☃);
      List<? extends pk> ☃x;
      switch (this.b) {
         case a:
            ☃x = ☃.b(null, ☃);
            break;
         case b:
            ☃x = ☃.a(pr.class, ☃);
            break;
         default:
            return 0;
      }

      if (!☃x.isEmpty()) {
         for (pk ☃ : ☃x) {
            if (!☃.aI()) {
               return 15;
            }
         }
      }

      return 0;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ☃ == 1);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a) ? 1 : 0;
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
