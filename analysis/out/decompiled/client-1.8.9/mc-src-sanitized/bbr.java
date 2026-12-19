public class bbr extends bbj {
   public bct a;
   public bct b;
   public bct c;
   public bct d;
   public bct v;
   private bct w;
   private bct x;
   private boolean y;

   public bbr(float var1, boolean var2) {
      super(snowman, 0.0F, 64, 64);
      this.y = snowman;
      this.x = new bct(this, 24, 0);
      this.x.a(-3.0F, -6.0F, -1.0F, 6, 6, 1, snowman);
      this.w = new bct(this, 0, 0);
      this.w.b(64, 32);
      this.w.a(-5.0F, 0.0F, -1.0F, 10, 16, 1, snowman);
      if (snowman) {
         this.i = new bct(this, 32, 48);
         this.i.a(-1.0F, -2.0F, -2.0F, 3, 12, 4, snowman);
         this.i.a(5.0F, 2.5F, 0.0F);
         this.h = new bct(this, 40, 16);
         this.h.a(-2.0F, -2.0F, -2.0F, 3, 12, 4, snowman);
         this.h.a(-5.0F, 2.5F, 0.0F);
         this.a = new bct(this, 48, 48);
         this.a.a(-1.0F, -2.0F, -2.0F, 3, 12, 4, snowman + 0.25F);
         this.a.a(5.0F, 2.5F, 0.0F);
         this.b = new bct(this, 40, 32);
         this.b.a(-2.0F, -2.0F, -2.0F, 3, 12, 4, snowman + 0.25F);
         this.b.a(-5.0F, 2.5F, 10.0F);
      } else {
         this.i = new bct(this, 32, 48);
         this.i.a(-1.0F, -2.0F, -2.0F, 4, 12, 4, snowman);
         this.i.a(5.0F, 2.0F, 0.0F);
         this.a = new bct(this, 48, 48);
         this.a.a(-1.0F, -2.0F, -2.0F, 4, 12, 4, snowman + 0.25F);
         this.a.a(5.0F, 2.0F, 0.0F);
         this.b = new bct(this, 40, 32);
         this.b.a(-3.0F, -2.0F, -2.0F, 4, 12, 4, snowman + 0.25F);
         this.b.a(-5.0F, 2.0F, 10.0F);
      }

      this.k = new bct(this, 16, 48);
      this.k.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, snowman);
      this.k.a(1.9F, 12.0F, 0.0F);
      this.c = new bct(this, 0, 48);
      this.c.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, snowman + 0.25F);
      this.c.a(1.9F, 12.0F, 0.0F);
      this.d = new bct(this, 0, 32);
      this.d.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, snowman + 0.25F);
      this.d.a(-1.9F, 12.0F, 0.0F);
      this.v = new bct(this, 16, 32);
      this.v.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, snowman + 0.25F);
      this.v.a(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      bfl.E();
      if (this.r) {
         float snowman = 2.0F;
         bfl.a(1.0F / snowman, 1.0F / snowman, 1.0F / snowman);
         bfl.b(0.0F, 24.0F * snowman, 0.0F);
         this.c.a(snowman);
         this.d.a(snowman);
         this.a.a(snowman);
         this.b.a(snowman);
         this.v.a(snowman);
      } else {
         if (snowman.av()) {
            bfl.b(0.0F, 0.2F, 0.0F);
         }

         this.c.a(snowman);
         this.d.a(snowman);
         this.a.a(snowman);
         this.b.a(snowman);
         this.v.a(snowman);
      }

      bfl.F();
   }

   public void b(float var1) {
      a(this.e, this.x);
      this.x.c = 0.0F;
      this.x.d = 0.0F;
      this.x.a(snowman);
   }

   public void c(float var1) {
      this.w.a(snowman);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      a(this.k, this.c);
      a(this.j, this.d);
      a(this.i, this.a);
      a(this.h, this.b);
      a(this.g, this.v);
      if (snowman.av()) {
         this.w.d = 2.0F;
      } else {
         this.w.d = 0.0F;
      }
   }

   public void a() {
      this.h.a(0.0625F);
      this.b.a(0.0625F);
   }

   public void b() {
      this.i.a(0.0625F);
      this.a.a(0.0625F);
   }

   @Override
   public void a(boolean var1) {
      super.a(snowman);
      this.a.j = snowman;
      this.b.j = snowman;
      this.c.j = snowman;
      this.d.j = snowman;
      this.v.j = snowman;
      this.w.j = snowman;
      this.x.j = snowman;
   }

   @Override
   public void a(float var1) {
      if (this.y) {
         this.h.c++;
         this.h.c(snowman);
         this.h.c--;
      } else {
         this.h.c(snowman);
      }
   }
}
