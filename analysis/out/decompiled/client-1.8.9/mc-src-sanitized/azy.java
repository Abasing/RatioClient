import tv.twitch.broadcast.IngestServer;

public class azy extends axu {
   private final axu a;
   private String f;
   private azy.a g;

   public azy(axu var1) {
      this.a = snowman;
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
      if (snowman.l) {
         if (snowman.k == 1) {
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
      this.g.a(snowman, snowman, snowman);
      this.a(this.q, this.f, this.l / 2, 20, 16777215);
      super.a(snowman, snowman, snowman);
   }

   class a extends awi {
      public a(ave var2) {
         super(snowman, azy.this.l, azy.this.m, 32, azy.this.m - 35, (int)(snowman.k.a * 3.5));
         this.b(false);
      }

      @Override
      protected int b() {
         return this.a.Y().s().length;
      }

      @Override
      protected void a(int var1, boolean var2, int var3, int var4) {
         this.a.t.R = this.a.Y().s()[snowman].serverUrl;
         this.a.t.b();
      }

      @Override
      protected boolean a(int var1) {
         return this.a.Y().s()[snowman].serverUrl.equals(this.a.t.R);
      }

      @Override
      protected void a() {
      }

      @Override
      protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
         IngestServer snowman = this.a.Y().s()[snowman];
         String snowmanx = snowman.serverUrl.replaceAll("\\{stream_key\\}", "");
         String snowmanxx = (int)snowman.bitrateKbps + " kbps";
         String snowmanxxx = null;
         bql snowmanxxxx = this.a.Y().v();
         if (snowmanxxxx != null) {
            if (snowman == snowmanxxxx.c()) {
               snowmanx = a.k + snowmanx;
               snowmanxx = (int)(snowmanxxxx.i() * 100.0F) + "%";
            } else if (snowman < snowmanxxxx.d()) {
               if (snowman.bitrateKbps == 0.0F) {
                  snowmanxx = a.m + "Down!";
               }
            } else {
               snowmanxx = a.q + "1234" + a.v + " kbps";
            }
         } else if (snowman.bitrateKbps == 0.0F) {
            snowmanxx = a.m + "Down!";
         }

         snowman -= 15;
         if (this.a(snowman)) {
            snowmanxxx = a.j + "(Preferred)";
         } else if (snowman.defaultServer) {
            snowmanxxx = a.k + "(Default)";
         }

         azy.this.c(azy.this.q, snowman.serverName, snowman + 2, snowman + 5, 16777215);
         azy.this.c(azy.this.q, snowmanx, snowman + 2, snowman + azy.this.q.a + 5 + 3, 3158064);
         azy.this.c(azy.this.q, snowmanxx, this.d() - 5 - azy.this.q.a(snowmanxx), snowman + 5, 8421504);
         if (snowmanxxx != null) {
            azy.this.c(azy.this.q, snowmanxxx, this.d() - 5 - azy.this.q.a(snowmanxxx), snowman + 5 + 3 + azy.this.q.a, 8421504);
         }
      }

      @Override
      protected int d() {
         return super.d() + 15;
      }
   }
}
