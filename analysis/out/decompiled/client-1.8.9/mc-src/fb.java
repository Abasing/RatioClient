import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class fb extends es {
   private final String d;
   private final Object[] e;
   private final Object f = new Object();
   private long g = -1L;
   List<eu> b = Lists.newArrayList();
   public static final Pattern c = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");

   public fb(String var1, Object... var2) {
      this.d = ☃;
      this.e = ☃;

      for (Object ☃ : ☃) {
         if (☃ instanceof eu) {
            ((eu)☃).b().a(this.b());
         }
      }
   }

   synchronized void g() {
      synchronized (this.f) {
         long ☃ = di.a();
         if (☃ == this.g) {
            return;
         }

         this.g = ☃;
         this.b.clear();
      }

      try {
         this.b(di.a(this.d));
      } catch (fc var6) {
         this.b.clear();

         try {
            this.b(di.b(this.d));
         } catch (fc var5) {
            throw var6;
         }
      }
   }

   protected void b(String var1) {
      boolean ☃ = false;
      Matcher ☃x = c.matcher(☃);
      int ☃xx = 0;
      int ☃xxx = 0;

      try {
         while (☃x.find(☃xxx)) {
            int ☃xxxx = ☃x.start();
            int ☃xxxxx = ☃x.end();
            if (☃xxxx > ☃xxx) {
               fa ☃xxxxxx = new fa(String.format(☃.substring(☃xxx, ☃xxxx)));
               ☃xxxxxx.b().a(this.b());
               this.b.add(☃xxxxxx);
            }

            String ☃xxxxxx = ☃x.group(2);
            String ☃xxxxxxx = ☃.substring(☃xxxx, ☃xxxxx);
            if ("%".equals(☃xxxxxx) && "%%".equals(☃xxxxxxx)) {
               fa ☃xxxxxxxx = new fa("%");
               ☃xxxxxxxx.b().a(this.b());
               this.b.add(☃xxxxxxxx);
            } else {
               if (!"s".equals(☃xxxxxx)) {
                  throw new fc(this, "Unsupported format: '" + ☃xxxxxxx + "'");
               }

               String ☃xxxxxxxx = ☃x.group(1);
               int ☃xxxxxxxxx = ☃xxxxxxxx != null ? Integer.parseInt(☃xxxxxxxx) - 1 : ☃xx++;
               if (☃xxxxxxxxx < this.e.length) {
                  this.b.add(this.a(☃xxxxxxxxx));
               }
            }

            ☃xxx = ☃xxxxx;
         }

         if (☃xxx < ☃.length()) {
            fa ☃xxxxxx = new fa(String.format(☃.substring(☃xxx)));
            ☃xxxxxx.b().a(this.b());
            this.b.add(☃xxxxxx);
         }
      } catch (IllegalFormatException var12) {
         throw new fc(this, var12);
      }
   }

   private eu a(int var1) {
      if (☃ >= this.e.length) {
         throw new fc(this, ☃);
      } else {
         Object ☃ = this.e[☃];
         eu ☃x;
         if (☃ instanceof eu) {
            ☃x = (eu)☃;
         } else {
            ☃x = new fa(☃ == null ? "null" : ☃.toString());
            ☃x.b().a(this.b());
         }

         return ☃x;
      }
   }

   @Override
   public eu a(ez var1) {
      super.a(☃);

      for (Object ☃ : this.e) {
         if (☃ instanceof eu) {
            ((eu)☃).b().a(this.b());
         }
      }

      if (this.g > -1L) {
         for (eu ☃x : this.b) {
            ☃x.b().a(☃);
         }
      }

      return this;
   }

   @Override
   public Iterator<eu> iterator() {
      this.g();
      return Iterators.concat(a(this.b), a(this.a));
   }

   @Override
   public String e() {
      this.g();
      StringBuilder ☃ = new StringBuilder();

      for (eu ☃x : this.b) {
         ☃.append(☃x.e());
      }

      return ☃.toString();
   }

   public fb h() {
      Object[] ☃ = new Object[this.e.length];

      for (int ☃x = 0; ☃x < this.e.length; ☃x++) {
         if (this.e[☃x] instanceof eu) {
            ☃[☃x] = ((eu)this.e[☃x]).f();
         } else {
            ☃[☃x] = this.e[☃x];
         }
      }

      fb ☃xx = new fb(this.d, ☃);
      ☃xx.a(this.b().m());

      for (eu ☃xxx : this.a()) {
         ☃xx.a(☃xxx.f());
      }

      return ☃xx;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof fb)) {
         return false;
      } else {
         fb ☃ = (fb)☃;
         return Arrays.equals(this.e, ☃.e) && this.d.equals(☃.d) && super.equals(☃);
      }
   }

   @Override
   public int hashCode() {
      int ☃ = super.hashCode();
      ☃ = 31 * ☃ + this.d.hashCode();
      return 31 * ☃ + Arrays.hashCode(this.e);
   }

   @Override
   public String toString() {
      return "TranslatableComponent{key='" + this.d + '\'' + ", args=" + Arrays.toString(this.e) + ", siblings=" + this.a + ", style=" + this.b() + '}';
   }

   public String i() {
      return this.d;
   }

   public Object[] j() {
      return this.e;
   }
}
