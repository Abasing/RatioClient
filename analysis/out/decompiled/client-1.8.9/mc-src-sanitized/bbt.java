public class bbt extends bbo {
   public bct a;
   public bct b;
   public bct c;
   public bct d;
   public bct e;
   public bct f;
   protected float g = 8.0F;
   protected float h = 4.0F;

   public bbt(int var1, float var2) {
      this.a = new bct(this, 0, 0);
      this.a.a(-4.0F, -4.0F, -8.0F, 8, 8, 8, snowman);
      this.a.a(0.0F, 18 - snowman, -6.0F);
      this.b = new bct(this, 28, 8);
      this.b.a(-5.0F, -10.0F, -7.0F, 10, 16, 8, snowman);
      this.b.a(0.0F, 17 - snowman, 2.0F);
      this.c = new bct(this, 0, 16);
      this.c.a(-2.0F, 0.0F, -2.0F, 4, snowman, 4, snowman);
      this.c.a(-3.0F, 24 - snowman, 7.0F);
      this.d = new bct(this, 0, 16);
      this.d.a(-2.0F, 0.0F, -2.0F, 4, snowman, 4, snowman);
      this.d.a(3.0F, 24 - snowman, 7.0F);
      this.e = new bct(this, 0, 16);
      this.e.a(-2.0F, 0.0F, -2.0F, 4, snowman, 4, snowman);
      this.e.a(-3.0F, 24 - snowman, -5.0F);
      this.f = new bct(this, 0, 16);
      this.f.a(-2.0F, 0.0F, -2.0F, 4, snowman, 4, snowman);
      this.f.a(3.0F, 24 - snowman, -5.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (this.r) {
         float snowman = 2.0F;
         bfl.E();
         bfl.b(0.0F, this.g * snowman, this.h * snowman);
         this.a.a(snowman);
         bfl.F();
         bfl.E();
         bfl.a(1.0F / snowman, 1.0F / snowman, 1.0F / snowman);
         bfl.b(0.0F, 24.0F * snowman, 0.0F);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         bfl.F();
      } else {
         this.a.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      float snowman = 180.0F / (float)Math.PI;
      this.a.f = snowman / (180.0F / (float)Math.PI);
      this.a.g = snowman / (180.0F / (float)Math.PI);
      this.b.f = (float) (Math.PI / 2);
      this.c.f = ns.b(snowman * 0.6662F) * 1.4F * snowman;
      this.d.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.4F * snowman;
      this.e.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.4F * snowman;
      this.f.f = ns.b(snowman * 0.6662F) * 1.4F * snowman;
   }
}
