import java.util.Random;

public class bko implements blb<pr> {
   private final bjl a;

   public bko(bjl var1) {
      this.a = snowman;
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      int snowman = snowman.bv();
      if (snowman > 0) {
         pk snowmanx = new wq(snowman.o, snowman.s, snowman.t, snowman.u);
         Random snowmanxx = new Random(snowman.F());
         avc.a();

         for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
            bfl.E();
            bct snowmanxxxx = this.a.b().a(snowmanxx);
            bcr snowmanxxxxx = snowmanxxxx.l.get(snowmanxx.nextInt(snowmanxxxx.l.size()));
            snowmanxxxx.c(0.0625F);
            float snowmanxxxxxx = snowmanxx.nextFloat();
            float snowmanxxxxxxx = snowmanxx.nextFloat();
            float snowmanxxxxxxxx = snowmanxx.nextFloat();
            float snowmanxxxxxxxxx = (snowmanxxxxx.a + (snowmanxxxxx.d - snowmanxxxxx.a) * snowmanxxxxxx) / 16.0F;
            float snowmanxxxxxxxxxx = (snowmanxxxxx.b + (snowmanxxxxx.e - snowmanxxxxx.b) * snowmanxxxxxxx) / 16.0F;
            float snowmanxxxxxxxxxxx = (snowmanxxxxx.c + (snowmanxxxxx.f - snowmanxxxxx.c) * snowmanxxxxxxxx) / 16.0F;
            bfl.b(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx);
            snowmanxxxxxx = snowmanxxxxxx * 2.0F - 1.0F;
            snowmanxxxxxxx = snowmanxxxxxxx * 2.0F - 1.0F;
            snowmanxxxxxxxx = snowmanxxxxxxxx * 2.0F - 1.0F;
            snowmanxxxxxx *= -1.0F;
            snowmanxxxxxxx *= -1.0F;
            snowmanxxxxxxxx *= -1.0F;
            float snowmanxxxxxxxxxxxx = ns.c(snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx);
            snowmanx.A = snowmanx.y = (float)(Math.atan2(snowmanxxxxxx, snowmanxxxxxxxx) * 180.0 / (float) Math.PI);
            snowmanx.B = snowmanx.z = (float)(Math.atan2(snowmanxxxxxxx, snowmanxxxxxxxxxxxx) * 180.0 / (float) Math.PI);
            double snowmanxxxxxxxxxxxxx = 0.0;
            double snowmanxxxxxxxxxxxxxx = 0.0;
            double snowmanxxxxxxxxxxxxxxx = 0.0;
            this.a.d().a(snowmanx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, 0.0F, snowman);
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
