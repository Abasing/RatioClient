import java.util.Random;

public class aeb {
   protected adm a;
   protected Random b;
   protected cj c;
   protected ant d;
   protected aot e = new aop(4);
   protected aot f = new apo(afi.m, 7);
   protected aot g = new apo(afi.n, 6);
   protected aot h;
   protected aot i;
   protected aot j;
   protected aot k;
   protected aot l;
   protected aot m;
   protected aot n;
   protected aot o;
   protected aot p;
   protected aot q;
   protected aot r;
   protected aou s = new aou(afi.N, agw.a.a);
   protected aot t = new aom(afi.P);
   protected aot u = new aom(afi.Q);
   protected aot v = new aoz();
   protected aot w = new apm();
   protected aot x = new aon();
   protected aot y = new apx();
   protected int z;
   protected int A;
   protected int B = 2;
   protected int C = 1;
   protected int D;
   protected int E;
   protected int F;
   protected int G;
   protected int H = 1;
   protected int I = 3;
   protected int J = 1;
   protected int K;
   public boolean L = true;

   public void a(adm var1, Random var2, ady var3, cj var4) {
      if (this.a != null) {
         throw new RuntimeException("Already decorating");
      } else {
         this.a = snowman;
         String snowman = snowman.P().B();
         if (snowman != null) {
            this.d = ant.a.a(snowman).b();
         } else {
            this.d = ant.a.a("").b();
         }

         this.b = snowman;
         this.c = snowman;
         this.h = new apj(afi.d.Q(), this.d.I);
         this.i = new apj(afi.n.Q(), this.d.M);
         this.j = new apj(afi.b.Q().a(ajy.a, ajy.a.b), this.d.Q);
         this.k = new apj(afi.b.Q().a(ajy.a, ajy.a.d), this.d.U);
         this.l = new apj(afi.b.Q().a(ajy.a, ajy.a.f), this.d.Y);
         this.m = new apj(afi.q.Q(), this.d.ac);
         this.n = new apj(afi.p.Q(), this.d.ag);
         this.o = new apj(afi.o.Q(), this.d.ak);
         this.p = new apj(afi.aC.Q(), this.d.ao);
         this.q = new apj(afi.ag.Q(), this.d.as);
         this.r = new apj(afi.x.Q(), this.d.aw);
         this.a(snowman);
         this.a = null;
         this.b = null;
      }
   }

   protected void a(ady var1) {
      this.a();

      for (int snowman = 0; snowman < this.I; snowman++) {
         int snowmanx = this.b.nextInt(16) + 8;
         int snowmanxx = this.b.nextInt(16) + 8;
         this.f.b(this.a, this.b, this.a.r(this.c.a(snowmanx, 0, snowmanxx)));
      }

      for (int snowman = 0; snowman < this.J; snowman++) {
         int snowmanx = this.b.nextInt(16) + 8;
         int snowmanxx = this.b.nextInt(16) + 8;
         this.e.b(this.a, this.b, this.a.r(this.c.a(snowmanx, 0, snowmanxx)));
      }

      for (int snowman = 0; snowman < this.H; snowman++) {
         int snowmanx = this.b.nextInt(16) + 8;
         int snowmanxx = this.b.nextInt(16) + 8;
         this.g.b(this.a, this.b, this.a.r(this.c.a(snowmanx, 0, snowmanxx)));
      }

      int snowman = this.A;
      if (this.b.nextInt(10) == 0) {
         snowman++;
      }

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         int snowmanxx = this.b.nextInt(16) + 8;
         int snowmanxxx = this.b.nextInt(16) + 8;
         aoh snowmanxxxx = snowman.a(this.b);
         snowmanxxxx.e();
         cj snowmanxxxxx = this.a.m(this.c.a(snowmanxx, 0, snowmanxxx));
         if (snowmanxxxx.b(this.a, this.b, snowmanxxxxx)) {
            snowmanxxxx.a(this.a, this.b, snowmanxxxxx);
         }
      }

      for (int snowmanxx = 0; snowmanxx < this.K; snowmanxx++) {
         int snowmanxxx = this.b.nextInt(16) + 8;
         int snowmanxxxx = this.b.nextInt(16) + 8;
         this.v.b(this.a, this.b, this.a.m(this.c.a(snowmanxxx, 0, snowmanxxxx)));
      }

