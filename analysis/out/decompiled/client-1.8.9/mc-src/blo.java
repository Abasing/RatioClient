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
      this.g = ☃;
      this.b = ☃;
      this.d = ☃;
      this.c = ☃;
      this.e = ☃;
      this.h = ☃;
      this.f = ☃;
   }

   public blo() {
      this(false, true, 1, 0, 1, 0, 32774);
   }

   public blo(int var1, int var2, int var3) {
      this(false, false, ☃, ☃, ☃, ☃, ☃);
   }

   public blo(int var1, int var2, int var3, int var4, int var5) {
      this(true, false, ☃, ☃, ☃, ☃, ☃);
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
      if (this == ☃) {
         return true;
      } else if (!(☃ instanceof blo)) {
         return false;
      } else {
         blo ☃ = (blo)☃;
         if (this.f != ☃.f) {
            return false;
         } else if (this.e != ☃.e) {
            return false;
         } else if (this.d != ☃.d) {
            return false;
         } else if (this.h != ☃.h) {
            return false;
         } else if (this.g != ☃.g) {
            return false;
         } else {
            return this.c != ☃.c ? false : this.b == ☃.b;
         }
      }
   }

   @Override
   public int hashCode() {
      int ☃ = this.b;
      ☃ = 31 * ☃ + this.c;
      ☃ = 31 * ☃ + this.d;
      ☃ = 31 * ☃ + this.e;
      ☃ = 31 * ☃ + this.f;
      ☃ = 31 * ☃ + (this.g ? 1 : 0);
      return 31 * ☃ + (this.h ? 1 : 0);
   }

   public boolean b() {
      return this.h;
   }

   public static blo a(JsonObject var0) {
      if (☃ == null) {
         return new blo();
      } else {
         int ☃ = 32774;
         int ☃x = 1;
         int ☃xx = 0;
         int ☃xxx = 1;
         int ☃xxxx = 0;
         boolean ☃xxxxx = true;
         boolean ☃xxxxxx = false;
         if (ni.a(☃, "func")) {
            ☃ = a(☃.get("func").getAsString());
            if (☃ != 32774) {
               ☃xxxxx = false;
            }
         }

         if (ni.a(☃, "srcrgb")) {
            ☃x = b(☃.get("srcrgb").getAsString());
            if (☃x != 1) {
               ☃xxxxx = false;
            }
         }

         if (ni.a(☃, "dstrgb")) {
            ☃xx = b(☃.get("dstrgb").getAsString());
            if (☃xx != 0) {
               ☃xxxxx = false;
            }
         }

         if (ni.a(☃, "srcalpha")) {
            ☃xxx = b(☃.get("srcalpha").getAsString());
            if (☃xxx != 1) {
               ☃xxxxx = false;
            }

            ☃xxxxxx = true;
         }

         if (ni.a(☃, "dstalpha")) {
            ☃xxxx = b(☃.get("dstalpha").getAsString());
            if (☃xxxx != 0) {
               ☃xxxxx = false;
            }

            ☃xxxxxx = true;
         }

         if (☃xxxxx) {
            return new blo();
         } else {
            return ☃xxxxxx ? new blo(☃x, ☃xx, ☃xxx, ☃xxxx, ☃) : new blo(☃x, ☃xx, ☃);
         }
      }
   }

   private static int a(String var0) {
      String ☃ = ☃.trim().toLowerCase();
      if (☃.equals("add")) {
         return 32774;
      } else if (☃.equals("subtract")) {
         return 32778;
      } else if (☃.equals("reversesubtract")) {
         return 32779;
      } else if (☃.equals("reverse_subtract")) {
         return 32779;
      } else if (☃.equals("min")) {
         return 32775;
      } else {
         return ☃.equals("max") ? 32776 : 32774;
      }
   }

   private static int b(String var0) {
      String ☃ = ☃.trim().toLowerCase();
      ☃ = ☃.replaceAll("_", "");
      ☃ = ☃.replaceAll("one", "1");
      ☃ = ☃.replaceAll("zero", "0");
      ☃ = ☃.replaceAll("minus", "-");
      if (☃.equals("0")) {
         return 0;
      } else if (☃.equals("1")) {
         return 1;
      } else if (☃.equals("srccolor")) {
         return 768;
      } else if (☃.equals("1-srccolor")) {
         return 769;
      } else if (☃.equals("dstcolor")) {
         return 774;
      } else if (☃.equals("1-dstcolor")) {
         return 775;
      } else if (☃.equals("srcalpha")) {
         return 770;
      } else if (☃.equals("1-srcalpha")) {
         return 771;
      } else if (☃.equals("dstalpha")) {
         return 772;
      } else {
         return ☃.equals("1-dstalpha") ? 773 : -1;
      }
   }
}
