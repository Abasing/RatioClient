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
      this.f = ☃;
      ase[] ☃ = ase.a(☃, ☃, ☃);
      this.b = ☃[0];
      this.c = ☃[1];
   }

   public aec(adm var1) {
      this(☃.J(), ☃.P().u(), ☃.P().B());
   }

   public List<ady> a() {
      return this.e;
   }

   public ady a(cj var1) {
      return this.a(☃, null);
   }

   public ady a(cj var1, ady var2) {
      return this.d.a(☃.n(), ☃.p(), ☃);
   }

   public float[] a(float[] var1, int var2, int var3, int var4, int var5) {
      asc.a();
      if (☃ == null || ☃.length < ☃ * ☃) {
         ☃ = new float[☃ * ☃];
      }

      int[] ☃ = this.c.a(☃, ☃, ☃, ☃);

      for (int ☃x = 0; ☃x < ☃ * ☃; ☃x++) {
         try {
            float ☃xx = ady.a(☃[☃x], ady.ad).h() / 65536.0F;
            if (☃xx > 1.0F) {
               ☃xx = 1.0F;
            }

            ☃[☃x] = ☃xx;
         } catch (Throwable var11) {
            b ☃xx = b.a(var11, "Invalid Biome id");
            c ☃xxx = ☃xx.a("DownfallBlock");
            ☃xxx.a("biome id", ☃x);
            ☃xxx.a("downfalls[] size", ☃.length);
            ☃xxx.a("x", ☃);
            ☃xxx.a("z", ☃);
            ☃xxx.a("w", ☃);
            ☃xxx.a("h", ☃);
            throw new e(☃xx);
         }
      }

      return ☃;
   }

   public float a(float var1, int var2) {
      return ☃;
   }

   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5) {
      asc.a();
      if (☃ == null || ☃.length < ☃ * ☃) {
         ☃ = new ady[☃ * ☃];
      }

      int[] ☃ = this.b.a(☃, ☃, ☃, ☃);

      try {
         for (int ☃x = 0; ☃x < ☃ * ☃; ☃x++) {
            ☃[☃x] = ady.a(☃[☃x], ady.ad);
         }

         return ☃;
      } catch (Throwable var10) {
         b ☃x = b.a(var10, "Invalid Biome id");
         c ☃xx = ☃x.a("RawBiomeBlock");
         ☃xx.a("biomes[] size", ☃.length);
         ☃xx.a("x", ☃);
         ☃xx.a("z", ☃);
         ☃xx.a("w", ☃);
         ☃xx.a("h", ☃);
         throw new e(☃x);
      }
   }

   public ady[] b(ady[] var1, int var2, int var3, int var4, int var5) {
      return this.a(☃, ☃, ☃, ☃, ☃, true);
   }

   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5, boolean var6) {
      asc.a();
      if (☃ == null || ☃.length < ☃ * ☃) {
         ☃ = new ady[☃ * ☃];
      }

      if (☃ && ☃ == 16 && ☃ == 16 && (☃ & 15) == 0 && (☃ & 15) == 0) {
         ady[] ☃ = this.d.c(☃, ☃);
         System.arraycopy(☃, 0, ☃, 0, ☃ * ☃);
         return ☃;
      } else {
         int[] ☃ = this.c.a(☃, ☃, ☃, ☃);

         for (int ☃x = 0; ☃x < ☃ * ☃; ☃x++) {
            ☃[☃x] = ady.a(☃[☃x], ady.ad);
         }

         return ☃;
      }
   }

   public boolean a(int var1, int var2, int var3, List<ady> var4) {
      asc.a();
      int ☃ = ☃ - ☃ >> 2;
      int ☃x = ☃ - ☃ >> 2;
      int ☃xx = ☃ + ☃ >> 2;
      int ☃xxx = ☃ + ☃ >> 2;
      int ☃xxxx = ☃xx - ☃ + 1;
      int ☃xxxxx = ☃xxx - ☃x + 1;
      int[] ☃xxxxxx = this.b.a(☃, ☃x, ☃xxxx, ☃xxxxx);

      try {
         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxx * ☃xxxxx; ☃xxxxxxx++) {
            ady ☃xxxxxxxx = ady.e(☃xxxxxx[☃xxxxxxx]);
            if (!☃.contains(☃xxxxxxxx)) {
               return false;
            }
         }

         return true;
      } catch (Throwable var15) {
         b ☃xxxxxxxx = b.a(var15, "Invalid Biome id");
         c ☃xxxxxxxxx = ☃xxxxxxxx.a("Layer");
         ☃xxxxxxxxx.a("Layer", this.b.toString());
         ☃xxxxxxxxx.a("x", ☃);
         ☃xxxxxxxxx.a("z", ☃);
         ☃xxxxxxxxx.a("radius", ☃);
         ☃xxxxxxxxx.a("allowed", ☃);
         throw new e(☃xxxxxxxx);
      }
   }

   public cj a(int var1, int var2, int var3, List<ady> var4, Random var5) {
      asc.a();
      int ☃ = ☃ - ☃ >> 2;
      int ☃x = ☃ - ☃ >> 2;
      int ☃xx = ☃ + ☃ >> 2;
      int ☃xxx = ☃ + ☃ >> 2;
      int ☃xxxx = ☃xx - ☃ + 1;
      int ☃xxxxx = ☃xxx - ☃x + 1;
      int[] ☃xxxxxx = this.b.a(☃, ☃x, ☃xxxx, ☃xxxxx);
      cj ☃xxxxxxx = null;
      int ☃xxxxxxxx = 0;

      for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < ☃xxxx * ☃xxxxx; ☃xxxxxxxxx++) {
         int ☃xxxxxxxxxx = ☃ + ☃xxxxxxxxx % ☃xxxx << 2;
         int ☃xxxxxxxxxxx = ☃x + ☃xxxxxxxxx / ☃xxxx << 2;
         ady ☃xxxxxxxxxxxx = ady.e(☃xxxxxx[☃xxxxxxxxx]);
         if (☃.contains(☃xxxxxxxxxxxx) && (☃xxxxxxx == null || ☃.nextInt(☃xxxxxxxx + 1) == 0)) {
            ☃xxxxxxx = new cj(☃xxxxxxxxxx, 0, ☃xxxxxxxxxxx);
            ☃xxxxxxxx++;
         }
      }

      return ☃xxxxxxx;
   }

   public void b() {
      this.d.a();
   }
}
