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
      super(new atx(), new ato(snowman, "MpServer"), anm.a(snowman), snowman, true);
      this.a = snowman;
      this.P().a(snowman);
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

      for (int snowman = 0; snowman < 10 && !this.d.isEmpty(); snowman++) {
         pk snowmanx = this.d.iterator().next();
         this.d.remove(snowmanx);
         if (!this.f.contains(snowmanx)) {
            this.d(snowmanx);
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

      int snowman = 0;

      for (adg snowmanx : this.E) {
         if (!this.J.contains(snowmanx)) {
            int snowmanxx = snowmanx.a * 16;
            int snowmanxxx = snowmanx.b * 16;
            this.B.a("getChunk");
            amy snowmanxxxx = this.a(snowmanx.a, snowmanx.b);
            this.a(snowmanxx, snowmanxxx, snowmanxxxx);
            this.B.b();
            this.J.add(snowmanx);
            if (++snowman >= 10) {
               return;
            }
         }
      }
   }

   public void b(int var1, int var2, boolean var3) {
      if (snowman) {
         this.b.c(snowman, snowman);
      } else {
         this.b.b(snowman, snowman);
      }

      if (!snowman) {
         this.b(snowman * 16, 0, snowman * 16, snowman * 16 + 15, 256, snowman * 16 + 15);
      }
   }

   @Override
   public boolean d(pk var1) {
      boolean snowman = super.d(snowman);
      this.c.add(snowman);
      if (!snowman) {
         this.d.add(snowman);
      } else if (snowman instanceof va) {
         this.I.W().a(new bpd((va)snowman));
      }

      return snowman;
   }

   @Override
   public void e(pk var1) {
      super.e(snowman);
      this.c.remove(snowman);
   }

   @Override
   protected void a(pk var1) {
      super.a(snowman);
      if (this.d.contains(snowman)) {
         this.d.remove(snowman);
      }
   }

   @Override
   protected void b(pk var1) {
      super.b(snowman);
      boolean snowman = false;
      if (this.c.contains(snowman)) {
         if (snowman.ai()) {
            this.d.add(snowman);
            snowman = true;
         } else {
            this.c.remove(snowman);
         }
      }
   }

   public void a(int var1, pk var2) {
      pk snowman = this.a(snowman);
      if (snowman != null) {
         this.e(snowman);
      }

      this.c.add(snowman);
      snowman.d(snowman);
      if (!this.d(snowman)) {
         this.d.add(snowman);
      }

      this.l.a(snowman, snowman);
   }

   @Override
   public pk a(int var1) {
      return (pk)(snowman == this.I.h.F() ? this.I.h : super.a(snowman));
   }

   public pk e(int var1) {
      pk snowman = this.l.d(snowman);
      if (snowman != null) {
         this.c.remove(snowman);
         this.e(snowman);
      }

      return snowman;
   }

   public boolean b(cj var1, alz var2) {
      int snowman = snowman.n();
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p();
      this.a(snowman, snowmanx, snowmanxx, snowman, snowmanx, snowmanxx);
      return super.a(snowman, snowman, 3);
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
      int snowman = 16;
      Random snowmanx = new Random();
      zx snowmanxx = this.I.h.bA();
      boolean snowmanxxx = this.I.c.l() == adp.a.c && snowmanxx != null && afh.a(snowmanxx.b()) == afi.cv;
      cj.a snowmanxxxx = new cj.a();

      for (int snowmanxxxxx = 0; snowmanxxxxx < 1000; snowmanxxxxx++) {
         int snowmanxxxxxx = snowman + this.s.nextInt(snowman) - this.s.nextInt(snowman);
         int snowmanxxxxxxx = snowman + this.s.nextInt(snowman) - this.s.nextInt(snowman);
         int snowmanxxxxxxxx = snowman + this.s.nextInt(snowman) - this.s.nextInt(snowman);
         snowmanxxxx.c(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx);
         alz snowmanxxxxxxxxx = this.p(snowmanxxxx);
         snowmanxxxxxxxxx.c().c(this, snowmanxxxx, snowmanxxxxxxxxx, snowmanx);
         if (snowmanxxx && snowmanxxxxxxxxx.c() == afi.cv) {
            this.a(cy.J, snowmanxxxxxx + 0.5F, snowmanxxxxxxx + 0.5F, snowmanxxxxxxxx + 0.5F, 0.0, 0.0, 0.0, new int[0]);
         }
      }
   }

   public void a() {
      this.f.removeAll(this.g);

      for (int snowman = 0; snowman < this.g.size(); snowman++) {
         pk snowmanx = this.g.get(snowman);
         int snowmanxx = snowmanx.ae;
         int snowmanxxx = snowmanx.ag;
         if (snowmanx.ad && this.a(snowmanxx, snowmanxxx, true)) {
            this.a(snowmanxx, snowmanxxx).b(snowmanx);
         }
      }

      for (int snowmanx = 0; snowmanx < this.g.size(); snowmanx++) {
         this.b(this.g.get(snowmanx));
      }

      this.g.clear();

      for (int snowmanx = 0; snowmanx < this.f.size(); snowmanx++) {
         pk snowmanxx = this.f.get(snowmanx);
         if (snowmanxx.m != null) {
            if (!snowmanxx.m.I && snowmanxx.m.l == snowmanxx) {
               continue;
            }

            snowmanxx.m.l = null;
            snowmanxx.m = null;
         }

         if (snowmanxx.I) {
            int snowmanxxx = snowmanxx.ae;
            int snowmanxxxx = snowmanxx.ag;
            if (snowmanxx.ad && this.a(snowmanxxx, snowmanxxxx, true)) {
               this.a(snowmanxxx, snowmanxxxx).b(snowmanxx);
            }

            this.f.remove(snowmanx--);
            this.b(snowmanxx);
         }
      }
   }

   @Override
   public c a(b var1) {
      c snowman = super.a(snowman);
      snowman.a("Forced entities", new Callable<String>() {
         public String a() {
            return bdb.this.c.size() + " total; " + bdb.this.c.toString();
         }
      });
      snowman.a("Retry entities", new Callable<String>() {
         public String a() {
            return bdb.this.d.size() + " total; " + bdb.this.d.toString();
         }
      });
      snowman.a("Server brand", new Callable<String>() {
         public String a() throws Exception {
            return bdb.this.I.h.w();
         }
      });
      snowman.a("Server type", new Callable<String>() {
         public String a() throws Exception {
            return bdb.this.I.G() == null ? "Non-integrated multiplayer server" : "Integrated singleplayer server";
         }
      });
      return snowman;
   }

   public void a(cj var1, String var2, float var3, float var4, boolean var5) {
      this.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
      double snowman = this.I.ac().e(snowman, snowman, snowman);
      bpf snowmanx = new bpf(new jy(snowman), snowman, snowman, (float)snowman, (float)snowman, (float)snowman);
      if (snowman && snowman > 100.0) {
         double snowmanxx = Math.sqrt(snowman) / 40.0;
         this.I.W().a(snowmanx, (int)(snowmanxx * 20.0));
      } else {
         this.I.W().a(snowmanx);
      }
   }

   @Override
   public void a(double var1, double var3, double var5, double var7, double var9, double var11, dn var13) {
      this.I.j.a(new bdq.c(this, snowman, snowman, snowman, snowman, snowman, snowman, this.I.j, snowman));
   }

   public void a(auo var1) {
      this.C = snowman;
   }

   @Override
   public void b(long var1) {
      if (snowman < 0L) {
         snowman = -snowman;
         this.Q().a("doDaylightCycle", "false");
      } else {
         this.Q().a("doDaylightCycle", "true");
      }

      super.b(snowman);
   }
}
