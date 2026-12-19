import com.google.common.base.Predicate;
import java.util.List;

public class aif extends ahs {
   public static final amm<aio.a> Q = amm.a("variant", aio.a.class, new Predicate<aio.a>() {
      public boolean a(aio.a var1) {
         return ☃.a() >= 4;
      }
   });

   public aif() {
      this.j(this.M.b().a(Q, aio.a.e).a(b, true).a(a, true));
   }

   @Override
   protected void a(adm var1, cj var2, alz var3, int var4) {
      if (☃.b(Q) == aio.a.f && ☃.s.nextInt(☃) == 0) {
         a(☃, ☃, new zx(zy.e, 1, 0));
      }
   }

   @Override
   public int a(alz var1) {
      return ☃.b(Q).a();
   }

   @Override
   public int j(adm var1, cj var2) {
      alz ☃ = ☃.p(☃);
      return ☃.c().c(☃) & 3;
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      ☃.add(new zx(☃, 1, 0));
      ☃.add(new zx(☃, 1, 1));
   }

   @Override
   protected zx i(alz var1) {
      return new zx(zw.a(this), 1, ☃.b(Q).a() - 4);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(Q, this.b(☃)).a(a, (☃ & 4) == 0).a(b, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(Q).a() - 4;
      if (!☃.b(a)) {
         ☃ |= 4;
      }

      if (☃.b(b)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   public aio.a b(int var1) {
      return aio.a.a((☃ & 3) + 4);
   }

   @Override
   protected ama e() {
      return new ama(this, Q, b, a);
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (!☃.D && ☃.bZ() != null && ☃.bZ().b() == zy.be) {
         ☃.b(na.ab[afh.a(this)]);
         a(☃, ☃, new zx(zw.a(this), 1, ☃.b(Q).a() - 4));
      } else {
         super.a(☃, ☃, ☃, ☃, ☃);
      }
   }
}
