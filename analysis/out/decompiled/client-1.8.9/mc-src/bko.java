import java.util.Random;

public class bko implements blb<pr> {
   private final bjl a;

   public bko(bjl var1) {
      this.a = ☃;
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      int ☃ = ☃.bv();
      if (☃ > 0) {
         pk ☃x = new wq(☃.o, ☃.s, ☃.t, ☃.u);
         Random ☃xx = new Random(☃.F());
         avc.a();

         for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
            bfl.E();
            bct ☃xxxx = this.a.b().a(☃xx);
            bcr ☃xxxxx = ☃xxxx.l.get(☃xx.nextInt(☃xxxx.l.size()));
            ☃xxxx.c(0.0625F);
            float ☃xxxxxx = ☃xx.nextFloat();
            float ☃xxxxxxx = ☃xx.nextFloat();
            float ☃xxxxxxxx = ☃xx.nextFloat();
            float ☃xxxxxxxxx = (☃xxxxx.a + (☃xxxxx.d - ☃xxxxx.a) * ☃xxxxxx) / 16.0F;
            float ☃xxxxxxxxxx = (☃xxxxx.b + (☃xxxxx.e - ☃xxxxx.b) * ☃xxxxxxx) / 16.0F;
            float ☃xxxxxxxxxxx = (☃xxxxx.c + (☃xxxxx.f - ☃xxxxx.c) * ☃xxxxxxxx) / 16.0F;
            bfl.b(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx);
            ☃xxxxxx = ☃xxxxxx * 2.0F - 1.0F;
            ☃xxxxxxx = ☃xxxxxxx * 2.0F - 1.0F;
            ☃xxxxxxxx = ☃xxxxxxxx * 2.0F - 1.0F;
            ☃xxxxxx *= -1.0F;
            ☃xxxxxxx *= -1.0F;
            ☃xxxxxxxx *= -1.0F;
            float ☃xxxxxxxxxxxx = ns.c(☃xxxxxx * ☃xxxxxx + ☃xxxxxxxx * ☃xxxxxxxx);
            ☃x.A = ☃x.y = (float)(Math.atan2(☃xxxxxx, ☃xxxxxxxx) * 180.0 / (float) Math.PI);
            ☃x.B = ☃x.z = (float)(Math.atan2(☃xxxxxxx, ☃xxxxxxxxxxxx) * 180.0 / (float) Math.PI);
            double ☃xxxxxxxxxxxxx = 0.0;
            double ☃xxxxxxxxxxxxxx = 0.0;
            double ☃xxxxxxxxxxxxxxx = 0.0;
            this.a.d().a(☃x, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, 0.0F, ☃);
            bfl.F();
         }

         avc.b();
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
