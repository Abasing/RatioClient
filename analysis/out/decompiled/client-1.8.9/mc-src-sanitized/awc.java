public class awc extends avs {
   private boolean o = false;

   public awc(int var1, int var2, int var3) {
      super(snowman, snowman, snowman, 20, 20, "");
   }

   public boolean c() {
      return this.o;
   }

   public void b(boolean var1) {
      this.o = snowman;
   }

   @Override
   public void a(ave var1, int var2, int var3) {
      if (this.m) {
         snowman.P().a(avs.a);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         boolean snowman = snowman >= this.h && snowman >= this.i && snowman < this.h + this.f && snowman < this.i + this.g;
         awc.a snowmanx;
         if (this.o) {
            if (!this.l) {
               snowmanx = awc.a.c;
            } else if (snowman) {
               snowmanx = awc.a.b;
            } else {
               snowmanx = awc.a.a;
            }
         } else if (!this.l) {
            snowmanx = awc.a.f;
         } else if (snowman) {
            snowmanx = awc.a.e;
         } else {
            snowmanx = awc.a.d;
         }

         this.b(this.h, this.i, snowmanx.a(), snowmanx.b(), this.f, this.g);
      }
   }

   static enum a {
      a(0, 146),
      b(0, 166),
      c(0, 186),
      d(20, 146),
      e(20, 166),
      f(20, 186);

      private final int g;
      private final int h;

      private a(int var3, int var4) {
         this.g = snowman;
         this.h = snowman;
      }

      public int a() {
         return this.g;
      }

      public int b() {
         return this.h;
      }
   }
}
