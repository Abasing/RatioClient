import java.util.concurrent.Callable;

public abstract class ase {
   private long c;
   protected ase a;
   private long d;
   protected long b;

   public static ase[] a(long var0, adr var2, String var3) {
      ase ☃ = new asd(1L);
      ☃ = new asa(2000L, ☃);
      ☃ = new ars(1L, ☃);
      ☃ = new asr(2001L, ☃);
      ☃ = new ars(2L, ☃);
      ☃ = new ars(50L, ☃);
      ☃ = new ars(70L, ☃);
      ☃ = new ash(2L, ☃);
      ☃ = new aru(2L, ☃);
      ☃ = new ars(3L, ☃);
      ☃ = new arr(2L, ☃, arr.a.a);
      ☃ = new arr(2L, ☃, arr.a.b);
      ☃ = new arr(3L, ☃, arr.a.c);
      ☃ = new asr(2002L, ☃);
      ☃ = new asr(2003L, ☃);
      ☃ = new ars(4L, ☃);
      ☃ = new art(5L, ☃);
      ☃ = new arq(4L, ☃);
      ☃ = asr.b(1000L, ☃, 0);
      ant ☃x = null;
      int ☃xx = 4;
      int ☃xxx = ☃xx;
      if (☃ == adr.f && ☃.length() > 0) {
         ☃x = ant.a.a(☃).b();
         ☃xx = ☃x.G;
         ☃xxx = ☃x.H;
      }

      if (☃ == adr.d) {
         ☃xx = 6;
      }

      ase var8 = asr.b(1000L, ☃, 0);
      ase var32 = new asi(100L, var8);
      ase var9 = new arw(200L, ☃, ☃, ☃);
      ase var37 = asr.b(1000L, var9, 2);
      ase var38 = new arv(1000L, var37);
      ase var10 = asr.b(1000L, var32, 2);
      ase var39 = new asg(1000L, var38, var10);
      var8 = asr.b(1000L, var32, 2);
      var8 = asr.b(1000L, var8, ☃xxx);
      ase var35 = new asj(1L, var8);
      ase var36 = new asm(1000L, var35);
      var9 = new asf(1001L, var39);

      for (int ☃xxxx = 0; ☃xxxx < ☃xx; ☃xxxx++) {
         var9 = new asr(1000 + ☃xxxx, var9);
         if (☃xxxx == 0) {
            var9 = new ars(3L, var9);
         }

         if (☃xxxx == 1 || ☃xx == 1) {
            var9 = new asl(1000L, var9);
         }
      }

      ase var41 = new asm(1000L, var9);
      ase var42 = new ask(100L, var41, var36);
      ase ☃xxxx = new asq(10L, var42);
      var42.a(☃);
      ☃xxxx.a(☃);
      return new ase[]{var42, ☃xxxx, var42};
   }

   public ase(long var1) {
      this.b = ☃;
      this.b = this.b * (this.b * 6364136223846793005L + 1442695040888963407L);
      this.b += ☃;
      this.b = this.b * (this.b * 6364136223846793005L + 1442695040888963407L);
      this.b += ☃;
      this.b = this.b * (this.b * 6364136223846793005L + 1442695040888963407L);
      this.b += ☃;
   }

   public void a(long var1) {
      this.c = ☃;
      if (this.a != null) {
         this.a.a(☃);
      }

      this.c = this.c * (this.c * 6364136223846793005L + 1442695040888963407L);
      this.c = this.c + this.b;
      this.c = this.c * (this.c * 6364136223846793005L + 1442695040888963407L);
      this.c = this.c + this.b;
      this.c = this.c * (this.c * 6364136223846793005L + 1442695040888963407L);
      this.c = this.c + this.b;
   }

   public void a(long var1, long var3) {
      this.d = this.c;
      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d += ☃;
      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d += ☃;
      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d += ☃;
      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d += ☃;
   }

   protected int a(int var1) {
      int ☃ = (int)((this.d >> 24) % ☃);
      if (☃ < 0) {
         ☃ += ☃;
      }

      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d = this.d + this.c;
      return ☃;
   }

   public abstract int[] a(int var1, int var2, int var3, int var4);

   protected static boolean a(int var0, int var1) {
      if (☃ == ☃) {
         return true;
      } else if (☃ != ady.ab.az && ☃ != ady.ac.az) {
         final ady ☃ = ady.e(☃);
         final ady ☃x = ady.e(☃);

         try {
            return ☃ != null && ☃x != null ? ☃.a(☃x) : false;
         } catch (Throwable var7) {
            b ☃xx = b.a(var7, "Comparing biomes");
            c ☃xxx = ☃xx.a("Biomes being compared");
            ☃xxx.a("Biome A ID", ☃);
            ☃xxx.a("Biome B ID", ☃);
            ☃xxx.a("Biome A", new Callable<String>() {
               public String a() throws Exception {
                  return String.valueOf(☃);
               }
            });
            ☃xxx.a("Biome B", new Callable<String>() {
               public String a() throws Exception {
                  return String.valueOf(☃);
               }
            });
            throw new e(☃xx);
         }
      } else {
         return ☃ == ady.ab.az || ☃ == ady.ac.az;
      }
   }

   protected static boolean b(int var0) {
      return ☃ == ady.p.az || ☃ == ady.N.az || ☃ == ady.z.az;
   }

   protected int a(int... var1) {
      return ☃[this.a(☃.length)];
   }

   protected int b(int var1, int var2, int var3, int var4) {
      if (☃ == ☃ && ☃ == ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ == ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ == ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ == ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ != ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ != ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ != ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ != ☃) {
         return ☃;
      } else if (☃ == ☃ && ☃ != ☃) {
         return ☃;
      } else {
         return ☃ == ☃ && ☃ != ☃ ? ☃ : this.a(☃, ☃, ☃, ☃);
      }
   }
}
