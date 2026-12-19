import java.util.List;

public class aiw extends afh {
   public static final amm<aiw.a> a = amm.a("variant", aiw.a.class);

   public aiw() {
      super(arm.e);
      this.j(this.M.b().a(a, aiw.a.a));
      this.a(yz.b);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      if (snowman == aiw.a.c.a()) {
         switch (snowman.k()) {
            case c:
               return this.Q().a(a, aiw.a.e);
            case a:
               return this.Q().a(a, aiw.a.d);
            case b:
            default:
               return this.Q().a(a, aiw.a.c);
         }
      } else {
         return snowman == aiw.a.b.a() ? this.Q().a(a, aiw.a.b) : this.Q().a(a, aiw.a.a);
      }
   }

   @Override
   public int a(alz var1) {
      aiw.a snowman = snowman.b(a);
      return snowman != aiw.a.d && snowman != aiw.a.e ? snowman.a() : aiw.a.c.a();
   }

   @Override
   protected zx i(alz var1) {
      aiw.a snowman = snowman.b(a);
      return snowman != aiw.a.d && snowman != aiw.a.e ? super.i(snowman) : new zx(zw.a(this), 1, aiw.a.c.a());
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, aiw.a.a.a()));
      snowman.add(new zx(snowman, 1, aiw.a.b.a()));
      snowman.add(new zx(snowman, 1, aiw.a.c.a()));
   }

   @Override
   public arn g(alz var1) {
      return arn.p;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, aiw.a.a(snowman));
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public static enum a implements nw {
      a(0, "default", "default"),
      b(1, "chiseled", "chiseled"),
      c(2, "lines_y", "lines"),
      d(3, "lines_x", "lines"),
      e(4, "lines_z", "lines");

      private static final aiw.a[] f = new aiw.a[values().length];
      private final int g;
      private final String h;
      private final String i;

      private a(int var3, String var4, String var5) {
         this.g = snowman;
         this.h = snowman;
         this.i = snowman;
      }

      public int a() {
         return this.g;
      }

      @Override
      public String toString() {
         return this.i;
      }

      public static aiw.a a(int var0) {
         if (snowman < 0 || snowman >= f.length) {
            snowman = 0;
         }

         return f[snowman];
      }

      @Override
      public String l() {
         return this.h;
      }

      static {
         for (aiw.a snowman : values()) {
            f[snowman.a()] = snowman;
         }
      }
   }
}
