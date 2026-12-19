import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class asg extends ase {
   private static final Logger c = LogManager.getLogger();
   private ase d;

   public asg(long var1, ase var3, ase var4) {
      super(snowman);
      this.a = snowman;
      this.d = snowman;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] snowman = this.a.a(snowman - 1, snowman - 1, snowman + 2, snowman + 2);
      int[] snowmanx = this.d.a(snowman - 1, snowman - 1, snowman + 2, snowman + 2);
      int[] snowmanxx = asc.a(snowman * snowman);

      for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
         for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
            this.a(snowmanxxxx + snowman, snowmanxxx + snowman);
            int snowmanxxxxx = snowman[snowmanxxxx + 1 + (snowmanxxx + 1) * (snowman + 2)];
            int snowmanxxxxxx = snowmanx[snowmanxxxx + 1 + (snowmanxxx + 1) * (snowman + 2)];
            boolean snowmanxxxxxxx = (snowmanxxxxxx - 2) % 29 == 0;
            if (snowmanxxxxx > 255) {
               c.debug("old! " + snowmanxxxxx);
            }

            if (snowmanxxxxx != 0 && snowmanxxxxxx >= 2 && (snowmanxxxxxx - 2) % 29 == 1 && snowmanxxxxx < 128) {
               if (ady.e(snowmanxxxxx + 128) != null) {
                  snowmanxx[snowmanxxxx + snowmanxxx * snowman] = snowmanxxxxx + 128;
               } else {
                  snowmanxx[snowmanxxxx + snowmanxxx * snowman] = snowmanxxxxx;
               }
            } else if (this.a(3) != 0 && !snowmanxxxxxxx) {
               snowmanxx[snowmanxxxx + snowmanxxx * snowman] = snowmanxxxxx;
            } else {
               int snowmanxxxxxxxx = snowmanxxxxx;
               if (snowmanxxxxx == ady.r.az) {
                  snowmanxxxxxxxx = ady.G.az;
               } else if (snowmanxxxxx == ady.t.az) {
                  snowmanxxxxxxxx = ady.H.az;
               } else if (snowmanxxxxx == ady.Q.az) {
                  snowmanxxxxxxxx = ady.R.az;
               } else if (snowmanxxxxx == ady.S.az) {
                  snowmanxxxxxxxx = ady.q.az;
               } else if (snowmanxxxxx == ady.u.az) {
                  snowmanxxxxxxxx = ady.I.az;
               } else if (snowmanxxxxx == ady.V.az) {
                  snowmanxxxxxxxx = ady.W.az;
               } else if (snowmanxxxxx == ady.T.az) {
                  snowmanxxxxxxxx = ady.U.az;
               } else if (snowmanxxxxx == ady.q.az) {
                  if (this.a(3) == 0) {
                     snowmanxxxxxxxx = ady.H.az;
                  } else {
                     snowmanxxxxxxxx = ady.t.az;
                  }
               } else if (snowmanxxxxx == ady.B.az) {
                  snowmanxxxxxxxx = ady.C.az;
               } else if (snowmanxxxxx == ady.K.az) {
                  snowmanxxxxxxxx = ady.L.az;
               } else if (snowmanxxxxx == ady.p.az) {
                  snowmanxxxxxxxx = ady.N.az;
               } else if (snowmanxxxxx == ady.s.az) {
                  snowmanxxxxxxxx = ady.X.az;
               } else if (snowmanxxxxx == ady.Y.az) {
                  snowmanxxxxxxxx = ady.Z.az;
               } else if (a(snowmanxxxxx, ady.ab.az)) {
                  snowmanxxxxxxxx = ady.aa.az;
               } else if (snowmanxxxxx == ady.N.az && this.a(3) == 0) {
                  int snowmanxxxxxxxxx = this.a(2);
                  if (snowmanxxxxxxxxx == 0) {
                     snowmanxxxxxxxx = ady.q.az;
                  } else {
                     snowmanxxxxxxxx = ady.t.az;
                  }
               }

               if (snowmanxxxxxxx && snowmanxxxxxxxx != snowmanxxxxx) {
                  if (ady.e(snowmanxxxxxxxx + 128) != null) {
                     snowmanxxxxxxxx += 128;
                  } else {
                     snowmanxxxxxxxx = snowmanxxxxx;
                  }
               }

               if (snowmanxxxxxxxx == snowmanxxxxx) {
                  snowmanxx[snowmanxxxx + snowmanxxx * snowman] = snowmanxxxxx;
               } else {
                  int snowmanxxxxxxxxx = snowman[snowmanxxxx + 1 + (snowmanxxx + 1 - 1) * (snowman + 2)];
                  int snowmanxxxxxxxxxx = snowman[snowmanxxxx + 1 + 1 + (snowmanxxx + 1) * (snowman + 2)];
                  int snowmanxxxxxxxxxxx = snowman[snowmanxxxx + 1 - 1 + (snowmanxxx + 1) * (snowman + 2)];
                  int snowmanxxxxxxxxxxxx = snowman[snowmanxxxx + 1 + (snowmanxxx + 1 + 1) * (snowman + 2)];
                  int snowmanxxxxxxxxxxxxx = 0;
                  if (a(snowmanxxxxxxxxx, snowmanxxxxx)) {
                     snowmanxxxxxxxxxxxxx++;
                  }

                  if (a(snowmanxxxxxxxxxx, snowmanxxxxx)) {
                     snowmanxxxxxxxxxxxxx++;
                  }

                  if (a(snowmanxxxxxxxxxxx, snowmanxxxxx)) {
                     snowmanxxxxxxxxxxxxx++;
                  }

                  if (a(snowmanxxxxxxxxxxxx, snowmanxxxxx)) {
                     snowmanxxxxxxxxxxxxx++;
                  }

                  if (snowmanxxxxxxxxxxxxx >= 3) {
                     snowmanxx[snowmanxxxx + snowmanxxx * snowman] = snowmanxxxxxxxx;
                  } else {
                     snowmanxx[snowmanxxxx + snowmanxxx * snowman] = snowmanxxxxx;
                  }
               }
            }
         }
      }

      return snowmanxx;
   }
}
