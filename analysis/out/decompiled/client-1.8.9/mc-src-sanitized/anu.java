import com.google.common.collect.Lists;
import java.util.List;

public class anu implements amv {
   private static final List<alz> a = Lists.newArrayList();
   private static final int b;
   private static final int c;
   private final adm d;

   public anu(adm var1) {
      this.d = snowman;
   }

   @Override
   public amy d(int var1, int var2) {
      ans snowman = new ans();

      for (int snowmanx = 0; snowmanx < 16; snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
            int snowmanxxx = snowman * 16 + snowmanx;
            int snowmanxxxx = snowman * 16 + snowmanxx;
            snowman.a(snowmanx, 60, snowmanxx, afi.cv.Q());
            alz snowmanxxxxx = b(snowmanxxx, snowmanxxxx);
            if (snowmanxxxxx != null) {
               snowman.a(snowmanx, 70, snowmanxx, snowmanxxxxx);
            }
         }
      }

      amy snowmanx = new amy(this.d, snowman, snowman, snowman);
      snowmanx.b();
      ady[] snowmanxxx = this.d.v().b(null, snowman * 16, snowman * 16, 16, 16);
      byte[] snowmanxxxx = snowmanx.k();

      for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.length; snowmanxxxxx++) {
         snowmanxxxx[snowmanxxxxx] = (byte)snowmanxxx[snowmanxxxxx].az;
      }

      snowmanx.b();
      return snowmanx;
   }

   public static alz b(int var0, int var1) {
      alz snowman = null;
      if (snowman > 0 && snowman > 0 && snowman % 2 != 0 && snowman % 2 != 0) {
         snowman /= 2;
         snowman /= 2;
         if (snowman <= b && snowman <= c) {
            int snowmanx = ns.a(snowman * b + snowman);
            if (snowmanx < a.size()) {
               snowman = a.get(snowmanx);
            }
         }
      }

      return snowman;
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
      ady snowman = this.d.b(snowman);
      return snowman.a(snowman);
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
      return this.d(snowman.n() >> 4, snowman.p() >> 4);
   }

   static {
      for (afh snowman : afh.c) {
         a.addAll(snowman.P().a());
      }

      b = ns.f(ns.c((float)a.size()));
      c = ns.f((float)a.size() / b);
   }
}
