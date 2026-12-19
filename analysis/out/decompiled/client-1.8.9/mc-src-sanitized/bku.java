import java.util.Random;

public class bku implements blb<ug> {
   public void a(ug var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (snowman.by > 0) {
         bfx snowman = bfx.a();
         bfd snowmanx = snowman.c();
         avc.a();
         float snowmanxx = (snowman.by + snowman) / 200.0F;
         float snowmanxxx = 0.0F;
         if (snowmanxx > 0.8F) {
            snowmanxxx = (snowmanxx - 0.8F) / 0.2F;
         }

         Random snowmanxxxx = new Random(432L);
         bfl.x();
         bfl.j(7425);
         bfl.l();
         bfl.b(770, 1);
         bfl.c();
         bfl.o();
         bfl.a(false);
         bfl.E();
         bfl.b(0.0F, -1.0F, -2.0F);

         for (int snowmanxxxxx = 0; snowmanxxxxx < (snowmanxx + snowmanxx * snowmanxx) / 2.0F * 60.0F; snowmanxxxxx++) {
            bfl.b(snowmanxxxx.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(snowmanxxxx.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F);
            bfl.b(snowmanxxxx.nextFloat() * 360.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(snowmanxxxx.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(snowmanxxxx.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F);
            bfl.b(snowmanxxxx.nextFloat() * 360.0F + snowmanxx * 90.0F, 0.0F, 0.0F, 1.0F);
            float snowmanxxxxxx = snowmanxxxx.nextFloat() * 20.0F + 5.0F + snowmanxxx * 10.0F;
            float snowmanxxxxxxx = snowmanxxxx.nextFloat() * 2.0F + 1.0F + snowmanxxx * 2.0F;
            snowmanx.a(6, bms.f);
            snowmanx.b(0.0, 0.0, 0.0).b(255, 255, 255, (int)(255.0F * (1.0F - snowmanxxx))).d();
            snowmanx.b(-0.866 * snowmanxxxxxxx, (double)snowmanxxxxxx, (double)(-0.5F * snowmanxxxxxxx)).b(255, 0, 255, 0).d();
            snowmanx.b(0.866 * snowmanxxxxxxx, (double)snowmanxxxxxx, (double)(-0.5F * snowmanxxxxxxx)).b(255, 0, 255, 0).d();
            snowmanx.b(0.0, (double)snowmanxxxxxx, (double)(1.0F * snowmanxxxxxxx)).b(255, 0, 255, 0).d();
            snowmanx.b(-0.866 * snowmanxxxxxxx, (double)snowmanxxxxxx, (double)(-0.5F * snowmanxxxxxxx)).b(255, 0, 255, 0).d();
            snowman.b();
         }

         bfl.F();
         bfl.a(true);
         bfl.p();
         bfl.k();
         bfl.j(7424);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.w();
         bfl.d();
         avc.b();
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
