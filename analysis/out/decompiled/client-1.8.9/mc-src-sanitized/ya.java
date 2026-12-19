public class ya implements og {
   private final acy a;
   private zx[] b = new zx[3];
   private final wn c;
   private acz d;
   private int e;

   public ya(wn var1, acy var2) {
      this.c = snowman;
      this.a = snowman;
   }

   @Override
   public int o_() {
      return this.b.length;
   }

   @Override
   public zx a(int var1) {
      return this.b[snowman];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.b[snowman] != null) {
         if (snowman == 2) {
            zx snowman = this.b[snowman];
            this.b[snowman] = null;
            return snowman;
         } else if (this.b[snowman].b <= snowman) {
            zx snowman = this.b[snowman];
            this.b[snowman] = null;
            if (this.e(snowman)) {
               this.h();
            }

            return snowman;
         } else {
            zx snowman = this.b[snowman].a(snowman);
            if (this.b[snowman].b == 0) {
               this.b[snowman] = null;
            }

            if (this.e(snowman)) {
               this.h();
            }

            return snowman;
         }
      } else {
         return null;
      }
   }

   private boolean e(int var1) {
      return snowman == 0 || snowman == 1;
   }

   @Override
   public zx b(int var1) {
      if (this.b[snowman] != null) {
         zx snowman = this.b[snowman];
         this.b[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.b[snowman] = snowman;
      if (snowman != null && snowman.b > this.q_()) {
         snowman.b = this.q_();
      }

      if (this.e(snowman)) {
         this.h();
      }
   }

   @Override
   public String e_() {
      return "mob.villager";
   }

   @Override
   public boolean l_() {
      return false;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public boolean a(wn var1) {
      return this.a.v_() == snowman;
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   @Override
   public void p_() {
      this.h();
   }

   public void h() {
      this.d = null;
      zx snowman = this.b[0];
      zx snowmanx = this.b[1];
      if (snowman == null) {
         snowman = snowmanx;
         snowmanx = null;
      }

      if (snowman == null) {
         this.a(2, null);
      } else {
         ada snowmanxx = this.a.b_(this.c);
         if (snowmanxx != null) {
            acz snowmanxxx = snowmanxx.a(snowman, snowmanx, this.e);
            if (snowmanxxx != null && !snowmanxxx.h()) {
               this.d = snowmanxxx;
               this.a(2, snowmanxxx.d().k());
            } else if (snowmanx != null) {
               snowmanxxx = snowmanxx.a(snowmanx, snowman, this.e);
               if (snowmanxxx != null && !snowmanxxx.h()) {
                  this.d = snowmanxxx;
                  this.a(2, snowmanxxx.d().k());
               } else {
                  this.a(2, null);
               }
            } else {
               this.a(2, null);
            }
         }
      }

      this.a.a_(this.a(2));
   }

   public acz i() {
      return this.d;
   }

   public void d(int var1) {
      this.e = snowman;
      this.h();
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void l() {
      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman] = null;
      }
   }
}
