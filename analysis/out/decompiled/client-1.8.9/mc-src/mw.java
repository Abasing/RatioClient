import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class mw {
   public final String e;
   private final eu a;
   public boolean f;
   private final mx b;
   private final auu c;
   private Class<? extends mz> d;
   private static NumberFormat k = NumberFormat.getIntegerInstance(Locale.US);
   public static mx g = new mx() {
      @Override
      public String a(int var1) {
         return mw.k.format((long)☃);
      }
   };
   private static DecimalFormat l = new DecimalFormat("########0.00");
   public static mx h = new mx() {
      @Override
      public String a(int var1) {
         double ☃ = ☃ / 20.0;
         double ☃x = ☃ / 60.0;
         double ☃xx = ☃x / 60.0;
         double ☃xxx = ☃xx / 24.0;
         double ☃xxxx = ☃xxx / 365.0;
         if (☃xxxx > 0.5) {
            return mw.l.format(☃xxxx) + " y";
         } else if (☃xxx > 0.5) {
            return mw.l.format(☃xxx) + " d";
         } else if (☃xx > 0.5) {
            return mw.l.format(☃xx) + " h";
         } else {
            return ☃x > 0.5 ? mw.l.format(☃x) + " m" : ☃ + " s";
         }
      }
   };
   public static mx i = new mx() {
      @Override
      public String a(int var1) {
         double ☃ = ☃ / 100.0;
         double ☃x = ☃ / 1000.0;
         if (☃x > 0.5) {
            return mw.l.format(☃x) + " km";
         } else {
            return ☃ > 0.5 ? mw.l.format(☃) + " m" : ☃ + " cm";
         }
      }
   };
   public static mx j = new mx() {
      @Override
      public String a(int var1) {
         return mw.l.format(☃ * 0.1);
      }
   };

   public mw(String var1, eu var2, mx var3) {
      this.e = ☃;
      this.a = ☃;
      this.b = ☃;
      this.c = new auv(this);
      auu.a.put(this.c.a(), this.c);
   }

   public mw(String var1, eu var2) {
      this(☃, ☃, g);
   }

   public mw i() {
      this.f = true;
      return this;
   }

   public mw h() {
      if (na.a.containsKey(this.e)) {
         throw new RuntimeException("Duplicate stat id: \"" + na.a.get(this.e).a + "\" and \"" + this.a + "\" at id " + this.e);
      } else {
         na.b.add(this);
         na.a.put(this.e, this);
         return this;
      }
   }

   public boolean d() {
      return false;
   }

   public String a(int var1) {
      return this.b.a(☃);
   }

   public eu e() {
      eu ☃ = this.a.f();
      ☃.b().a(a.h);
      ☃.b().a(new ew(ew.a.b, new fa(this.e)));
      return ☃;
   }

   public eu j() {
      eu ☃ = this.e();
      eu ☃x = new fa("[").a(☃).a("]");
      ☃x.a(☃.b());
      return ☃x;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ != null && this.getClass() == ☃.getClass()) {
         mw ☃ = (mw)☃;
         return this.e.equals(☃.e);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.e.hashCode();
   }

   @Override
   public String toString() {
      return "Stat{id=" + this.e + ", nameId=" + this.a + ", awardLocallyOnly=" + this.f + ", formatter=" + this.b + ", objectiveCriteria=" + this.c + '}';
   }

   public auu k() {
      return this.c;
   }

   public Class<? extends mz> l() {
      return this.d;
   }

   public mw b(Class<? extends mz> var1) {
      this.d = ☃;
      return this;
   }
}
