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

      for (Entry<String, String> ☃ : ☃.entrySet()) {
         if (☃.getKey().equals("size")) {
            this.f = ns.a(☃.getValue(), this.f, 0);
         } else if (☃.getKey().equals("distance")) {
            this.g = ns.a(☃.getValue(), this.g, this.h + 1);
         }
      }
   }

   @Override
   public String a() {
      return "Village";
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
      Random ☃xxxx = this.c.a(☃xx, ☃xxx, 10387312);
      ☃xx *= this.g;
      ☃xxx *= this.g;
      ☃xx += ☃xxxx.nextInt(this.g - this.h);
      ☃xxx += ☃xxxx.nextInt(this.g - this.h);
      if (☃ == ☃xx && ☃x == ☃xxx) {
         boolean ☃xxxxx = this.c.v().a(☃ * 16 + 8, ☃x * 16 + 8, 0, d);
         if (☃xxxxx) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected aqu b(int var1, int var2) {
      return new aqv.a(this.c, this.b, ☃, ☃, this.f);
   }

   public static class a extends aqu {
      private boolean c;

      public a() {
      }

      public a(adm var1, Random var2, int var3, int var4, int var5) {
         super(☃, ☃);
         List<aqw.e> ☃ = aqw.a(☃, ☃);
         aqw.k ☃x = new aqw.k(☃.v(), 0, ☃, (☃ << 4) + 2, (☃ << 4) + 2, ☃, ☃);
         this.a.add(☃x);
         ☃x.a(☃x, this.a, ☃);
         List<aqt> ☃xx = ☃x.g;
         List<aqt> ☃xxx = ☃x.f;

         while (!☃xx.isEmpty() || !☃xxx.isEmpty()) {
            if (☃xx.isEmpty()) {
               int ☃xxxx = ☃.nextInt(☃xxx.size());
               aqt ☃xxxxx = ☃xxx.remove(☃xxxx);
               ☃xxxxx.a(☃x, this.a, ☃);
            } else {
               int ☃xxxx = ☃.nextInt(☃xx.size());
               aqt ☃xxxxx = ☃xx.remove(☃xxxx);
               ☃xxxxx.a(☃x, this.a, ☃);
            }
         }

         this.c();
         int ☃xxxx = 0;

         for (aqt ☃xxxxx : this.a) {
            if (!(☃xxxxx instanceof aqw.o)) {
               ☃xxxx++;
            }
         }

         this.c = ☃xxxx > 2;
      }

      @Override
      public boolean d() {
         return this.c;
      }

      @Override
      public void a(dn var1) {
         super.a(☃);
         ☃.a("Valid", this.c);
      }

      @Override
      public void b(dn var1) {
         super.b(☃);
         this.c = ☃.n("Valid");
      }
   }
}
