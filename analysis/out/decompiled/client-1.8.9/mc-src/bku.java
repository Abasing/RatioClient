import java.util.Random;

public class bku implements blb<ug> {
   public void a(ug var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (☃.by > 0) {
         bfx ☃ = bfx.a();
         bfd ☃x = ☃.c();
         avc.a();
         float ☃xx = (☃.by + ☃) / 200.0F;
         float ☃xxx = 0.0F;
         if (☃xx > 0.8F) {
            ☃xxx = (☃xx - 0.8F) / 0.2F;
         }

         Random ☃xxxx = new Random(432L);
         bfl.x();
         bfl.j(7425);
         bfl.l();
         bfl.b(770, 1);
         bfl.c();
         bfl.o();
         bfl.a(false);
         bfl.E();
         bfl.b(0.0F, -1.0F, -2.0F);

         for (int ☃xxxxx = 0; ☃xxxxx < (☃xx + ☃xx * ☃xx) / 2.0F * 60.0F; ☃xxxxx++) {
            bfl.b(☃xxxx.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(☃xxxx.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F);
            bfl.b(☃xxxx.nextFloat() * 360.0F, 0.0F, 0.0F, 1.0F);
            bfl.b(☃xxxx.nextFloat() * 360.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(☃xxxx.nextFloat() * 360.0F, 0.0F, 1.0F, 0.0F);
            bfl.b(☃xxxx.nextFloat() * 360.0F + ☃xx * 90.0F, 0.0F, 0.0F, 1.0F);
            float ☃xxxxxx = ☃xxxx.nextFloat() * 20.0F + 5.0F + ☃xxx * 10.0F;
            float ☃xxxxxxx = ☃xxxx.nextFloat() * 2.0F + 1.0F + ☃xxx * 2.0F;
            ☃x.a(6, bms.f);
            ☃x.b(0.0, 0.0, 0.0).b(255, 255, 255, (int)(255.0F * (1.0F - ☃xxx))).d();
            ☃x.b(-0.866 * ☃xxxxxxx, (double)☃xxxxxx, (double)(-0.5F * ☃xxxxxxx)).b(255, 0, 255, 0).d();
            ☃x.b(0.866 * ☃xxxxxxx, (double)☃xxxxxx, (double)(-0.5F * ☃xxxxxxx)).b(255, 0, 255, 0).d();
            ☃x.b(0.0, (double)☃xxxxxx, (double)(1.0F * ☃xxxxxxx)).b(255, 0, 255, 0).d();
            ☃x.b(-0.866 * ☃xxxxxxx, (double)☃xxxxxx, (double)(-0.5F * ☃xxxxxxx)).b(255, 0, 255, 0).d();
            ☃.b();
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
