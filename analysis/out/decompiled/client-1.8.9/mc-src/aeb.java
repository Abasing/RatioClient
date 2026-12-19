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
         this.a = ☃;
         String ☃ = ☃.P().B();
         if (☃ != null) {
            this.d = ant.a.a(☃).b();
         } else {
            this.d = ant.a.a("").b();
         }

         this.b = ☃;
         this.c = ☃;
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
         this.a(☃);
         this.a = null;
         this.b = null;
      }
   }

   protected void a(ady var1) {
      this.a();

      for (int ☃ = 0; ☃ < this.I; ☃++) {
         int ☃x = this.b.nextInt(16) + 8;
         int ☃xx = this.b.nextInt(16) + 8;
         this.f.b(this.a, this.b, this.a.r(this.c.a(☃x, 0, ☃xx)));
      }

      for (int ☃ = 0; ☃ < this.J; ☃++) {
         int ☃x = this.b.nextInt(16) + 8;
         int ☃xx = this.b.nextInt(16) + 8;
         this.e.b(this.a, this.b, this.a.r(this.c.a(☃x, 0, ☃xx)));
      }

      for (int ☃ = 0; ☃ < this.H; ☃++) {
         int ☃x = this.b.nextInt(16) + 8;
         int ☃xx = this.b.nextInt(16) + 8;
         this.g.b(this.a, this.b, this.a.r(this.c.a(☃x, 0, ☃xx)));
      }

      int ☃ = this.A;
      if (this.b.nextInt(10) == 0) {
         ☃++;
      }

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         int ☃xx = this.b.nextInt(16) + 8;
         int ☃xxx = this.b.nextInt(16) + 8;
         aoh ☃xxxx = ☃.a(this.b);
         ☃xxxx.e();
         cj ☃xxxxx = this.a.m(this.c.a(☃xx, 0, ☃xxx));
         if (☃xxxx.b(this.a, this.b, ☃xxxxx)) {
            ☃xxxx.a(this.a, this.b, ☃xxxxx);
         }
      }

      for (int ☃xx = 0; ☃xx < this.K; ☃xx++) {
         int ☃xxx = this.b.nextInt(16) + 8;
         int ☃xxxx = this.b.nextInt(16) + 8;
         this.v.b(this.a, this.b, this.a.m(this.c.a(☃xxx, 0, ☃xxxx)));
      }

      for (int ☃xx = 0; ☃xx < this.B; ☃xx++) {
         int ☃xxx = this.b.nextInt(16) + 8;
         int ☃xxxx = this.b.nextInt(16) + 8;
         int ☃xxxxx = this.a.m(this.c.a(☃xxx, 0, ☃xxxx)).o() + 32;
         if (☃xxxxx > 0) {
            int ☃xxxxxx = this.b.nextInt(☃xxxxx);
            cj ☃xxxxxxx = this.c.a(☃xxx, ☃xxxxxx, ☃xxxx);
            agw.a ☃xxxxxxxx = ☃.a(this.b, ☃xxxxxxx);
            agw ☃xxxxxxxxx = ☃xxxxxxxx.a().a();
            if (☃xxxxxxxxx.t() != arm.a) {
               this.s.a(☃xxxxxxxxx, ☃xxxxxxxx);
               this.s.b(this.a, this.b, ☃xxxxxxx);
            }
         }
      }

      for (int ☃xxx = 0; ☃xxx < this.C; ☃xxx++) {
         int ☃xxxx = this.b.nextInt(16) + 8;
         int ☃xxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxx = this.a.m(this.c.a(☃xxxx, 0, ☃xxxxx)).o() * 2;
         if (☃xxxxxx > 0) {
            int ☃xxxxxxx = this.b.nextInt(☃xxxxxx);
            ☃.b(this.b).b(this.a, this.b, this.c.a(☃xxxx, ☃xxxxxxx, ☃xxxxx));
         }
      }

      for (int ☃xxxx = 0; ☃xxxx < this.D; ☃xxxx++) {
         int ☃xxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxx = this.a.m(this.c.a(☃xxxxx, 0, ☃xxxxxx)).o() * 2;
         if (☃xxxxxxx > 0) {
            int ☃xxxxxxxx = this.b.nextInt(☃xxxxxxx);
            new aoq().b(this.a, this.b, this.c.a(☃xxxxx, ☃xxxxxxxx, ☃xxxxxx));
         }
      }

      for (int ☃xxxxx = 0; ☃xxxxx < this.z; ☃xxxxx++) {
         int ☃xxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxx = this.a.m(this.c.a(☃xxxxxx, 0, ☃xxxxxxx)).o() * 2;
         if (☃xxxxxxxx > 0) {
            int ☃xxxxxxxxx = this.b.nextInt(☃xxxxxxxx);
            cj ☃xxxxxxxxxx = this.c.a(☃xxxxxx, ☃xxxxxxxxx, ☃xxxxxxx);

            while (☃xxxxxxxxxx.o() > 0) {
               cj ☃xxxxxxxxxxx = ☃xxxxxxxxxx.b();
               if (!this.a.d(☃xxxxxxxxxxx)) {
                  break;
               }

               ☃xxxxxxxxxx = ☃xxxxxxxxxxx;
            }

            this.y.b(this.a, this.b, ☃xxxxxxxxxx);
         }
      }

      for (int ☃xxxxxx = 0; ☃xxxxxx < this.E; ☃xxxxxx++) {
         if (this.b.nextInt(4) == 0) {
            int ☃xxxxxxx = this.b.nextInt(16) + 8;
            int ☃xxxxxxxx = this.b.nextInt(16) + 8;
            cj ☃xxxxxxxxx = this.a.m(this.c.a(☃xxxxxxx, 0, ☃xxxxxxxx));
            this.t.b(this.a, this.b, ☃xxxxxxxxx);
         }

         if (this.b.nextInt(8) == 0) {
            int ☃xxxxxxx = this.b.nextInt(16) + 8;
            int ☃xxxxxxxx = this.b.nextInt(16) + 8;
            int ☃xxxxxxxxx = this.a.m(this.c.a(☃xxxxxxx, 0, ☃xxxxxxxx)).o() * 2;
            if (☃xxxxxxxxx > 0) {
               int ☃xxxxxxxxxx = this.b.nextInt(☃xxxxxxxxx);
               cj ☃xxxxxxxxxxx = this.c.a(☃xxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxx);
               this.u.b(this.a, this.b, ☃xxxxxxxxxxx);
            }
         }
      }

      if (this.b.nextInt(4) == 0) {
         int ☃xxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxx = this.a.m(this.c.a(☃xxxxxx, 0, ☃xxxxxxx)).o() * 2;
         if (☃xxxxxxxx > 0) {
            int ☃xxxxxxxxx = this.b.nextInt(☃xxxxxxxx);
            this.t.b(this.a, this.b, this.c.a(☃xxxxxx, ☃xxxxxxxxx, ☃xxxxxxx));
         }
      }

      if (this.b.nextInt(8) == 0) {
         int ☃xxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxx = this.a.m(this.c.a(☃xxxxxx, 0, ☃xxxxxxx)).o() * 2;
         if (☃xxxxxxxx > 0) {
            int ☃xxxxxxxxx = this.b.nextInt(☃xxxxxxxx);
            this.u.b(this.a, this.b, this.c.a(☃xxxxxx, ☃xxxxxxxxx, ☃xxxxxxx));
         }
      }

      for (int ☃xxxxxx = 0; ☃xxxxxx < this.F; ☃xxxxxx++) {
         int ☃xxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxxx = this.a.m(this.c.a(☃xxxxxxx, 0, ☃xxxxxxxx)).o() * 2;
         if (☃xxxxxxxxx > 0) {
            int ☃xxxxxxxxxx = this.b.nextInt(☃xxxxxxxxx);
            this.w.b(this.a, this.b, this.c.a(☃xxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxx));
         }
      }

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < 10; ☃xxxxxxx++) {
         int ☃xxxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxxxx = this.a.m(this.c.a(☃xxxxxxxx, 0, ☃xxxxxxxxx)).o() * 2;
         if (☃xxxxxxxxxx > 0) {
            int ☃xxxxxxxxxxx = this.b.nextInt(☃xxxxxxxxxx);
            this.w.b(this.a, this.b, this.c.a(☃xxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxx));
         }
      }

      if (this.b.nextInt(32) == 0) {
         int ☃xxxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxxxx = this.a.m(this.c.a(☃xxxxxxxx, 0, ☃xxxxxxxxx)).o() * 2;
         if (☃xxxxxxxxxx > 0) {
            int ☃xxxxxxxxxxx = this.b.nextInt(☃xxxxxxxxxx);
            new apl().b(this.a, this.b, this.c.a(☃xxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxx));
         }
      }

      for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < this.G; ☃xxxxxxxx++) {
         int ☃xxxxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxxxx = this.b.nextInt(16) + 8;
         int ☃xxxxxxxxxxx = this.a.m(this.c.a(☃xxxxxxxxx, 0, ☃xxxxxxxxxx)).o() * 2;
         if (☃xxxxxxxxxxx > 0) {
            int ☃xxxxxxxxxxxx = this.b.nextInt(☃xxxxxxxxxxx);
            this.x.b(this.a, this.b, this.c.a(☃xxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxx));
         }
      }

      if (this.L) {
         for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 50; ☃xxxxxxxxx++) {
            int ☃xxxxxxxxxx = this.b.nextInt(16) + 8;
            int ☃xxxxxxxxxxx = this.b.nextInt(16) + 8;
            int ☃xxxxxxxxxxxx = this.b.nextInt(248) + 8;
            if (☃xxxxxxxxxxxx > 0) {
               int ☃xxxxxxxxxxxxx = this.b.nextInt(☃xxxxxxxxxxxx);
               cj ☃xxxxxxxxxxxxxx = this.c.a(☃xxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxx);
               new apr(afi.i).b(this.a, this.b, ☃xxxxxxxxxxxxxx);
            }
         }

         for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < 20; ☃xxxxxxxxxx++) {
            int ☃xxxxxxxxxxx = this.b.nextInt(16) + 8;
            int ☃xxxxxxxxxxxx = this.b.nextInt(16) + 8;
            int ☃xxxxxxxxxxxxx = this.b.nextInt(this.b.nextInt(this.b.nextInt(240) + 8) + 8);
            cj ☃xxxxxxxxxxxxxx = this.c.a(☃xxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxx);
            new apr(afi.k).b(this.a, this.b, ☃xxxxxxxxxxxxxx);
         }
      }
   }

   protected void a(int var1, aot var2, int var3, int var4) {
      if (☃ < ☃) {
         int ☃ = ☃;
         ☃ = ☃;
         ☃ = ☃;
      } else if (☃ == ☃) {
         if (☃ < 255) {
            ☃++;
         } else {
            ☃--;
         }
      }

      for (int ☃ = 0; ☃ < ☃; ☃++) {
         cj ☃x = this.c.a(this.b.nextInt(16), this.b.nextInt(☃ - ☃) + ☃, this.b.nextInt(16));
         ☃.b(this.a, this.b, ☃x);
      }
   }

   protected void b(int var1, aot var2, int var3, int var4) {
      for (int ☃ = 0; ☃ < ☃; ☃++) {
         cj ☃x = this.c.a(this.b.nextInt(16), this.b.nextInt(☃) + this.b.nextInt(☃) + ☃ - ☃, this.b.nextInt(16));
         ☃.b(this.a, this.b, ☃x);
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
