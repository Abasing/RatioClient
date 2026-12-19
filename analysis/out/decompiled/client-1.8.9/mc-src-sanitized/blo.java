import com.google.gson.JsonObject;
import org.lwjgl.opengl.GL14;

public class blo {
   private static blo a = null;
   private final int b;
   private final int c;
   private final int d;
   private final int e;
   private final int f;
   private final boolean g;
   private final boolean h;

   private blo(boolean var1, boolean var2, int var3, int var4, int var5, int var6, int var7) {
      this.g = snowman;
      this.b = snowman;
      this.d = snowman;
      this.c = snowman;
      this.e = snowman;
      this.h = snowman;
      this.f = snowman;
   }

   public blo() {
      this(false, true, 1, 0, 1, 0, 32774);
   }

   public blo(int var1, int var2, int var3) {
      this(false, false, snowman, snowman, snowman, snowman, snowman);
   }

   public blo(int var1, int var2, int var3, int var4, int var5) {
      this(true, false, snowman, snowman, snowman, snowman, snowman);
   }

   public void a() {
      if (!this.equals(a)) {
         if (a == null || this.h != a.b()) {
            a = this;
            if (this.h) {
               bfl.k();
               return;
            }

            bfl.l();
         }

         GL14.glBlendEquation(this.f);
         if (this.g) {
            bfl.a(this.b, this.d, this.c, this.e);
         } else {
            bfl.b(this.b, this.d);
         }
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (!(snowman instanceof blo)) {
         return false;
      } else {
         blo snowman = (blo)snowman;
         if (this.f != snowman.f) {
            return false;
         } else if (this.e != snowman.e) {
            return false;
         } else if (this.d != snowman.d) {
            return false;
         } else if (this.h != snowman.h) {
            return false;
         } else if (this.g != snowman.g) {
            return false;
         } else {
            return this.c != snowman.c ? false : this.b == snowman.b;
         }
      }
   }

   @Override
   public int hashCode() {
      int snowman = this.b;
      snowman = 31 * snowman + this.c;
      snowman = 31 * snowman + this.d;
      snowman = 31 * snowman + this.e;
      snowman = 31 * snowman + this.f;
      snowman = 31 * snowman + (this.g ? 1 : 0);
      return 31 * snowman + (this.h ? 1 : 0);
   }

   public boolean b() {
      return this.h;
   }

   public static blo a(JsonObject var0) {
      if (snowman == null) {
         return new blo();
      } else {
         int snowman = 32774;
         int snowmanx = 1;
         int snowmanxx = 0;
         int snowmanxxx = 1;
         int snowmanxxxx = 0;
         boolean snowmanxxxxx = true;
         boolean snowmanxxxxxx = false;
         if (ni.a(snowman, "func")) {
            snowman = a(snowman.get("func").getAsString());
            if (snowman != 32774) {
               snowmanxxxxx = false;
            }
         }

         if (ni.a(snowman, "srcrgb")) {
            snowmanx = b(snowman.get("srcrgb").getAsString());
            if (snowmanx != 1) {
               snowmanxxxxx = false;
            }
         }

         if (ni.a(snowman, "dstrgb")) {
            snowmanxx = b(snowman.get("dstrgb").getAsString());
            if (snowmanxx != 0) {
               snowmanxxxxx = false;
            }
         }

         if (ni.a(snowman, "srcalpha")) {
            snowmanxxx = b(snowman.get("srcalpha").getAsString());
            if (snowmanxxx != 1) {
               snowmanxxxxx = false;
            }

            snowmanxxxxxx = true;
         }

         if (ni.a(snowman, "dstalpha")) {
            snowmanxxxx = b(snowman.get("dstalpha").getAsString());
            if (snowmanxxxx != 0) {
               snowmanxxxxx = false;
            }

            snowmanxxxxxx = true;
         }

         if (snowmanxxxxx) {
            return new blo();
         } else {
            return snowmanxxxxxx ? new blo(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowman) : new blo(snowmanx, snowmanxx, snowman);
         }
      }
   }

   private static int a(String var0) {
      String snowman = snowman.trim().toLowerCase();
      if (snowman.equals("add")) {
         return 32774;
      } else if (snowman.equals("subtract")) {
         return 32778;
      } else if (snowman.equals("reversesubtract")) {
         return 32779;
      } else if (snowman.equals("reverse_subtract")) {
         return 32779;
      } else if (snowman.equals("min")) {
         return 32775;
      } else {
         return snowman.equals("max") ? 32776 : 32774;
      }
   }

   private static int b(String var0) {
      String snowman = snowman.trim().toLowerCase();
      snowman = snowman.replaceAll("_", "");
      snowman = snowman.replaceAll("one", "1");
      snowman = snowman.replaceAll("zero", "0");
      snowman = snowman.replaceAll("minus", "-");
      if (snowman.equals("0")) {
         return 0;
      } else if (snowman.equals("1")) {
         return 1;
      } else if (snowman.equals("srccolor")) {
         return 768;
      } else if (snowman.equals("1-srccolor")) {
         return 769;
      } else if (snowman.equals("dstcolor")) {
         return 774;
      } else if (snowman.equals("1-dstcolor")) {
         return 775;
      } else if (snowman.equals("srcalpha")) {
         return 770;
      } else if (snowman.equals("1-srcalpha")) {
         return 771;
      } else if (snowman.equals("dstalpha")) {
         return 772;
      } else {
         return snowman.equals("1-dstalpha") ? 773 : -1;
      }
   }
}
