import java.util.List;
import java.util.Random;

public abstract class akb extends ahh {
   public static final amk b = amk.a("seamless");
   public static final amm<akb.a> N = amm.a("variant", akb.a.class);

   public akb() {
      super(arm.e);
      alz snowman = this.M.b();
      if (this.l()) {
         snowman = snowman.a(b, false);
      } else {
         snowman = snowman.a(a, ahh.a.b);
      }

      this.j(snowman.a(N, akb.a.a));
      this.a(yz.b);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.U);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.U);
   }

   @Override
   public String b(int var1) {
      return super.a() + "." + akb.a.a(snowman).d();
   }

   @Override
   public amo<?> n() {
      return N;
   }

   @Override
   public Object a(zx var1) {
      return akb.a.a(snowman.i() & 7);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      if (snowman != zw.a(afi.T)) {
         for (akb.a snowman : akb.a.values()) {
            if (snowman != akb.a.c) {
               snowman.add(new zx(snowman, 1, snowman.a()));
            }
         }
      }
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q().a(N, akb.a.a(snowman & 7));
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
   public int a(alz var1) {
      return snowman.b(N).a();
   }

   @Override
   public arn g(alz var1) {
      return snowman.b(N).c();
   }

   public static enum a implements nw {
      a(0, arn.m, "stone"),
      b(1, arn.d, "sandstone", "sand"),
      c(2, arn.o, "wood_old", "wood"),
      d(3, arn.m, "cobblestone", "cobble"),
      e(4, arn.D, "brick"),
      f(5, arn.m, "stone_brick", "smoothStoneBrick"),
      g(6, arn.K, "nether_brick", "netherBrick"),
      h(7, arn.p, "quartz");

      private static final akb.a[] i = new akb.a[values().length];
      private final int j;
      private final arn k;
      private final String l;
      private final String m;

      private a(int var3, arn var4, String var5) {
         this(snowman, snowman, snowman, snowman);
      }

      private a(int var3, arn var4, String var5, String var6) {
         this.j = snowman;
         this.k = snowman;
         this.l = snowman;
         this.m = snowman;
      }

      public int a() {
         return this.j;
      }

      public arn c() {
         return this.k;
      }

      @Override
      public String toString() {
         return this.l;
      }

      public static akb.a a(int var0) {
         if (snowman < 0 || snowman >= i.length) {
            snowman = 0;
         }

         return i[snowman];
      }

      @Override
      public String l() {
         return this.l;
      }

      public String d() {
         return this.m;
      }

      static {
         for (akb.a snowman : values()) {
            i[snowman.a()] = snowman;
         }
      }
   }
}
