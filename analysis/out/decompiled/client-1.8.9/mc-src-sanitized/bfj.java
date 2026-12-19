public enum bfj {
   a(new bfj.b(bfj.a.f, bfj.a.e, bfj.a.a), new bfj.b(bfj.a.f, bfj.a.e, bfj.a.d), new bfj.b(bfj.a.c, bfj.a.e, bfj.a.d), new bfj.b(bfj.a.c, bfj.a.e, bfj.a.a)),
   b(new bfj.b(bfj.a.f, bfj.a.b, bfj.a.d), new bfj.b(bfj.a.f, bfj.a.b, bfj.a.a), new bfj.b(bfj.a.c, bfj.a.b, bfj.a.a), new bfj.b(bfj.a.c, bfj.a.b, bfj.a.d)),
   c(new bfj.b(bfj.a.c, bfj.a.b, bfj.a.d), new bfj.b(bfj.a.c, bfj.a.e, bfj.a.d), new bfj.b(bfj.a.f, bfj.a.e, bfj.a.d), new bfj.b(bfj.a.f, bfj.a.b, bfj.a.d)),
   d(new bfj.b(bfj.a.f, bfj.a.b, bfj.a.a), new bfj.b(bfj.a.f, bfj.a.e, bfj.a.a), new bfj.b(bfj.a.c, bfj.a.e, bfj.a.a), new bfj.b(bfj.a.c, bfj.a.b, bfj.a.a)),
   e(new bfj.b(bfj.a.f, bfj.a.b, bfj.a.d), new bfj.b(bfj.a.f, bfj.a.e, bfj.a.d), new bfj.b(bfj.a.f, bfj.a.e, bfj.a.a), new bfj.b(bfj.a.f, bfj.a.b, bfj.a.a)),
   f(new bfj.b(bfj.a.c, bfj.a.b, bfj.a.a), new bfj.b(bfj.a.c, bfj.a.e, bfj.a.a), new bfj.b(bfj.a.c, bfj.a.e, bfj.a.d), new bfj.b(bfj.a.c, bfj.a.b, bfj.a.d));

   private static final bfj[] g = new bfj[6];
   private final bfj.b[] h;

   public static bfj a(cq var0) {
      return g[snowman.a()];
   }

   private bfj(bfj.b... var3) {
      this.h = snowman;
   }

   public bfj.b a(int var1) {
      return this.h[snowman];
   }

   static {
      g[bfj.a.e] = a;
      g[bfj.a.b] = b;
      g[bfj.a.d] = c;
      g[bfj.a.a] = d;
      g[bfj.a.f] = e;
      g[bfj.a.c] = f;
   }

   public static final class a {
      public static final int a = cq.d.a();
      public static final int b = cq.b.a();
      public static final int c = cq.f.a();
      public static final int d = cq.c.a();
      public static final int e = cq.a.a();
      public static final int f = cq.e.a();
   }

   public static class b {
      public final int a;
      public final int b;
      public final int c;

      private b(int var1, int var2, int var3) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
      }
   }
}
