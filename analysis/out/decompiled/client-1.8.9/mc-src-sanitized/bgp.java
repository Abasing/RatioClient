import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import org.lwjgl.util.vector.Vector3f;

public class bgp {
   public static final List<String> a = Lists.newArrayList(new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"});

   public bgl a(bmh var1, bgl var2) {
      Map<String, String> snowman = Maps.newHashMap();
      List<bgh> snowmanx = Lists.newArrayList();

      for (int snowmanxx = 0; snowmanxx < a.size(); snowmanxx++) {
         String snowmanxxx = a.get(snowmanxx);
         if (!snowman.b(snowmanxxx)) {
            break;
         }

         String snowmanxxxx = snowman.c(snowmanxxx);
         snowman.put(snowmanxxx, snowmanxxxx);
         bmi snowmanxxxxx = snowman.a(new jy(snowmanxxxx).toString());
         snowmanx.addAll(this.a(snowmanxx, snowmanxxx, snowmanxxxxx));
      }

      if (snowmanx.isEmpty()) {
         return null;
      } else {
         snowman.put("particle", snowman.b("particle") ? snowman.c("particle") : snowman.get("layer0"));
         return new bgl(snowmanx, snowman, false, false, snowman.g());
      }
   }

   private List<bgh> a(int var1, String var2, bmi var3) {
      Map<cq, bgi> snowman = Maps.newHashMap();
      snowman.put(cq.d, new bgi(null, snowman, snowman, new bgk(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)));
      snowman.put(cq.c, new bgi(null, snowman, snowman, new bgk(new float[]{16.0F, 0.0F, 0.0F, 16.0F}, 0)));
      List<bgh> snowmanx = Lists.newArrayList();
      snowmanx.add(new bgh(new Vector3f(0.0F, 0.0F, 7.5F), new Vector3f(16.0F, 16.0F, 8.5F), snowman, null, true));
      snowmanx.addAll(this.a(snowman, snowman, snowman));
      return snowmanx;
   }

   private List<bgh> a(bmi var1, String var2, int var3) {
      float snowman = snowman.c();
      float snowmanx = snowman.d();
      List<bgh> snowmanxx = Lists.newArrayList();

      for (bgp.a snowmanxxx : this.a(snowman)) {
         float snowmanxxxx = 0.0F;
         float snowmanxxxxx = 0.0F;
         float snowmanxxxxxx = 0.0F;
         float snowmanxxxxxxx = 0.0F;
         float snowmanxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxxx = 0.0F;
         float snowmanxxxxxxxxxxxxxx = snowmanxxx.b();
         float snowmanxxxxxxxxxxxxxxx = snowmanxxx.c();
         float snowmanxxxxxxxxxxxxxxxx = snowmanxxx.d();
         bgp.b snowmanxxxxxxxxxxxxxxxxx = snowmanxxx.a();
         switch (snowmanxxxxxxxxxxxxxxxxx) {
            case a:
               snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxxxx = snowmanxxxxxxxxx = snowmanxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxx = 16.0F / snowman;
               snowmanxxxxxxxxxxxxx = 16.0F / (snowmanx - 1.0F);
               break;
            case b:
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxxxx = snowmanxxxxxxxxx = snowmanxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxx = snowmanxxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxxxx = snowmanxxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxxxxxxxxx = 16.0F / snowman;
               snowmanxxxxxxxxxxxxx = 16.0F / (snowmanx - 1.0F);
               break;
            case c:
               snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxxxxx = snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxxxxxxxxx = 16.0F / (snowman - 1.0F);
               snowmanxxxxxxxxxxxxx = 16.0F / snowmanx;
               break;
            case d:
               snowmanxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxx = snowmanxxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxxx = snowmanxxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxxx = snowmanxxxxxxxxxxxxxx;
               snowmanxxxxxxx = snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx + 1.0F;
               snowmanxxxxxxxxxxxx = 16.0F / (snowman - 1.0F);
               snowmanxxxxxxxxxxxxx = 16.0F / snowmanx;
         }

         float snowmanxxxx = 16.0F / snowman;
         float snowmanxxxxx = 16.0F / snowmanx;
         snowmanxxxx *= snowmanxxxx;
         snowmanxxxxxx *= snowmanxxxx;
         snowmanxxxxx *= snowmanxxxxx;
         snowmanxxxxxxx *= snowmanxxxxx;
         snowmanxxxxx = 16.0F - snowmanxxxxx;
         snowmanxxxxxxx = 16.0F - snowmanxxxxxxx;
         snowmanxxxxxxxx *= snowmanxxxxxxxxxxxx;
         snowmanxxxxxxxxx *= snowmanxxxxxxxxxxxx;
         snowmanxxxxxxxxxx *= snowmanxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxx *= snowmanxxxxxxxxxxxxx;
         Map<cq, bgi> snowmanxxxxxx = Maps.newHashMap();
         snowmanxxxxxx.put(snowmanxxxxxxxxxxxxxxxxx.a(), new bgi(null, snowman, snowman, new bgk(new float[]{snowmanxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxxx}, 0)));
         switch (snowmanxxxxxxxxxxxxxxxxx) {
            case a:
               snowmanxx.add(new bgh(new Vector3f(snowmanxxxx, snowmanxxxxx, 7.5F), new Vector3f(snowmanxxxxxx, snowmanxxxxx, 8.5F), snowmanxxxxxx, null, true));
               break;
            case b:
               snowmanxx.add(new bgh(new Vector3f(snowmanxxxx, snowmanxxxxxxx, 7.5F), new Vector3f(snowmanxxxxxx, snowmanxxxxxxx, 8.5F), snowmanxxxxxx, null, true));
               break;
            case c:
               snowmanxx.add(new bgh(new Vector3f(snowmanxxxx, snowmanxxxxx, 7.5F), new Vector3f(snowmanxxxx, snowmanxxxxxxx, 8.5F), snowmanxxxxxx, null, true));
               break;
            case d:
               snowmanxx.add(new bgh(new Vector3f(snowmanxxxxxx, snowmanxxxxx, 7.5F), new Vector3f(snowmanxxxxxx, snowmanxxxxxxx, 8.5F), snowmanxxxxxx, null, true));
         }
      }

      return snowmanxx;
   }

   private List<bgp.a> a(bmi var1) {
      int snowman = snowman.c();
      int snowmanx = snowman.d();
      List<bgp.a> snowmanxx = Lists.newArrayList();

      for (int snowmanxxx = 0; snowmanxxx < snowman.k(); snowmanxxx++) {
         int[] snowmanxxxx = snowman.a(snowmanxxx)[0];

         for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanx; snowmanxxxxx++) {
            for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowman; snowmanxxxxxx++) {
               boolean snowmanxxxxxxx = !this.a(snowmanxxxx, snowmanxxxxxx, snowmanxxxxx, snowman, snowmanx);
               this.a(bgp.b.a, snowmanxx, snowmanxxxx, snowmanxxxxxx, snowmanxxxxx, snowman, snowmanx, snowmanxxxxxxx);
               this.a(bgp.b.b, snowmanxx, snowmanxxxx, snowmanxxxxxx, snowmanxxxxx, snowman, snowmanx, snowmanxxxxxxx);
               this.a(bgp.b.c, snowmanxx, snowmanxxxx, snowmanxxxxxx, snowmanxxxxx, snowman, snowmanx, snowmanxxxxxxx);
               this.a(bgp.b.d, snowmanxx, snowmanxxxx, snowmanxxxxxx, snowmanxxxxx, snowman, snowmanx, snowmanxxxxxxx);
            }
         }
      }

