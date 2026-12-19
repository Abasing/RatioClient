public class bco extends bbo {
   private bct a;
   private bct b;
   private bct c;
   private bct d;
   private bct e;
   private bct f;
   private bct g;
   private bct h;
   private bct i;
   private bct j;
   private bct k;
   private bct l;
   private float m;

   public bco(float var1) {
      this.t = 256;
      this.u = 256;
      this.a("body.body", 0, 0);
      this.a("wing.skin", -56, 88);
      this.a("wingtip.skin", -56, 144);
      this.a("rearleg.main", 0, 0);
      this.a("rearfoot.main", 112, 0);
      this.a("rearlegtip.main", 196, 0);
      this.a("head.upperhead", 112, 30);
      this.a("wing.bone", 112, 88);
      this.a("head.upperlip", 176, 44);
      this.a("jaw.jaw", 176, 65);
      this.a("frontleg.main", 112, 104);
      this.a("wingtip.bone", 112, 136);
      this.a("frontfoot.main", 144, 104);
      this.a("neck.box", 192, 104);
      this.a("frontlegtip.main", 226, 138);
      this.a("body.scale", 220, 53);
      this.a("head.scale", 0, 0);
      this.a("neck.scale", 48, 0);
      this.a("head.nostril", 112, 0);
      float snowman = -16.0F;
      this.a = new bct(this, "head");
      this.a.a("upperlip", -6.0F, -1.0F, -8.0F + snowman, 12, 5, 16);
      this.a.a("upperhead", -8.0F, -8.0F, 6.0F + snowman, 16, 16, 16);
      this.a.i = true;
      this.a.a("scale", -5.0F, -12.0F, 12.0F + snowman, 2, 4, 6);
      this.a.a("nostril", -5.0F, -3.0F, -6.0F + snowman, 2, 2, 4);
      this.a.i = false;
      this.a.a("scale", 3.0F, -12.0F, 12.0F + snowman, 2, 4, 6);
      this.a.a("nostril", 3.0F, -3.0F, -6.0F + snowman, 2, 2, 4);
      this.c = new bct(this, "jaw");
      this.c.a(0.0F, 4.0F, 8.0F + snowman);
      this.c.a("jaw", -6.0F, 0.0F, -16.0F, 12, 4, 16);
      this.a.a(this.c);
      this.b = new bct(this, "neck");
      this.b.a("box", -5.0F, -5.0F, -5.0F, 10, 10, 10);
      this.b.a("scale", -1.0F, -9.0F, -3.0F, 2, 4, 6);
      this.d = new bct(this, "body");
      this.d.a(0.0F, 4.0F, 8.0F);
      this.d.a("body", -12.0F, 0.0F, -16.0F, 24, 24, 64);
      this.d.a("scale", -1.0F, -6.0F, -10.0F, 2, 6, 12);
      this.d.a("scale", -1.0F, -6.0F, 10.0F, 2, 6, 12);
      this.d.a("scale", -1.0F, -6.0F, 30.0F, 2, 6, 12);
      this.k = new bct(this, "wing");
      this.k.a(-12.0F, 5.0F, 2.0F);
      this.k.a("bone", -56.0F, -4.0F, -4.0F, 56, 8, 8);
      this.k.a("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56);
      this.l = new bct(this, "wingtip");
      this.l.a(-56.0F, 0.0F, 0.0F);
      this.l.a("bone", -56.0F, -2.0F, -2.0F, 56, 4, 4);
      this.l.a("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56);
      this.k.a(this.l);
      this.f = new bct(this, "frontleg");
      this.f.a(-12.0F, 20.0F, 2.0F);
      this.f.a("main", -4.0F, -4.0F, -4.0F, 8, 24, 8);
      this.h = new bct(this, "frontlegtip");
      this.h.a(0.0F, 20.0F, -1.0F);
      this.h.a("main", -3.0F, -1.0F, -3.0F, 6, 24, 6);
      this.f.a(this.h);
      this.j = new bct(this, "frontfoot");
      this.j.a(0.0F, 23.0F, 0.0F);
      this.j.a("main", -4.0F, 0.0F, -12.0F, 8, 4, 16);
      this.h.a(this.j);
      this.e = new bct(this, "rearleg");
      this.e.a(-16.0F, 16.0F, 42.0F);
      this.e.a("main", -8.0F, -4.0F, -8.0F, 16, 32, 16);
      this.g = new bct(this, "rearlegtip");
      this.g.a(0.0F, 32.0F, -4.0F);
      this.g.a("main", -6.0F, -2.0F, 0.0F, 12, 32, 12);
      this.e.a(this.g);
      this.i = new bct(this, "rearfoot");
      this.i.a(0.0F, 31.0F, 4.0F);
      this.i.a("main", -9.0F, 0.0F, -20.0F, 18, 6, 24);
      this.g.a(this.i);
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      this.m = snowman;
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      bfl.E();
      ug snowman = (ug)snowman;
      float snowmanx = snowman.bu + (snowman.bv - snowman.bu) * this.m;
      this.c.f = (float)(Math.sin(snowmanx * (float) Math.PI * 2.0F) + 1.0) * 0.2F;
      float snowmanxx = (float)(Math.sin(snowmanx * (float) Math.PI * 2.0F - 1.0F) + 1.0);
      snowmanxx = (snowmanxx * snowmanxx * 1.0F + snowmanxx * 2.0F) * 0.05F;
      bfl.b(0.0F, snowmanxx - 2.0F, -3.0F);
      bfl.b(snowmanxx * 2.0F, 1.0F, 0.0F, 0.0F);
      float snowmanxxx = -30.0F;
      float snowmanxxxx = 0.0F;
      float snowmanxxxxx = 1.5F;
      double[] snowmanxxxxxx = snowman.b(6, this.m);
      float snowmanxxxxxxx = this.a(snowman.b(5, this.m)[0] - snowman.b(10, this.m)[0]);
      float snowmanxxxxxxxx = this.a(snowman.b(5, this.m)[0] + snowmanxxxxxxx / 2.0F);
      snowmanxxx += 2.0F;
      float snowmanxxxxxxxxx = snowmanx * (float) Math.PI * 2.0F;
      snowmanxxx = 20.0F;
      float snowmanxxxxxxxxxx = -12.0F;

      for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < 5; snowmanxxxxxxxxxxx++) {
         double[] snowmanxxxxxxxxxxxx = snowman.b(5 - snowmanxxxxxxxxxxx, this.m);
         float snowmanxxxxxxxxxxxxx = (float)Math.cos(snowmanxxxxxxxxxxx * 0.45F + snowmanxxxxxxxxx) * 0.15F;
         this.b.g = this.a(snowmanxxxxxxxxxxxx[0] - snowmanxxxxxx[0]) * (float) Math.PI / 180.0F * snowmanxxxxx;
         this.b.f = snowmanxxxxxxxxxxxxx + (float)(snowmanxxxxxxxxxxxx[1] - snowmanxxxxxx[1]) * (float) Math.PI / 180.0F * snowmanxxxxx * 5.0F;
         this.b.h = -this.a(snowmanxxxxxxxxxxxx[0] - snowmanxxxxxxxx) * (float) Math.PI / 180.0F * snowmanxxxxx;
         this.b.d = snowmanxxx;
         this.b.e = snowmanxxxxxxxxxx;
         this.b.c = snowmanxxxx;
         snowmanxxx = (float)(snowmanxxx + Math.sin(this.b.f) * 10.0);
         snowmanxxxxxxxxxx = (float)(snowmanxxxxxxxxxx - Math.cos(this.b.g) * Math.cos(this.b.f) * 10.0);
         snowmanxxxx = (float)(snowmanxxxx - Math.sin(this.b.g) * Math.cos(this.b.f) * 10.0);
         this.b.a(snowman);
      }

      this.a.d = snowmanxxx;
      this.a.e = snowmanxxxxxxxxxx;
      this.a.c = snowmanxxxx;
      double[] snowmanxxxxxxxxxxx = snowman.b(0, this.m);
      this.a.g = this.a(snowmanxxxxxxxxxxx[0] - snowmanxxxxxx[0]) * (float) Math.PI / 180.0F * 1.0F;
      this.a.h = -this.a(snowmanxxxxxxxxxxx[0] - snowmanxxxxxxxx) * (float) Math.PI / 180.0F * 1.0F;
      this.a.a(snowman);
      bfl.E();
      bfl.b(0.0F, 1.0F, 0.0F);
      bfl.b(-snowmanxxxxxxx * snowmanxxxxx * 1.0F, 0.0F, 0.0F, 1.0F);
      bfl.b(0.0F, -1.0F, 0.0F);
      this.d.h = 0.0F;
      this.d.a(snowman);

      for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < 2; snowmanxxxxxxxxxxxx++) {
         bfl.o();
         float snowmanxxxxxxxxxxxxx = snowmanx * (float) Math.PI * 2.0F;
         this.k.f = 0.125F - (float)Math.cos(snowmanxxxxxxxxxxxxx) * 0.2F;
         this.k.g = 0.25F;
         this.k.h = (float)(Math.sin(snowmanxxxxxxxxxxxxx) + 0.125) * 0.8F;
         this.l.h = -((float)(Math.sin(snowmanxxxxxxxxxxxxx + 2.0F) + 0.5)) * 0.75F;
         this.e.f = 1.0F + snowmanxx * 0.1F;
         this.g.f = 0.5F + snowmanxx * 0.1F;
         this.i.f = 0.75F + snowmanxx * 0.1F;
         this.f.f = 1.3F + snowmanxx * 0.1F;
         this.h.f = -0.5F - snowmanxx * 0.1F;
         this.j.f = 0.75F + snowmanxx * 0.1F;
         this.k.a(snowman);
         this.f.a(snowman);
         this.e.a(snowman);
         bfl.a(-1.0F, 1.0F, 1.0F);
         if (snowmanxxxxxxxxxxxx == 0) {
            bfl.e(1028);
         }
      }

      bfl.F();
      bfl.e(1029);
      bfl.p();
      float snowmanxxxxxxxxxxxxx = -((float)Math.sin(snowmanx * (float) Math.PI * 2.0F)) * 0.0F;
      snowmanxxxxxxxxx = snowmanx * (float) Math.PI * 2.0F;
      snowmanxxx = 10.0F;
      snowmanxxxxxxxxxx = 60.0F;
      snowmanxxxx = 0.0F;
      snowmanxxxxxx = snowman.b(11, this.m);

      for (int snowmanxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxx < 12; snowmanxxxxxxxxxxxxxx++) {
         snowmanxxxxxxxxxxx = snowman.b(12 + snowmanxxxxxxxxxxxxxx, this.m);
         snowmanxxxxxxxxxxxxx = (float)(snowmanxxxxxxxxxxxxx + Math.sin(snowmanxxxxxxxxxxxxxx * 0.45F + snowmanxxxxxxxxx) * 0.05F);
         this.b.g = (this.a(snowmanxxxxxxxxxxx[0] - snowmanxxxxxx[0]) * snowmanxxxxx + 180.0F) * (float) Math.PI / 180.0F;
         this.b.f = snowmanxxxxxxxxxxxxx + (float)(snowmanxxxxxxxxxxx[1] - snowmanxxxxxx[1]) * (float) Math.PI / 180.0F * snowmanxxxxx * 5.0F;
         this.b.h = this.a(snowmanxxxxxxxxxxx[0] - snowmanxxxxxxxx) * (float) Math.PI / 180.0F * snowmanxxxxx;
         this.b.d = snowmanxxx;
         this.b.e = snowmanxxxxxxxxxx;
         this.b.c = snowmanxxxx;
         snowmanxxx = (float)(snowmanxxx + Math.sin(this.b.f) * 10.0);
         snowmanxxxxxxxxxx = (float)(snowmanxxxxxxxxxx - Math.cos(this.b.g) * Math.cos(this.b.f) * 10.0);
         snowmanxxxx = (float)(snowmanxxxx - Math.sin(this.b.g) * Math.cos(this.b.f) * 10.0);
         this.b.a(snowman);
      }

      bfl.F();
   }

   private float a(double var1) {
      while (snowman >= 180.0) {
         snowman -= 360.0;
      }

      while (snowman < -180.0) {
         snowman += 360.0;
      }

      return (float)snowman;
   }
}