      for (int snowmanxx = 0; snowmanxx < this.B; snowmanxx++) {
         int snowmanxxx = this.b.nextInt(16) + 8;
         int snowmanxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxx = this.a.m(this.c.a(snowmanxxx, 0, snowmanxxxx)).o() + 32;
         if (snowmanxxxxx > 0) {
            int snowmanxxxxxx = this.b.nextInt(snowmanxxxxx);
            cj snowmanxxxxxxx = this.c.a(snowmanxxx, snowmanxxxxxx, snowmanxxxx);
            agw.a snowmanxxxxxxxx = snowman.a(this.b, snowmanxxxxxxx);
            agw snowmanxxxxxxxxx = snowmanxxxxxxxx.a().a();
            if (snowmanxxxxxxxxx.t() != arm.a) {
               this.s.a(snowmanxxxxxxxxx, snowmanxxxxxxxx);
               this.s.b(this.a, this.b, snowmanxxxxxxx);
            }
         }
      }

      for (int snowmanxxx = 0; snowmanxxx < this.C; snowmanxxx++) {
         int snowmanxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxx = this.a.m(this.c.a(snowmanxxxx, 0, snowmanxxxxx)).o() * 2;
         if (snowmanxxxxxx > 0) {
            int snowmanxxxxxxx = this.b.nextInt(snowmanxxxxxx);
            snowman.b(this.b).b(this.a, this.b, this.c.a(snowmanxxxx, snowmanxxxxxxx, snowmanxxxxx));
         }
      }

      for (int snowmanxxxx = 0; snowmanxxxx < this.D; snowmanxxxx++) {
         int snowmanxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxx = this.a.m(this.c.a(snowmanxxxxx, 0, snowmanxxxxxx)).o() * 2;
         if (snowmanxxxxxxx > 0) {
            int snowmanxxxxxxxx = this.b.nextInt(snowmanxxxxxxx);
            new aoq().b(this.a, this.b, this.c.a(snowmanxxxxx, snowmanxxxxxxxx, snowmanxxxxxx));
         }
      }

