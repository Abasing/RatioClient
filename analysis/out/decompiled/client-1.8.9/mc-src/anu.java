import com.google.common.collect.Lists;
import java.util.List;

public class anu implements amv {
   private static final List<alz> a = Lists.newArrayList();
   private static final int b;
   private static final int c;
   private final adm d;

   public anu(adm var1) {
      this.d = ☃;
   }

   @Override
   public amy d(int var1, int var2) {
      ans ☃ = new ans();

      for (int ☃x = 0; ☃x < 16; ☃x++) {
         for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
            int ☃xxx = ☃ * 16 + ☃x;
            int ☃xxxx = ☃ * 16 + ☃xx;
            ☃.a(☃x, 60, ☃xx, afi.cv.Q());
            alz ☃xxxxx = b(☃xxx, ☃xxxx);
            if (☃xxxxx != null) {
               ☃.a(☃x, 70, ☃xx, ☃xxxxx);
            }
         }
      }

      amy ☃x = new amy(this.d, ☃, ☃, ☃);
      ☃x.b();
      ady[] ☃xxx = this.d.v().b(null, ☃ * 16, ☃ * 16, 16, 16);
      byte[] ☃xxxx = ☃x.k();

      for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.length; ☃xxxxx++) {
         ☃xxxx[☃xxxxx] = (byte)☃xxx[☃xxxxx].az;
      }

      ☃x.b();
      return ☃x;
   }

   public static alz b(int var0, int var1) {
      alz ☃ = null;
      if (☃ > 0 && ☃ > 0 && ☃ % 2 != 0 && ☃ % 2 != 0) {
         ☃ /= 2;
         ☃ /= 2;
         if (☃ <= b && ☃ <= c) {
            int ☃x = ns.a(☃ * b + ☃);
            if (☃x < a.size()) {
               ☃ = a.get(☃x);
            }
         }
      }

      return ☃;
   }

   @Override
   public boolean a(int var1, int var2) {
      return true;
   }

   @Override
   public void a(amv var1, int var2, int var3) {
   }

   @Override
   public boolean a(amv var1, amy var2, int var3, int var4) {
      return false;
   }

   @Override
   public boolean a(boolean var1, nu var2) {
      return true;
   }

   @Override
   public void c() {
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean e() {
      return true;
   }

   @Override
   public String f() {
      return "DebugLevelSource";
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      ady ☃ = this.d.b(☃);
      return ☃.a(☃);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      return null;
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void a(amy var1, int var2, int var3) {
   }

   @Override
   public amy a(cj var1) {
      return this.d(☃.n() >> 4, ☃.p() >> 4);
   }

   static {
      for (afh ☃ : afh.c) {
         a.addAll(☃.P().a());
      }

      b = ns.f(ns.c((float)a.size()));
      c = ns.f((float)a.size() / b);
   }
}
