public class arv extends ase {
   public arv(long var1, ase var3) {
      super(☃);
      this.a = ☃;
   }

   @Override
   public int[] a(int var1, int var2, int var3, int var4) {
      int[] ☃ = this.a.a(☃ - 1, ☃ - 1, ☃ + 2, ☃ + 2);
      int[] ☃x = asc.a(☃ * ☃);

      for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
            this.a(☃xxx + ☃, ☃xx + ☃);
            int ☃xxxx = ☃[☃xxx + 1 + (☃xx + 1) * (☃ + 2)];
            if (!this.a(☃, ☃x, ☃xxx, ☃xx, ☃, ☃xxxx, ady.s.az, ady.J.az)
               && !this.b(☃, ☃x, ☃xxx, ☃xx, ☃, ☃xxxx, ady.ab.az, ady.aa.az)
               && !this.b(☃, ☃x, ☃xxx, ☃xx, ☃, ☃xxxx, ady.ac.az, ady.aa.az)
               && !this.b(☃, ☃x, ☃xxx, ☃xx, ☃, ☃xxxx, ady.V.az, ady.u.az)) {
               if (☃xxxx == ady.r.az) {
                  int ☃xxxxx = ☃[☃xxx + 1 + (☃xx + 1 - 1) * (☃ + 2)];
                  int ☃xxxxxx = ☃[☃xxx + 1 + 1 + (☃xx + 1) * (☃ + 2)];
                  int ☃xxxxxxx = ☃[☃xxx + 1 - 1 + (☃xx + 1) * (☃ + 2)];
                  int ☃xxxxxxxx = ☃[☃xxx + 1 + (☃xx + 1 + 1) * (☃ + 2)];
                  if (☃xxxxx != ady.B.az && ☃xxxxxx != ady.B.az && ☃xxxxxxx != ady.B.az && ☃xxxxxxxx != ady.B.az) {
                     ☃x[☃xxx + ☃xx * ☃] = ☃xxxx;
                  } else {
                     ☃x[☃xxx + ☃xx * ☃] = ady.X.az;
                  }
               } else if (☃xxxx == ady.v.az) {
                  int ☃xxxxx = ☃[☃xxx + 1 + (☃xx + 1 - 1) * (☃ + 2)];
                  int ☃xxxxxx = ☃[☃xxx + 1 + 1 + (☃xx + 1) * (☃ + 2)];
                  int ☃xxxxxxx = ☃[☃xxx + 1 - 1 + (☃xx + 1) * (☃ + 2)];
                  int ☃xxxxxxxx = ☃[☃xxx + 1 + (☃xx + 1 + 1) * (☃ + 2)];
                  if (☃xxxxx == ady.r.az
                     || ☃xxxxxx == ady.r.az
                     || ☃xxxxxxx == ady.r.az
                     || ☃xxxxxxxx == ady.r.az
                     || ☃xxxxx == ady.T.az
                     || ☃xxxxxx == ady.T.az
                     || ☃xxxxxxx == ady.T.az
                     || ☃xxxxxxxx == ady.T.az
                     || ☃xxxxx == ady.B.az
                     || ☃xxxxxx == ady.B.az
                     || ☃xxxxxxx == ady.B.az
                     || ☃xxxxxxxx == ady.B.az) {
                     ☃x[☃xxx + ☃xx * ☃] = ady.q.az;
                  } else if (☃xxxxx != ady.K.az && ☃xxxxxxxx != ady.K.az && ☃xxxxxx != ady.K.az && ☃xxxxxxx != ady.K.az) {
                     ☃x[☃xxx + ☃xx * ☃] = ☃xxxx;
                  } else {
                     ☃x[☃xxx + ☃xx * ☃] = ady.M.az;
                  }
               } else {
                  ☃x[☃xxx + ☃xx * ☃] = ☃xxxx;
               }
            }
         }
      }

      return ☃x;
   }

   private boolean a(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!a(☃, ☃)) {
         return false;
      } else {
         int ☃ = ☃[☃ + 1 + (☃ + 1 - 1) * (☃ + 2)];
         int ☃x = ☃[☃ + 1 + 1 + (☃ + 1) * (☃ + 2)];
         int ☃xx = ☃[☃ + 1 - 1 + (☃ + 1) * (☃ + 2)];
         int ☃xxx = ☃[☃ + 1 + (☃ + 1 + 1) * (☃ + 2)];
         if (this.b(☃, ☃) && this.b(☃x, ☃) && this.b(☃xx, ☃) && this.b(☃xxx, ☃)) {
            ☃[☃ + ☃ * ☃] = ☃;
         } else {
            ☃[☃ + ☃ * ☃] = ☃;
         }

         return true;
      }
   }

   private boolean b(int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (☃ != ☃) {
         return false;
      } else {
         int ☃ = ☃[☃ + 1 + (☃ + 1 - 1) * (☃ + 2)];
         int ☃x = ☃[☃ + 1 + 1 + (☃ + 1) * (☃ + 2)];
         int ☃xx = ☃[☃ + 1 - 1 + (☃ + 1) * (☃ + 2)];
         int ☃xxx = ☃[☃ + 1 + (☃ + 1 + 1) * (☃ + 2)];
         if (a(☃, ☃) && a(☃x, ☃) && a(☃xx, ☃) && a(☃xxx, ☃)) {
            ☃[☃ + ☃ * ☃] = ☃;
         } else {
            ☃[☃ + ☃ * ☃] = ☃;
         }

         return true;
      }
   }

   private boolean b(int var1, int var2) {
      if (a(☃, ☃)) {
         return true;
      } else {
         ady ☃ = ady.e(☃);
         ady ☃x = ady.e(☃);
         if (☃ != null && ☃x != null) {
            ady.b ☃xx = ☃.m();
            ady.b ☃xxx = ☃x.m();
            return ☃xx == ☃xxx || ☃xx == ady.b.c || ☃xxx == ady.b.c;
         } else {
            return false;
         }
      }
   }
}
