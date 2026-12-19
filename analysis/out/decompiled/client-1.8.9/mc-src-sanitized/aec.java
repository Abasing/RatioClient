import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aec {
   private ase b;
   private ase c;
   private adz d = new adz(this);
   private List<ady> e;
   private String f = "";

   protected aec() {
      this.e = Lists.newArrayList();
      this.e.add(ady.t);
      this.e.add(ady.q);
      this.e.add(ady.u);
      this.e.add(ady.I);
      this.e.add(ady.H);
      this.e.add(ady.K);
      this.e.add(ady.L);
   }

   public aec(long var1, adr var3, String var4) {
      this();
      this.f = snowman;
      ase[] snowman = ase.a(snowman, snowman, snowman);
      this.b = snowman[0];
      this.c = snowman[1];
   }

   public aec(adm var1) {
      this(snowman.J(), snowman.P().u(), snowman.P().B());
   }

   public List<ady> a() {
      return this.e;
   }

   public ady a(cj var1) {
      return this.a(snowman, null);
   }

   public ady a(cj var1, ady var2) {
      return this.d.a(snowman.n(), snowman.p(), snowman);
   }

   public float[] a(float[] var1, int var2, int var3, int var4, int var5) {
      asc.a();
      if (snowman == null || snowman.length < snowman * snowman) {
         snowman = new float[snowman * snowman];
      }

      int[] snowman = this.c.a(snowman, snowman, snowman, snowman);

      for (int snowmanx = 0; snowmanx < snowman * snowman; snowmanx++) {
         try {
            float snowmanxx = ady.a(snowman[snowmanx], ady.ad).h() / 65536.0F;
            if (snowmanxx > 1.0F) {
               snowmanxx = 1.0F;
            }

            snowman[snowmanx] = snowmanxx;
         } catch (Throwable var11) {
            b snowmanxx = b.a(var11, "Invalid Biome id");
            c snowmanxxx = snowmanxx.a("DownfallBlock");
            snowmanxxx.a("biome id", snowmanx);
            snowmanxxx.a("downfalls[] size", snowman.length);
            snowmanxxx.a("x", snowman);
            snowmanxxx.a("z", snowman);
            snowmanxxx.a("w", snowman);
            snowmanxxx.a("h", snowman);
            throw new e(snowmanxx);
         }
      }

      return snowman;
   }

   public float a(float var1, int var2) {
      return snowman;
   }

   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5) {
      asc.a();
      if (snowman == null || snowman.length < snowman * snowman) {
         snowman = new ady[snowman * snowman];
      }

      int[] snowman = this.b.a(snowman, snowman, snowman, snowman);

      try {
         for (int snowmanx = 0; snowmanx < snowman * snowman; snowmanx++) {
            snowman[snowmanx] = ady.a(snowman[snowmanx], ady.ad);
         }

         return snowman;
      } catch (Throwable var10) {
         b snowmanx = b.a(var10, "Invalid Biome id");
         c snowmanxx = snowmanx.a("RawBiomeBlock");
         snowmanxx.a("biomes[] size", snowman.length);
         snowmanxx.a("x", snowman);
         snowmanxx.a("z", snowman);
         snowmanxx.a("w", snowman);
         snowmanxx.a("h", snowman);
         throw new e(snowmanx);
      }
   }

   public ady[] b(ady[] var1, int var2, int var3, int var4, int var5) {
      return this.a(snowman, snowman, snowman, snowman, snowman, true);
   }

   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5, boolean var6) {
      asc.a();
      if (snowman == null || snowman.length < snowman * snowman) {
         snowman = new ady[snowman * snowman];
      }

      if (snowman && snowman == 16 && snowman == 16 && (snowman & 15) == 0 && (snowman & 15) == 0) {
         ady[] snowman = this.d.c(snowman, snowman);
         System.arraycopy(snowman, 0, snowman, 0, snowman * snowman);
         return snowman;
      } else {
         int[] snowman = this.c.a(snowman, snowman, snowman, snowman);

         for (int snowmanx = 0; snowmanx < snowman * snowman; snowmanx++) {
            snowman[snowmanx] = ady.a(snowman[snowmanx], ady.ad);
         }

         return snowman;
      }
   }

   public boolean a(int var1, int var2, int var3, List<ady> var4) {
      asc.a();
      int snowman = snowman - snowman >> 2;
      int snowmanx = snowman - snowman >> 2;
      int snowmanxx = snowman + snowman >> 2;
      int snowmanxxx = snowman + snowman >> 2;
      int snowmanxxxx = snowmanxx - snowman + 1;
      int snowmanxxxxx = snowmanxxx - snowmanx + 1;
      int[] snowmanxxxxxx = this.b.a(snowman, snowmanx, snowmanxxxx, snowmanxxxxx);

      try {
         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxx * snowmanxxxxx; snowmanxxxxxxx++) {
            ady snowmanxxxxxxxx = ady.e(snowmanxxxxxx[snowmanxxxxxxx]);
            if (!snowman.contains(snowmanxxxxxxxx)) {
               return false;
            }
         }

         return true;
      } catch (Throwable var15) {
         b snowmanxxxxxxxx = b.a(var15, "Invalid Biome id");
         c snowmanxxxxxxxxx = snowmanxxxxxxxx.a("Layer");
         snowmanxxxxxxxxx.a("Layer", this.b.toString());
         snowmanxxxxxxxxx.a("x", snowman);
         snowmanxxxxxxxxx.a("z", snowman);
         snowmanxxxxxxxxx.a("radius", snowman);
         snowmanxxxxxxxxx.a("allowed", snowman);
         throw new e(snowmanxxxxxxxx);
      }
   }

   public cj a(int var1, int var2, int var3, List<ady> var4, Random var5) {
      asc.a();
      int snowman = snowman - snowman >> 2;
      int snowmanx = snowman - snowman >> 2;
      int snowmanxx = snowman + snowman >> 2;
      int snowmanxxx = snowman + snowman >> 2;
      int snowmanxxxx = snowmanxx - snowman + 1;
      int snowmanxxxxx = snowmanxxx - snowmanx + 1;
      int[] snowmanxxxxxx = this.b.a(snowman, snowmanx, snowmanxxxx, snowmanxxxxx);
      cj snowmanxxxxxxx = null;
      int snowmanxxxxxxxx = 0;

      for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowmanxxxx * snowmanxxxxx; snowmanxxxxxxxxx++) {
         int snowmanxxxxxxxxxx = snowman + snowmanxxxxxxxxx % snowmanxxxx << 2;
         int snowmanxxxxxxxxxxx = snowmanx + snowmanxxxxxxxxx / snowmanxxxx << 2;
         ady snowmanxxxxxxxxxxxx = ady.e(snowmanxxxxxx[snowmanxxxxxxxxx]);
         if (snowman.contains(snowmanxxxxxxxxxxxx) && (snowmanxxxxxxx == null || snowman.nextInt(snowmanxxxxxxxx + 1) == 0)) {
            snowmanxxxxxxx = new cj(snowmanxxxxxxxxxx, 0, snowmanxxxxxxxxxxx);
            snowmanxxxxxxxx++;
         }
      }

      return snowmanxxxxxxx;
   }

   public void b() {
      this.d.a();
   }
}
