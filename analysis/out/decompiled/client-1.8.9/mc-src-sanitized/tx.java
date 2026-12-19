public class tx extends tz {
   public float a;
   public float b;
   public float c;
   public float bk;
   public float bl;
   public float bm;
   public float bn;
   public float bo;
   private float bp;
   private float bq;
   private float br;
   private float bs;
   private float bt;
   private float bu;

   public tx(adm var1) {
      super(snowman);
      this.a(0.95F, 0.95F);
      this.V.setSeed(1 + this.F());
      this.bq = 1.0F / (this.V.nextFloat() + 1.0F) * 0.2F;
      this.i.a(0, new tx.a(this));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(10.0);
   }

   @Override
   public float aS() {
      return this.K * 0.5F;
   }

   @Override
   protected String z() {
      return null;
   }

   @Override
   protected String bo() {
      return null;
   }

   @Override
   protected String bp() {
      return null;
   }

   @Override
   protected float bB() {
      return 0.4F;
   }

   @Override
   protected zw A() {
      return null;
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(3 + snowman) + 1;

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(new zx(zy.aW, 1, zd.p.b()), 0.0F);
      }
   }

   @Override
   public boolean V() {
      return this.o.a(this.aR().b(0.0, -0.6F, 0.0), arm.h, this);
   }

   @Override
   public void m() {
      super.m();
      this.b = this.a;
      this.bk = this.c;
      this.bm = this.bl;
      this.bo = this.bn;
      this.bl = this.bl + this.bq;
      if (this.bl > Math.PI * 2) {
         if (this.o.D) {
            this.bl = (float) (Math.PI * 2);
         } else {
            this.bl = (float)(this.bl - (Math.PI * 2));
            if (this.V.nextInt(10) == 0) {
               this.bq = 1.0F / (this.V.nextFloat() + 1.0F) * 0.2F;
            }

            this.o.a(this, (byte)19);
         }
      }

      if (this.Y) {
         if (this.bl < (float) Math.PI) {
            float snowman = this.bl / (float) Math.PI;
            this.bn = ns.a(snowman * snowman * (float) Math.PI) * (float) Math.PI * 0.25F;
            if (snowman > 0.75) {
               this.bp = 1.0F;
               this.br = 1.0F;
            } else {
               this.br *= 0.8F;
            }
         } else {
            this.bn = 0.0F;
            this.bp *= 0.9F;
            this.br *= 0.99F;
         }

         if (!this.o.D) {
            this.v = this.bs * this.bp;
            this.w = this.bt * this.bp;
            this.x = this.bu * this.bp;
         }

         float snowman = ns.a(this.v * this.v + this.x * this.x);
         this.aI = this.aI + (-((float)ns.b(this.v, this.x)) * 180.0F / (float) Math.PI - this.aI) * 0.1F;
         this.y = this.aI;
         this.c = (float)(this.c + Math.PI * this.br * 1.5);
         this.a = this.a + (-((float)ns.b((double)snowman, this.w)) * 180.0F / (float) Math.PI - this.a) * 0.1F;
      } else {
         this.bn = ns.e(ns.a(this.bl)) * (float) Math.PI * 0.25F;
         if (!this.o.D) {
            this.v = 0.0;
            this.w -= 0.08;
            this.w *= 0.98F;
            this.x = 0.0;
         }

         this.a = (float)(this.a + (-90.0F - this.a) * 0.02);
      }
   }

   @Override
   public void g(float var1, float var2) {
      this.d(this.v, this.w, this.x);
   }

   @Override
   public boolean bR() {
      return this.t > 45.0 && this.t < this.o.F() && super.bR();
   }

   @Override
   public void a(byte var1) {
      if (snowman == 19) {
         this.bl = 0.0F;
      } else {
         super.a(snowman);
      }
   }

   public void b(float var1, float var2, float var3) {
      this.bs = snowman;
      this.bt = snowman;
      this.bu = snowman;
   }

   public boolean n() {
      return this.bs != 0.0F || this.bt != 0.0F || this.bu != 0.0F;
   }

   static class a extends rd {
      private tx a;

      public a(tx var1) {
         this.a = snowman;
      }

      @Override
      public boolean a() {
         return true;
      }

      @Override
      public void e() {
         int snowman = this.a.bh();
         if (snowman > 100) {
            this.a.b(0.0F, 0.0F, 0.0F);
         } else if (this.a.bc().nextInt(50) == 0 || !this.a.Y || !this.a.n()) {
            float snowmanx = this.a.bc().nextFloat() * (float) Math.PI * 2.0F;
            float snowmanxx = ns.b(snowmanx) * 0.2F;
            float snowmanxxx = -0.1F + this.a.bc().nextFloat() * 0.2F;
            float snowmanxxxx = ns.a(snowmanx) * 0.2F;
            this.a.b(snowmanxx, snowmanxxx, snowmanxxxx);
         }
      }
   }
}
