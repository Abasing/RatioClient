public class bga {
   protected final bfr a;
   protected final adm b;
   protected int c;
   protected int d;
   protected int e;
   public bht[] f;

   public bga(adm var1, int var2, bfr var3, bhu var4) {
      this.a = snowman;
      this.b = snowman;
      this.a(snowman);
      this.a(snowman);
   }

   protected void a(bhu var1) {
      int snowman = this.d * this.c * this.e;
      this.f = new bht[snowman];
      int snowmanx = 0;

      for (int snowmanxx = 0; snowmanxx < this.d; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < this.c; snowmanxxx++) {
            for (int snowmanxxxx = 0; snowmanxxxx < this.e; snowmanxxxx++) {
               int snowmanxxxxx = (snowmanxxxx * this.c + snowmanxxx) * this.d + snowmanxx;
               cj snowmanxxxxxx = new cj(snowmanxx * 16, snowmanxxx * 16, snowmanxxxx * 16);
               this.f[snowmanxxxxx] = snowman.a(this.b, this.a, snowmanxxxxxx, snowmanx++);
            }
         }
      }
   }

   public void a() {
      for (bht snowman : this.f) {
         snowman.a();
      }
   }

   protected void a(int var1) {
      int snowman = snowman * 2 + 1;
      this.d = snowman;
      this.c = 16;
      this.e = snowman;
   }

   public void a(double var1, double var3) {
      int snowman = ns.c(snowman) - 8;
      int snowmanx = ns.c(snowman) - 8;
      int snowmanxx = this.d * 16;

      for (int snowmanxxx = 0; snowmanxxx < this.d; snowmanxxx++) {
         int snowmanxxxx = this.a(snowman, snowmanxx, snowmanxxx);

         for (int snowmanxxxxx = 0; snowmanxxxxx < this.e; snowmanxxxxx++) {
            int snowmanxxxxxx = this.a(snowmanx, snowmanxx, snowmanxxxxx);

            for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < this.c; snowmanxxxxxxx++) {
               int snowmanxxxxxxxx = snowmanxxxxxxx * 16;
               bht snowmanxxxxxxxxx = this.f[(snowmanxxxxx * this.c + snowmanxxxxxxx) * this.d + snowmanxxx];
               cj snowmanxxxxxxxxxx = new cj(snowmanxxxx, snowmanxxxxxxxx, snowmanxxxxxx);
               if (!snowmanxxxxxxxxxx.equals(snowmanxxxxxxxxx.j())) {
                  snowmanxxxxxxxxx.a(snowmanxxxxxxxxxx);
               }
            }
         }
      }
   }

   private int a(int var1, int var2, int var3) {
      int snowman = snowman * 16;
      int snowmanx = snowman - snowman + snowman / 2;
      if (snowmanx < 0) {
         snowmanx -= snowman - 1;
      }

      return snowman - snowmanx / snowman * snowman;
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      int snowman = ns.a(snowman, 16);
      int snowmanx = ns.a(snowman, 16);
      int snowmanxx = ns.a(snowman, 16);
      int snowmanxxx = ns.a(snowman, 16);
      int snowmanxxxx = ns.a(snowman, 16);
      int snowmanxxxxx = ns.a(snowman, 16);

      for (int snowmanxxxxxx = snowman; snowmanxxxxxx <= snowmanxxx; snowmanxxxxxx++) {
         int snowmanxxxxxxx = snowmanxxxxxx % this.d;
         if (snowmanxxxxxxx < 0) {
            snowmanxxxxxxx += this.d;
         }

         for (int snowmanxxxxxxxx = snowmanx; snowmanxxxxxxxx <= snowmanxxxx; snowmanxxxxxxxx++) {
            int snowmanxxxxxxxxx = snowmanxxxxxxxx % this.c;
            if (snowmanxxxxxxxxx < 0) {
               snowmanxxxxxxxxx += this.c;
            }

            for (int snowmanxxxxxxxxxx = snowmanxx; snowmanxxxxxxxxxx <= snowmanxxxxx; snowmanxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx % this.e;
               if (snowmanxxxxxxxxxxx < 0) {
                  snowmanxxxxxxxxxxx += this.e;
               }

               int snowmanxxxxxxxxxxxx = (snowmanxxxxxxxxxxx * this.c + snowmanxxxxxxxxx) * this.d + snowmanxxxxxxx;
               bht snowmanxxxxxxxxxxxxx = this.f[snowmanxxxxxxxxxxxx];
               snowmanxxxxxxxxxxxxx.a(true);
            }
         }
      }
   }

   protected bht a(cj var1) {
      int snowman = ns.a(snowman.n(), 16);
      int snowmanx = ns.a(snowman.o(), 16);
      int snowmanxx = ns.a(snowman.p(), 16);
      if (snowmanx >= 0 && snowmanx < this.c) {
         snowman %= this.d;
         if (snowman < 0) {
            snowman += this.d;
         }

         snowmanxx %= this.e;
         if (snowmanxx < 0) {
            snowmanxx += this.e;
         }

         int snowmanxxx = (snowmanxx * this.c + snowmanx) * this.d + snowman;
         return this.f[snowmanxxx];
      } else {
         return null;
      }
   }
}
