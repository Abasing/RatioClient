public class bbh extends bbo {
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
   private bct m;
   private bct n;
   private bct o;
   private bct v;
   private bct w;
   private bct x;
   private bct y;
   private bct z;
   private bct A;
   private bct B;
   private bct C;
   private bct D;
   private bct E;
   private bct F;
   private bct G;
   private bct H;
   private bct I;
   private bct J;
   private bct K;
   private bct L;
   private bct M;
   private bct N;
   private bct O;
   private bct P;
   private bct Q;
   private bct R;
   private bct S;

   public bbh() {
      this.t = 128;
      this.u = 128;
      this.k = new bct(this, 0, 34);
      this.k.a(-5.0F, -8.0F, -19.0F, 10, 10, 24);
      this.k.a(0.0F, 11.0F, 9.0F);
      this.l = new bct(this, 44, 0);
      this.l.a(-1.0F, -1.0F, 0.0F, 2, 2, 3);
      this.l.a(0.0F, 3.0F, 14.0F);
      this.a(this.l, -1.134464F, 0.0F, 0.0F);
      this.m = new bct(this, 38, 7);
      this.m.a(-1.5F, -2.0F, 3.0F, 3, 4, 7);
      this.m.a(0.0F, 3.0F, 14.0F);
      this.a(this.m, -1.134464F, 0.0F, 0.0F);
      this.n = new bct(this, 24, 3);
      this.n.a(-1.5F, -4.5F, 9.0F, 3, 4, 7);
      this.n.a(0.0F, 3.0F, 14.0F);
      this.a(this.n, -1.40215F, 0.0F, 0.0F);
      this.o = new bct(this, 78, 29);
      this.o.a(-2.5F, -2.0F, -2.5F, 4, 9, 5);
      this.o.a(4.0F, 9.0F, 11.0F);
      this.v = new bct(this, 78, 43);
      this.v.a(-2.0F, 0.0F, -1.5F, 3, 5, 3);
      this.v.a(4.0F, 16.0F, 11.0F);
      this.w = new bct(this, 78, 51);
      this.w.a(-2.5F, 5.1F, -2.0F, 4, 3, 4);
      this.w.a(4.0F, 16.0F, 11.0F);
      this.x = new bct(this, 96, 29);
      this.x.a(-1.5F, -2.0F, -2.5F, 4, 9, 5);
      this.x.a(-4.0F, 9.0F, 11.0F);
      this.y = new bct(this, 96, 43);
      this.y.a(-1.0F, 0.0F, -1.5F, 3, 5, 3);
      this.y.a(-4.0F, 16.0F, 11.0F);
      this.z = new bct(this, 96, 51);
      this.z.a(-1.5F, 5.1F, -2.0F, 4, 3, 4);
      this.z.a(-4.0F, 16.0F, 11.0F);
      this.A = new bct(this, 44, 29);
      this.A.a(-1.9F, -1.0F, -2.1F, 3, 8, 4);
      this.A.a(4.0F, 9.0F, -8.0F);
      this.B = new bct(this, 44, 41);
      this.B.a(-1.9F, 0.0F, -1.6F, 3, 5, 3);
      this.B.a(4.0F, 16.0F, -8.0F);
      this.C = new bct(this, 44, 51);
      this.C.a(-2.4F, 5.1F, -2.1F, 4, 3, 4);
      this.C.a(4.0F, 16.0F, -8.0F);
      this.D = new bct(this, 60, 29);
      this.D.a(-1.1F, -1.0F, -2.1F, 3, 8, 4);
      this.D.a(-4.0F, 9.0F, -8.0F);
      this.E = new bct(this, 60, 41);
      this.E.a(-1.1F, 0.0F, -1.6F, 3, 5, 3);
      this.E.a(-4.0F, 16.0F, -8.0F);
      this.F = new bct(this, 60, 51);
      this.F.a(-1.6F, 5.1F, -2.1F, 4, 3, 4);
      this.F.a(-4.0F, 16.0F, -8.0F);
      this.a = new bct(this, 0, 0);
      this.a.a(-2.5F, -10.0F, -1.5F, 5, 5, 7);
      this.a.a(0.0F, 4.0F, -10.0F);
      this.a(this.a, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.b = new bct(this, 24, 18);
      this.b.a(-2.0F, -10.0F, -7.0F, 4, 3, 6);
      this.b.a(0.0F, 3.95F, -10.0F);
      this.a(this.b, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.c = new bct(this, 24, 27);
      this.c.a(-2.0F, -7.0F, -6.5F, 4, 2, 5);
      this.c.a(0.0F, 4.0F, -10.0F);
      this.a(this.c, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.a.a(this.b);
      this.a.a(this.c);
      this.d = new bct(this, 0, 0);
      this.d.a(0.45F, -12.0F, 4.0F, 2, 3, 1);
      this.d.a(0.0F, 4.0F, -10.0F);
      this.a(this.d, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.e = new bct(this, 0, 0);
      this.e.a(-2.45F, -12.0F, 4.0F, 2, 3, 1);
      this.e.a(0.0F, 4.0F, -10.0F);
      this.a(this.e, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.f = new bct(this, 0, 12);
      this.f.a(-2.0F, -16.0F, 4.0F, 2, 7, 1);
      this.f.a(0.0F, 4.0F, -10.0F);
      this.a(this.f, (float) (Math.PI / 6), 0.0F, (float) (Math.PI / 12));
      this.g = new bct(this, 0, 12);
      this.g.a(0.0F, -16.0F, 4.0F, 2, 7, 1);
      this.g.a(0.0F, 4.0F, -10.0F);
      this.a(this.g, (float) (Math.PI / 6), 0.0F, (float) (-Math.PI / 12));
      this.h = new bct(this, 0, 12);
      this.h.a(-2.05F, -9.8F, -2.0F, 4, 14, 8);
      this.h.a(0.0F, 4.0F, -10.0F);
      this.a(this.h, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.G = new bct(this, 0, 34);
      this.G.a(-3.0F, 0.0F, 0.0F, 8, 8, 3);
      this.G.a(-7.5F, 3.0F, 10.0F);
      this.a(this.G, 0.0F, (float) (Math.PI / 2), 0.0F);
      this.H = new bct(this, 0, 47);
      this.H.a(-3.0F, 0.0F, 0.0F, 8, 8, 3);
      this.H.a(4.5F, 3.0F, 10.0F);
      this.a(this.H, 0.0F, (float) (Math.PI / 2), 0.0F);
      this.I = new bct(this, 80, 0);
      this.I.a(-5.0F, 0.0F, -3.0F, 10, 1, 8);
      this.I.a(0.0F, 2.0F, 2.0F);
      this.J = new bct(this, 106, 9);
      this.J.a(-1.5F, -1.0F, -3.0F, 3, 1, 2);
      this.J.a(0.0F, 2.0F, 2.0F);
      this.K = new bct(this, 80, 9);
      this.K.a(-4.0F, -1.0F, 3.0F, 8, 1, 2);
      this.K.a(0.0F, 2.0F, 2.0F);
      this.M = new bct(this, 74, 0);
      this.M.a(-0.5F, 6.0F, -1.0F, 1, 2, 2);
      this.M.a(5.0F, 3.0F, 2.0F);
      this.L = new bct(this, 70, 0);
      this.L.a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
      this.L.a(5.0F, 3.0F, 2.0F);
      this.O = new bct(this, 74, 4);
      this.O.a(-0.5F, 6.0F, -1.0F, 1, 2, 2);
      this.O.a(-5.0F, 3.0F, 2.0F);
      this.N = new bct(this, 80, 0);
      this.N.a(-0.5F, 0.0F, -0.5F, 1, 6, 1);
      this.N.a(-5.0F, 3.0F, 2.0F);
      this.P = new bct(this, 74, 13);
      this.P.a(1.5F, -8.0F, -4.0F, 1, 2, 2);
      this.P.a(0.0F, 4.0F, -10.0F);
      this.a(this.P, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.Q = new bct(this, 74, 13);
      this.Q.a(-2.5F, -8.0F, -4.0F, 1, 2, 2);
      this.Q.a(0.0F, 4.0F, -10.0F);
      this.a(this.Q, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.R = new bct(this, 44, 10);
      this.R.a(2.6F, -6.0F, -6.0F, 0, 3, 16);
      this.R.a(0.0F, 4.0F, -10.0F);
      this.S = new bct(this, 44, 5);
      this.S.a(-2.6F, -6.0F, -6.0F, 0, 3, 16);
      this.S.a(0.0F, 4.0F, -10.0F);
      this.j = new bct(this, 58, 0);
      this.j.a(-1.0F, -11.5F, 5.0F, 2, 16, 4);
      this.j.a(0.0F, 4.0F, -10.0F);
      this.a(this.j, (float) (Math.PI / 6), 0.0F, 0.0F);
      this.i = new bct(this, 80, 12);
      this.i.a(-2.5F, -10.1F, -7.0F, 5, 5, 12, 0.2F);
      this.i.a(0.0F, 4.0F, -10.0F);
      this.a(this.i, (float) (Math.PI / 6), 0.0F, 0.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      tp snowman = (tp)snowman;
      int snowmanx = snowman.cl();
      float snowmanxx = snowman.p(0.0F);
      boolean snowmanxxx = snowman.cn();
      boolean snowmanxxxx = snowmanxxx && snowman.cG();
      boolean snowmanxxxxx = snowmanxxx && snowman.cw();
      boolean snowmanxxxxxx = snowmanx == 1 || snowmanx == 2;
      float snowmanxxxxxxx = snowman.cu();
      boolean snowmanxxxxxxxx = snowman.l != null;
      if (snowmanxxxx) {
         this.i.a(snowman);
         this.I.a(snowman);
         this.J.a(snowman);
         this.K.a(snowman);
         this.L.a(snowman);
         this.M.a(snowman);
         this.N.a(snowman);
         this.O.a(snowman);
         this.P.a(snowman);
         this.Q.a(snowman);
         if (snowmanxxxxxxxx) {
            this.R.a(snowman);
            this.S.a(snowman);
         }
      }

      if (!snowmanxxx) {
         bfl.E();
         bfl.a(snowmanxxxxxxx, 0.5F + snowmanxxxxxxx * 0.5F, snowmanxxxxxxx);
         bfl.b(0.0F, 0.95F * (1.0F - snowmanxxxxxxx), 0.0F);
      }

      this.o.a(snowman);
      this.v.a(snowman);
      this.w.a(snowman);
      this.x.a(snowman);
      this.y.a(snowman);
      this.z.a(snowman);
      this.A.a(snowman);
      this.B.a(snowman);
      this.C.a(snowman);
      this.D.a(snowman);
      this.E.a(snowman);
      this.F.a(snowman);
      if (!snowmanxxx) {
         bfl.F();
         bfl.E();
         bfl.a(snowmanxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxx);
         bfl.b(0.0F, 1.35F * (1.0F - snowmanxxxxxxx), 0.0F);
      }

      this.k.a(snowman);
      this.l.a(snowman);
      this.m.a(snowman);
      this.n.a(snowman);
      this.h.a(snowman);
      this.j.a(snowman);
      if (!snowmanxxx) {
         bfl.F();
         bfl.E();
         float snowmanxxxxxxxxx = 0.5F + snowmanxxxxxxx * snowmanxxxxxxx * 0.5F;
         bfl.a(snowmanxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxx);
         if (snowmanxx <= 0.0F) {
            bfl.b(0.0F, 1.35F * (1.0F - snowmanxxxxxxx), 0.0F);
         } else {
            bfl.b(0.0F, 0.9F * (1.0F - snowmanxxxxxxx) * snowmanxx + 1.35F * (1.0F - snowmanxxxxxxx) * (1.0F - snowmanxx), 0.15F * (1.0F - snowmanxxxxxxx) * snowmanxx);
         }
      }

      if (snowmanxxxxxx) {
         this.f.a(snowman);
         this.g.a(snowman);
      } else {
         this.d.a(snowman);
         this.e.a(snowman);
      }

      this.a.a(snowman);
      if (!snowmanxxx) {
         bfl.F();
      }

      if (snowmanxxxxx) {
         this.G.a(snowman);
         this.H.a(snowman);
      }
   }

   private void a(bct var1, float var2, float var3, float var4) {
      snowman.f = snowman;
      snowman.g = snowman;
      snowman.h = snowman;
   }

   private float a(float var1, float var2, float var3) {
      float snowman = snowman - snowman;

      while (snowman < -180.0F) {
         snowman += 360.0F;
      }

      while (snowman >= 180.0F) {
         snowman -= 360.0F;
      }

      return snowman + snowman * snowman;
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      super.a(snowman, snowman, snowman, snowman);
      float snowman = this.a(snowman.aJ, snowman.aI, snowman);
      float snowmanx = this.a(snowman.aL, snowman.aK, snowman);
      float snowmanxx = snowman.B + (snowman.z - snowman.B) * snowman;
      float snowmanxxx = snowmanx - snowman;
      float snowmanxxxx = snowmanxx / (180.0F / (float)Math.PI);
      if (snowmanxxx > 20.0F) {
         snowmanxxx = 20.0F;
      }

      if (snowmanxxx < -20.0F) {
         snowmanxxx = -20.0F;
      }

      if (snowman > 0.2F) {
         snowmanxxxx += ns.b(snowman * 0.4F) * 0.15F * snowman;
      }

      tp snowmanxxxxx = (tp)snowman;
      float snowmanxxxxxx = snowmanxxxxx.p(snowman);
      float snowmanxxxxxxx = snowmanxxxxx.q(snowman);
      float snowmanxxxxxxxx = 1.0F - snowmanxxxxxxx;
      float snowmanxxxxxxxxx = snowmanxxxxx.r(snowman);
      boolean snowmanxxxxxxxxxx = snowmanxxxxx.bm != 0;
      boolean snowmanxxxxxxxxxxx = snowmanxxxxx.cG();
      boolean snowmanxxxxxxxxxxxx = snowmanxxxxx.l != null;
      float snowmanxxxxxxxxxxxxx = snowman.W + snowman;
      float snowmanxxxxxxxxxxxxxx = ns.b(snowman * 0.6662F + (float) Math.PI);
      float snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * 0.8F * snowman;
      this.a.d = 4.0F;
      this.a.e = -10.0F;
      this.l.d = 3.0F;
      this.m.e = 14.0F;
      this.H.d = 3.0F;
      this.H.e = 10.0F;
      this.k.f = 0.0F;
      this.a.f = (float) (Math.PI / 6) + snowmanxxxx;
      this.a.g = snowmanxxx / (180.0F / (float)Math.PI);
      this.a.f = snowmanxxxxxxx * ((float) (Math.PI / 12) + snowmanxxxx) + snowmanxxxxxx * 2.18166F + (1.0F - Math.max(snowmanxxxxxxx, snowmanxxxxxx)) * this.a.f;
      this.a.g = snowmanxxxxxxx * snowmanxxx / (180.0F / (float)Math.PI) + (1.0F - Math.max(snowmanxxxxxxx, snowmanxxxxxx)) * this.a.g;
      this.a.d = snowmanxxxxxxx * -6.0F + snowmanxxxxxx * 11.0F + (1.0F - Math.max(snowmanxxxxxxx, snowmanxxxxxx)) * this.a.d;
      this.a.e = snowmanxxxxxxx * -1.0F + snowmanxxxxxx * -10.0F + (1.0F - Math.max(snowmanxxxxxxx, snowmanxxxxxx)) * this.a.e;
      this.l.d = snowmanxxxxxxx * 9.0F + snowmanxxxxxxxx * this.l.d;
      this.m.e = snowmanxxxxxxx * 18.0F + snowmanxxxxxxxx * this.m.e;
      this.H.d = snowmanxxxxxxx * 5.5F + snowmanxxxxxxxx * this.H.d;
      this.H.e = snowmanxxxxxxx * 15.0F + snowmanxxxxxxxx * this.H.e;
      this.k.f = snowmanxxxxxxx * -45.0F / (180.0F / (float)Math.PI) + snowmanxxxxxxxx * this.k.f;
      this.d.d = this.a.d;
      this.e.d = this.a.d;
      this.f.d = this.a.d;
      this.g.d = this.a.d;
      this.h.d = this.a.d;
      this.b.d = 0.02F;
      this.c.d = 0.0F;
      this.j.d = this.a.d;
      this.d.e = this.a.e;
      this.e.e = this.a.e;
      this.f.e = this.a.e;
      this.g.e = this.a.e;
      this.h.e = this.a.e;
      this.b.e = 0.02F - snowmanxxxxxxxxx * 1.0F;
      this.c.e = 0.0F + snowmanxxxxxxxxx * 1.0F;
      this.j.e = this.a.e;
      this.d.f = this.a.f;
      this.e.f = this.a.f;
      this.f.f = this.a.f;
      this.g.f = this.a.f;
      this.h.f = this.a.f;
      this.b.f = 0.0F - 0.09424778F * snowmanxxxxxxxxx;
      this.c.f = 0.0F + (float) (Math.PI / 20) * snowmanxxxxxxxxx;
      this.j.f = this.a.f;
      this.d.g = this.a.g;
      this.e.g = this.a.g;
      this.f.g = this.a.g;
      this.g.g = this.a.g;
      this.h.g = this.a.g;
      this.b.g = 0.0F;
      this.c.g = 0.0F;
      this.j.g = this.a.g;
      this.G.f = snowmanxxxxxxxxxxxxxxx / 5.0F;
      this.H.f = -snowmanxxxxxxxxxxxxxxx / 5.0F;
      float snowmanxxxxxxxxxxxxxxxx = (float) (Math.PI / 2);
      float snowmanxxxxxxxxxxxxxxxxx = (float) (Math.PI * 3.0 / 2.0);
      float snowmanxxxxxxxxxxxxxxxxxx = (float) (-Math.PI / 3);
      float snowmanxxxxxxxxxxxxxxxxxxx = (float) (Math.PI / 12) * snowmanxxxxxxx;
      float snowmanxxxxxxxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxxx * 0.6F + (float) Math.PI);
      this.A.d = -2.0F * snowmanxxxxxxx + 9.0F * snowmanxxxxxxxx;
      this.A.e = -2.0F * snowmanxxxxxxx + -8.0F * snowmanxxxxxxxx;
      this.D.d = this.A.d;
      this.D.e = this.A.e;
      this.v.d = this.o.d + ns.a((float) (Math.PI / 2) + snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxx * -snowmanxxxxxxxxxxxxxx * 0.5F * snowman) * 7.0F;
      this.v.e = this.o.e + ns.b((float) (Math.PI * 3.0 / 2.0) + snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxx * -snowmanxxxxxxxxxxxxxx * 0.5F * snowman) * 7.0F;
      this.y.d = this.x.d + ns.a((float) (Math.PI / 2) + snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxxxxxxxx * 0.5F * snowman) * 7.0F;
      this.y.e = this.x.e + ns.b((float) (Math.PI * 3.0 / 2.0) + snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxxxxxxxx * 0.5F * snowman) * 7.0F;
      float snowmanxxxxxxxxxxxxxxxxxxxxx = ((float) (-Math.PI / 3) + snowmanxxxxxxxxxxxxxxxxxxxx) * snowmanxxxxxxx + snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxx;
      float snowmanxxxxxxxxxxxxxxxxxxxxxx = ((float) (-Math.PI / 3) + -snowmanxxxxxxxxxxxxxxxxxxxx) * snowmanxxxxxxx + -snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxx;
      this.B.d = this.A.d + ns.a((float) (Math.PI / 2) + snowmanxxxxxxxxxxxxxxxxxxxxx) * 7.0F;
      this.B.e = this.A.e + ns.b((float) (Math.PI * 3.0 / 2.0) + snowmanxxxxxxxxxxxxxxxxxxxxx) * 7.0F;
      this.E.d = this.D.d + ns.a((float) (Math.PI / 2) + snowmanxxxxxxxxxxxxxxxxxxxxxx) * 7.0F;
      this.E.e = this.D.e + ns.b((float) (Math.PI * 3.0 / 2.0) + snowmanxxxxxxxxxxxxxxxxxxxxxx) * 7.0F;
      this.o.f = snowmanxxxxxxxxxxxxxxxxxxx + -snowmanxxxxxxxxxxxxxx * 0.5F * snowman * snowmanxxxxxxxx;
      this.v.f = -0.08726646F * snowmanxxxxxxx + (-snowmanxxxxxxxxxxxxxx * 0.5F * snowman - Math.max(0.0F, snowmanxxxxxxxxxxxxxx * 0.5F * snowman)) * snowmanxxxxxxxx;
      this.w.f = this.v.f;
      this.x.f = snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * 0.5F * snowman * snowmanxxxxxxxx;
      this.y.f = -0.08726646F * snowmanxxxxxxx + (snowmanxxxxxxxxxxxxxx * 0.5F * snowman - Math.max(0.0F, -snowmanxxxxxxxxxxxxxx * 0.5F * snowman)) * snowmanxxxxxxxx;
      this.z.f = this.y.f;
      this.A.f = snowmanxxxxxxxxxxxxxxxxxxxxx;
      this.B.f = (this.A.f + (float) Math.PI * Math.max(0.0F, 0.2F + snowmanxxxxxxxxxxxxxxxxxxxx * 0.2F)) * snowmanxxxxxxx
         + (snowmanxxxxxxxxxxxxxxx + Math.max(0.0F, snowmanxxxxxxxxxxxxxx * 0.5F * snowman)) * snowmanxxxxxxxx;
      this.C.f = this.B.f;
      this.D.f = snowmanxxxxxxxxxxxxxxxxxxxxxx;
      this.E.f = (this.D.f + (float) Math.PI * Math.max(0.0F, 0.2F - snowmanxxxxxxxxxxxxxxxxxxxx * 0.2F)) * snowmanxxxxxxx
         + (-snowmanxxxxxxxxxxxxxxx + Math.max(0.0F, -snowmanxxxxxxxxxxxxxx * 0.5F * snowman)) * snowmanxxxxxxxx;
      this.F.f = this.E.f;
      this.w.d = this.v.d;
      this.w.e = this.v.e;
      this.z.d = this.y.d;
      this.z.e = this.y.e;
      this.C.d = this.B.d;
      this.C.e = this.B.e;
      this.F.d = this.E.d;
      this.F.e = this.E.e;
      if (snowmanxxxxxxxxxxx) {
         this.I.d = snowmanxxxxxxx * 0.5F + snowmanxxxxxxxx * 2.0F;
         this.I.e = snowmanxxxxxxx * 11.0F + snowmanxxxxxxxx * 2.0F;
         this.J.d = this.I.d;
         this.K.d = this.I.d;
         this.L.d = this.I.d;
         this.N.d = this.I.d;
         this.M.d = this.I.d;
         this.O.d = this.I.d;
         this.G.d = this.H.d;
         this.J.e = this.I.e;
         this.K.e = this.I.e;
         this.L.e = this.I.e;
         this.N.e = this.I.e;
         this.M.e = this.I.e;
         this.O.e = this.I.e;
         this.G.e = this.H.e;
         this.I.f = this.k.f;
         this.J.f = this.k.f;
         this.K.f = this.k.f;
         this.R.d = this.a.d;
         this.S.d = this.a.d;
         this.i.d = this.a.d;
         this.P.d = this.a.d;
         this.Q.d = this.a.d;
         this.R.e = this.a.e;
         this.S.e = this.a.e;
         this.i.e = this.a.e;
         this.P.e = this.a.e;
         this.Q.e = this.a.e;
         this.R.f = snowmanxxxx;
         this.S.f = snowmanxxxx;
         this.i.f = this.a.f;
         this.P.f = this.a.f;
         this.Q.f = this.a.f;
         this.i.g = this.a.g;
         this.P.g = this.a.g;
         this.R.g = this.a.g;
         this.Q.g = this.a.g;
         this.S.g = this.a.g;
         if (snowmanxxxxxxxxxxxx) {
            this.L.f = (float) (-Math.PI / 3);
            this.M.f = (float) (-Math.PI / 3);
            this.N.f = (float) (-Math.PI / 3);
            this.O.f = (float) (-Math.PI / 3);
            this.L.h = 0.0F;
            this.M.h = 0.0F;
            this.N.h = 0.0F;
            this.O.h = 0.0F;
         } else {
            this.L.f = snowmanxxxxxxxxxxxxxxx / 3.0F;
            this.M.f = snowmanxxxxxxxxxxxxxxx / 3.0F;
            this.N.f = snowmanxxxxxxxxxxxxxxx / 3.0F;
            this.O.f = snowmanxxxxxxxxxxxxxxx / 3.0F;
            this.L.h = snowmanxxxxxxxxxxxxxxx / 5.0F;
            this.M.h = snowmanxxxxxxxxxxxxxxx / 5.0F;
            this.N.h = -snowmanxxxxxxxxxxxxxxx / 5.0F;
            this.O.h = -snowmanxxxxxxxxxxxxxxx / 5.0F;
         }
      }

      snowmanxxxxxxxxxxxxxxxx = -1.3089F + snowman * 1.5F;
      if (snowmanxxxxxxxxxxxxxxxx > 0.0F) {
         snowmanxxxxxxxxxxxxxxxx = 0.0F;
      }

      if (snowmanxxxxxxxxxx) {
         this.l.g = ns.b(snowmanxxxxxxxxxxxxx * 0.7F);
         snowmanxxxxxxxxxxxxxxxx = 0.0F;
      } else {
         this.l.g = 0.0F;
      }

      this.m.g = this.l.g;
      this.n.g = this.l.g;
      this.m.d = this.l.d;
      this.n.d = this.l.d;
      this.m.e = this.l.e;
      this.n.e = this.l.e;
      this.l.f = snowmanxxxxxxxxxxxxxxxx;
      this.m.f = snowmanxxxxxxxxxxxxxxxx;
      this.n.f = -0.2618F + snowmanxxxxxxxxxxxxxxxx;
   }
}
