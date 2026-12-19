import com.google.common.base.Predicate;
import java.util.List;

public class aig extends ahw {
   public static final amm<aio.a> b = amm.a("variant", aio.a.class, new Predicate<aio.a>() {
      public boolean a(aio.a var1) {
         return ☃.a() >= 4;
      }
   });

   public aig() {
      this.j(this.M.b().a(b, aio.a.e).a(a, ahw.a.b));
   }

   @Override
   public arn g(alz var1) {
      aio.a ☃ = ☃.b(b);
      switch ((ahw.a)☃.b(a)) {
         case a:
         case c:
         case d:
         default:
            switch (☃) {
               case e:
               default:
                  return arn.m;
               case f:
                  return aio.a.f.c();
            }
         case b:
            return ☃.c();
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      ☃.add(new zx(☃, 1, aio.a.e.a() - 4));
      ☃.add(new zx(☃, 1, aio.a.f.a() - 4));
   }

   @Override
   public alz a(int var1) {
      alz ☃ = this.Q().a(b, aio.a.a((☃ & 3) + 4));
      switch (☃ & 12) {
         case 0:
            ☃ = ☃.a(a, ahw.a.b);
            break;
         case 4:
            ☃ = ☃.a(a, ahw.a.a);
            break;
         case 8:
            ☃ = ☃.a(a, ahw.a.c);
            break;
         default:
            ☃ = ☃.a(a, ahw.a.d);
      }

      return ☃;
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(b).a() - 4;
      switch ((ahw.a)☃.b(a)) {
         case a:
            ☃ |= 4;
            break;
         case c:
            ☃ |= 8;
            break;
         case d:
            ☃ |= 12;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, b, a);
   }

   @Override
   protected zx i(alz var1) {
      return new zx(zw.a(this), 1, ☃.b(b).a() - 4);
   }

   @Override
   public int a(alz var1) {
      return ☃.b(b).a() - 4;
   }
}
