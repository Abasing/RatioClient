import java.util.List;

public class zt extends zs {
   public zt(int var1, float var2, boolean var3) {
      super(snowman, snowman, snowman);
      this.a(true);
   }

   @Override
   public boolean f(zx var1) {
      return snowman.i() > 0;
   }

   @Override
   public aaj g(zx var1) {
      return snowman.i() == 0 ? aaj.c : aaj.d;
   }

   @Override
   protected void c(zx var1, adm var2, wn var3) {
      if (!snowman.D) {
         snowman.c(new pf(pe.x.H, 2400, 0));
      }

      if (snowman.i() > 0) {
         if (!snowman.D) {
            snowman.c(new pf(pe.l.H, 600, 4));
            snowman.c(new pf(pe.m.H, 6000, 0));
            snowman.c(new pf(pe.n.H, 6000, 0));
         }
      } else {
         super.c(snowman, snowman, snowman);
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, 0));
      snowman.add(new zx(snowman, 1, 1));
   }
}
