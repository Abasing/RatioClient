import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import org.lwjgl.util.vector.Vector3f;

public class bgp {
   public static final List<String> a = Lists.newArrayList(new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"});

   public bgl a(bmh var1, bgl var2) {
      Map<String, String> ☃ = Maps.newHashMap();
      List<bgh> ☃x = Lists.newArrayList();

      for (int ☃xx = 0; ☃xx < a.size(); ☃xx++) {
         String ☃xxx = a.get(☃xx);
         if (!☃.b(☃xxx)) {
            break;
         }

         String ☃xxxx = ☃.c(☃xxx);
         ☃.put(☃xxx, ☃xxxx);
         bmi ☃xxxxx = ☃.a(new jy(☃xxxx).toString());
         ☃x.addAll(this.a(☃xx, ☃xxx, ☃xxxxx));
      }

      if (☃x.isEmpty()) {
         return null;
      } else {
         ☃.put("particle", ☃.b("particle") ? ☃.c("particle") : ☃.get("layer0"));
         return new bgl(☃x, ☃, false, false, ☃.g());
      }
   }

   private List<bgh> a(int var1, String var2, bmi var3) {
      Map<cq, bgi> ☃ = Maps.newHashMap();
      ☃.put(cq.d, new bgi(null, ☃, ☃, new bgk(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)));
      ☃.put(cq.c, new bgi(null, ☃, ☃, new bgk(new float[]{16.0F, 0.0F, 0.0F, 16.0F}, 0)));
      List<bgh> ☃x = Lists.newArrayList();
      ☃x.add(new bgh(new Vector3f(0.0F, 0.0F, 7.5F), new Vector3f(16.0F, 16.0F, 8.5F), ☃, null, true));
      ☃x.addAll(this.a(☃, ☃, ☃));
      return ☃x;
   }

   private List<bgh> a(bmi var1, String var2, int var3) {
      float ☃ = ☃.c();
      float ☃x = ☃.d();
      List<bgh> ☃xx = Lists.newArrayList();

      for (bgp.a ☃xxx : this.a(☃)) {
         float ☃xxxx = 0.0F;
         float ☃xxxxx = 0.0F;
         float ☃xxxxxx = 0.0F;
         float ☃xxxxxxx = 0.0F;
         float ☃xxxxxxxx = 0.0F;
         float ☃xxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxxx = 0.0F;
         float ☃xxxxxxxxxxxxxx = ☃xxx.b();
         float ☃xxxxxxxxxxxxxxx = ☃xxx.c();
         float ☃xxxxxxxxxxxxxxxx = ☃xxx.d();
         bgp.b ☃xxxxxxxxxxxxxxxxx = ☃xxx.a();
         switch (☃xxxxxxxxxxxxxxxxx) {
            case a:
               ☃xxxxxxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxxxx = ☃xxxxxxxxx = ☃xxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxx = 16.0F / ☃;
               ☃xxxxxxxxxxxxx = 16.0F / (☃x - 1.0F);
               break;
            case b:
               ☃xxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxxxx = ☃xxxxxxxxx = ☃xxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxx = ☃xxxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxxxx = ☃xxxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxxxxxxxxx = 16.0F / ☃;
               ☃xxxxxxxxxxxxx = 16.0F / (☃x - 1.0F);
               break;
            case c:
               ☃xxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxxxxx = ☃xxxxxxxxxx = ☃xxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxxxxxxxxx = 16.0F / (☃ - 1.0F);
               ☃xxxxxxxxxxxxx = 16.0F / ☃x;
               break;
            case d:
               ☃xxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxxxxxx = ☃xxxxxxxxxxxxxxxx;
               ☃xxxx = ☃xxxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxxx = ☃xxxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxxxxxxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxxx = ☃xxxxxxxxxxxxxx;
               ☃xxxxxxx = ☃xxxxxxxxxx = ☃xxxxxxxxxxxxxxx + 1.0F;
               ☃xxxxxxxxxxxx = 16.0F / (☃ - 1.0F);
               ☃xxxxxxxxxxxxx = 16.0F / ☃x;
         }

         float ☃xxxx = 16.0F / ☃;
         float ☃xxxxx = 16.0F / ☃x;
         ☃xxxx *= ☃xxxx;
         ☃xxxxxx *= ☃xxxx;
         ☃xxxxx *= ☃xxxxx;
         ☃xxxxxxx *= ☃xxxxx;
         ☃xxxxx = 16.0F - ☃xxxxx;
         ☃xxxxxxx = 16.0F - ☃xxxxxxx;
         ☃xxxxxxxx *= ☃xxxxxxxxxxxx;
         ☃xxxxxxxxx *= ☃xxxxxxxxxxxx;
         ☃xxxxxxxxxx *= ☃xxxxxxxxxxxxx;
         ☃xxxxxxxxxxx *= ☃xxxxxxxxxxxxx;
         Map<cq, bgi> ☃xxxxxx = Maps.newHashMap();
         ☃xxxxxx.put(☃xxxxxxxxxxxxxxxxx.a(), new bgi(null, ☃, ☃, new bgk(new float[]{☃xxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxxx}, 0)));
         switch (☃xxxxxxxxxxxxxxxxx) {
            case a:
               ☃xx.add(new bgh(new Vector3f(☃xxxx, ☃xxxxx, 7.5F), new Vector3f(☃xxxxxx, ☃xxxxx, 8.5F), ☃xxxxxx, null, true));
               break;
            case b:
               ☃xx.add(new bgh(new Vector3f(☃xxxx, ☃xxxxxxx, 7.5F), new Vector3f(☃xxxxxx, ☃xxxxxxx, 8.5F), ☃xxxxxx, null, true));
               break;
            case c:
               ☃xx.add(new bgh(new Vector3f(☃xxxx, ☃xxxxx, 7.5F), new Vector3f(☃xxxx, ☃xxxxxxx, 8.5F), ☃xxxxxx, null, true));
               break;
            case d:
               ☃xx.add(new bgh(new Vector3f(☃xxxxxx, ☃xxxxx, 7.5F), new Vector3f(☃xxxxxx, ☃xxxxxxx, 8.5F), ☃xxxxxx, null, true));
         }
      }

      return ☃xx;
   }

   private List<bgp.a> a(bmi var1) {
      int ☃ = ☃.c();
      int ☃x = ☃.d();
      List<bgp.a> ☃xx = Lists.newArrayList();

      for (int ☃xxx = 0; ☃xxx < ☃.k(); ☃xxx++) {
         int[] ☃xxxx = ☃.a(☃xxx)[0];

         for (int ☃xxxxx = 0; ☃xxxxx < ☃x; ☃xxxxx++) {
            for (int ☃xxxxxx = 0; ☃xxxxxx < ☃; ☃xxxxxx++) {
               boolean ☃xxxxxxx = !this.a(☃xxxx, ☃xxxxxx, ☃xxxxx, ☃, ☃x);
               this.a(bgp.b.a, ☃xx, ☃xxxx, ☃xxxxxx, ☃xxxxx, ☃, ☃x, ☃xxxxxxx);
               this.a(bgp.b.b, ☃xx, ☃xxxx, ☃xxxxxx, ☃xxxxx, ☃, ☃x, ☃xxxxxxx);
               this.a(bgp.b.c, ☃xx, ☃xxxx, ☃xxxxxx, ☃xxxxx, ☃, ☃x, ☃xxxxxxx);
               this.a(bgp.b.d, ☃xx, ☃xxxx, ☃xxxxxx, ☃xxxxx, ☃, ☃x, ☃xxxxxxx);
            }
         }
      }

      return ☃xx;
   }

   private void a(bgp.b var1, List<bgp.a> var2, int[] var3, int var4, int var5, int var6, int var7, boolean var8) {
      boolean ☃ = this.a(☃, ☃ + ☃.b(), ☃ + ☃.c(), ☃, ☃) && ☃;
      if (☃) {
         this.a(☃, ☃, ☃, ☃);
      }
   }

   private void a(List<bgp.a> var1, bgp.b var2, int var3, int var4) {
      bgp.a ☃ = null;

      for (bgp.a ☃x : ☃) {
         if (☃x.a() == ☃) {
            int ☃xx = ☃.d() ? ☃ : ☃;
            if (☃x.d() == ☃xx) {
               ☃ = ☃x;
               break;
            }
         }
      }

      int ☃xx = ☃.d() ? ☃ : ☃;
      int ☃xxx = ☃.d() ? ☃ : ☃;
      if (☃ == null) {
         ☃.add(new bgp.a(☃, ☃xxx, ☃xx));
      } else {
         ☃.a(☃xxx);
      }
   }

   private boolean a(int[] var1, int var2, int var3, int var4, int var5) {
      return ☃ >= 0 && ☃ >= 0 && ☃ < ☃ && ☃ < ☃ ? (☃[☃ * ☃ + ☃] >> 24 & 0xFF) == 0 : true;
   }

   static class a {
      private final bgp.b a;
      private int b;
      private int c;
      private final int d;

      public a(bgp.b var1, int var2, int var3) {
         this.a = ☃;
         this.b = ☃;
         this.c = ☃;
         this.d = ☃;
      }

      public void a(int var1) {
         if (☃ < this.b) {
            this.b = ☃;
         } else if (☃ > this.c) {
            this.c = ☃;
         }
      }

      public bgp.b a() {
         return this.a;
      }

      public int b() {
         return this.b;
      }

      public int c() {
         return this.c;
      }

      public int d() {
         return this.d;
      }
   }

   static enum b {
      a(cq.b, 0, -1),
      b(cq.a, 0, 1),
      c(cq.f, -1, 0),
      d(cq.e, 1, 0);

      private final cq e;
      private final int f;
      private final int g;

      private b(cq var3, int var4, int var5) {
         this.e = ☃;
         this.f = ☃;
         this.g = ☃;
      }

      public cq a() {
         return this.e;
      }

      public int b() {
         return this.f;
      }

      public int c() {
         return this.g;
      }

      private boolean d() {
         return this == b || this == a;
      }
   }
}
