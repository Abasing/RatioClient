import com.google.common.collect.Lists;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class anv implements amv {
   private adm a;
   private Random b;
   private final alz[] c = new alz[256];
   private final apz d;
   private final List<aqq> e = Lists.newArrayList();
   private final boolean f;
   private final boolean g;
   private apc h;
   private apc i;

   public anv(adm var1, long var2, boolean var4, String var5) {
      this.a = ☃;
      this.b = new Random(☃);
      this.d = apz.a(☃);
      if (☃) {
         Map<String, Map<String, String>> ☃ = this.d.b();
         if (☃.containsKey("village")) {
            Map<String, String> ☃x = ☃.get("village");
            if (!☃x.containsKey("size")) {
               ☃x.put("size", "1");
            }

            this.e.add(new aqv(☃x));
         }

         if (☃.containsKey("biome_1")) {
            this.e.add(new aqm(☃.get("biome_1")));
         }

         if (☃.containsKey("mineshaft")) {
            this.e.add(new aqf(☃.get("mineshaft")));
         }

         if (☃.containsKey("stronghold")) {
            this.e.add(new aqo(☃.get("stronghold")));
         }

         if (☃.containsKey("oceanmonument")) {
            this.e.add(new aqk(☃.get("oceanmonument")));
         }
      }

      if (this.d.b().containsKey("lake")) {
         this.h = new apc(afi.j);
      }

      if (this.d.b().containsKey("lava_lake")) {
         this.i = new apc(afi.l);
      }

      this.g = this.d.b().containsKey("dungeon");
      int ☃x = 0;
      int ☃xx = 0;
      boolean ☃xxx = true;

      for (aqa ☃xxxx : this.d.c()) {
         for (int ☃xxxxx = ☃xxxx.d(); ☃xxxxx < ☃xxxx.d() + ☃xxxx.b(); ☃xxxxx++) {
            alz ☃xxxxxx = ☃xxxx.c();
            if (☃xxxxxx.c() != afi.a) {
               ☃xxx = false;
               this.c[☃xxxxx] = ☃xxxxxx;
            }
         }

         if (☃xxxx.c().c() == afi.a) {
            ☃xx += ☃xxxx.b();
         } else {
            ☃x += ☃xxxx.b() + ☃xx;
            ☃xx = 0;
         }
      }

      ☃.b(☃x);
      this.f = ☃xxx ? false : this.d.b().containsKey("decoration");
   }

   @Override
   public amy d(int var1, int var2) {
      ans ☃ = new ans();

      for (int ☃x = 0; ☃x < this.c.length; ☃x++) {
         alz ☃xx = this.c[☃x];
         if (☃xx != null) {
            for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
               for (int ☃xxxx = 0; ☃xxxx < 16; ☃xxxx++) {
                  ☃.a(☃xxx, ☃x, ☃xxxx, ☃xx);
               }
            }
         }
      }

      for (any ☃xx : this.e) {
         ☃xx.a(this, this.a, ☃, ☃, ☃);
      }

      amy ☃xx = new amy(this.a, ☃, ☃, ☃);
      ady[] ☃xxx = this.a.v().b(null, ☃ * 16, ☃ * 16, 16, 16);
      byte[] ☃xxxx = ☃xx.k();

      for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.length; ☃xxxxx++) {
         ☃xxxx[☃xxxxx] = (byte)☃xxx[☃xxxxx].az;
      }

      ☃xx.b();
      return ☃xx;
   }

   @Override
   public boolean a(int var1, int var2) {
      return true;
   }

   @Override
   public void a(amv var1, int var2, int var3) {
      int ☃ = ☃ * 16;
      int ☃x = ☃ * 16;
      cj ☃xx = new cj(☃, 0, ☃x);
      ady ☃xxx = this.a.b(new cj(☃ + 16, 0, ☃x + 16));
      boolean ☃xxxx = false;
      this.b.setSeed(this.a.J());
      long ☃xxxxx = this.b.nextLong() / 2L * 2L + 1L;
      long ☃xxxxxx = this.b.nextLong() / 2L * 2L + 1L;
      this.b.setSeed(☃ * ☃xxxxx + ☃ * ☃xxxxxx ^ this.a.J());
      adg ☃xxxxxxx = new adg(☃, ☃);

      for (aqq ☃xxxxxxxx : this.e) {
         boolean ☃xxxxxxxxx = ☃xxxxxxxx.a(this.a, this.b, ☃xxxxxxx);
         if (☃xxxxxxxx instanceof aqv) {
            ☃xxxx |= ☃xxxxxxxxx;
         }
      }

      if (this.h != null && !☃xxxx && this.b.nextInt(4) == 0) {
         this.h.b(this.a, this.b, ☃xx.a(this.b.nextInt(16) + 8, this.b.nextInt(256), this.b.nextInt(16) + 8));
      }

      if (this.i != null && !☃xxxx && this.b.nextInt(8) == 0) {
         cj ☃xxxxxxxxx = ☃xx.a(this.b.nextInt(16) + 8, this.b.nextInt(this.b.nextInt(248) + 8), this.b.nextInt(16) + 8);
         if (☃xxxxxxxxx.o() < this.a.F() || this.b.nextInt(10) == 0) {
            this.i.b(this.a, this.b, ☃xxxxxxxxx);
         }
      }

      if (this.g) {
         for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 8; ☃xxxxxxxxx++) {
            new api().b(this.a, this.b, ☃xx.a(this.b.nextInt(16) + 8, this.b.nextInt(256), this.b.nextInt(16) + 8));
         }
      }

      if (this.f) {
         ☃xxx.a(this.a, this.b, ☃xx);
      }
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
      return "FlatLevelSource";
   }

   @Override
   public List<ady.c> a(pt var1, cj var2) {
      ady ☃ = this.a.b(☃);
      return ☃.a(☃);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      if ("Stronghold".equals(☃)) {
         for (aqq ☃ : this.e) {
            if (☃ instanceof aqo) {
               return ☃.b(☃, ☃);
            }
         }
      }

      return null;
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void a(amy var1, int var2, int var3) {
      for (aqq ☃ : this.e) {
         ☃.a(this, this.a, ☃, ☃, null);
      }
   }

   @Override
   public amy a(cj var1) {
      return this.d(☃.n() >> 4, ☃.p() >> 4);
   }
}
