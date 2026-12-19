import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class aef extends aec {
   private ady b;
   private float c;

   public aef(ady var1, float var2) {
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public ady a(cj var1) {
      return this.b;
   }

   @Override
   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5) {
      if (snowman == null || snowman.length < snowman * snowman) {
         snowman = new ady[snowman * snowman];
      }

      Arrays.fill(snowman, 0, snowman * snowman, this.b);
      return snowman;
   }

   @Override
   public float[] a(float[] var1, int var2, int var3, int var4, int var5) {
      if (snowman == null || snowman.length < snowman * snowman) {
         snowman = new float[snowman * snowman];
      }

      Arrays.fill(snowman, 0, snowman * snowman, this.c);
      return snowman;
   }

   @Override
   public ady[] b(ady[] var1, int var2, int var3, int var4, int var5) {
      if (snowman == null || snowman.length < snowman * snowman) {
         snowman = new ady[snowman * snowman];
      }

      Arrays.fill(snowman, 0, snowman * snowman, this.b);
      return snowman;
   }

   @Override
   public ady[] a(ady[] var1, int var2, int var3, int var4, int var5, boolean var6) {
      return this.b(snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public cj a(int var1, int var2, int var3, List<ady> var4, Random var5) {
      return snowman.contains(this.b) ? new cj(snowman - snowman + snowman.nextInt(snowman * 2 + 1), 0, snowman - snowman + snowman.nextInt(snowman * 2 + 1)) : null;
   }

   @Override
   public boolean a(int var1, int var2, int var3, List<ady> var4) {
      return snowman.contains(this.b);
   }
}
