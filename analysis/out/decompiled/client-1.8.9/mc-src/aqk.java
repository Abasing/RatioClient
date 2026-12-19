import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;

public class aqk extends aqq {
   private int f = 32;
   private int g = 5;
   public static final List<ady> d = Arrays.asList(ady.p, ady.N, ady.w, ady.z, ady.A);
   private static final List<ady.c> h = Lists.newArrayList();

   public aqk() {
   }

   public aqk(Map<String, String> var1) {
      this();

      for (Entry<String, String> ☃ : ☃.entrySet()) {
         if (☃.getKey().equals("spacing")) {
            this.f = ns.a(☃.getValue(), this.f, 1);
         } else if (☃.getKey().equals("separation")) {
            this.g = ns.a(☃.getValue(), this.g, 1);
         }
      }
   }

   @Override
   public String a() {
      return "Monument";
   }

   @Override
   protected boolean a(int var1, int var2) {
      int ☃ = ☃;
      int ☃x = ☃;
      if (☃ < 0) {
         ☃ -= this.f - 1;
      }

      if (☃ < 0) {
         ☃ -= this.f - 1;
      }

      int ☃xx = ☃ / this.f;
      int ☃xxx = ☃ / this.f;
      Random ☃xxxx = this.c.a(☃xx, ☃xxx, 10387313);
      ☃xx *= this.f;
      ☃xxx *= this.f;
      ☃xx += (☃xxxx.nextInt(this.f - this.g) + ☃xxxx.nextInt(this.f - this.g)) / 2;
      ☃xxx += (☃xxxx.nextInt(this.f - this.g) + ☃xxxx.nextInt(this.f - this.g)) / 2;
      if (☃ == ☃xx && ☃x == ☃xxx) {
         if (this.c.v().a(new cj(☃ * 16 + 8, 64, ☃x * 16 + 8), null) != ady.N) {
            return false;
         }

         boolean ☃xxxxx = this.c.v().a(☃ * 16 + 8, ☃x * 16 + 8, 29, d);
         if (☃xxxxx) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqk.a(this.c, this.b, ☃, ☃);
   }

   public List<ady.c> b() {
      return h;
   }

   static {
      h.add(new ady.c(vt.class, 1, 2, 4));
   }

   public static class a extends aqu {
      private Set<adg> c = Sets.newHashSet();
      private boolean d;

      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4) {
         super(☃, ☃);
         this.b(☃, ☃, ☃, ☃);
      }

      private void b(adm var1, Random var2, int var3, int var4) {
         ☃.setSeed(☃.J());
         long ☃ = ☃.nextLong();
         long ☃x = ☃.nextLong();
         long ☃xx = ☃ * ☃;
         long ☃xxx = ☃ * ☃x;
         ☃.setSeed(☃xx ^ ☃xxx ^ ☃.J());
         int ☃xxxx = ☃ * 16 + 8 - 29;
         int ☃xxxxx = ☃ * 16 + 8 - 29;
         cq ☃xxxxxx = cq.c.a.a(☃);
         this.a.add(new aql.h(☃, ☃xxxx, ☃xxxxx, ☃xxxxxx));
         this.c();
         this.d = true;
      }

      @Override
      public void a(adm var1, Random var2, aqe var3) {
         if (!this.d) {
            this.a.clear();
            this.b(☃, ☃, this.e(), this.f());
         }

         super.a(☃, ☃, ☃);
      }

      @Override
      public boolean a(adg var1) {
         return this.c.contains(☃) ? false : super.a(☃);
      }

      @Override
      public void b(adg var1) {
         super.b(☃);
         this.c.add(☃);
      }

      @Override
      public void a(dn var1) {
         super.a(☃);
         du ☃ = new du();

         for (adg ☃x : this.c) {
            dn ☃xx = new dn();
            ☃xx.a("X", ☃x.a);
            ☃xx.a("Z", ☃x.b);
            ☃.a(☃xx);
         }

         ☃.a("Processed", ☃);
      }

      @Override
      public void b(dn var1) {
         super.b(☃);
         if (☃.b("Processed", 9)) {
            du ☃ = ☃.c("Processed", 10);

            for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
               dn ☃xx = ☃.b(☃x);
               this.c.add(new adg(☃xx.f("X"), ☃xx.f("Z")));
            }
         }
      }
   }
}
