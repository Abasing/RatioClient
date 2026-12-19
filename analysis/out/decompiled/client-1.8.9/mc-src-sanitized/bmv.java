import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmv {
   private static final Logger a = LogManager.getLogger();
   private final bmv.a b;
   private final bmv.b c;
   private int d;
   private int e;

   public bmv(int var1, bmv.a var2, bmv.b var3, int var4) {
      if (!this.a(snowman, snowman)) {
         a.warn("Multiple vertex elements of the same type other than UVs are not supported. Forcing type to UV.");
         this.c = bmv.b.d;
      } else {
         this.c = snowman;
      }

      this.b = snowman;
      this.d = snowman;
      this.e = snowman;
   }

   private final boolean a(int var1, bmv.b var2) {
      return snowman == 0 || snowman == bmv.b.d;
   }

   public final bmv.a a() {
      return this.b;
   }

   public final bmv.b b() {
      return this.c;
   }

   public final int c() {
      return this.e;
   }

   public final int d() {
      return this.d;
   }

   @Override
   public String toString() {
      return this.e + "," + this.c.a() + "," + this.b.b();
   }

   public final int e() {
      return this.b.a() * this.e;
   }

   public final boolean f() {
      return this.c == bmv.b.a;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman != null && this.getClass() == snowman.getClass()) {
         bmv snowman = (bmv)snowman;
         if (this.e != snowman.e) {
            return false;
         } else if (this.d != snowman.d) {
            return false;
         } else {
            return this.b != snowman.b ? false : this.c == snowman.c;
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int snowman = this.b.hashCode();
      snowman = 31 * snowman + this.c.hashCode();
      snowman = 31 * snowman + this.d;
      return 31 * snowman + this.e;
   }

   public static enum a {
      a(4, "Float", 5126),
      b(1, "Unsigned Byte", 5121),
      c(1, "Byte", 5120),
      d(2, "Unsigned Short", 5123),
      e(2, "Short", 5122),
      f(4, "Unsigned Int", 5125),
      g(4, "Int", 5124);

      private final int h;
      private final String i;
      private final int j;

      private a(int var3, String var4, int var5) {
         this.h = snowman;
         this.i = snowman;
         this.j = snowman;
      }

      public int a() {
         return this.h;
      }

      public String b() {
         return this.i;
      }

      public int c() {
         return this.j;
      }
   }

   public static enum b {
      a("Position"),
      b("Normal"),
      c("Vertex Color"),
      d("UV"),
      e("Bone Matrix"),
      f("Blend Weight"),
      g("Padding");

      private final String h;

      private b(String var3) {
         this.h = snowman;
      }

      public String a() {
         return this.h;
      }
   }
}
