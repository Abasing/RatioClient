public class axe extends axu implements awx {
   private int a;
   private boolean f = false;

   @Override
   public void b() {
      this.n.clear();
      if (this.j.f.P().t()) {
         if (this.j.E()) {
            this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 96, bnq.a("deathScreen.deleteWorld")));
         } else {
            this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 96, bnq.a("deathScreen.leaveServer")));
         }
      } else {
         this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 72, bnq.a("deathScreen.respawn")));
         this.n.add(new avs(1, this.l / 2 - 100, this.m / 4 + 96, bnq.a("deathScreen.titleScreen")));
         if (this.j.L() == null) {
            this.n.get(1).l = false;
         }
      }

      for (avs snowman : this.n) {
         snowman.l = false;
      }
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   protected void a(avs var1) {
      switch (snowman.k) {
         case 0:
            this.j.h.cb();
            this.j.a(null);
            break;
         case 1:
            if (this.j.f.P().t()) {
               this.j.a(new aya());
            } else {
               awy snowman = new awy(this, bnq.a("deathScreen.quit.confirm"), "", bnq.a("deathScreen.titleScreen"), bnq.a("deathScreen.respawn"), 0);
               this.j.a(snowman);
               snowman.b(20);
            }
      }
   }

   @Override
   public void a(boolean var1, int var2) {
      if (snowman) {
         this.j.f.H();
         this.j.a(null);
         this.j.a(new aya());
      } else {
         this.j.h.cb();
         this.j.a(null);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.a(0, 0, this.l, this.m, 1615855616, -1602211792);
      bfl.E();
      bfl.a(2.0F, 2.0F, 2.0F);
      boolean snowman = this.j.f.P().t();
      String snowmanx = snowman ? bnq.a("deathScreen.title.hardcore") : bnq.a("deathScreen.title");
      this.a(this.q, snowmanx, this.l / 2 / 2, 30, 16777215);
      bfl.F();
      if (snowman) {
         this.a(this.q, bnq.a("deathScreen.hardcoreInfo"), this.l / 2, 144, 16777215);
      }

      this.a(this.q, bnq.a("deathScreen.score") + ": " + a.o + this.j.h.bX(), this.l / 2, 100, 16777215);
      super.a(snowman, snowman, snowman);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public void e() {
      super.e();
      this.a++;
      if (this.a == 20) {
         for (avs snowman : this.n) {
            snowman.l = true;
         }
      }
   }
}
