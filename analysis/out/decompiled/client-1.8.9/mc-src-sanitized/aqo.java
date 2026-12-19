import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

public class aqo extends aqq {
   private List<ady> d;
   private boolean f;
   private adg[] g = new adg[3];
   private double h = 32.0;
   private int i = 3;

   public aqo() {
      this.d = Lists.newArrayList();

      for (ady snowman : ady.n()) {
         if (snowman != null && snowman.an > 0.0F) {
            this.d.add(snowman);
         }
      }
   }

   public aqo(Map<String, String> var1) {
      this();

      for (Entry<String, String> snowman : snowman.entrySet()) {
         if (snowman.getKey().equals("distance")) {
            this.h = ns.a(snowman.getValue(), this.h, 1.0);
         } else if (snowman.getKey().equals("count")) {
            this.g = new adg[ns.a(snowman.getValue(), this.g.length, 1)];
         } else if (snowman.getKey().equals("spread")) {
            this.i = ns.a(snowman.getValue(), this.i, 1);
         }
      }
   }

   @Override
   public String a() {
      return "Stronghold";
   }

   @Override
   protected boolean a(int var1, int var2) {
      if (!this.f) {
         Random snowman = new Random();
         snowman.setSeed(this.c.J());
         double snowmanx = snowman.nextDouble() * Math.PI * 2.0;
         int snowmanxx = 1;

         for (int snowmanxxx = 0; snowmanxxx < this.g.length; snowmanxxx++) {
            double snowmanxxxx = (1.25 * snowmanxx + snowman.nextDouble()) * (this.h * snowmanxx);
            int snowmanxxxxx = (int)Math.round(Math.cos(snowmanx) * snowmanxxxx);
            int snowmanxxxxxx = (int)Math.round(Math.sin(snowmanx) * snowmanxxxx);
            cj snowmanxxxxxxx = this.c.v().a((snowmanxxxxx << 4) + 8, (snowmanxxxxxx << 4) + 8, 112, this.d, snowman);
            if (snowmanxxxxxxx != null) {
               snowmanxxxxx = snowmanxxxxxxx.n() >> 4;
               snowmanxxxxxx = snowmanxxxxxxx.p() >> 4;
            }

            this.g[snowmanxxx] = new adg(snowmanxxxxx, snowmanxxxxxx);
            snowmanx += (Math.PI * 2) * snowmanxx / this.i;
            if (snowmanxxx == this.i) {
               snowmanxx += 2 + snowman.nextInt(5);
               this.i = this.i + 1 + snowman.nextInt(2);
            }
         }

         this.f = true;
      }

      for (adg snowman : this.g) {
         if (snowman == snowman.a && snowman == snowman.b) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected List<cj> z_() {
      List<cj> snowman = Lists.newArrayList();

      for (adg snowmanx : this.g) {
         if (snowmanx != null) {
            snowman.add(snowmanx.a(64));
         }
      }

      return snowman;
   }

   @Override
   protected aqu b(int var1, int var2) {
      aqo.a snowman = new aqo.a(this.c, this.b, snowman, snowman);

      while (snowman.b().isEmpty() || ((aqp.m)snowman.b().get(0)).b == null) {
         snowman = new aqo.a(this.c, this.b, snowman, snowman);
      }

      return snowman;
   }

   public static class a extends aqu {
      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4) {
         super(snowman, snowman);
         aqp.b();
         aqp.m snowman = new aqp.m(0, snowman, (snowman << 4) + 2, (snowman << 4) + 2);
         this.a.add(snowman);
         snowman.a(snowman, this.a, snowman);
         List<aqt> snowmanx = snowman.c;

         while (!snowmanx.isEmpty()) {
            int snowmanxx = snowman.nextInt(snowmanx.size());
            aqt snowmanxxx = snowmanx.remove(snowmanxx);
            snowmanxxx.a(snowman, this.a, snowman);
         }

         this.c();
         this.a(snowman, snowman, 10);
      }
   }
}
