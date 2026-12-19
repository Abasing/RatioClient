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
         return mw.k.format((long)snowman);
      }
   };
   private static DecimalFormat l = new DecimalFormat("########0.00");
   public static mx h = new mx() {
      @Override
      public String a(int var1) {
         double snowman = snowman / 20.0;
         double snowmanx = snowman / 60.0;
         double snowmanxx = snowmanx / 60.0;
         double snowmanxxx = snowmanxx / 24.0;
         double snowmanxxxx = snowmanxxx / 365.0;
         if (snowmanxxxx > 0.5) {
            return mw.l.format(snowmanxxxx) + " y";
         } else if (snowmanxxx > 0.5) {
            return mw.l.format(snowmanxxx) + " d";
         } else if (snowmanxx > 0.5) {
            return mw.l.format(snowmanxx) + " h";
         } else {
            return snowmanx > 0.5 ? mw.l.format(snowmanx) + " m" : snowman + " s";
         }
      }
   };
   public static mx i = new mx() {
      @Override
      public String a(int var1) {
         double snowman = snowman / 100.0;
         double snowmanx = snowman / 1000.0;
         if (snowmanx > 0.5) {
            return mw.l.format(snowmanx) + " km";
         } else {
            return snowman > 0.5 ? mw.l.format(snowman) + " m" : snowman + " cm";
         }
      }
   };
   public static mx j = new mx() {
      @Override
      public String a(int var1) {
         return mw.l.format(snowman * 0.1);
      }
   };

   public mw(String var1, eu var2, mx var3) {
      this.e = snowman;
      this.a = snowman;
      this.b = snowman;
      this.c = new auv(this);
      auu.a.put(this.c.a(), this.c);
   }

   public mw(String var1, eu var2) {
      this(snowman, snowman, g);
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
      return this.b.a(snowman);
   }

   public eu e() {
      eu snowman = this.a.f();
      snowman.b().a(a.h);
      snowman.b().a(new ew(ew.a.b, new fa(this.e)));
      return snowman;
   }

   public eu j() {
      eu snowman = this.e();
      eu snowmanx = new fa("[").a(snowman).a("]");
      snowmanx.a(snowman.b());
      return snowmanx;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman != null && this.getClass() == snowman.getClass()) {
         mw snowman = (mw)snowman;
         return this.e.equals(snowman.e);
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
      this.d = snowman;
      return this;
   }
}