      for (int snowmanxxxxx = 0; snowmanxxxxx < this.z; snowmanxxxxx++) {
         int snowmanxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxx, 0, snowmanxxxxxxx)).o() * 2;
         if (snowmanxxxxxxxx > 0) {
            int snowmanxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxx);
            cj snowmanxxxxxxxxxx = this.c.a(snowmanxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxx);

            while (snowmanxxxxxxxxxx.o() > 0) {
               cj snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.b();
               if (!this.a.d(snowmanxxxxxxxxxxx)) {
                  break;
               }

               snowmanxxxxxxxxxx = snowmanxxxxxxxxxxx;
            }

            this.y.b(this.a, this.b, snowmanxxxxxxxxxx);
         }
      }

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < this.E; snowmanxxxxxx++) {
         if (this.b.nextInt(4) == 0) {
            int snowmanxxxxxxx = this.b.nextInt(16) + 8;
            int snowmanxxxxxxxx = this.b.nextInt(16) + 8;
            cj snowmanxxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxxx, 0, snowmanxxxxxxxx));
            this.t.b(this.a, this.b, snowmanxxxxxxxxx);
         }

         if (this.b.nextInt(8) == 0) {
            int snowmanxxxxxxx = this.b.nextInt(16) + 8;
            int snowmanxxxxxxxx = this.b.nextInt(16) + 8;
            int snowmanxxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxxx, 0, snowmanxxxxxxxx)).o() * 2;
            if (snowmanxxxxxxxxx > 0) {
               int snowmanxxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxxx);
               cj snowmanxxxxxxxxxxx = this.c.a(snowmanxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxx);
               this.u.b(this.a, this.b, snowmanxxxxxxxxxxx);
            }
         }
      }

      if (this.b.nextInt(4) == 0) {
         int snowmanxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxx, 0, snowmanxxxxxxx)).o() * 2;
         if (snowmanxxxxxxxx > 0) {
            int snowmanxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxx);
            this.t.b(this.a, this.b, this.c.a(snowmanxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxx));
         }
      }

      if (this.b.nextInt(8) == 0) {
         int snowmanxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxx, 0, snowmanxxxxxxx)).o() * 2;
         if (snowmanxxxxxxxx > 0) {
            int snowmanxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxx);
            this.u.b(this.a, this.b, this.c.a(snowmanxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxx));
         }
      }

      for (int snowmanxxxxxx = 0; snowmanxxxxxx < this.F; snowmanxxxxxx++) {
         int snowmanxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxxx, 0, snowmanxxxxxxxx)).o() * 2;
         if (snowmanxxxxxxxxx > 0) {
            int snowmanxxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxxx);
            this.w.b(this.a, this.b, this.c.a(snowmanxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxx));
         }
      }

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 10; snowmanxxxxxxx++) {
         int snowmanxxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxxxx, 0, snowmanxxxxxxxxx)).o() * 2;
         if (snowmanxxxxxxxxxx > 0) {
            int snowmanxxxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxxxx);
            this.w.b(this.a, this.b, this.c.a(snowmanxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxx));
         }
      }

      if (this.b.nextInt(32) == 0) {
         int snowmanxxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxxxx, 0, snowmanxxxxxxxxx)).o() * 2;
         if (snowmanxxxxxxxxxx > 0) {
            int snowmanxxxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxxxx);
            new apl().b(this.a, this.b, this.c.a(snowmanxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxx));
         }
      }

      for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < this.G; snowmanxxxxxxxx++) {
         int snowmanxxxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxxxx = this.b.nextInt(16) + 8;
         int snowmanxxxxxxxxxxx = this.a.m(this.c.a(snowmanxxxxxxxxx, 0, snowmanxxxxxxxxxx)).o() * 2;
         if (snowmanxxxxxxxxxxx > 0) {
            int snowmanxxxxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxxxxx);
            this.x.b(this.a, this.b, this.c.a(snowmanxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxx));
         }
      }

      if (this.L) {
         for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 50; snowmanxxxxxxxxx++) {
            int snowmanxxxxxxxxxx = this.b.nextInt(16) + 8;
            int snowmanxxxxxxxxxxx = this.b.nextInt(16) + 8;
            int snowmanxxxxxxxxxxxx = this.b.nextInt(248) + 8;
            if (snowmanxxxxxxxxxxxx > 0) {
               int snowmanxxxxxxxxxxxxx = this.b.nextInt(snowmanxxxxxxxxxxxx);
               cj snowmanxxxxxxxxxxxxxx = this.c.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxx);
               new apr(afi.i).b(this.a, this.b, snowmanxxxxxxxxxxxxxx);
            }
         }

         for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < 20; snowmanxxxxxxxxxx++) {
            int snowmanxxxxxxxxxxx = this.b.nextInt(16) + 8;
            int snowmanxxxxxxxxxxxx = this.b.nextInt(16) + 8;
            int snowmanxxxxxxxxxxxxx = this.b.nextInt(this.b.nextInt(this.b.nextInt(240) + 8) + 8);
            cj snowmanxxxxxxxxxxxxxx = this.c.a(snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
            new apr(afi.k).b(this.a, this.b, snowmanxxxxxxxxxxxxxx);
         }
      }
   }

   protected void a(int var1, aot var2, int var3, int var4) {
      if (snowman < snowman) {
         int snowman = snowman;
         snowman = snowman;
         snowman = snowman;
      } else if (snowman == snowman) {
         if (snowman < 255) {
            snowman++;
         } else {
            snowman--;
         }
      }

      for (int snowman = 0; snowman < snowman; snowman++) {
         cj snowmanx = this.c.a(this.b.nextInt(16), this.b.nextInt(snowman - snowman) + snowman, this.b.nextInt(16));
         snowman.b(this.a, this.b, snowmanx);
      }
   }

   protected void b(int var1, aot var2, int var3, int var4) {
      for (int snowman = 0; snowman < snowman; snowman++) {
         cj snowmanx = this.c.a(this.b.nextInt(16), this.b.nextInt(snowman) + this.b.nextInt(snowman) + snowman - snowman, this.b.nextInt(16));
         snowman.b(this.a, this.b, snowmanx);
      }
   }

   protected void a() {
      this.a(this.d.J, this.h, this.d.K, this.d.L);
      this.a(this.d.N, this.i, this.d.O, this.d.P);
      this.a(this.d.V, this.k, this.d.W, this.d.X);
      this.a(this.d.R, this.j, this.d.S, this.d.T);
      this.a(this.d.Z, this.l, this.d.aa, this.d.ab);
      this.a(this.d.ad, this.m, this.d.ae, this.d.af);
      this.a(this.d.ah, this.n, this.d.ai, this.d.aj);
      this.a(this.d.al, this.o, this.d.am, this.d.an);
      this.a(this.d.ap, this.p, this.d.aq, this.d.ar);
      this.a(this.d.at, this.q, this.d.au, this.d.av);
      this.b(this.d.ax, this.r, this.d.ay, this.d.az);
   }
}
