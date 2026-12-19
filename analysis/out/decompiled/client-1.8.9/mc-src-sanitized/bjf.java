import java.util.Random;

public class bjf extends biv<uz> {
   private final bjh a;
   private Random e = new Random();

   public bjf(biu var1, bjh var2) {
      super(snowman);
      this.a = snowman;
      this.c = 0.15F;
      this.d = 0.75F;
   }

   private int a(uz var1, double var2, double var4, double var6, float var8, boq var9) {
      zx snowman = snowman.l();
      zw snowmanx = snowman.b();
      if (snowmanx == null) {
         return 0;
      } else {
         boolean snowmanxx = snowman.c();
         int snowmanxxx = this.a(snowman);
         float snowmanxxxx = 0.25F;
         float snowmanxxxxx = ns.a((snowman.o() + snowman) / 10.0F + snowman.a) * 0.1F + 0.1F;
         float snowmanxxxxxx = snowman.f().b(bgr.b.f).d.y;
         bfl.b((float)snowman, (float)snowman + snowmanxxxxx + 0.25F * snowmanxxxxxx, (float)snowman);
         if (snowmanxx || this.b.g != null) {
            float snowmanxxxxxxx = ((snowman.o() + snowman) / 20.0F + snowman.a) * (180.0F / (float)Math.PI);
            bfl.b(snowmanxxxxxxx, 0.0F, 1.0F, 0.0F);
         }

         if (!snowmanxx) {
            float snowmanxxxxxxx = -0.0F * (snowmanxxx - 1) * 0.5F;
            float snowmanxxxxxxxx = -0.0F * (snowmanxxx - 1) * 0.5F;
            float snowmanxxxxxxxxx = -0.046875F * (snowmanxxx - 1) * 0.5F;
            bfl.b(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         return snowmanxxx;
      }
   }

   private int a(zx var1) {
      int snowman = 1;
      if (snowman.b > 48) {
         snowman = 5;
      } else if (snowman.b > 32) {
         snowman = 4;
      } else if (snowman.b > 16) {
         snowman = 3;
      } else if (snowman.b > 1) {
         snowman = 2;
      }

      return snowman;
   }

   public void a(uz var1, double var2, double var4, double var6, float var8, float var9) {
      zx snowman = snowman.l();
      this.e.setSeed(187L);
      boolean snowmanx = false;
      if (this.c(snowman)) {
         this.b.a.b(this.a(snowman)).b(false, false);
         snowmanx = true;
      }

      bfl.B();
      bfl.a(516, 0.1F);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.E();
      boq snowmanxx = this.a.a().a(snowman);
      int snowmanxxx = this.a(snowman, snowman, snowman, snowman, snowman, snowmanxx);

      for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx; snowmanxxxx++) {
         if (snowmanxx.c()) {
            bfl.E();
            if (snowmanxxxx > 0) {
               float snowmanxxxxx = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
               float snowmanxxxxxx = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
               float snowmanxxxxxxx = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
               bfl.b(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
            }

            bfl.a(0.5F, 0.5F, 0.5F);
            snowmanxx.f().a(bgr.b.f);
            this.a.a(snowman, snowmanxx);
            bfl.F();
         } else {
            bfl.E();
            snowmanxx.f().a(bgr.b.f);
            this.a.a(snowman, snowmanxx);
            bfl.F();
            float snowmanxxxxx = snowmanxx.f().o.d.x;
            float snowmanxxxxxx = snowmanxx.f().o.d.y;
            float snowmanxxxxxxx = snowmanxx.f().o.d.z;
            bfl.b(0.0F * snowmanxxxxx, 0.0F * snowmanxxxxxx, 0.046875F * snowmanxxxxxxx);
         }
      }

      bfl.F();
      bfl.C();
      bfl.k();
      this.c(snowman);
      if (snowmanx) {
         this.b.a.b(this.a(snowman)).a();
      }

      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(uz var1) {
      return bmh.g;
   }
}
