import com.google.common.base.Predicate;
import java.util.List;

public class aig extends ahw {
   public static final amm<aio.a> b = amm.a("variant", aio.a.class, new Predicate<aio.a>() {
      public boolean a(aio.a var1) {
         return snowman.a() >= 4;
      }
   });

   public aig() {
      this.j(this.M.b().a(b, aio.a.e).a(a, ahw.a.b));
   }

   @Override
   public arn g(alz var1) {
      aio.a snowman = snowman.b(b);
      switch ((ahw.a)snowman.b(a)) {
         case a:
         case c:
         case d:
         default:
            switch (snowman) {
               case e:
               default:
                  return arn.m;
               case f:
                  return aio.a.f.c();
            }
         case b:
            return snowman.c();
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, aio.a.e.a() - 4));
      snowman.add(new zx(snowman, 1, aio.a.f.a() - 4));
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q().a(b, aio.a.a((snowman & 3) + 4));
      switch (snowman & 12) {
         case 0:
            snowman = snowman.a(a, ahw.a.b);
            break;
         case 4:
            snowman = snowman.a(a, ahw.a.a);
            break;
         case 8:
            snowman = snowman.a(a, ahw.a.c);
            break;
         default:
            snowman = snowman.a(a, ahw.a.d);
      }

      return snowman;
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(b).a() - 4;
      switch ((ahw.a)snowman.b(a)) {
         case a:
            snowman |= 4;
            break;
         case c:
            snowman |= 8;
            break;
         case d:
            snowman |= 12;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, b, a);
   }

   @Override
   protected zx i(alz var1) {
      return new zx(zw.a(this), 1, snowman.b(b).a() - 4);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(b).a() - 4;
   }
}
