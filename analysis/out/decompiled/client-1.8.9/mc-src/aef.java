import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class aef extends aec {
   private ady b;
   private float c;

   public aef(ady var1, float var2) {
      this.b = ☃;
      this.c = ☃;
   }

   @Override
   public ady a(cj var1) {
      return this.b;
   }

   @Override
   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5) {
      if (☃ == null || ☃.length < ☃ * ☃) {
         ☃ = new ady[☃ * ☃];
      }

      Arrays.fill(☃, 0, ☃ * ☃, this.b);
      return ☃;
   }

   @Override
   public float[] a(float[] var1, int var2, int var3, int var4, int var5) {
      if (☃ == null || ☃.length < ☃ * ☃) {
         ☃ = new float[☃ * ☃];
      }

      Arrays.fill(☃, 0, ☃ * ☃, this.c);
      return ☃;
   }

   @Override
   public ady[] b(ady[] var1, int var2, int var3, int var4, int var5) {
      if (☃ == null || ☃.length < ☃ * ☃) {
         ☃ = new ady[☃ * ☃];
      }

      Arrays.fill(☃, 0, ☃ * ☃, this.b);
      return ☃;
   }

   @Override
   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5, boolean var6) {
      return this.b(☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public cj a(int var1, int var2, int var3, List<ady> var4, Random var5) {
      return ☃.contains(this.b) ? new cj(☃ - ☃ + ☃.nextInt(☃ * 2 + 1), 0, ☃ - ☃ + ☃.nextInt(☃ * 2 + 1)) : null;
   }

   @Override
   public boolean a(int var1, int var2, int var3, List<ady> var4) {
      return ☃.contains(this.b);
   }
}
