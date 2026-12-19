import java.util.List;
import java.util.Random;

public abstract class akr extends ahh {
   public static final amm<aio.a> b = amm.a("variant", aio.a.class);

   public akr() {
      super(arm.d);
      alz snowman = this.M.b();
      if (!this.l()) {
         snowman = snowman.a(a, ahh.a.b);
      }

      this.j(snowman.a(b, aio.a.a));
      this.a(yz.b);
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(b).c();
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.bM);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.bM);
   }

   @Override
   public String b(int var1) {
      return super.a() + "." + aio.a.a(snowman).d();
   }

   @Override
   public amo<?> n() {
      return b;
   }

   @Override
   public Object a(zx var1) {
      return aio.a.a(snowman.i() & 7);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      if (snowman != zw.a(afi.bL)) {
         for (aio.a snowman : aio.a.values()) {
            snowman.add(new zx(snowman, 1, snowman.a()));
         }
      }
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q().a(b, aio.a.a(snowman & 7));
      if (!this.l()) {
         snowman = snowman.a(a, (snowman & 8) == 0 ? ahh.a.b : ahh.a.a);
      }

      return snowman;
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(b).a();
      if (!this.l() && snowman.b(a) == ahh.a.a) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return this.l() ? new ama(this, b) : new ama(this, a, b);
   }

   @Override
   public int a(alz var1) {
      return snowman.b(b).a();
   }
}
