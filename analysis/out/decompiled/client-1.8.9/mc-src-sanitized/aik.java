import com.google.common.base.Predicate;
import java.util.List;

public class aik extends ahs {
   public static final amm<aio.a> Q = amm.a("variant", aio.a.class, new Predicate<aio.a>() {
      public boolean a(aio.a var1) {
         return snowman.a() < 4;
      }
   });

   public aik() {
      this.j(this.M.b().a(Q, aio.a.a).a(b, true).a(a, true));
   }

   @Override
   public int h(alz var1) {
      if (snowman.c() != this) {
         return super.h(snowman);
      } else {
         aio.a snowman = snowman.b(Q);
         if (snowman == aio.a.b) {
            return adj.a();
         } else {
            return snowman == aio.a.c ? adj.b() : super.h(snowman);
         }
      }
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() == this) {
         aio.a snowmanx = snowman.b(Q);
         if (snowmanx == aio.a.b) {
            return adj.a();
         }

         if (snowmanx == aio.a.c) {
            return adj.b();
         }
      }

      return super.a(snowman, snowman, snowman);
   }

   @Override
   protected void a(adm var1, cj var2, alz var3, int var4) {
      if (snowman.b(Q) == aio.a.a && snowman.s.nextInt(snowman) == 0) {
         a(snowman, snowman, new zx(zy.e, 1, 0));
      }
   }

   @Override
   protected int d(alz var1) {
      return snowman.b(Q) == aio.a.d ? 40 : super.d(snowman);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, aio.a.a.a()));
      snowman.add(new zx(snowman, 1, aio.a.b.a()));
      snowman.add(new zx(snowman, 1, aio.a.c.a()));
      snowman.add(new zx(snowman, 1, aio.a.d.a()));
   }

   @Override
   protected zx i(alz var1) {
      return new zx(zw.a(this), 1, snowman.b(Q).a());
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(Q, this.b(snowman)).a(a, (snowman & 4) == 0).a(b, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(Q).a();
      if (!snowman.b(a)) {
         snowman |= 4;
      }

      if (snowman.b(b)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   public aio.a b(int var1) {
      return aio.a.a((snowman & 3) % 4);
   }

   @Override
   protected ama e() {
      return new ama(this, Q, b, a);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(Q).a();
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (!snowman.D && snowman.bZ() != null && snowman.bZ().b() == zy.be) {
         snowman.b(na.ab[afh.a(this)]);
         a(snowman, snowman, new zx(zw.a(this), 1, snowman.b(Q).a()));
      } else {
         super.a(snowman, snowman, snowman, snowman, snowman);
      }
   }
}
