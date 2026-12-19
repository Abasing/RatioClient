import com.google.common.base.Predicate;
import java.util.List;

public class ail extends ahw {
   public static final amm<aio.a> b = amm.a("variant", aio.a.class, new Predicate<aio.a>() {
      public boolean a(aio.a var1) {
         return snowman.a() < 4;
      }
   });

   public ail() {
      this.j(this.M.b().a(b, aio.a.a).a(a, ahw.a.b));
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
               case a:
               default:
                  return aio.a.b.c();
               case b:
                  return aio.a.f.c();
               case c:
                  return arn.p;
               case d:
                  return aio.a.b.c();
            }
         case b:
            return snowman.c();
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, aio.a.a.a()));
      snowman.add(new zx(snowman, 1, aio.a.b.a()));
      snowman.add(new zx(snowman, 1, aio.a.c.a()));
      snowman.add(new zx(snowman, 1, aio.a.d.a()));
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q().a(b, aio.a.a((snowman & 3) % 4));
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
      snowman |= snowman.b(b).a();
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
      return new zx(zw.a(this), 1, snowman.b(b).a());
   }

   @Override
   public int a(alz var1) {
      return snowman.b(b).a();
   }
}
