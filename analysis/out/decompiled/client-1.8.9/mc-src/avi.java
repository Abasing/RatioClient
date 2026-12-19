public class avi implements nu {
   private String a = "";
   private ave b;
   private String c = "";
   private long d = ave.J();
   private boolean e;
   private avr f;
   private bfw g;

   public avi(ave var1) {
      this.b = ☃;
      this.f = new avr(☃);
      this.g = new bfw(☃.d, ☃.e, false);
      this.g.a(9728);
   }

   @Override
   public void b(String var1) {
      this.e = false;
      this.d(☃);
   }

   @Override
   public void a(String var1) {
      this.e = true;
      this.d(☃);
   }

   private void d(String var1) {
      this.c = ☃;
      if (!this.b.B) {
         if (!this.e) {
            throw new avk();
         }
      } else {
         bfl.m(256);
         bfl.n(5889);
         bfl.D();
         if (bqs.i()) {
            int ☃ = this.f.e();
            bfl.a(0.0, this.f.a() * ☃, this.f.b() * ☃, 0.0, 100.0, 300.0);
         } else {
            avr ☃ = new avr(this.b);
            bfl.a(0.0, ☃.c(), ☃.d(), 0.0, 100.0, 300.0);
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
         this.a = ☃;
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
         long ☃ = ave.J();
         if (☃ - this.d >= 100L) {
            this.d = ☃;
            avr ☃x = new avr(this.b);
            int ☃xx = ☃x.e();
            int ☃xxx = ☃x.a();
            int ☃xxxx = ☃x.b();
            if (bqs.i()) {
               this.g.f();
            } else {
               bfl.m(256);
            }

            this.g.a(false);
            bfl.n(5889);
            bfl.D();
            bfl.a(0.0, ☃x.c(), ☃x.d(), 0.0, 100.0, 300.0);
            bfl.n(5888);
            bfl.D();
            bfl.b(0.0F, 0.0F, -200.0F);
            if (!bqs.i()) {
               bfl.m(16640);
            }

            bfx ☃xxxxx = bfx.a();
            bfd ☃xxxxxx = ☃xxxxx.c();
            this.b.P().a(avp.b);
            float ☃xxxxxxx = 32.0F;
            ☃xxxxxx.a(7, bms.i);
            ☃xxxxxx.b(0.0, (double)☃xxxx, 0.0).a(0.0, (double)(☃xxxx / ☃xxxxxxx)).b(64, 64, 64, 255).d();
            ☃xxxxxx.b((double)☃xxx, (double)☃xxxx, 0.0).a((double)(☃xxx / ☃xxxxxxx), (double)(☃xxxx / ☃xxxxxxx)).b(64, 64, 64, 255).d();
            ☃xxxxxx.b((double)☃xxx, 0.0, 0.0).a((double)(☃xxx / ☃xxxxxxx), 0.0).b(64, 64, 64, 255).d();
            ☃xxxxxx.b(0.0, 0.0, 0.0).a(0.0, 0.0).b(64, 64, 64, 255).d();
            ☃xxxxx.b();
            if (☃ >= 0) {
               int ☃xxxxxxxx = 100;
               int ☃xxxxxxxxx = 2;
               int ☃xxxxxxxxxx = ☃xxx / 2 - ☃xxxxxxxx / 2;
               int ☃xxxxxxxxxxx = ☃xxxx / 2 + 16;
               bfl.x();
               ☃xxxxxx.a(7, bms.f);
               ☃xxxxxx.b((double)☃xxxxxxxxxx, (double)☃xxxxxxxxxxx, 0.0).b(128, 128, 128, 255).d();
               ☃xxxxxx.b((double)☃xxxxxxxxxx, (double)(☃xxxxxxxxxxx + ☃xxxxxxxxx), 0.0).b(128, 128, 128, 255).d();
               ☃xxxxxx.b((double)(☃xxxxxxxxxx + ☃xxxxxxxx), (double)(☃xxxxxxxxxxx + ☃xxxxxxxxx), 0.0).b(128, 128, 128, 255).d();
               ☃xxxxxx.b((double)(☃xxxxxxxxxx + ☃xxxxxxxx), (double)☃xxxxxxxxxxx, 0.0).b(128, 128, 128, 255).d();
               ☃xxxxxx.b((double)☃xxxxxxxxxx, (double)☃xxxxxxxxxxx, 0.0).b(128, 255, 128, 255).d();
               ☃xxxxxx.b((double)☃xxxxxxxxxx, (double)(☃xxxxxxxxxxx + ☃xxxxxxxxx), 0.0).b(128, 255, 128, 255).d();
               ☃xxxxxx.b((double)(☃xxxxxxxxxx + ☃), (double)(☃xxxxxxxxxxx + ☃xxxxxxxxx), 0.0).b(128, 255, 128, 255).d();
               ☃xxxxxx.b((double)(☃xxxxxxxxxx + ☃), (double)☃xxxxxxxxxxx, 0.0).b(128, 255, 128, 255).d();
               ☃xxxxx.b();
               bfl.w();
            }

            bfl.l();
            bfl.a(770, 771, 1, 0);
            this.b.k.a(this.c, (float)((☃xxx - this.b.k.a(this.c)) / 2), (float)(☃xxxx / 2 - 4 - 16), 16777215);
            this.b.k.a(this.a, (float)((☃xxx - this.b.k.a(this.a)) / 2), (float)(☃xxxx / 2 - 4 + 8), 16777215);
            this.g.e();
            if (bqs.i()) {
               this.g.c(☃xxx * ☃xx, ☃xxxx * ☃xx);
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
