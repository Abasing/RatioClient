import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public class aqv extends aqq {
   public static final List<ady> d = Arrays.asList(ady.q, ady.r, ady.Y);
   private int f;
   private int g = 32;
   private int h = 8;

   public aqv() {
   }

   public aqv(Map<String, String> var1) {
      this();

      for (Entry<String, String> snowman : snowman.entrySet()) {
         if (snowman.getKey().equals("size")) {
            this.f = ns.a(snowman.getValue(), this.f, 0);
         } else if (snowman.getKey().equals("distance")) {
            this.g = ns.a(snowman.getValue(), this.g, this.h + 1);
         }
      }
   }

   @Override
   public String a() {
      return "Village";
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
      Random snowmanxxxx = this.c.a(snowmanxx, snowmanxxx, 10387312);
      snowmanxx *= this.g;
      snowmanxxx *= this.g;
      snowmanxx += snowmanxxxx.nextInt(this.g - this.h);
      snowmanxxx += snowmanxxxx.nextInt(this.g - this.h);
      if (snowman == snowmanxx && snowmanx == snowmanxxx) {
         boolean snowmanxxxxx = this.c.v().a(snowman * 16 + 8, snowmanx * 16 + 8, 0, d);
         if (snowmanxxxxx) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqv.a(this.c, this.b, snowman, snowman, this.f);
   }

   public static class a extends aqu {
      private boolean c;

      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4, int var5) {
         super(snowman, snowman);
         List<aqw.e> snowman = aqw.a(snowman, snowman);
         aqw.k snowmanx = new aqw.k(snowman.v(), 0, snowman, (snowman << 4) + 2, (snowman << 4) + 2, snowman, snowman);
         this.a.add(snowmanx);
         snowmanx.a(snowmanx, this.a, snowman);
         List<aqt> snowmanxx = snowmanx.g;
         List<aqt> snowmanxxx = snowmanx.f;

         while (!snowmanxx.isEmpty() || !snowmanxxx.isEmpty()) {
            if (snowmanxx.isEmpty()) {
               int snowmanxxxx = snowman.nextInt(snowmanxxx.size());
               aqt snowmanxxxxx = snowmanxxx.remove(snowmanxxxx);
               snowmanxxxxx.a(snowmanx, this.a, snowman);
            } else {
               int snowmanxxxx = snowman.nextInt(snowmanxx.size());
               aqt snowmanxxxxx = snowmanxx.remove(snowmanxxxx);
               snowmanxxxxx.a(snowmanx, this.a, snowman);
            }
         }

         this.c();
         int snowmanxxxx = 0;

         for (aqt snowmanxxxxx : this.a) {
            if (!(snowmanxxxxx instanceof aqw.o)) {
               snowmanxxxx++;
            }
         }

         this.c = snowmanxxxx > 2;
      }

      @Override
      public boolean d() {
         return this.c;
      }

      @Override
      public void a(dn var1) {
         super.a(snowman);
         snowman.a("Valid", this.c);
      }

      @Override
      public void b(dn var1) {
         super.b(snowman);
         this.c = snowman.n("Valid");
      }
   }
}
