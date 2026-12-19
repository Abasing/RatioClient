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

      for (Entry<String, String> ☃ : ☃.entrySet()) {
         if (☃.getKey().equals("distance")) {
            this.g = ns.a(☃.getValue(), this.g, this.h + 1);
         }
      }
   }

   @Override
   public String a() {
      return "Temple";
   }

   @Override
   protected boolean a(int var1, int var2) {
      int ☃ = ☃;
      int ☃x = ☃;
      if (☃ < 0) {
         ☃ -= this.g - 1;
      }

      if (☃ < 0) {
         ☃ -= this.g - 1;
      }

      int ☃xx = ☃ / this.g;
      int ☃xxx = ☃ / this.g;
      Random ☃xxxx = this.c.a(☃xx, ☃xxx, 14357617);
      ☃xx *= this.g;
      ☃xxx *= this.g;
      ☃xx += ☃xxxx.nextInt(this.g - this.h);
      ☃xxx += ☃xxxx.nextInt(this.g - this.h);
      if (☃ == ☃xx && ☃x == ☃xxx) {
         ady ☃xxxxx = this.c.v().a(new cj(☃ * 16 + 8, 0, ☃x * 16 + 8));
         if (☃xxxxx == null) {
            return false;
         }

         for (ady ☃xxxxxx : d) {
            if (☃xxxxx == ☃xxxxxx) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqm.a(this.c, this.b, ☃, ☃);
   }

   public boolean a(cj var1) {
      aqu ☃ = this.c(☃);
      if (☃ != null && ☃ instanceof aqm.a && !☃.a.isEmpty()) {
         aqt ☃x = ☃.a.getFirst();
         return ☃x instanceof aqn.d;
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
         super(☃, ☃);
         ady ☃ = ☃.b(new cj(☃ * 16 + 8, 0, ☃ * 16 + 8));
         if (☃ == ady.K || ☃ == ady.L) {
            aqn.b ☃x = new aqn.b(☃, ☃ * 16, ☃ * 16);
            this.a.add(☃x);
         } else if (☃ == ady.v) {
            aqn.d ☃x = new aqn.d(☃, ☃ * 16, ☃ * 16);
            this.a.add(☃x);
         } else if (☃ == ady.r || ☃ == ady.G) {
            aqn.a ☃x = new aqn.a(☃, ☃ * 16, ☃ * 16);
            this.a.add(☃x);
         }

         this.c();
      }
   }
}
