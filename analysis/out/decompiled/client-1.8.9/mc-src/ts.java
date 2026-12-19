public class ts extends qa {
   private qs<wn> bo;
   private sh bp;

   public ts(adm var1) {
      super(☃);
      this.a(0.6F, 0.7F);
      ((sv)this.s()).a(true);
      this.i.a(1, new ra(this));
      this.i.a(2, this.bm);
      this.i.a(3, this.bp = new sh(this, 0.6, zy.aU, true));
      this.i.a(5, new rb(this, 1.0, 10.0F, 5.0F));
      this.i.a(6, new rs(this, 0.8));
      this.i.a(7, new rh(this, 0.3F));
      this.i.a(8, new rr(this));
      this.i.a(9, new qv(this, 0.8));
      this.i.a(10, new rz(this, 0.8));
      this.i.a(11, new ri(this, wn.class, 10.0F));
      this.bi.a(1, new sq<>(this, tn.class, false, null));
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(18, Byte.valueOf((byte)0));
   }

   @Override
   public void E() {
      if (this.q().a()) {
         double ☃ = this.q().b();
         if (☃ == 0.6) {
            this.c(true);
            this.d(false);
         } else if (☃ == 1.33) {
            this.c(false);
            this.d(true);
         } else {
            this.c(false);
            this.d(false);
         }
      } else {
         this.c(false);
         this.d(false);
      }
   }

   @Override
   protected boolean C() {
      return !this.cl() && this.W > 2400;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(10.0);
      this.a(vy.d).a(0.3F);
   }

   @Override
   public void e(float var1, float var2) {
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("CatType", this.ct());
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.r(☃.f("CatType"));
   }

   @Override
   protected String z() {
      if (this.cl()) {
         if (this.cr()) {
            return "mob.cat.purr";
         } else {
            return this.V.nextInt(4) == 0 ? "mob.cat.purreow" : "mob.cat.meow";
         }
      } else {
         return "";
      }
   }

   @Override
   protected String bo() {
      return "mob.cat.hitt";
   }

   @Override
   protected String bp() {
      return "mob.cat.hitt";
   }

   @Override
   protected float bB() {
      return 0.4F;
   }

   @Override
   protected zw A() {
      return zy.aF;
   }

   @Override
   public boolean r(pk var1) {
      return ☃.a(ow.a((pr)this), 3.0F);
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         this.bm.a(false);
         return super.a(☃, ☃);
      }
   }

   @Override
   protected void b(boolean var1, int var2) {
   }

   @Override
   public boolean a(wn var1) {
      zx ☃ = ☃.bi.h();
      if (this.cl()) {
         if (this.e((pr)☃) && !this.o.D && !this.d(☃)) {
            this.bm.a(!this.cn());
         }
      } else if (this.bp.f() && ☃ != null && ☃.b() == zy.aU && ☃.h(this) < 9.0) {
         if (!☃.bA.d) {
            ☃.b--;
         }

         if (☃.b <= 0) {
            ☃.bi.a(☃.bi.c, null);
         }

         if (!this.o.D) {
            if (this.V.nextInt(3) == 0) {
               this.m(true);
               this.r(1 + this.o.s.nextInt(3));
               this.b(☃.aK().toString());
               this.l(true);
               this.bm.a(true);
               this.o.a(this, (byte)7);
            } else {
               this.l(false);
               this.o.a(this, (byte)6);
            }
         }

         return true;
      }

      return super.a(☃);
   }

   public ts b(ph var1) {
      ts ☃ = new ts(this.o);
      if (this.cl()) {
         ☃.b(this.b());
         ☃.m(true);
         ☃.r(this.ct());
      }

      return ☃;
   }

   @Override
   public boolean d(zx var1) {
      return ☃ != null && ☃.b() == zy.aU;
   }

   @Override
   public boolean a(tm var1) {
      if (☃ == this) {
         return false;
      } else if (!this.cl()) {
         return false;
      } else if (!(☃ instanceof ts)) {
         return false;
      } else {
         ts ☃ = (ts)☃;
         return !☃.cl() ? false : this.cr() && ☃.cr();
      }
   }

   public int ct() {
      return this.ac.a(18);
   }

   public void r(int var1) {
      this.ac.b(18, (byte)☃);
   }

   @Override
   public boolean bR() {
      return this.o.s.nextInt(3) != 0;
   }

   @Override
   public boolean bS() {
      if (this.o.a(this.aR(), this) && this.o.a(this, this.aR()).isEmpty() && !this.o.d(this.aR())) {
         cj ☃ = new cj(this.s, this.aR().b, this.u);
         if (☃.o() < this.o.F()) {
            return false;
         }

         afh ☃x = this.o.p(☃.b()).c();
         if (☃x == afi.c || ☃x.t() == arm.j) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String e_() {
      if (this.l_()) {
         return this.aM();
      } else {
         return this.cl() ? di.a("entity.Cat.name") : super.e_();
      }
   }

   @Override
   public void m(boolean var1) {
      super.m(☃);
   }

   @Override
   protected void cm() {
      if (this.bo == null) {
         this.bo = new qs<>(this, wn.class, 16.0F, 0.8, 1.33);
      }

      this.i.a(this.bo);
      if (!this.cl()) {
         this.i.a(4, this.bo);
      }
   }

   @Override
   public pu a(ok var1, pu var2) {
      ☃ = super.a(☃, ☃);
      if (this.o.s.nextInt(7) == 0) {
         for (int ☃ = 0; ☃ < 2; ☃++) {
            ts ☃x = new ts(this.o);
            ☃x.b(this.s, this.t, this.u, this.y, 0.0F);
            ☃x.b(-24000);
            this.o.d(☃x);
         }
      }

      return ☃;
   }
}
