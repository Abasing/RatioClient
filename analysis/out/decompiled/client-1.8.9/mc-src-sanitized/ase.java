import java.util.concurrent.Callable;

public abstract class ase {
   private long c;
   protected ase a;
   private long d;
   protected long b;

   public static ase[] a(long var0, adr var2, String var3) {
      ase snowman = new asd(1L);
      snowman = new asa(2000L, snowman);
      snowman = new ars(1L, snowman);
      snowman = new asr(2001L, snowman);
      snowman = new ars(2L, snowman);
      snowman = new ars(50L, snowman);
      snowman = new ars(70L, snowman);
      snowman = new ash(2L, snowman);
      snowman = new aru(2L, snowman);
      snowman = new ars(3L, snowman);
      snowman = new arr(2L, snowman, arr.a.a);
      snowman = new arr(2L, snowman, arr.a.b);
      snowman = new arr(3L, snowman, arr.a.c);
      snowman = new asr(2002L, snowman);
      snowman = new asr(2003L, snowman);
      snowman = new ars(4L, snowman);
      snowman = new art(5L, snowman);
      snowman = new arq(4L, snowman);
      snowman = asr.b(1000L, snowman, 0);
      ant snowmanx = null;
      int snowmanxx = 4;
      int snowmanxxx = snowmanxx;
      if (snowman == adr.f && snowman.length() > 0) {
         snowmanx = ant.a.a(snowman).b();
         snowmanxx = snowmanx.G;
         snowmanxxx = snowmanx.H;
      }

      if (snowman == adr.d) {
         snowmanxx = 6;
      }

      ase var8 = asr.b(1000L, snowman, 0);
      ase var32 = new asi(100L, var8);
      ase var9 = new arw(200L, snowman, snowman, snowman);
      ase var37 = asr.b(1000L, var9, 2);
      ase var38 = new arv(1000L, var37);
      ase var10 = asr.b(1000L, var32, 2);
      ase var39 = new asg(1000L, var38, var10);
      var8 = asr.b(1000L, var32, 2);
      var8 = asr.b(1000L, var8, snowmanxxx);
      ase var35 = new asj(1L, var8);
      ase var36 = new asm(1000L, var35);
      var9 = new asf(1001L, var39);

      for (int snowmanxxxx = 0; snowmanxxxx < snowmanxx; snowmanxxxx++) {
         var9 = new asr(1000 + snowmanxxxx, var9);
         if (snowmanxxxx == 0) {
            var9 = new ars(3L, var9);
         }

         if (snowmanxxxx == 1 || snowmanxx == 1) {
            var9 = new asl(1000L, var9);
         }
      }

      ase var41 = new asm(1000L, var9);
      ase var42 = new ask(100L, var41, var36);
      ase snowmanxxxx = new asq(10L, var42);
      var42.a(snowman);
      snowmanxxxx.a(snowman);
      return new ase[]{var42, snowmanxxxx, var42};
   }

   public ase(long var1) {
      this.b = snowman;
      this.b = this.b * (this.b * 6364136223846793005L + 1442695040888963407L);
      this.b += snowman;
      this.b = this.b * (this.b * 6364136223846793005L + 1442695040888963407L);
      this.b += snowman;
      this.b = this.b * (this.b * 6364136223846793005L + 1442695040888963407L);
      this.b += snowman;
   }

   public void a(long var1) {
      this.c = snowman;
      if (this.a != null) {
         this.a.a(snowman);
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
      this.d += snowman;
      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d += snowman;
      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d += snowman;
      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d += snowman;
   }

   protected int a(int var1) {
      int snowman = (int)((this.d >> 24) % snowman);
      if (snowman < 0) {
         snowman += snowman;
      }

      this.d = this.d * (this.d * 6364136223846793005L + 1442695040888963407L);
      this.d = this.d + this.c;
      return snowman;
   }

   public abstract int[] a(int var1, int var2, int var3, int var4);

   protected static boolean a(int var0, int var1) {
      if (snowman == snowman) {
         return true;
      } else if (snowman != ady.ab.az && snowman != ady.ac.az) {
         final ady snowman = ady.e(snowman);
         final ady snowmanx = ady.e(snowman);

         try {
            return snowman != null && snowmanx != null ? snowman.a(snowmanx) : false;
         } catch (Throwable var7) {
            b snowmanxx = b.a(var7, "Comparing biomes");
            c snowmanxxx = snowmanxx.a("Biomes being compared");
            snowmanxxx.a("Biome A ID", snowman);
            snowmanxxx.a("Biome B ID", snowman);
            snowmanxxx.a("Biome A", new Callable<String>() {
               public String a() throws Exception {
                  return String.valueOf(snowman);
               }
            });
            snowmanxxx.a("Biome B", new Callable<String>() {
               public String a() throws Exception {
                  return String.valueOf(snowman);
               }
            });
            throw new e(snowmanxx);
         }
      } else {
         return snowman == ady.ab.az || snowman == ady.ac.az;
      }
   }

   protected static boolean b(int var0) {
      return snowman == ady.p.az || snowman == ady.N.az || snowman == ady.z.az;
   }

   protected int a(int... var1) {
      return snowman[this.a(snowman.length)];
   }

   protected int b(int var1, int var2, int var3, int var4) {
      if (snowman == snowman && snowman == snowman) {
         return snowman;
      } else if (snowman == snowman && snowman == snowman) {
         return snowman;
      } else if (snowman == snowman && snowman == snowman) {
         return snowman;
      } else if (snowman == snowman && snowman == snowman) {
         return snowman;
      } else if (snowman == snowman && snowman != snowman) {
         return snowman;
      } else if (snowman == snowman && snowman != snowman) {
         return snowman;
      } else if (snowman == snowman && snowman != snowman) {
         return snowman;
      } else if (snowman == snowman && snowman != snowman) {
         return snowman;
      } else if (snowman == snowman && snowman != snowman) {
         return snowman;
      } else {
         return snowman == snowman && snowman != snowman ? snowman : this.a(snowman, snowman, snowman, snowman);
      }
   }
}
