import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;

public class zp extends zs {
   private final boolean b;

   public zp(boolean var1) {
      super(0, 0.0F, false);
      this.b = ☃;
   }

   @Override
   public int h(zx var1) {
      zp.a ☃ = zp.a.a(☃);
      return this.b && ☃.g() ? ☃.e() : ☃.c();
   }

   @Override
   public float i(zx var1) {
      zp.a ☃ = zp.a.a(☃);
      return this.b && ☃.g() ? ☃.f() : ☃.d();
   }

   @Override
   public String j(zx var1) {
      return zp.a.a(☃) == zp.a.d ? abe.m : null;
   }

   @Override
   protected void c(zx var1, adm var2, wn var3) {
      zp.a ☃ = zp.a.a(☃);
      if (☃ == zp.a.d) {
         ☃.c(new pf(pe.u.H, 1200, 3));
         ☃.c(new pf(pe.s.H, 300, 2));
         ☃.c(new pf(pe.k.H, 300, 1));
      }

      super.c(☃, ☃, ☃);
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (zp.a ☃ : zp.a.values()) {
         if (!this.b || ☃.g()) {
            ☃.add(new zx(this, 1, ☃.a()));
         }
      }
   }

   @Override
   public String e_(zx var1) {
      zp.a ☃ = zp.a.a(☃);
      return this.a() + "." + ☃.b() + "." + (this.b && ☃.g() ? "cooked" : "raw");
   }

   public static enum a {
      a(0, "cod", 2, 0.1F, 5, 0.6F),
      b(1, "salmon", 2, 0.1F, 6, 0.8F),
      c(2, "clownfish", 1, 0.1F),
      d(3, "pufferfish", 1, 0.1F);

      private static final Map<Integer, zp.a> e = Maps.newHashMap();
      private final int f;
      private final String g;
      private final int h;
      private final float i;
      private final int j;
      private final float k;
      private boolean l = false;

      private a(int var3, String var4, int var5, float var6, int var7, float var8) {
         this.f = ☃;
         this.g = ☃;
         this.h = ☃;
         this.i = ☃;
         this.j = ☃;
         this.k = ☃;
         this.l = true;
      }

      private a(int var3, String var4, int var5, float var6) {
         this.f = ☃;
         this.g = ☃;
         this.h = ☃;
         this.i = ☃;
         this.j = 0;
         this.k = 0.0F;
         this.l = false;
      }

      public int a() {
         return this.f;
      }

      public String b() {
         return this.g;
      }

      public int c() {
         return this.h;
      }

      public float d() {
         return this.i;
      }

      public int e() {
         return this.j;
      }

      public float f() {
         return this.k;
      }

      public boolean g() {
         return this.l;
      }

      public static zp.a a(int var0) {
         zp.a ☃ = e.get(☃);
         return ☃ == null ? a : ☃;
      }

      public static zp.a a(zx var0) {
         return ☃.b() instanceof zp ? a(☃.i()) : a;
      }

      static {
         for (zp.a ☃ : values()) {
            e.put(☃.a(), ☃);
         }
      }
   }
}
