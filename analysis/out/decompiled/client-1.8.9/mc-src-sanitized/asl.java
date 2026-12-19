public class asl extends ase {
   public asl(long var1, ase var3) {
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
            ady snowmanxxxxx = ady.e(snowmanxxxx);
            if (snowmanxxxx == ady.D.az) {
               int snowmanxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 - 1) * (snowman + 2)];
               int snowmanxxxxxxx = snowman[snowmanxxx + 1 + 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxx = snowman[snowmanxxx + 1 - 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 + 1) * (snowman + 2)];
               if (snowmanxxxxxx != ady.p.az && snowmanxxxxxxx != ady.p.az && snowmanxxxxxxxx != ady.p.az && snowmanxxxxxxxxx != ady.p.az) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.E.az;
               }
            } else if (snowmanxxxxx != null && snowmanxxxxx.l() == aej.class) {
               int snowmanxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 - 1) * (snowman + 2)];
               int snowmanxxxxxxx = snowman[snowmanxxx + 1 + 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxx = snowman[snowmanxxx + 1 - 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 + 1) * (snowman + 2)];
               if (!this.c(snowmanxxxxxx) || !this.c(snowmanxxxxxxx) || !this.c(snowmanxxxxxxxx) || !this.c(snowmanxxxxxxxxx)) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.M.az;
               } else if (!b(snowmanxxxxxx) && !b(snowmanxxxxxxx) && !b(snowmanxxxxxxxx) && !b(snowmanxxxxxxxxx)) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.F.az;
               }
            } else if (snowmanxxxx == ady.s.az || snowmanxxxx == ady.X.az || snowmanxxxx == ady.J.az) {
               this.a(snowman, snowmanx, snowmanxxx, snowmanxx, snowman, snowmanxxxx, ady.O.az);
            } else if (snowmanxxxxx != null && snowmanxxxxx.j()) {
               this.a(snowman, snowmanx, snowmanxxx, snowmanxx, snowman, snowmanxxxx, ady.P.az);
            } else if (snowmanxxxx == ady.aa.az || snowmanxxxx == ady.ab.az) {
               int snowmanxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 - 1) * (snowman + 2)];
               int snowmanxxxxxxx = snowman[snowmanxxx + 1 + 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxx = snowman[snowmanxxx + 1 - 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 + 1) * (snowman + 2)];
               if (b(snowmanxxxxxx) || b(snowmanxxxxxxx) || b(snowmanxxxxxxxx) || b(snowmanxxxxxxxxx)) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
               } else if (this.d(snowmanxxxxxx) && this.d(snowmanxxxxxxx) && this.d(snowmanxxxxxxxx) && this.d(snowmanxxxxxxxxx)) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.r.az;
               }
            } else if (snowmanxxxx != ady.p.az && snowmanxxxx != ady.N.az && snowmanxxxx != ady.w.az && snowmanxxxx != ady.v.az) {
               int snowmanxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 - 1) * (snowman + 2)];
               int snowmanxxxxxxx = snowman[snowmanxxx + 1 + 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxx = snowman[snowmanxxx + 1 - 1 + (snowmanxx + 1) * (snowman + 2)];
               int snowmanxxxxxxxxx = snowman[snowmanxxx + 1 + (snowmanxx + 1 + 1) * (snowman + 2)];
               if (!b(snowmanxxxxxx) && !b(snowmanxxxxxxx) && !b(snowmanxxxxxxxx) && !b(snowmanxxxxxxxxx)) {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
               } else {
                  snowmanx[snowmanxxx + snowmanxx * snowman] = ady.F.az;
               }
            } else {
               snowmanx[snowmanxxx + snowmanxx * snowman] = snowmanxxxx;
            }
         }
      }

      return snowmanx;
   }

   private void a(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7) {
      if (b(snowman)) {
         snowman[snowman + snowman * snowman] = snowman;
      } else {
         int snowman = snowman[snowman + 1 + (snowman + 1 - 1) * (snowman + 2)];
         int snowmanx = snowman[snowman + 1 + 1 + (snowman + 1) * (snowman + 2)];
         int snowmanxx = snowman[snowman + 1 - 1 + (snowman + 1) * (snowman + 2)];
         int snowmanxxx = snowman[snowman + 1 + (snowman + 1 + 1) * (snowman + 2)];
         if (!b(snowman) && !b(snowmanx) && !b(snowmanxx) && !b(snowmanxxx)) {
            snowman[snowman + snowman * snowman] = snowman;
         } else {
            snowman[snowman + snowman * snowman] = snowman;
         }
      }
   }

   private boolean c(int var1) {
      return ady.e(snowman) != null && ady.e(snowman).l() == aej.class ? true : snowman == ady.M.az || snowman == ady.K.az || snowman == ady.L.az || snowman == ady.t.az || snowman == ady.u.az || b(snowman);
   }

   private boolean d(int var1) {
      return ady.e(snowman) instanceof aek;
   }
}
