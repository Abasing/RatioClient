import java.util.UUID;

public class vw extends we {
   private static final UUID b = UUID.fromString("49455A49-7EC5-45BA-B886-3B90B23A1718");
   private static final qd c = new qd(b, "Attacking speed boost", 0.05, 0).a(false);
   private int bm;
   private int bn;
   private UUID bo;

   public vw(adm var1) {
      super(snowman);
      this.ab = true;
   }

   @Override
   public void b(pr var1) {
      super.b(snowman);
      if (snowman != null) {
         this.bo = snowman.aK();
      }
   }

   @Override
   protected void n() {
      this.bi.a(1, new vw.b(this));
      this.bi.a(2, new vw.a(this));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(a).a(0.0);
      this.a(vy.d).a(0.23F);
      this.a(vy.e).a(5.0);
   }

   @Override
   public void t_() {
      super.t_();
   }

   @Override
   protected void E() {
      qc snowman = this.a(vy.d);
      if (this.cm()) {
         if (!this.j_() && !snowman.a(c)) {
            snowman.b(c);
         }

         this.bm--;
      } else if (snowman.a(c)) {
         snowman.c(c);
      }

      if (this.bn > 0 && --this.bn == 0) {
         this.a("mob.zombiepig.zpigangry", this.bB() * 2.0F, ((this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F) * 1.8F);
      }

      if (this.bm > 0 && this.bo != null && this.bd() == null) {
         wn snowmanx = this.o.b(this.bo);
         this.b((pr)snowmanx);
         this.aN = snowmanx;
         this.aO = this.be();
      }

      super.E();
   }

   @Override
   public boolean bR() {
      return this.o.aa() != oj.a;
   }

   @Override
   public boolean bS() {
      return this.o.a(this.aR(), this) && this.o.a(this, this.aR()).isEmpty() && !this.o.d(this.aR());
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Anger", (short)this.bm);
      if (this.bo != null) {
         snowman.a("HurtBy", this.bo.toString());
      } else {
         snowman.a("HurtBy", "");
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.bm = snowman.e("Anger");
      String snowman = snowman.j("HurtBy");
      if (snowman.length() > 0) {
         this.bo = UUID.fromString(snowman);
         wn snowmanx = this.o.b(this.bo);
         this.b((pr)snowmanx);
         if (snowmanx != null) {
            this.aN = snowmanx;
            this.aO = this.be();
         }
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         pk snowman = snowman.j();
         if (snowman instanceof wn) {
            this.b(snowman);
         }

         return super.a(snowman, snowman);
      }
   }

   private void b(pk var1) {
      this.bm = 400 + this.V.nextInt(400);
      this.bn = this.V.nextInt(40);
      if (snowman instanceof pr) {
         this.b((pr)snowman);
      }
   }

   public boolean cm() {
      return this.bm > 0;
   }

   @Override
   protected String z() {
      return "mob.zombiepig.zpig";
   }

   @Override
   protected String bo() {
      return "mob.zombiepig.zpighurt";
   }

   @Override
   protected String bp() {
      return "mob.zombiepig.zpigdeath";
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(2 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(zy.bt, 1);
      }

      snowman = this.V.nextInt(2 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(zy.bx, 1);
      }
   }

   @Override
   public boolean a(wn var1) {
      return false;
   }

   @Override
   protected void bq() {
      this.a(zy.k, 1);
   }

   @Override
   protected void a(ok var1) {
      this.c(0, new zx(zy.B));
   }

   @Override
   public pu a(ok var1, pu var2) {
      super.a(snowman, snowman);
      this.m(false);
      return snowman;
   }

   static class a extends sp<wn> {
      public a(vw var1) {
         super(snowman, wn.class, true);
      }

      @Override
      public boolean a() {
         return ((vw)this.e).cm() && super.a();
      }
   }

   static class b extends sm {
      public b(vw var1) {
         super(snowman, true);
      }

      @Override
      protected void a(py var1, pr var2) {
         super.a(snowman, snowman);
         if (snowman instanceof vw) {
            ((vw)snowman).b((pk)snowman);
         }
      }
   }
}
