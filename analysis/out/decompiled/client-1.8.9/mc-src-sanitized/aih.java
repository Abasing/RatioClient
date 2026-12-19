import java.util.List;
import java.util.Random;

public abstract class aih extends ahh {
   public static final amk b = amk.a("seamless");
   public static final amm<aih.a> N = amm.a("variant", aih.a.class);

   public aih() {
      super(arm.e);
      alz snowman = this.M.b();
      if (this.l()) {
         snowman = snowman.a(b, false);
      } else {
         snowman = snowman.a(a, ahh.a.b);
      }

      this.j(snowman.a(N, aih.a.a));
      this.a(yz.b);
   }

   @Override
   public String f() {
      return di.a(this.a() + ".red_sandstone.name");
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.cP);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.cP);
   }

   @Override
   public String b(int var1) {
      return super.a() + "." + aih.a.a(snowman).d();
   }

   @Override
   public amo<?> n() {
      return N;
   }

   @Override
   public Object a(zx var1) {
      return aih.a.a(snowman.i() & 7);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      if (snowman != zw.a(afi.cO)) {
         for (aih.a snowman : aih.a.values()) {
            snowman.add(new zx(snowman, 1, snowman.a()));
         }
      }
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q().a(N, aih.a.a(snowman & 7));
      if (this.l()) {
         snowman = snowman.a(b, (snowman & 8) != 0);
      } else {
         snowman = snowman.a(a, (snowman & 8) == 0 ? ahh.a.b : ahh.a.a);
      }

      return snowman;
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(N).a();
      if (this.l()) {
         if (snowman.b(b)) {
            snowman |= 8;
         }
      } else if (snowman.b(a) == ahh.a.a) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return this.l() ? new ama(this, b, N) : new ama(this, a, N);
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(N).c();
   }

   @Override
   public int a(alz var1) {
      return snowman.b(N).a();
   }

   public static enum a implements nw {
      a(0, "red_sandstone", ajh.a.b.c());

      private static final aih.a[] b = new aih.a[values().length];
      private final int c;
      private final String d;
      private final arn e;

      private a(int var3, String var4, arn var5) {
         this.c = snowman;
         this.d = snowman;
         this.e = snowman;
      }

      public int a() {
         return this.c;
      }

      public arn c() {
         return this.e;
      }

      @Override
      public String toString() {
         return this.d;
      }

      public static aih.a a(int var0) {
         if (snowman < 0 || snowman >= b.length) {
            snowman = 0;
         }

         return b[snowman];
      }

      @Override
      public String l() {
         return this.d;
      }

      public String d() {
         return this.d;
      }

      static {
         for (aih.a snowman : values()) {
            b[snowman.a()] = snowman;
         }
      }
   }
}
