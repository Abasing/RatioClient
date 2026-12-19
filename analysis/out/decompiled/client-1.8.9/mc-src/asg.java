import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class asg extends ase {
   private static final Logger c = LogManager.getLogger();
   private ase d;

   public asg(long var1, ase var3, ase var4) {
      super(☃);
      this.a = ☃;
      this.d = ☃;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] ☃ = this.a.a(☃ - 1, ☃ - 1, ☃ + 2, ☃ + 2);
      int[] ☃x = this.d.a(☃ - 1, ☃ - 1, ☃ + 2, ☃ + 2);
      int[] ☃xx = asc.a(☃ * ☃);

      for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
         for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
            this.a(☃xxxx + ☃, ☃xxx + ☃);
            int ☃xxxxx = ☃[☃xxxx + 1 + (☃xxx + 1) * (☃ + 2)];
            int ☃xxxxxx = ☃x[☃xxxx + 1 + (☃xxx + 1) * (☃ + 2)];
            boolean ☃xxxxxxx = (☃xxxxxx - 2) % 29 == 0;
            if (☃xxxxx > 255) {
               c.debug("old! " + ☃xxxxx);
            }

            if (☃xxxxx != 0 && ☃xxxxxx >= 2 && (☃xxxxxx - 2) % 29 == 1 && ☃xxxxx < 128) {
               if (ady.e(☃xxxxx + 128) != null) {
                  ☃xx[☃xxxx + ☃xxx * ☃] = ☃xxxxx + 128;
               } else {
                  ☃xx[☃xxxx + ☃xxx * ☃] = ☃xxxxx;
               }
            } else if (this.a(3) != 0 && !☃xxxxxxx) {
               ☃xx[☃xxxx + ☃xxx * ☃] = ☃xxxxx;
            } else {
               int ☃xxxxxxxx = ☃xxxxx;
               if (☃xxxxx == ady.r.az) {
                  ☃xxxxxxxx = ady.G.az;
               } else if (☃xxxxx == ady.t.az) {
                  ☃xxxxxxxx = ady.H.az;
               } else if (☃xxxxx == ady.Q.az) {
                  ☃xxxxxxxx = ady.R.az;
               } else if (☃xxxxx == ady.S.az) {
                  ☃xxxxxxxx = ady.q.az;
               } else if (☃xxxxx == ady.u.az) {
                  ☃xxxxxxxx = ady.I.az;
               } else if (☃xxxxx == ady.V.az) {
                  ☃xxxxxxxx = ady.W.az;
               } else if (☃xxxxx == ady.T.az) {
                  ☃xxxxxxxx = ady.U.az;
               } else if (☃xxxxx == ady.q.az) {
                  if (this.a(3) == 0) {
                     ☃xxxxxxxx = ady.H.az;
                  } else {
                     ☃xxxxxxxx = ady.t.az;
                  }
               } else if (☃xxxxx == ady.B.az) {
                  ☃xxxxxxxx = ady.C.az;
               } else if (☃xxxxx == ady.K.az) {
                  ☃xxxxxxxx = ady.L.az;
               } else if (☃xxxxx == ady.p.az) {
                  ☃xxxxxxxx = ady.N.az;
               } else if (☃xxxxx == ady.s.az) {
                  ☃xxxxxxxx = ady.X.az;
               } else if (☃xxxxx == ady.Y.az) {
                  ☃xxxxxxxx = ady.Z.az;
               } else if (a(☃xxxxx, ady.ab.az)) {
                  ☃xxxxxxxx = ady.aa.az;
               } else if (☃xxxxx == ady.N.az && this.a(3) == 0) {
                  int ☃xxxxxxxxx = this.a(2);
                  if (☃xxxxxxxxx == 0) {
                     ☃xxxxxxxx = ady.q.az;
                  } else {
                     ☃xxxxxxxx = ady.t.az;
                  }
               }

               if (☃xxxxxxx && ☃xxxxxxxx != ☃xxxxx) {
                  if (ady.e(☃xxxxxxxx + 128) != null) {
                     ☃xxxxxxxx += 128;
                  } else {
                     ☃xxxxxxxx = ☃xxxxx;
                  }
               }

               if (☃xxxxxxxx == ☃xxxxx) {
                  ☃xx[☃xxxx + ☃xxx * ☃] = ☃xxxxx;
               } else {
                  int ☃xxxxxxxxx = ☃[☃xxxx + 1 + (☃xxx + 1 - 1) * (☃ + 2)];
                  int ☃xxxxxxxxxx = ☃[☃xxxx + 1 + 1 + (☃xxx + 1) * (☃ + 2)];
                  int ☃xxxxxxxxxxx = ☃[☃xxxx + 1 - 1 + (☃xxx + 1) * (☃ + 2)];
                  int ☃xxxxxxxxxxxx = ☃[☃xxxx + 1 + (☃xxx + 1 + 1) * (☃ + 2)];
                  int ☃xxxxxxxxxxxxx = 0;
                  if (a(☃xxxxxxxxx, ☃xxxxx)) {
                     ☃xxxxxxxxxxxxx++;
                  }

                  if (a(☃xxxxxxxxxx, ☃xxxxx)) {
                     ☃xxxxxxxxxxxxx++;
                  }

                  if (a(☃xxxxxxxxxxx, ☃xxxxx)) {
                     ☃xxxxxxxxxxxxx++;
                  }

                  if (a(☃xxxxxxxxxxxx, ☃xxxxx)) {
                     ☃xxxxxxxxxxxxx++;
                  }

                  if (☃xxxxxxxxxxxxx >= 3) {
                     ☃xx[☃xxxx + ☃xxx * ☃] = ☃xxxxxxxx;
                  } else {
                     ☃xx[☃xxxx + ☃xxx * ☃] = ☃xxxxx;
                  }
               }
            }
         }
      }

      return ☃xx;
   }
}
