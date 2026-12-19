import com.google.common.collect.Sets;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;

public class bdb extends adm {
   private bcy a;
   private bcz b;
   private final Set<pk> c = Sets.newHashSet();
   private final Set<pk> d = Sets.newHashSet();
   private final ave I = ave.A();
   private final Set<adg> J = Sets.newHashSet();

   public bdb(bcy var1, adp var2, int var3, oj var4, nt var5) {
      super(new atx(), new ato(☃, "MpServer"), anm.a(☃), ☃, true);
      this.a = ☃;
      this.P().a(☃);
      this.B(new cj(8, 64, 8));
      this.t.a(this);
      this.v = this.k();
      this.z = new atz();
      this.B();
      this.C();
   }

   @Override
   public void c() {
      super.c();
      this.a(this.K() + 1L);
      if (this.Q().b("doDaylightCycle")) {
         this.b(this.L() + 1L);
      }

      this.B.a("reEntryProcessing");

      for (int ☃ = 0; ☃ < 10 && !this.d.isEmpty(); ☃++) {
         pk ☃x = this.d.iterator().next();
         this.d.remove(☃x);
         if (!this.f.contains(☃x)) {
            this.d(☃x);
         }
      }

      this.B.c("chunkCache");
      this.b.d();
      this.B.c("blocks");
      this.h();
      this.B.b();
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   @Override
   protected amv k() {
      this.b = new bcz(this);
      return this.b;
   }

   @Override
   protected void h() {
      super.h();
      this.J.retainAll(this.E);
      if (this.J.size() == this.E.size()) {
         this.J.clear();
      }

      int ☃ = 0;

      for (adg ☃x : this.E) {
         if (!this.J.contains(☃x)) {
            int ☃xx = ☃x.a * 16;
            int ☃xxx = ☃x.b * 16;
            this.B.a("getChunk");
            amy ☃xxxx = this.a(☃x.a, ☃x.b);
            this.a(☃xx, ☃xxx, ☃xxxx);
            this.B.b();
            this.J.add(☃x);
            if (++☃ >= 10) {
               return;
            }
         }
      }
   }

   public void b(int var1, int var2, boolean var3) {
      if (☃) {
         this.b.c(☃, ☃);
      } else {
         this.b.b(☃, ☃);
      }

      if (!☃) {
         this.b(☃ * 16, 0, ☃ * 16, ☃ * 16 + 15, 256, ☃ * 16 + 15);
      }
   }

   @Override
   public boolean d(pk var1) {
      boolean ☃ = super.d(☃);
      this.c.add(☃);
      if (!☃) {
         this.d.add(☃);
      } else if (☃ instanceof va) {
         this.I.W().a(new bpd((va)☃));
      }

      return ☃;
   }

   @Override
   public void e(pk var1) {
      super.e(☃);
      this.c.remove(☃);
   }

   @Override
   protected void a(pk var1) {
      super.a(☃);
      if (this.d.contains(☃)) {
         this.d.remove(☃);
      }
   }

   @Override
   protected void b(pk var1) {
      super.b(☃);
      boolean ☃ = false;
      if (this.c.contains(☃)) {
         if (☃.ai()) {
            this.d.add(☃);
            ☃ = true;
         } else {
            this.c.remove(☃);
         }
      }
   }

   public void a(int var1, pk var2) {
      pk ☃ = this.a(☃);
      if (☃ != null) {
         this.e(☃);
      }

      this.c.add(☃);
      ☃.d(☃);
      if (!this.d(☃)) {
         this.d.add(☃);
      }

      this.l.a(☃, ☃);
   }

   @Override
   public pk a(int var1) {
      return (pk)(☃ == this.I.h.F() ? this.I.h : super.a(☃));
   }

   public pk e(int var1) {
      pk ☃ = this.l.d(☃);
      if (☃ != null) {
         this.c.remove(☃);
         this.e(☃);
      }

      return ☃;
   }

   public boolean b(cj var1, alz var2) {
      int ☃ = ☃.n();
      int ☃x = ☃.o();
      int ☃xx = ☃.p();
      this.a(☃, ☃x, ☃xx, ☃, ☃x, ☃xx);
      return super.a(☃, ☃, 3);
   }

   @Override
   public void H() {
      this.a.a().a(new fa("Quitting"));
   }

   @Override
   protected void p() {
   }

   @Override
   protected int q() {
      return this.I.t.c;
   }

   public void b(int var1, int var2, int var3) {
      int ☃ = 16;
      Random ☃x = new Random();
      zx ☃xx = this.I.h.bA();
      boolean ☃xxx = this.I.c.l() == adp.a.c && ☃xx != null && afh.a(☃xx.b()) == afi.cv;
      cj.a ☃xxxx = new cj.a();

      for (int ☃xxxxx = 0; ☃xxxxx < 1000; ☃xxxxx++) {
         int ☃xxxxxx = ☃ + this.s.nextInt(☃) - this.s.nextInt(☃);
         int ☃xxxxxxx = ☃ + this.s.nextInt(☃) - this.s.nextInt(☃);
         int ☃xxxxxxxx = ☃ + this.s.nextInt(☃) - this.s.nextInt(☃);
         ☃xxxx.c(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx);
         alz ☃xxxxxxxxx = this.p(☃xxxx);
         ☃xxxxxxxxx.c().c(this, ☃xxxx, ☃xxxxxxxxx, ☃x);
         if (☃xxx && ☃xxxxxxxxx.c() == afi.cv) {
            this.a(cy.J, ☃xxxxxx + 0.5F, ☃xxxxxxx + 0.5F, ☃xxxxxxxx + 0.5F, 0.0, 0.0, 0.0, new int[0]);
         }
      }
   }

   public void a() {
      this.f.removeAll(this.g);

      for (int ☃ = 0; ☃ < this.g.size(); ☃++) {
         pk ☃x = this.g.get(☃);
         int ☃xx = ☃x.ae;
         int ☃xxx = ☃x.ag;
         if (☃x.ad && this.a(☃xx, ☃xxx, true)) {
            this.a(☃xx, ☃xxx).b(☃x);
         }
      }

      for (int ☃x = 0; ☃x < this.g.size(); ☃x++) {
         this.b(this.g.get(☃x));
      }

      this.g.clear();

      for (int ☃x = 0; ☃x < this.f.size(); ☃x++) {
         pk ☃xx = this.f.get(☃x);
         if (☃xx.m != null) {
            if (!☃xx.m.I && ☃xx.m.l == ☃xx) {
               continue;
            }

            ☃xx.m.l = null;
            ☃xx.m = null;
         }

         if (☃xx.I) {
            int ☃xxx = ☃xx.ae;
            int ☃xxxx = ☃xx.ag;
            if (☃xx.ad && this.a(☃xxx, ☃xxxx, true)) {
               this.a(☃xxx, ☃xxxx).b(☃xx);
            }

            this.f.remove(☃x--);
            this.b(☃xx);
         }
      }
   }

   @Override
   public c a(b var1) {
      c ☃ = super.a(☃);
      ☃.a("Forced entities", new Callable<String>() {
         public String a() {
            return bdb.this.c.size() + " total; " + bdb.this.c.toString();
         }
      });
      ☃.a("Retry entities", new Callable<String>() {
         public String a() {
            return bdb.this.d.size() + " total; " + bdb.this.d.toString();
         }
      });
      ☃.a("Server brand", new Callable<String>() {
         public String a() throws Exception {
            return bdb.this.I.h.w();
         }
      });
      ☃.a("Server type", new Callable<String>() {
         public String a() throws Exception {
            return bdb.this.I.G() == null ? "Non-integrated multiplayer server" : "Integrated singleplayer server";
         }
      });
      return ☃;
   }

   public void a(cj var1, String var2, float var3, float var4, boolean var5) {
      this.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, ☃, ☃, ☃, ☃);
   }

   @Override
   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
      double ☃ = this.I.ac().e(☃, ☃, ☃);
      bpf ☃x = new bpf(new jy(☃), ☃, ☃, (float)☃, (float)☃, (float)☃);
      if (☃ && ☃ > 100.0) {
         double ☃xx = Math.sqrt(☃) / 40.0;
         this.I.W().a(☃x, (int)(☃xx * 20.0));
      } else {
         this.I.W().a(☃x);
      }
   }

   @Override
   public void a(double var1, double var3, double var5, double var7, double var9, double var11, dn var13) {
      this.I.j.a(new bdq.c(this, ☃, ☃, ☃, ☃, ☃, ☃, this.I.j, ☃));
   }

   public void a(auo var1) {
      this.C = ☃;
   }

   @Override
   public void b(long var1) {
      if (☃ < 0L) {
         ☃ = -☃;
         this.Q().a("doDaylightCycle", "false");
      } else {
         this.Q().a("doDaylightCycle", "true");
      }

      super.b(☃);
   }
}
