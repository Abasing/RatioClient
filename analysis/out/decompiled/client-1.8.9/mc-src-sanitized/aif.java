import com.google.common.base.Predicate;
import java.util.List;

public class aif extends ahs {
   public static final amm<aio.a> Q = amm.a("variant", aio.a.class, new Predicate<aio.a>() {
      public boolean a(aio.a var1) {
         return snowman.a() >= 4;
      }
   });

   public aif() {
      this.j(this.M.b().a(Q, aio.a.e).a(b, true).a(a, true));
   }

   @Override
   protected void a(adm var1, cj var2, alz var3, int var4) {
      if (snowman.b(Q) == aio.a.f && snowman.s.nextInt(snowman) == 0) {
         a(snowman, snowman, new zx(zy.e, 1, 0));
      }
   }

   @Override
   public int a(alz var1) {
      return snowman.b(Q).a();
   }

   @Override
   public int j(adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      return snowman.c().c(snowman) & 3;
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, 0));
      snowman.add(new zx(snowman, 1, 1));
   }

   @Override
   protected zx i(alz var1) {
      return new zx(zw.a(this), 1, snowman.b(Q).a() - 4);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(Q, this.b(snowman)).a(a, (snowman & 4) == 0).a(b, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(Q).a() - 4;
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
      return aio.a.a((snowman & 3) + 4);
   }

   @Override
   protected ama e() {
      return new ama(this, Q, b, a);
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (!snowman.D && snowman.bZ() != null && snowman.bZ().b() == zy.be) {
         snowman.b(na.ab[afh.a(this)]);
         a(snowman, snowman, new zx(zw.a(this), 1, snowman.b(Q).a() - 4));
      } else {
         super.a(snowman, snowman, snowman, snowman, snowman);
      }
   }
}
