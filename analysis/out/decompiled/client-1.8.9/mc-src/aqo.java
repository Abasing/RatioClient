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

      for (ady ☃ : ady.n()) {
         if (☃ != null && ☃.an > 0.0F) {
            this.d.add(☃);
         }
      }
   }

   public aqo(Map<String, String> var1) {
      this();

      for (Entry<String, String> ☃ : ☃.entrySet()) {
         if (☃.getKey().equals("distance")) {
            this.h = ns.a(☃.getValue(), this.h, 1.0);
         } else if (☃.getKey().equals("count")) {
            this.g = new adg[ns.a(☃.getValue(), this.g.length, 1)];
         } else if (☃.getKey().equals("spread")) {
            this.i = ns.a(☃.getValue(), this.i, 1);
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
         Random ☃ = new Random();
         ☃.setSeed(this.c.J());
         double ☃x = ☃.nextDouble() * Math.PI * 2.0;
         int ☃xx = 1;

         for (int ☃xxx = 0; ☃xxx < this.g.length; ☃xxx++) {
            double ☃xxxx = (1.25 * ☃xx + ☃.nextDouble()) * (this.h * ☃xx);
            int ☃xxxxx = (int)Math.round(Math.cos(☃x) * ☃xxxx);
            int ☃xxxxxx = (int)Math.round(Math.sin(☃x) * ☃xxxx);
            cj ☃xxxxxxx = this.c.v().a((☃xxxxx << 4) + 8, (☃xxxxxx << 4) + 8, 112, this.d, ☃);
            if (☃xxxxxxx != null) {
               ☃xxxxx = ☃xxxxxxx.n() >> 4;
               ☃xxxxxx = ☃xxxxxxx.p() >> 4;
            }

            this.g[☃xxx] = new adg(☃xxxxx, ☃xxxxxx);
            ☃x += (Math.PI * 2) * ☃xx / this.i;
            if (☃xxx == this.i) {
               ☃xx += 2 + ☃.nextInt(5);
               this.i = this.i + 1 + ☃.nextInt(2);
            }
         }

         this.f = true;
      }

      for (adg ☃ : this.g) {
         if (☃ == ☃.a && ☃ == ☃.b) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected List<cj> z_() {
      List<cj> ☃ = Lists.newArrayList();

      for (adg ☃x : this.g) {
         if (☃x != null) {
            ☃.add(☃x.a(64));
         }
      }

      return ☃;
   }

   @Override
   protected aqu b(int var1, int var2) {
      aqo.a ☃ = new aqo.a(this.c, this.b, ☃, ☃);

      while (☃.b().isEmpty() || ((aqp.m)☃.b().get(0)).b == null) {
         ☃ = new aqo.a(this.c, this.b, ☃, ☃);
      }

      return ☃;
   }

   public static class a extends aqu {
      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4) {
         super(☃, ☃);
         aqp.b();
         aqp.m ☃ = new aqp.m(0, ☃, (☃ << 4) + 2, (☃ << 4) + 2);
         this.a.add(☃);
         ☃.a(☃, this.a, ☃);
         List<aqt> ☃x = ☃.c;

         while (!☃x.isEmpty()) {
            int ☃xx = ☃.nextInt(☃x.size());
            aqt ☃xxx = ☃x.remove(☃xx);
            ☃xxx.a(☃, this.a, ☃);
         }

         this.c();
         this.a(☃, ☃, 10);
      }
   }
}
