public class awm extends avp implements bai {
   private static final jy f = new jy("textures/gui/widgets.png");
   public static final jy a = new jy("textures/gui/spectator_widgets.png");
   private final ave g;
   private long h;
   private baf i;

   public awm(ave var1) {
      this.g = snowman;
   }

   public void a(int var1) {
      this.h = ave.J();
      if (this.i != null) {
         this.i.b(snowman);
      } else {
         this.i = new baf(this);
      }
   }

   private float c() {
      long snowman = this.h - ave.J() + 5000L;
      return ns.a((float)snowman / 2000.0F, 0.0F, 1.0F);
   }

   public void a(avr var1, float var2) {
      if (this.i != null) {
         float snowman = this.c();
         if (snowman <= 0.0F) {
            this.i.d();
         } else {
            int snowmanx = snowman.a() / 2;
            float snowmanxx = this.e;
            this.e = -90.0F;
            float snowmanxxx = snowman.b() - 22.0F * snowman;
            baj snowmanxxxx = this.i.f();
            this.a(snowman, snowman, snowmanx, snowmanxxx, snowmanxxxx);
            this.e = snowmanxx;
         }
      }
   }

   protected void a(avr var1, float var2, int var3, float var4, baj var5) {
      bfl.B();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, snowman);
      this.g.P().a(f);
      this.a(snowman - 91, snowman, 0, 0, 182, 22);
      if (snowman.b() >= 0) {
         this.a(snowman - 91 - 1 + snowman.b() * 20, snowman - 1.0F, 0, 22, 24, 22);
      }

      avc.c();

      for (int snowman = 0; snowman < 9; snowman++) {
         this.a(snowman, snowman.a() / 2 - 90 + snowman * 20 + 2, snowman + 3.0F, snowman, snowman.a(snowman));
      }

      avc.a();
      bfl.C();
      bfl.k();
   }

   private void a(int var1, int var2, float var3, float var4, bah var5) {
      this.g.P().a(a);
      if (snowman != baf.a) {
         int snowman = (int)(snowman * 255.0F);
         bfl.E();
         bfl.b((float)snowman, snowman, 0.0F);
         float snowmanx = snowman.B_() ? 1.0F : 0.25F;
         bfl.c(snowmanx, snowmanx, snowmanx, snowman);
         snowman.a(snowmanx, snowman);
         bfl.F();
         String snowmanxx = String.valueOf(avh.c(this.g.t.aw[snowman].i()));
         if (snowman > 3 && snowman.B_()) {
            this.g.k.a(snowmanxx, (float)(snowman + 19 - 2 - this.g.k.a(snowmanxx)), snowman + 6.0F + 3.0F, 16777215 + (snowman << 24));
         }
      }
   }

   public void a(avr var1) {
      int snowman = (int)(this.c() * 255.0F);
      if (snowman > 3 && this.i != null) {
         bah snowmanx = this.i.b();
         String snowmanxx = snowmanx != baf.a ? snowmanx.A_().d() : this.i.c().b().d();
         if (snowmanxx != null) {
            int snowmanxxx = (snowman.a() - this.g.k.a(snowmanxx)) / 2;
            int snowmanxxxx = snowman.b() - 35;
            bfl.E();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            this.g.k.a(snowmanxx, (float)snowmanxxx, (float)snowmanxxxx, 16777215 + (snowman << 24));
            bfl.k();
            bfl.F();
         }
      }
   }

   @Override
   public void a(baf var1) {
      this.i = null;
      this.h = 0L;
   }

   public boolean a() {
      return this.i != null;
   }

   public void b(int var1) {
      int snowman = this.i.e() + snowman;

      while (snowman >= 0 && snowman <= 8 && (this.i.a(snowman) == baf.a || !this.i.a(snowman).B_())) {
         snowman += snowman;
      }

      if (snowman >= 0 && snowman <= 8) {
         this.i.b(snowman);
         this.h = ave.J();
      }
   }

   public void b() {
      this.h = ave.J();
      if (this.a()) {
         int snowman = this.i.e();
         if (snowman != -1) {
            this.i.b(snowman);
         }
      } else {
         this.i = new baf(this);
      }
   }
}