      return snowmanxx;
   }

   private void a(bgp.b var1, List<bgp.a> var2, int[] var3, int var4, int var5, int var6, int var7, boolean var8) {
      boolean snowman = this.a(snowman, snowman + snowman.b(), snowman + snowman.c(), snowman, snowman) && snowman;
      if (snowman) {
         this.a(snowman, snowman, snowman, snowman);
      }
   }

   private void a(List<bgp.a> var1, bgp.b var2, int var3, int var4) {
      bgp.a snowman = null;

      for (bgp.a snowmanx : snowman) {
         if (snowmanx.a() == snowman) {
            int snowmanxx = snowman.d() ? snowman : snowman;
            if (snowmanx.d() == snowmanxx) {
               snowman = snowmanx;
               break;
            }
         }
      }

      int snowmanxx = snowman.d() ? snowman : snowman;
      int snowmanxxx = snowman.d() ? snowman : snowman;
      if (snowman == null) {
         snowman.add(new bgp.a(snowman, snowmanxxx, snowmanxx));
      } else {
         snowman.a(snowmanxxx);
      }
   }

   private boolean a(int[] var1, int var2, int var3, int var4, int var5) {
      return snowman >= 0 && snowman >= 0 && snowman < snowman && snowman < snowman ? (snowman[snowman * snowman + snowman] >> 24 & 0xFF) == 0 : true;
   }

   static class a {
      private final bgp.b a;
      private int b;
      private int c;
      private final int d;

      public a(bgp.b var1, int var2, int var3) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.d = snowman;
      }

      public void a(int var1) {
         if (snowman < this.b) {
            this.b = snowman;
         } else if (snowman > this.c) {
            this.c = snowman;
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
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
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
