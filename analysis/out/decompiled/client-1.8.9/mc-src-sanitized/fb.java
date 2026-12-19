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
      this.d = snowman;
      this.e = snowman;

      for (Object snowman : snowman) {
         if (snowman instanceof eu) {
            ((eu)snowman).b().a(this.b());
         }
      }
   }

   synchronized void g() {
      synchronized (this.f) {
         long snowman = di.a();
         if (snowman == this.g) {
            return;
         }

         this.g = snowman;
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
      boolean snowman = false;
      Matcher snowmanx = c.matcher(snowman);
      int snowmanxx = 0;
      int snowmanxxx = 0;

      try {
         while (snowmanx.find(snowmanxxx)) {
            int snowmanxxxx = snowmanx.start();
            int snowmanxxxxx = snowmanx.end();
            if (snowmanxxxx > snowmanxxx) {
               fa snowmanxxxxxx = new fa(String.format(snowman.substring(snowmanxxx, snowmanxxxx)));
               snowmanxxxxxx.b().a(this.b());
               this.b.add(snowmanxxxxxx);
            }

            String snowmanxxxxxx = snowmanx.group(2);
            String snowmanxxxxxxx = snowman.substring(snowmanxxxx, snowmanxxxxx);
            if ("%".equals(snowmanxxxxxx) && "%%".equals(snowmanxxxxxxx)) {
               fa snowmanxxxxxxxx = new fa("%");
               snowmanxxxxxxxx.b().a(this.b());
               this.b.add(snowmanxxxxxxxx);
            } else {
               if (!"s".equals(snowmanxxxxxx)) {
                  throw new fc(this, "Unsupported format: '" + snowmanxxxxxxx + "'");
               }

               String snowmanxxxxxxxx = snowmanx.group(1);
               int snowmanxxxxxxxxx = snowmanxxxxxxxx != null ? Integer.parseInt(snowmanxxxxxxxx) - 1 : snowmanxx++;
               if (snowmanxxxxxxxxx < this.e.length) {
                  this.b.add(this.a(snowmanxxxxxxxxx));
               }
            }

            snowmanxxx = snowmanxxxxx;
         }

         if (snowmanxxx < snowman.length()) {
            fa snowmanxxxxxx = new fa(String.format(snowman.substring(snowmanxxx)));
            snowmanxxxxxx.b().a(this.b());
            this.b.add(snowmanxxxxxx);
         }
      } catch (IllegalFormatException var12) {
         throw new fc(this, var12);
      }
   }

   private eu a(int var1) {
      if (snowman >= this.e.length) {
         throw new fc(this, snowman);
      } else {
         Object snowman = this.e[snowman];
         eu snowmanx;
         if (snowman instanceof eu) {
            snowmanx = (eu)snowman;
         } else {
            snowmanx = new fa(snowman == null ? "null" : snowman.toString());
            snowmanx.b().a(this.b());
         }

         return snowmanx;
      }
   }

   @Override
   public eu a(ez var1) {
      super.a(snowman);

      for (Object snowman : this.e) {
         if (snowman instanceof eu) {
            ((eu)snowman).b().a(this.b());
         }
      }

      if (this.g > -1L) {
         for (eu snowmanx : this.b) {
            snowmanx.b().a(snowman);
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
      StringBuilder snowman = new StringBuilder();

      for (eu snowmanx : this.b) {
         snowman.append(snowmanx.e());
      }

      return snowman.toString();
   }

   public fb h() {
      Object[] snowman = new Object[this.e.length];

      for (int snowmanx = 0; snowmanx < this.e.length; snowmanx++) {
         if (this.e[snowmanx] instanceof eu) {
            snowman[snowmanx] = ((eu)this.e[snowmanx]).f();
         } else {
            snowman[snowmanx] = this.e[snowmanx];
         }
      }

      fb snowmanxx = new fb(this.d, snowman);
      snowmanxx.a(this.b().m());

      for (eu snowmanxxx : this.a()) {
         snowmanxx.a(snowmanxxx.f());
      }

      return snowmanxx;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof fb)) {
         return false;
      } else {
         fb snowman = (fb)snowman;
         return Arrays.equals(this.e, snowman.e) && this.d.equals(snowman.d) && super.equals(snowman);
      }
   }

   @Override
   public int hashCode() {
      int snowman = super.hashCode();
      snowman = 31 * snowman + this.d.hashCode();
      return 31 * snowman + Arrays.hashCode(this.e);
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
