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
      this.a = snowman;
      this.b = new Random(snowman);
      this.d = apz.a(snowman);
      if (snowman) {
         Map<String, Map<String, String>> snowman = this.d.b();
         if (snowman.containsKey("village")) {
            Map<String, String> snowmanx = snowman.get("village");
            if (!snowmanx.containsKey("size")) {
               snowmanx.put("size", "1");
            }

            this.e.add(new aqv(snowmanx));
         }

         if (snowman.containsKey("biome_1")) {
            this.e.add(new aqm(snowman.get("biome_1")));
         }

         if (snowman.containsKey("mineshaft")) {
            this.e.add(new aqf(snowman.get("mineshaft")));
         }

         if (snowman.containsKey("stronghold")) {
            this.e.add(new aqo(snowman.get("stronghold")));
         }

         if (snowman.containsKey("oceanmonument")) {
            this.e.add(new aqk(snowman.get("oceanmonument")));
         }
      }

      if (this.d.b().containsKey("lake")) {
         this.h = new apc(afi.j);
      }

      if (this.d.b().containsKey("lava_lake")) {
         this.i = new apc(afi.l);
      }

      this.g = this.d.b().containsKey("dungeon");
      int snowmanx = 0;
      int snowmanxx = 0;
      boolean snowmanxxx = true;

      for (aqa snowmanxxxx : this.d.c()) {
         for (int snowmanxxxxx = snowmanxxxx.d(); snowmanxxxxx < snowmanxxxx.d() + snowmanxxxx.b(); snowmanxxxxx++) {
            alz snowmanxxxxxx = snowmanxxxx.c();
            if (snowmanxxxxxx.c() != afi.a) {
               snowmanxxx = false;
               this.c[snowmanxxxxx] = snowmanxxxxxx;
            }
         }

         if (snowmanxxxx.c().c() == afi.a) {
            snowmanxx += snowmanxxxx.b();
         } else {
            snowmanx += snowmanxxxx.b() + snowmanxx;
            snowmanxx = 0;
         }
      }

      snowman.b(snowmanx);
      this.f = snowmanxxx ? false : this.d.b().containsKey("decoration");
   }

   @Override
   public amy d(int var1, int var2) {
      ans snowman = new ans();

      for (int snowmanx = 0; snowmanx < this.c.length; snowmanx++) {
         alz snowmanxx = this.c[snowmanx];
         if (snowmanxx != null) {
            for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
               for (int snowmanxxxx = 0; snowmanxxxx < 16; snowmanxxxx++) {
                  snowman.a(snowmanxxx, snowmanx, snowmanxxxx, snowmanxx);
               }
            }
         }
      }

      for (any snowmanxx : this.e) {
         snowmanxx.a(this, this.a, snowman, snowman, snowman);
      }

      amy snowmanxx = new amy(this.a, snowman, snowman, snowman);
      ady[] snowmanxxx = this.a.v().b(null, snowman * 16, snowman * 16, 16, 16);
      byte[] snowmanxxxx = snowmanxx.k();

      for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.length; snowmanxxxxx++) {
         snowmanxxxx[snowmanxxxxx] = (byte)snowmanxxx[snowmanxxxxx].az;
      }

      snowmanxx.b();
      return snowmanxx;
   }

   @Override
   public boolean a(int var1, int var2) {
      return true;
   }

   @Override
   public void a(amv var1, int var2, int var3) {
      int snowman = snowman * 16;
      int snowmanx = snowman * 16;
      cj snowmanxx = new cj(snowman, 0, snowmanx);
      ady snowmanxxx = this.a.b(new cj(snowman + 16, 0, snowmanx + 16));
      boolean snowmanxxxx = false;
      this.b.setSeed(this.a.J());
      long snowmanxxxxx = this.b.nextLong() / 2L * 2L + 1L;
      long snowmanxxxxxx = this.b.nextLong() / 2L * 2L + 1L;
      this.b.setSeed(snowman * snowmanxxxxx + snowman * snowmanxxxxxx ^ this.a.J());
      adg snowmanxxxxxxx = new adg(snowman, snowman);

      for (aqq snowmanxxxxxxxx : this.e) {
         boolean snowmanxxxxxxxxx = snowmanxxxxxxxx.a(this.a, this.b, snowmanxxxxxxx);
         if (snowmanxxxxxxxx instanceof aqv) {
            snowmanxxxx |= snowmanxxxxxxxxx;
         }
      }

      if (this.h != null && !snowmanxxxx && this.b.nextInt(4) == 0) {
         this.h.b(this.a, this.b, snowmanxx.a(this.b.nextInt(16) + 8, this.b.nextInt(256), this.b.nextInt(16) + 8));
      }

      if (this.i != null && !snowmanxxxx && this.b.nextInt(8) == 0) {
         cj snowmanxxxxxxxxx = snowmanxx.a(this.b.nextInt(16) + 8, this.b.nextInt(this.b.nextInt(248) + 8), this.b.nextInt(16) + 8);
         if (snowmanxxxxxxxxx.o() < this.a.F() || this.b.nextInt(10) == 0) {
            this.i.b(this.a, this.b, snowmanxxxxxxxxx);
         }
      }

      if (this.g) {
         for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 8; snowmanxxxxxxxxx++) {
            new api().b(this.a, this.b, snowmanxx.a(this.b.nextInt(16) + 8, this.b.nextInt(256), this.b.nextInt(16) + 8));
         }
      }

      if (this.f) {
         snowmanxxx.a(this.a, this.b, snowmanxx);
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
      ady snowman = this.a.b(snowman);
      return snowman.a(snowman);
   }

   @Override
   public cj a(adm var1, String var2, cj var3) {
      if ("Stronghold".equals(snowman)) {
         for (aqq snowman : this.e) {
            if (snowman instanceof aqo) {
               return snowman.b(snowman, snowman);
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
      for (aqq snowman : this.e) {
         snowman.a(this, this.a, snowman, snowman, null);
      }
   }

   @Override
   public amy a(cj var1) {
      return this.d(snowman.n() >> 4, snowman.p() >> 4);
   }
}
