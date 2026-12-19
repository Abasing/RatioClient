public class xd extends ws {
   public xd(adm var1) {
      super(snowman);
      this.a(0.3125F, 0.3125F);
   }

   public xd(adm var1, pr var2, double var3, double var5, double var7) {
      super(snowman, snowman, snowman, snowman, snowman);
      this.a(0.3125F, 0.3125F);
   }

   @Override
   protected float j() {
      return this.l() ? 0.73F : super.j();
   }

   public xd(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(0.3125F, 0.3125F);
   }

   @Override
   public boolean at() {
      return false;
   }

   @Override
   public float a(adi var1, adm var2, cj var3, alz var4) {
      float snowman = super.a(snowman, snowman, snowman, snowman);
      afh snowmanx = snowman.c();
      if (this.l() && uk.a(snowmanx)) {
         snowman = Math.min(0.8F, snowman);
      }

      return snowman;
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         if (snowman.d != null) {
            if (this.a != null) {
               if (snowman.d.a(ow.a(this.a), 8.0F)) {
                  if (!snowman.d.ai()) {
                     this.a.h(5.0F);
                  } else {
                     this.a(this.a, snowman.d);
                  }
               }
            } else {
               snowman.d.a(ow.l, 5.0F);
            }

            if (snowman.d instanceof pr) {
               int snowman = 0;
               if (this.o.aa() == oj.c) {
                  snowman = 10;
               } else if (this.o.aa() == oj.d) {
                  snowman = 40;
               }

               if (snowman > 0) {
                  ((pr)snowman.d).c(new pf(pe.v.H, 20 * snowman, 1));
               }
            }
         }

         this.o.a(this, this.s, this.t, this.u, 1.0F, false, this.o.Q().b("mobGriefing"));
         this.J();
      }
   }

   @Override
   public boolean ad() {
      return false;
   }

   @Override
   public boolean a(ow var1, float var2) {
      return false;
   }

   @Override
   protected void h() {
      this.ac.a(10, Byte.valueOf((byte)0));
   }

   public boolean l() {
      return this.ac.a(10) == 1;
   }

   public void a(boolean var1) {
      this.ac.b(10, Byte.valueOf((byte)(snowman ? 1 : 0)));
   }
}
