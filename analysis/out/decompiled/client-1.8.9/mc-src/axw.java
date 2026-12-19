public class axw extends axu {
   private final axu a;
   private avs f;
   private avs g;
   private String h = "survival";
   private boolean i;

   public axw(axu var1) {
      this.a = ☃;
   }

   @Override
   public void b() {
      this.n.clear();
      this.n.add(new avs(101, this.l / 2 - 155, this.m - 28, 150, 20, bnq.a("lanServer.start")));
      this.n.add(new avs(102, this.l / 2 + 5, this.m - 28, 150, 20, bnq.a("gui.cancel")));
      this.n.add(this.g = new avs(104, this.l / 2 - 155, 100, 150, 20, bnq.a("selectWorld.gameMode")));
      this.n.add(this.f = new avs(103, this.l / 2 + 5, 100, 150, 20, bnq.a("selectWorld.allowCommands")));
      this.a();
   }

   private void a() {
      this.g.j = bnq.a("selectWorld.gameMode") + " " + bnq.a("selectWorld.gameMode." + this.h);
      this.f.j = bnq.a("selectWorld.allowCommands") + " ";
      if (this.i) {
         this.f.j = this.f.j + bnq.a("options.on");
      } else {
         this.f.j = this.f.j + bnq.a("options.off");
      }
   }

   @Override
   protected void a(avs var1) {
      if (☃.k == 102) {
         this.j.a(this.a);
      } else if (☃.k == 104) {
         if (this.h.equals("spectator")) {
            this.h = "creative";
         } else if (this.h.equals("creative")) {
            this.h = "adventure";
         } else if (this.h.equals("adventure")) {
            this.h = "survival";
         } else {
            this.h = "spectator";
         }

         this.a();
      } else if (☃.k == 103) {
         this.i = !this.i;
         this.a();
      } else if (☃.k == 101) {
         this.j.a(null);
         String ☃ = this.j.G().a(adp.a.a(this.h), this.i);
         eu ☃x;
         if (☃ != null) {
            ☃x = new fb("commands.publish.started", ☃);
         } else {
            ☃x = new fa("commands.publish.failed");
         }

         this.j.q.d().a(☃x);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, bnq.a("lanServer.title"), this.l / 2, 50, 16777215);
      this.a(this.q, bnq.a("lanServer.otherPlayers"), this.l / 2, 82, 16777215);
      super.a(☃, ☃, ☃);
   }
}
