import com.google.common.base.Predicate;
import java.util.List;

public class aik extends ahs {
   public static final amm<aio.a> Q = amm.a("variant", aio.a.class, new Predicate<aio.a>() {
      public boolean a(aio.a var1) {
         return ☃.a() < 4;
      }
   });

   public aik() {
      this.j(this.M.b().a(Q, aio.a.a).a(b, true).a(a, true));
   }

   @Override
   public int h(alz var1) {
      if (☃.c() != this) {
         return super.h(☃);
      } else {
         aio.a ☃ = ☃.b(Q);
         if (☃ == aio.a.b) {
            return adj.a();
         } else {
            return ☃ == aio.a.c ? adj.b() : super.h(☃);
         }
      }
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      alz ☃ = ☃.p(☃);
      if (☃.c() == this) {
         aio.a ☃x = ☃.b(Q);
         if (☃x == aio.a.b) {
            return adj.a();
         }

         if (☃x == aio.a.c) {
            return adj.b();
         }
      }

      return super.a(☃, ☃, ☃);
   }

   @Override
   protected void a(adm var1, cj var2, alz var3, int var4) {
      if (☃.b(Q) == aio.a.a && ☃.s.nextInt(☃) == 0) {
         a(☃, ☃, new zx(zy.e, 1, 0));
      }
   }

   @Override
   protected int d(alz var1) {
      return ☃.b(Q) == aio.a.d ? 40 : super.d(☃);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      ☃.add(new zx(☃, 1, aio.a.a.a()));
      ☃.add(new zx(☃, 1, aio.a.b.a()));
      ☃.add(new zx(☃, 1, aio.a.c.a()));
      ☃.add(new zx(☃, 1, aio.a.d.a()));
   }

   @Override
   protected zx i(alz var1) {
      return new zx(zw.a(this), 1, ☃.b(Q).a());
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(Q, this.b(☃)).a(a, (☃ & 4) == 0).a(b, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(Q).a();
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
      return aio.a.a((☃ & 3) % 4);
   }

   @Override
   protected ama e() {
      return new ama(this, Q, b, a);
   }

   @Override
   public int a(alz var1) {
      return ☃.b(Q).a();
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (!☃.D && ☃.bZ() != null && ☃.bZ().b() == zy.be) {
         ☃.b(na.ab[afh.a(this)]);
         a(☃, ☃, new zx(zw.a(this), 1, ☃.b(Q).a()));
      } else {
         super.a(☃, ☃, ☃, ☃, ☃);
      }
   }
}
