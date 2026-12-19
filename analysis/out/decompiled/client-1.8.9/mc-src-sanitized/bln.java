public class bln extends bjl<bet> {
   private boolean a;

   public bln(biu var1) {
      this(snowman, false);
   }

   public bln(biu var1, boolean var2) {
      super(snowman, new bbr(0.0F, snowman), 0.5F);
      this.a = snowman;
      this.a(new bkx(this));
      this.a(new bky(this));
      this.a(new bko(this));
      this.a(new bkt(this));
      this.a(new bkp(this));
      this.a(new bks(this.g().e));
   }

   public bbr g() {
      return (bbr)super.b();
   }

   public void a(bet var1, double var2, double var4, double var6, float var8, float var9) {
      if (!snowman.cc() || this.b.c == snowman) {
         double snowman = snowman;
         if (snowman.av() && !(snowman instanceof bew)) {
            snowman = snowman - 0.125;
         }

         this.d(snowman);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   private void d(bet var1) {
      bbr snowman = this.g();
      if (snowman.v()) {
         snowman.a(false);
         snowman.e.j = true;
         snowman.f.j = true;
      } else {
         zx snowmanx = snowman.bi.h();
         snowman.a(true);
         snowman.f.j = snowman.a(wo.g);
         snowman.v.j = snowman.a(wo.b);
         snowman.c.j = snowman.a(wo.e);
         snowman.d.j = snowman.a(wo.f);
         snowman.a.j = snowman.a(wo.c);
         snowman.b.j = snowman.a(wo.d);
         snowman.l = 0;
         snowman.o = false;
         snowman.n = snowman.av();
         if (snowmanx == null) {
            snowman.m = 0;
         } else {
            snowman.m = 1;
            if (snowman.bR() > 0) {
               aba snowmanxx = snowmanx.m();
               if (snowmanxx == aba.d) {
                  snowman.m = 3;
               } else if (snowmanxx == aba.e) {
                  snowman.o = true;
               }
            }
         }
      }
   }

   protected jy a(bet var1) {
      return snowman.i();
   }

   @Override
   public void C_() {
      bfl.b(0.0F, 0.1875F, 0.0F);
   }

   protected void a(bet var1, float var2) {
      float snowman = 0.9375F;
      bfl.a(snowman, snowman, snowman);
   }

   protected void a(bet var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      if (snowman < 100.0) {
         auo snowman = snowman.cp();
         auk snowmanx = snowman.a(2);
         if (snowmanx != null) {
            aum snowmanxx = snowman.c(snowman.e_(), snowmanx);
            this.a(snowman, snowmanxx.c() + " " + snowmanx.d(), snowman, snowman, snowman, 64);
            snowman += this.c().a * 1.15F * snowman;
         }
      }

      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public void b(bet var1) {
      float snowman = 1.0F;
      bfl.c(snowman, snowman, snowman);
      bbr snowmanx = this.g();
      this.d(snowman);
      snowmanx.p = 0.0F;
      snowmanx.n = false;
      snowmanx.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, snowman);
      snowmanx.a();
   }

   public void c(bet var1) {
      float snowman = 1.0F;
      bfl.c(snowman, snowman, snowman);
      bbr snowmanx = this.g();
      this.d(snowman);
      snowmanx.n = false;
      snowmanx.p = 0.0F;
      snowmanx.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, snowman);
      snowmanx.b();
   }

   protected void a(bet var1, double var2, double var4, double var6) {
      if (snowman.ai() && snowman.bJ()) {
         super.a(snowman, snowman + snowman.by, snowman + snowman.bZ, snowman + snowman.bz);
      } else {
         super.a(snowman, snowman, snowman, snowman);
      }
   }

   protected void a(bet var1, float var2, float var3, float var4) {
      if (snowman.ai() && snowman.bJ()) {
         bfl.b(snowman.ce(), 0.0F, 1.0F, 0.0F);
         bfl.b(this.b(snowman), 0.0F, 0.0F, 1.0F);
         bfl.b(270.0F, 0.0F, 1.0F, 0.0F);
      } else {
         super.a(snowman, snowman, snowman, snowman);
      }
   }
}
