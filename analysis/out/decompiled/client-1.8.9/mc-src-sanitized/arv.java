public class arv extends ase {
   public arv(long var1, ase var3) {
      super(snowman);
      this.a = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] snowman = this.a.a(snowman - 1, snowman - 1, snowman + 2, snowman + 2);
      int[] snowmanx = asc.a(snowman * snowman);

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
            this.a(snowmanxxx + snowman, snowmanxx + snowman);
            int snowmanxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1) * (snowman + 2)];
            if (!this.a(snowman, snowmanx, snowmanxxx, snowmanxx, snowman, snowmanxxxx, ady.s.az, ady.J.az)
               && !this.b(snowman, snowmanx, snowmanxxx, snowmanxx, snowman, snowmanxxxx, ady.ab.az, ady.aa.az)
               && !this.b(snowman, snowmanx, snowmanxxx, snowmanxx, snowman, snowmanxxxx, ady.ac.az, ady.aa.az)
               && !this.b(snowman, snowmanx, snowmanxxx, snowmanxx, snowman, snowmanxxxx, ady.V.az, ady.u.az)) {
               if (snowmanxxxx == ady.r.az) {
                  int snowmanxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 - 1) * (snowman + 2)];
                  int snowmanxxxxxx = snowman[snowmanxxx + 1 + 1 + (snowmanxx + 1) * (snowman + 2)];
                  int snowmanxxxxxxx = snowman[snowmanxxx + 1 - 1 + (snowmanxx + 1) * (snowman + 2)];
                  int snowmanxxxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 + 1) * (snowman + 2)];
                  if (snowmanxxxxx != ady.B.az && snowmanxxxxxx != ady.B.az && snowmanxxxxxxx != ady.B.az && snowmanxxxxxxxx != ady.B.az) {
                     snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
                  } else {
                     snowmanx[snowmanxxx + snowmanxx * snowman] = ady.X.az;
                  }
               } else if (snowmanxxxx == ady.v.az) {
                  int snowmanxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 - 1) * (snowman + 2)];
                  int snowmanxxxxxx = snowman[snowmanxxx + 1 + 1 + (snowmanxx + 1) * (snowman + 2)];
                  int snowmanxxxxxxx = snowman[snowmanxxx + 1 - 1 + (snowmanxx + 1) * (snowman + 2)];
                  int snowmanxxxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 + 1) * (snowman + 2)];
                  if (snowmanxxxxx == ady.r.az
                     || snowmanxxxxxx == ady.r.az
                     || snowmanxxxxxxx == ady.r.az
                     || snowmanxxxxxxxx == ady.r.az
                     || snowmanxxxxx == ady.T.az
                     || snowmanxxxxxx == ady.T.az
                     || snowmanxxxxxxx == ady.T.az
                     || snowmanxxxxxxxx == ady.T.az
                     || snowmanxxxxx == ady.B.az
                     || snowmanxxxxxx == ady.B.az
                     || snowmanxxxxxxx == ady.B.az
                     || snowmanxxxxxxxx == ady.B.az) {
                     snowmanx[snowmanxxx + snowmanxx * snowman] = ady.q.az;
                  } else if (snowmanxxxxx != ady.K.az && snowmanxxxxxxxx != ady.K.az && snowmanxxxxxx != ady.K.az && snowmanxxxxxxx != ady.K.az) {
                     snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
                  } else {
                     snowmanx[snowmanxxx + snowmanxx * snowman] = ady.M.az;
                  }
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
               }
            }
         }
      }

      return snowmanx;
   }

   private boolean a(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!a(snowman, snowman)) {
         return false;
      } else {
         int snowman = snowman[snowman + 1 + (snowman + 1 - 1) * (snowman + 2)];
         int snowmanx = snowman[snowman + 1 + 1 + (snowman + 1) * (snowman + 2)];
         int snowmanxx = snowman[snowman + 1 - 1 + (snowman + 1) * (snowman + 2)];
         int snowmanxxx = snowman[snowman + 1 + (snowman + 1 + 1) * (snowman + 2)];
         if (this.b(snowman, snowman) && this.b(snowmanx, snowman) && this.b(snowmanxx, snowman) && this.b(snowmanxxx, snowman)) {
            snowman[snowman + snowman * snowman] = snowman;
         } else {
            snowman[snowman + snowman * snowman] = snowman;
         }

         return true;
      }
   }

   private boolean b(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (snowman != snowman) {
         return false;
      } else {
         int snowman = snowman[snowman + 1 + (snowman + 1 - 1) * (snowman + 2)];
         int snowmanx = snowman[snowman + 1 + 1 + (snowman + 1) * (snowman + 2)];
         int snowmanxx = snowman[snowman + 1 - 1 + (snowman + 1) * (snowman + 2)];
         int snowmanxxx = snowman[snowman + 1 + (snowman + 1 + 1) * (snowman + 2)];
         if (a(snowman, snowman) && a(snowmanx, snowman) && a(snowmanxx, snowman) && a(snowmanxxx, snowman)) {
            snowman[snowman + snowman * snowman] = snowman;
         } else {
            snowman[snowman + snowman * snowman] = snowman;
         }

         return true;
      }
   }

   private boolean b(int var1, int var2) {
      if (a(snowman, snowman)) {
         return true;
      } else {
         ady snowman = ady.e(snowman);
         ady snowmanx = ady.e(snowman);
         if (snowman != null && snowmanx != null) {
            ady.b snowmanxx = snowman.m();
            ady.b snowmanxxx = snowmanx.m();
            return snowmanxx == snowmanxxx || snowmanxx == ady.b.c || snowmanxxx == ady.b.c;
         } else {
            return false;
         }
      }
   }
}
