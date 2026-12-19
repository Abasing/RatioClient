public class avi implements nu {
   private String a = "";
   private ave b;
   private String c = "";
   private long d = ave.J();
   private boolean e;
   private avr f;
   private bfw g;

   public avi(ave var1) {
      this.b = snowman;
      this.f = new avr(snowman);
      this.g = new bfw(snowman.d, snowman.e, false);
      this.g.a(9728);
   }

   @Override
   public void b(String var1) {
      this.e = false;
      this.d(snowman);
   }

   @Override
   public void a(String var1) {
      this.e = true;
      this.d(snowman);
   }

   private void d(String var1) {
      this.c = snowman;
      if (!this.b.B) {
         if (!this.e) {
            throw new avk();
         }
      } else {
         bfl.m(256);
         bfl.n(5889);
         bfl.D();
         if (bqs.i()) {
            int snowman = this.f.e();
            bfl.a(0.0, this.f.a() * snowman, this.f.b() * snowman, 0.0, 100.0, 300.0);
         } else {
            avr snowman = new avr(this.b);
            bfl.a(0.0, snowman.c(), snowman.d(), 0.0, 100.0, 300.0);
         }

         bfl.n(5888);
         bfl.D();
         bfl.b(0.0F, 0.0F, -200.0F);
      }
   }

   @Override
   public void c(String var1) {
      if (!this.b.B) {
         if (!this.e) {
            throw new avk();
         }
      } else {
         this.d = 0L;
         this.a = snowman;
         this.a(-1);
         this.d = 0L;
      }
   }

   @Override
   public void a(int var1) {
      if (!this.b.B) {
         if (!this.e) {
            throw new avk();
         }
      } else {
         long snowman = ave.J();
         if (snowman - this.d >= 100L) {
            this.d = snowman;
            avr snowmanx = new avr(this.b);
            int snowmanxx = snowmanx.e();
            int snowmanxxx = snowmanx.a();
            int snowmanxxxx = snowmanx.b();
            if (bqs.i()) {
               this.g.f();
            } else {
               bfl.m(256);
            }

            this.g.a(false);
            bfl.n(5889);
            bfl.D();
            bfl.a(0.0, snowmanx.c(), snowmanx.d(), 0.0, 100.0, 300.0);
            bfl.n(5888);
            bfl.D();
            bfl.b(0.0F, 0.0F, -200.0F);
            if (!bqs.i()) {
               bfl.m(16640);
            }

            bfx snowmanxxxxx = bfx.a();
            bfd snowmanxxxxxx = snowmanxxxxx.c();
            this.b.P().a(avp.b);
            float snowmanxxxxxxx = 32.0F;
            snowmanxxxxxx.a(7, bms.i);
            snowmanxxxxxx.b(0.0, (double)snowmanxxxx, 0.0).a(0.0, (double)(snowmanxxxx / snowmanxxxxxxx)).b(64, 64, 64, 255).d();
            snowmanxxxxxx.b((double)snowmanxxx, (double)snowmanxxxx, 0.0).a((double)(snowmanxxx / snowmanxxxxxxx), (double)(snowmanxxxx / snowmanxxxxxxx)).b(64, 64, 64, 255).d();
            snowmanxxxxxx.b((double)snowmanxxx, 0.0, 0.0).a((double)(snowmanxxx / snowmanxxxxxxx), 0.0).b(64, 64, 64, 255).d();
            snowmanxxxxxx.b(0.0, 0.0, 0.0).a(0.0, 0.0).b(64, 64, 64, 255).d();
            snowmanxxxxx.b();
            if (snowman >= 0) {
               int snowmanxxxxxxxx = 100;
               int snowmanxxxxxxxxx = 2;
               int snowmanxxxxxxxxxx = snowmanxxx / 2 - snowmanxxxxxxxx / 2;
               int snowmanxxxxxxxxxxx = snowmanxxxx / 2 + 16;
               bfl.x();
               snowmanxxxxxx.a(7, bms.f);
               snowmanxxxxxx.b((double)snowmanxxxxxxxxxx, (double)snowmanxxxxxxxxxxx, 0.0).b(128, 128, 128, 255).d();
               snowmanxxxxxx.b((double)snowmanxxxxxxxxxx, (double)(snowmanxxxxxxxxxxx + snowmanxxxxxxxxx), 0.0).b(128, 128, 128, 255).d();
               snowmanxxxxxx.b((double)(snowmanxxxxxxxxxx + snowmanxxxxxxxx), (double)(snowmanxxxxxxxxxxx + snowmanxxxxxxxxx), 0.0).b(128, 128, 128, 255).d();
               snowmanxxxxxx.b((double)(snowmanxxxxxxxxxx + snowmanxxxxxxxx), (double)snowmanxxxxxxxxxxx, 0.0).b(128, 128, 128, 255).d();
               snowmanxxxxxx.b((double)snowmanxxxxxxxxxx, (double)snowmanxxxxxxxxxxx, 0.0).b(128, 255, 128, 255).d();
               snowmanxxxxxx.b((double)snowmanxxxxxxxxxx, (double)(snowmanxxxxxxxxxxx + snowmanxxxxxxxxx), 0.0).b(128, 255, 128, 255).d();
               snowmanxxxxxx.b((double)(snowmanxxxxxxxxxx + snowman), (double)(snowmanxxxxxxxxxxx + snowmanxxxxxxxxx), 0.0).b(128, 255, 128, 255).d();
               snowmanxxxxxx.b((double)(snowmanxxxxxxxxxx + snowman), (double)snowmanxxxxxxxxxxx, 0.0).b(128, 255, 128, 255).d();
               snowmanxxxxx.b();
               bfl.w();
            }

            bfl.l();
            bfl.a(770, 771, 1, 0);
            this.b.k.a(this.c, (float)((snowmanxxx - this.b.k.a(this.c)) / 2), (float)(snowmanxxxx / 2 - 4 - 16), 16777215);
            this.b.k.a(this.a, (float)((snowmanxxx - this.b.k.a(this.a)) / 2), (float)(snowmanxxxx / 2 - 4 + 8), 16777215);
            this.g.e();
            if (bqs.i()) {
               this.g.c(snowmanxxx * snowmanxx, snowmanxxxx * snowmanxx);
            }

            this.b.h();

            try {
               Thread.yield();
            } catch (Exception var15) {
            }
         }
      }
   }

   @Override
   public void a() {
   }
}
