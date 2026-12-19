import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public class aqm extends aqq {
   private static final List<ady> d = Arrays.asList(ady.r, ady.G, ady.K, ady.L, ady.v);
   private List<ady.c> f = Lists.newArrayList();
   private int g = 32;
   private int h = 8;

   public aqm() {
      this.f.add(new ady.c(wd.class, 1, 1, 1));
   }

   public aqm(Map<String, String> var1) {
      this();

      for (Entry<String, String> snowman : snowman.entrySet()) {
         if (snowman.getKey().equals("distance")) {
            this.g = ns.a(snowman.getValue(), this.g, this.h + 1);
         }
      }
   }

   @Override
   public String a() {
      return "Temple";
   }

   @Override
   protected boolean a(int var1, int var2) {
      int snowman = snowman;
      int snowmanx = snowman;
      if (snowman < 0) {
         snowman -= this.g - 1;
      }

      if (snowman < 0) {
         snowman -= this.g - 1;
      }

      int snowmanxx = snowman / this.g;
      int snowmanxxx = snowman / this.g;
      Random snowmanxxxx = this.c.a(snowmanxx, snowmanxxx, 14357617);
      snowmanxx *= this.g;
      snowmanxxx *= this.g;
      snowmanxx += snowmanxxxx.nextInt(this.g - this.h);
      snowmanxxx += snowmanxxxx.nextInt(this.g - this.h);
      if (snowman == snowmanxx && snowmanx == snowmanxxx) {
         ady snowmanxxxxx = this.c.v().a(new cj(snowman * 16 + 8, 0, snowmanx * 16 + 8));
         if (snowmanxxxxx == null) {
            return false;
         }

         for (ady snowmanxxxxxx : d) {
            if (snowmanxxxxx == snowmanxxxxxx) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqm.a(this.c, this.b, snowman, snowman);
   }

   public boolean a(cj var1) {
      aqu snowman = this.c(snowman);
      if (snowman != null && snowman instanceof aqm.a && !snowman.a.isEmpty()) {
         aqt snowmanx = snowman.a.getFirst();
         return snowmanx instanceof aqn.d;
      } else {
         return false;
      }
   }

   public List<ady.c> b() {
      return this.f;
   }

   public static class a extends aqu {
      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4) {
         super(snowman, snowman);
         ady snowman = snowman.b(new cj(snowman * 16 + 8, 0, snowman * 16 + 8));
         if (snowman == ady.K || snowman == ady.L) {
            aqn.b snowmanx = new aqn.b(snowman, snowman * 16, snowman * 16);
            this.a.add(snowmanx);
         } else if (snowman == ady.v) {
            aqn.d snowmanx = new aqn.d(snowman, snowman * 16, snowman * 16);
            this.a.add(snowmanx);
         } else if (snowman == ady.r || snowman == ady.G) {
            aqn.a snowmanx = new aqn.a(snowman, snowman * 16, snowman * 16);
            this.a.add(snowmanx);
         }

         this.c();
      }
   }
}
