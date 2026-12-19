import tv.twitch.broadcast.IngestServer;

public class azy extends axu {
   private final axu a;
   private String f;
   private azy.a g;

   public azy(axu var1) {
      this.a = ☃;
   }

   @Override
   public void b() {
      this.f = bnq.a("options.stream.ingest.title");
      this.g = new azy.a(this.j);
      if (!this.j.Y().w()) {
         this.j.Y().u();
      }

      this.n.add(new avs(1, this.l / 2 - 155, this.m - 24 - 6, 150, 20, bnq.a("gui.done")));
      this.n.add(new avs(2, this.l / 2 + 5, this.m - 24 - 6, 150, 20, bnq.a("options.stream.ingest.reset")));
   }

   @Override
   public void k() {
      super.k();
      this.g.p();
   }

   @Override
   public void m() {
      if (this.j.Y().w()) {
         this.j.Y().v().m();
      }
   }

   @Override
   protected void a(avs var1) {
      if (☃.l) {
         if (☃.k == 1) {
            this.j.a(this.a);
         } else {
            this.j.t.R = "";
            this.j.t.b();
         }
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.g.a(☃, ☃, ☃);
      this.a(this.q, this.f, this.l / 2, 20, 16777215);
      super.a(☃, ☃, ☃);
   }

   class a extends awi {
      public a(ave var2) {
         super(☃, azy.this.l, azy.this.m, 32, azy.this.m - 35, (int)(☃.k.a * 3.5));
         this.b(false);
      }

      @Override
      protected int b() {
         return this.a.Y().s().length;
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         this.a.t.R = this.a.Y().s()[☃].serverUrl;
         this.a.t.b();
      }

      @Override
      protected boolean a(int var1) {
         return this.a.Y().s()[☃].serverUrl.equals(this.a.t.R);
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         IngestServer ☃ = this.a.Y().s()[☃];
         String ☃x = ☃.serverUrl.replaceAll("\\{stream_key\\}", "");
         String ☃xx = (int)☃.bitrateKbps + " kbps";
         String ☃xxx = null;
         bql ☃xxxx = this.a.Y().v();
         if (☃xxxx != null) {
            if (☃ == ☃xxxx.c()) {
               ☃x = a.k + ☃x;
               ☃xx = (int)(☃xxxx.i() * 100.0F) + "%";
            } else if (☃ < ☃xxxx.d()) {
               if (☃.bitrateKbps == 0.0F) {
                  ☃xx = a.m + "Down!";
               }
            } else {
               ☃xx = a.q + "1234" + a.v + " kbps";
            }
         } else if (☃.bitrateKbps == 0.0F) {
            ☃xx = a.m + "Down!";
         }

         ☃ -= 15;
         if (this.a(☃)) {
            ☃xxx = a.j + "(Preferred)";
         } else if (☃.defaultServer) {
            ☃xxx = a.k + "(Default)";
         }

         azy.this.c(azy.this.q, ☃.serverName, ☃ + 2, ☃ + 5, 16777215);
         azy.this.c(azy.this.q, ☃x, ☃ + 2, ☃ + azy.this.q.a + 5 + 3, 3158064);
         azy.this.c(azy.this.q, ☃xx, this.d() - 5 - azy.this.q.a(☃xx), ☃ + 5, 8421504);
         if (☃xxx != null) {
            azy.this.c(azy.this.q, ☃xxx, this.d() - 5 - azy.this.q.a(☃xxx), ☃ + 5 + 3 + azy.this.q.a, 8421504);
         }
      }

      @Override
      protected int d() {
         return super.d() + 15;
      }
   }
}
