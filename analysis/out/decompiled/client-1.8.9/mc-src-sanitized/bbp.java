public class bbp extends bbo {
   bct a;
   bct b;
   bct c;
   bct d;
   bct e;
   bct f;
   bct g;
   bct h;
   int i = 1;

   public bbp() {
      this.a("head.main", 0, 0);
      this.a("head.nose", 0, 24);
      this.a("head.ear1", 0, 10);
      this.a("head.ear2", 6, 10);
      this.g = new bct(this, "head");
      this.g.a("main", -2.5F, -2.0F, -3.0F, 5, 4, 5);
      this.g.a("nose", -1.5F, 0.0F, -4.0F, 3, 2, 2);
      this.g.a("ear1", -2.0F, -3.0F, 0.0F, 1, 1, 2);
      this.g.a("ear2", 1.0F, -3.0F, 0.0F, 1, 1, 2);
      this.g.a(0.0F, 15.0F, -9.0F);
      this.h = new bct(this, 20, 0);
      this.h.a(-2.0F, 3.0F, -8.0F, 4, 16, 6, 0.0F);
      this.h.a(0.0F, 12.0F, -10.0F);
      this.e = new bct(this, 0, 15);
      this.e.a(-0.5F, 0.0F, 0.0F, 1, 8, 1);
      this.e.f = 0.9F;
      this.e.a(0.0F, 15.0F, 8.0F);
      this.f = new bct(this, 4, 15);
      this.f.a(-0.5F, 0.0F, 0.0F, 1, 8, 1);
      this.f.a(0.0F, 20.0F, 14.0F);
      this.a = new bct(this, 8, 13);
      this.a.a(-1.0F, 0.0F, 1.0F, 2, 6, 2);
      this.a.a(1.1F, 18.0F, 5.0F);
      this.b = new bct(this, 8, 13);
      this.b.a(-1.0F, 0.0F, 1.0F, 2, 6, 2);
      this.b.a(-1.1F, 18.0F, 5.0F);
      this.c = new bct(this, 40, 0);
      this.c.a(-1.0F, 0.0F, 0.0F, 2, 10, 2);
      this.c.a(1.2F, 13.8F, -5.0F);
      this.d = new bct(this, 40, 0);
      this.d.a(-1.0F, 0.0F, 0.0F, 2, 10, 2);
      this.d.a(-1.2F, 13.8F, -5.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (this.r) {
         float snowman = 2.0F;
         bfl.E();
         bfl.a(1.5F / snowman, 1.5F / snowman, 1.5F / snowman);
         bfl.b(0.0F, 10.0F * snowman, 4.0F * snowman);
         this.g.a(snowman);
         bfl.F();
         bfl.E();
         bfl.a(1.0F / snowman, 1.0F / snowman, 1.0F / snowman);
         bfl.b(0.0F, 24.0F * snowman, 0.0F);
         this.h.a(snowman);
         this.a.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         bfl.F();
      } else {
         this.g.a(snowman);
         this.h.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         this.a.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      this.g.f = snowman / (180.0F / (float)Math.PI);
      this.g.g = snowman / (180.0F / (float)Math.PI);
      if (this.i != 3) {
         this.h.f = (float) (Math.PI / 2);
         if (this.i == 2) {
            this.a.f = ns.b(snowman * 0.6662F) * 1.0F * snowman;
            this.b.f = ns.b(snowman * 0.6662F + 0.3F) * 1.0F * snowman;
            this.c.f = ns.b(snowman * 0.6662F + (float) Math.PI + 0.3F) * 1.0F * snowman;
            this.d.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.0F * snowman;
            this.f.f = 1.7278761F + (float) (Math.PI / 10) * ns.b(snowman) * snowman;
         } else {
            this.a.f = ns.b(snowman * 0.6662F) * 1.0F * snowman;
            this.b.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.0F * snowman;
            this.c.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.0F * snowman;
            this.d.f = ns.b(snowman * 0.6662F) * 1.0F * snowman;
            if (this.i == 1) {
               this.f.f = 1.7278761F + (float) (Math.PI / 4) * ns.b(snowman) * snowman;
            } else {
               this.f.f = 1.7278761F + 0.47123894F * ns.b(snowman) * snowman;
            }
         }
      }
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      ts snowman = (ts)snowman;
      this.h.d = 12.0F;
      this.h.e = -10.0F;
      this.g.d = 15.0F;
      this.g.e = -9.0F;
      this.e.d = 15.0F;
      this.e.e = 8.0F;
      this.f.d = 20.0F;
      this.f.e = 14.0F;
      this.c.d = this.d.d = 13.8F;
      this.c.e = this.d.e = -5.0F;
      this.a.d = this.b.d = 18.0F;
      this.a.e = this.b.e = 5.0F;
      this.e.f = 0.9F;
      if (snowman.av()) {
         this.h.d++;
         this.g.d += 2.0F;
         this.e.d++;
         this.f.d += -4.0F;
         this.f.e += 2.0F;
         this.e.f = (float) (Math.PI / 2);
         this.f.f = (float) (Math.PI / 2);
         this.i = 0;
      } else if (snowman.aw()) {
         this.f.d = this.e.d;
         this.f.e += 2.0F;
         this.e.f = (float) (Math.PI / 2);
         this.f.f = (float) (Math.PI / 2);
         this.i = 2;
      } else if (snowman.cn()) {
         this.h.f = (float) (Math.PI / 4);
         this.h.d += -4.0F;
         this.h.e += 5.0F;
         this.g.d += -3.3F;
         this.g.e++;
         this.e.d += 8.0F;
         this.e.e += -2.0F;
         this.f.d += 2.0F;
         this.f.e += -0.8F;
         this.e.f = 1.7278761F;
         this.f.f = 2.670354F;
         this.c.f = this.d.f = (float) (-Math.PI / 20);
         this.c.d = this.d.d = 15.8F;
         this.c.e = this.d.e = -7.0F;
         this.a.f = this.b.f = (float) (-Math.PI / 2);
         this.a.d = this.b.d = 21.0F;
         this.a.e = this.b.e = 1.0F;
         this.i = 3;
      } else {
         this.i = 1;
      }
   }
}
