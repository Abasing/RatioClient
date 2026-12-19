public class rf extends ro {
   private final wi c;
   private boolean d;
   private boolean e;
   private int f;

   public rf(wi var1, double var2) {
      super(snowman, snowman, 16);
      this.c = snowman;
   }

   @Override
   public boolean a() {
      if (this.a <= 0) {
         if (!this.c.o.Q().b("mobGriefing")) {
            return false;
         }

         this.f = -1;
         this.d = this.c.cu();
         this.e = this.c.ct();
      }

      return super.a();
   }

   @Override
   public boolean b() {
      return this.f >= 0 && super.b();
   }

   @Override
   public void c() {
      super.c();
   }

   @Override
   public void d() {
      super.d();
   }

   @Override
   public void e() {
      super.e();
      this.c.p().a(this.b.n() + 0.5, this.b.o() + 1, this.b.p() + 0.5, 10.0F, this.c.bQ());
      if (this.f()) {
         adm snowman = this.c.o;
         cj snowmanx = this.b.a();
         alz snowmanxx = snowman.p(snowmanx);
         afh snowmanxxx = snowmanxx.c();
         if (this.f == 0 && snowmanxxx instanceof afz && snowmanxx.b(afz.a) == 7) {
            snowman.b(snowmanx, true);
         } else if (this.f == 1 && snowmanxxx == afi.a) {
            oq snowmanxxxx = this.c.cq();

            for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.o_(); snowmanxxxxx++) {
               zx snowmanxxxxxx = snowmanxxxx.a(snowmanxxxxx);
               boolean snowmanxxxxxxx = false;
               if (snowmanxxxxxx != null) {
                  if (snowmanxxxxxx.b() == zy.N) {
                     snowman.a(snowmanx, afi.aj.Q(), 3);
                     snowmanxxxxxxx = true;
                  } else if (snowmanxxxxxx.b() == zy.bS) {
                     snowman.a(snowmanx, afi.cc.Q(), 3);
                     snowmanxxxxxxx = true;
                  } else if (snowmanxxxxxx.b() == zy.bR) {
                     snowman.a(snowmanx, afi.cb.Q(), 3);
                     snowmanxxxxxxx = true;
                  }
               }

               if (snowmanxxxxxxx) {
                  snowmanxxxxxx.b--;
                  if (snowmanxxxxxx.b <= 0) {
                     snowmanxxxx.a(snowmanxxxxx, null);
                  }
                  break;
               }
            }
         }

         this.f = -1;
         this.a = 10;
      }
   }

   @Override
   protected boolean a(adm var1, cj var2) {
      afh snowman = snowman.p(snowman).c();
      if (snowman == afi.ak) {
         snowman = snowman.a();
         alz snowmanx = snowman.p(snowman);
         snowman = snowmanx.c();
         if (snowman instanceof afz && snowmanx.b(afz.a) == 7 && this.e && (this.f == 0 || this.f < 0)) {
            this.f = 0;
            return true;
         }

         if (snowman == afi.a && this.d && (this.f == 1 || this.f < 0)) {
            this.f = 1;
            return true;
         }
      }

      return false;
   }
}
